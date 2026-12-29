package com.module.notelycompose.utils

import com.module.notelycompose.core.debugPrintln
import java.io.File
import java.io.RandomAccessFile
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * Streaming audio chunker that reads chunks directly from WAV files
 * without loading the entire file into memory
 */
class StreamingAudioChunker {
    
    companion object {
        // 10MB chunks (approximately 10 minutes of audio at 16kHz mono)
        const val CHUNK_SIZE_BYTES = 10 * 1024 * 1024 // 10MB
        const val OVERLAP_SIZE_BYTES = 1 * 1024 * 1024 // 1MB overlap (10% overlap)
        
        // Minimum chunk size to ensure quality transcription
        const val MIN_CHUNK_SIZE_BYTES = 5 * 1024 * 1024 // 5MB minimum
    }
    
    // Reusable FloatArray to avoid repeated allocations
    private var reusableFloatArray: FloatArray? = null
    private var reusableByteArray: ByteArray? = null
    
    /**
     * Reads WAV file header and returns metadata
     */
    private fun readWavHeader(file: RandomAccessFile): WavHeader {
        val header = ByteArray(44)
        file.read(header)
        
        val buffer = ByteBuffer.wrap(header)
        buffer.order(ByteOrder.LITTLE_ENDIAN)
        
        // Check if it's a valid WAV file
        val riff = String(header, 0, 4)
        val wave = String(header, 8, 4)
        if (riff != "RIFF" || wave != "WAVE") {
            throw IllegalArgumentException("Not a valid WAV file")
        }
        
        val channels = buffer.getShort(22).toInt()
        val sampleRate = buffer.getInt(24)
        val bitsPerSample = buffer.getShort(34).toInt()
        val dataSize = buffer.getInt(40)
        
        return WavHeader(
            channels = channels,
            sampleRate = sampleRate,
            bitsPerSample = bitsPerSample,
            dataSize = dataSize
        )
    }
    
    /**
     * Splits WAV file into overlapping chunks without loading entire file into memory
     * 
     * @param filePath Path to the WAV file
     * @param chunkSizeBytes Size of each chunk in bytes (default: 10MB)
     * @param overlapSizeBytes Size of overlap between chunks in bytes (default: 1MB)
     * @return List of StreamingAudioChunk objects
     */
    fun splitWavFileIntoChunks(
        filePath: String,
        chunkSizeBytes: Int = CHUNK_SIZE_BYTES,
        overlapSizeBytes: Int = OVERLAP_SIZE_BYTES
    ): MutableList<StreamingAudioChunk> {
        val file = RandomAccessFile(filePath, "r")
        
        try {
            val header = readWavHeader(file)
            val chunks = mutableListOf<StreamingAudioChunk>()
            
            // Calculate total chunks needed
            val totalChunks = (header.dataSize + chunkSizeBytes - 1) / chunkSizeBytes
            
            debugPrintln { "Splitting WAV file: ${header.dataSize} bytes into ~$totalChunks chunks" }
            
            var currentOffset = 44L // Skip WAV header
            var chunkIndex = 0
            
            val audioEndOffset = 44L + header.dataSize
            val frameSizeBytes = header.channels * (header.bitsPerSample / 8)
            require(frameSizeBytes > 0) { "Invalid WAV frame size" }
            require(chunkSizeBytes > overlapSizeBytes) { "Chunk size must be larger than overlap" }
            require(chunkSizeBytes % frameSizeBytes == 0) { "Chunk size must align to PCM frames" }
            require(overlapSizeBytes % frameSizeBytes == 0) { "Overlap size must align to PCM frames" }

            while (currentOffset < audioEndOffset) {
                val nominalChunkEnd = minOf(currentOffset + chunkSizeBytes, audioEndOffset)

                // Do not leave an unprocessed tail smaller than the minimum chunk.
                // The old implementation broke here before adding that tail to a
                // chunk, which truncated recordings near a chunk boundary.
                val tailAfterChunk = audioEndOffset - nominalChunkEnd
                val chunkEnd = if (tailAfterChunk > 0 && tailAfterChunk < MIN_CHUNK_SIZE_BYTES) {
                    audioEndOffset
                } else {
                    nominalChunkEnd
                }

                // Keep every chunk on a complete PCM frame boundary. This also
                // keeps overlap offsets valid for stereo WAV files.
                val alignedChunkEnd = if (chunkEnd == audioEndOffset) {
                    chunkEnd
                } else {
                    chunkEnd - ((chunkEnd - currentOffset) % frameSizeBytes)
                }
                
                // Calculate overlap for next chunk
                val overlapStart = if (chunkIndex > 0) {
                    currentOffset - overlapSizeBytes
                } else {
                    currentOffset
                }
                
                chunks.add(StreamingAudioChunk(
                    chunkIndex = chunkIndex,
                    filePath = filePath,
                    startOffset = overlapStart,
                    endOffset = alignedChunkEnd,
                    header = header,
                    isFirstChunk = chunkIndex == 0,
                    isLastChunk = alignedChunkEnd >= audioEndOffset
                ))
                
                if (alignedChunkEnd >= audioEndOffset) {
                    break
                }

                chunkIndex++
                currentOffset += (chunkSizeBytes - overlapSizeBytes)
            }
            
            debugPrintln { "Created ${chunks.size} streaming chunks" }
            chunks.forEachIndexed { index, chunk ->
                val durationSeconds = (chunk.endOffset - chunk.startOffset) / (header.sampleRate * header.channels * (header.bitsPerSample / 8.0))
                debugPrintln { "Chunk $index: ${chunk.startOffset}-${chunk.endOffset} (${chunk.endOffset - chunk.startOffset} bytes, ~${durationSeconds}s)" }
            }
            
            return chunks
            
        } finally {
            file.close()
        }
    }
    
