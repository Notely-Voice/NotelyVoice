package com.module.notelycompose.utils

import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class StreamingAudioChunkerTest {
    @Test
    fun finalChunkAlwaysReachesEndOfWavData() {
        val dataSize = StreamingAudioChunker.CHUNK_SIZE_BYTES + 2 * 1024 * 1024
        val wav = createWav(dataSize)

        try {
            val chunks = StreamingAudioChunker().splitWavFileIntoChunks(wav.path)

            assertEquals(44L + dataSize, chunks.last().endOffset)
            assertTrue(chunks.last().isLastChunk)
            assertTrue(chunks.zipWithNext().all { (left, right) -> right.startOffset <= left.endOffset })
        } finally {
            wav.delete()
        }
    }

    @Test
    fun largeRecordingHasNoGapBetweenChunks() {
        val frameSize = 2
        val dataSize = StreamingAudioChunker.CHUNK_SIZE_BYTES * 2 + 6 * 1024 * 1024
        val wav = createWav(dataSize - (dataSize % frameSize))

        try {
            val chunks = StreamingAudioChunker().splitWavFileIntoChunks(wav.path)
            val audioEnd = 44L + wav.length() - 44

            assertTrue(chunks.size >= 2)
            assertEquals(audioEnd, chunks.last().endOffset)
            assertTrue(chunks.zipWithNext().all { (left, right) -> right.startOffset <= left.endOffset })

            val lastChunkData = StreamingAudioChunker().readChunkData(chunks.last())
            assertEquals(
                ((chunks.last().endOffset - chunks.last().startOffset) / frameSize).toInt(),
                lastChunkData.size
            )
        } finally {
            wav.delete()
        }
    }

    private fun createWav(dataSize: Int): File {
        val file = File("build/test-audio/${dataSize}.wav").apply {
            parentFile.mkdirs()
            deleteOnExit()
        }
        val header = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN).apply {
            put("RIFF".toByteArray())
            putInt(dataSize + 36)
            put("WAVE".toByteArray())
            put("fmt ".toByteArray())
            putInt(16)
            putShort(1.toShort())
            putShort(1.toShort())
            putInt(16_000)
            putInt(32_000)
            putShort(2.toShort())
            putShort(16.toShort())
            put("data".toByteArray())
            putInt(dataSize)
        }.array()
        file.outputStream().use { output ->
            output.write(header)
            output.write(ByteArray(dataSize))
        }
        return file
    }
}