    /**
     * Reads a specific chunk from the WAV file and converts it to FloatArray
     * Uses a reusable FloatArray to avoid repeated allocations
     * 
     * @param chunk The streaming chunk to read
     * @return FloatArray containing the audio data for this chunk (reused array)
     */
    fun readChunkData(chunk: StreamingAudioChunk): FloatArray {
        val file = RandomAccessFile(chunk.filePath, "r")
        
        try {
            file.seek(chunk.startOffset)
            
            val chunkSize = (chunk.endOffset - chunk.startOffset).toInt()
            
            // Get or create reusable byte array
            val buffer = getReusableByteArray(chunkSize)
            file.readFully(buffer, 0, chunkSize)
            val bytesRead = chunkSize
            
            if (bytesRead <= 0) {
                return FloatArray(0)
            }
            
            // Convert bytes to FloatArray using reusable array
            val result = convertBytesToFloatArrayReusable(buffer, bytesRead, chunk.header)
            
            // Clear the byte buffer from memory
            buffer.fill(0, 0, bytesRead)
            
            return result
            
        } finally {
            file.close()
        }
    }
    
    /**
     * Gets or creates a reusable ByteArray of the required size
     */
    private fun getReusableByteArray(requiredSize: Int): ByteArray {
        val current = reusableByteArray
        return if (current != null && current.size >= requiredSize) {
            current
        } else {
            val newArray = ByteArray(requiredSize)
            reusableByteArray = newArray
            newArray
        }
    }
    
    /**
     * Gets or creates a reusable FloatArray of the required size
     */
    private fun getReusableFloatArray(requiredSize: Int): FloatArray {
        val current = reusableFloatArray
        // The returned array length is passed to JNI as the number of samples.
        // Reusing a larger array would append stale or zero-filled samples to
        // a shorter final chunk and extend its effective duration.
        return if (current != null && current.size == requiredSize) {
            current
        } else {
            val newArray = FloatArray(requiredSize)
            reusableFloatArray = newArray
            newArray
        }
    }
    
    /**
     * Clears reusable arrays from memory
     * Call this when done processing to free memory
     */
    fun clearReusableArrays() {
        reusableFloatArray = null
        reusableByteArray = null
    }
    
    /**
     * Gets the current size of reusable arrays for debugging
     */
    fun getReusableArraySizes(): Pair<Int, Int> {
        return Pair(
            reusableFloatArray?.size ?: 0,
            reusableByteArray?.size ?: 0
        )
    }
    
    /**
     * Converts byte array to FloatArray based on WAV format (reusable version)
     */
    private fun convertBytesToFloatArrayReusable(
        buffer: ByteArray, 
        bytesRead: Int, 
        header: WavHeader
    ): FloatArray {
        val bytesPerSample = header.bitsPerSample / 8
        val samplesCount = bytesRead / (header.channels * bytesPerSample)
        
        // Get or create reusable FloatArray
        val result = getReusableFloatArray(samplesCount)
        val byteBuffer = ByteBuffer.wrap(buffer, 0, bytesRead)
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN)
        
        for (i in 0 until samplesCount) {
            val sample = when (header.channels) {
                1 -> {
                    // Mono
                    val sampleValue = byteBuffer.short
                    (sampleValue / 32767.0f).coerceIn(-1f..1f)
                }
                else -> {
                    // Stereo - average the channels
                    val left = byteBuffer.short
                    val right = byteBuffer.short
                    ((left + right) / 32767.0f / 2.0f).coerceIn(-1f..1f)
                }
            }
            
            result[i] = sample
        }
        
        return result
    }
}

/**
 * WAV file header information
 */
data class WavHeader(
    val channels: Int,
    val sampleRate: Int,
    val bitsPerSample: Int,
    val dataSize: Int
)

/**
 * Represents a streaming audio chunk with file position information
 */
data class StreamingAudioChunk(
    val chunkIndex: Int,
    val filePath: String,
    val startOffset: Long,
    val endOffset: Long,
    val header: WavHeader,
    val isFirstChunk: Boolean,
    val isLastChunk: Boolean
) {
    val sizeBytes: Long get() = endOffset - startOffset
    val durationSeconds: Double get() = sizeBytes / (header.sampleRate * header.channels * (header.bitsPerSample / 8.0))
}

data class AudioChunk(
    val startSample: Int,
    val endSample: Int,
    val data: FloatArray
) {
    val durationMs: Long get() = ((endSample - startSample + 1) / 16.0).toLong()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is AudioChunk) return false

        if (startSample != other.startSample) return false
        if (endSample != other.endSample) return false
        return data.contentEquals(other.data)
    }

    override fun hashCode(): Int {
        var result = startSample
        result = 31 * result + endSample
        result = 31 * result + data.contentHashCode()
        return result
    }
}


/**
 * Represents the transcription result for a single chunk
 */
data class ChunkTranscriptionResult(
    val chunk: AudioChunk,
    val text: String,
    val segments: List<TranscriptionSegment> = emptyList()
)

/**
 * Represents a single transcription segment with timing information
 */
data class TranscriptionSegment(
    val startMs: Long,
    val endMs: Long,
    val text: String
)
