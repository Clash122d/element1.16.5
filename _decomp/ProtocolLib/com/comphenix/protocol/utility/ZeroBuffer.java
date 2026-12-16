// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import io.netty.util.ReferenceCounted;
import java.nio.charset.Charset;
import io.netty.buffer.ByteBufProcessor;
import java.nio.channels.ScatteringByteChannel;
import java.io.InputStream;
import java.nio.channels.GatheringByteChannel;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBuf;

public class ZeroBuffer extends ByteBuf
{
    public int capacity() {
        return 0;
    }
    
    public ByteBuf capacity(final int i) {
        return null;
    }
    
    public int maxCapacity() {
        return 0;
    }
    
    public ByteBufAllocator alloc() {
        return null;
    }
    
    public ByteOrder order() {
        return null;
    }
    
    public ByteBuf order(final ByteOrder byteOrder) {
        return null;
    }
    
    public ByteBuf unwrap() {
        return null;
    }
    
    public boolean isDirect() {
        return false;
    }
    
    public int readerIndex() {
        return 0;
    }
    
    public ByteBuf readerIndex(final int i) {
        return null;
    }
    
    public int writerIndex() {
        return 0;
    }
    
    public ByteBuf writerIndex(final int i) {
        return null;
    }
    
    public ByteBuf setIndex(final int i, final int i1) {
        return null;
    }
    
    public int readableBytes() {
        return 0;
    }
    
    public int writableBytes() {
        return 0;
    }
    
    public int maxWritableBytes() {
        return 0;
    }
    
    public boolean isReadable() {
        return false;
    }
    
    public boolean isReadable(final int i) {
        return false;
    }
    
    public boolean isWritable() {
        return false;
    }
    
    public boolean isWritable(final int i) {
        return false;
    }
    
    public ByteBuf clear() {
        return null;
    }
    
    public ByteBuf markReaderIndex() {
        return null;
    }
    
    public ByteBuf resetReaderIndex() {
        return null;
    }
    
    public ByteBuf markWriterIndex() {
        return null;
    }
    
    public ByteBuf resetWriterIndex() {
        return null;
    }
    
    public ByteBuf discardReadBytes() {
        return null;
    }
    
    public ByteBuf discardSomeReadBytes() {
        return null;
    }
    
    public ByteBuf ensureWritable(final int i) {
        return null;
    }
    
    public int ensureWritable(final int i, final boolean b) {
        return 0;
    }
    
    public boolean getBoolean(final int i) {
        return false;
    }
    
    public byte getByte(final int i) {
        return 0;
    }
    
    public short getUnsignedByte(final int i) {
        return 0;
    }
    
    public short getShort(final int i) {
        return 0;
    }
    
    public int getUnsignedShort(final int i) {
        return 0;
    }
    
    public int getMedium(final int i) {
        return 0;
    }
    
    public int getUnsignedMedium(final int i) {
        return 0;
    }
    
    public int getInt(final int i) {
        return 0;
    }
    
    public long getUnsignedInt(final int i) {
        return 0L;
    }
    
    public long getLong(final int i) {
        return 0L;
    }
    
    public char getChar(final int i) {
        return '\0';
    }
    
    public float getFloat(final int i) {
        return 0.0f;
    }
    
    public double getDouble(final int i) {
        return 0.0;
    }
    
    public ByteBuf getBytes(final int i, final ByteBuf byteBuf) {
        return null;
    }
    
    public ByteBuf getBytes(final int i, final ByteBuf byteBuf, final int i1) {
        return null;
    }
    
    public ByteBuf getBytes(final int i, final ByteBuf byteBuf, final int i1, final int i2) {
        return null;
    }
    
    public ByteBuf getBytes(final int i, final byte[] bytes) {
        return null;
    }
    
    public ByteBuf getBytes(final int i, final byte[] bytes, final int i1, final int i2) {
        return null;
    }
    
    public ByteBuf getBytes(final int i, final ByteBuffer byteBuffer) {
        return null;
    }
    
    public ByteBuf getBytes(final int i, final OutputStream outputStream, final int i1) throws IOException {
        return null;
    }
    
    public int getBytes(final int i, final GatheringByteChannel gatheringByteChannel, final int i1) throws IOException {
        return 0;
    }
    
    public ByteBuf setBoolean(final int i, final boolean b) {
        return null;
    }
    
    public ByteBuf setByte(final int i, final int i1) {
        return null;
    }
    
    public ByteBuf setShort(final int i, final int i1) {
        return null;
    }
    
    public ByteBuf setMedium(final int i, final int i1) {
        return null;
    }
    
    public ByteBuf setInt(final int i, final int i1) {
        return null;
    }
    
    public ByteBuf setLong(final int i, final long l) {
        return null;
    }
    
    public ByteBuf setChar(final int i, final int i1) {
        return null;
    }
    
    public ByteBuf setFloat(final int i, final float v) {
        return null;
    }
    
    public ByteBuf setDouble(final int i, final double v) {
        return null;
    }
    
    public ByteBuf setBytes(final int i, final ByteBuf byteBuf) {
        return null;
    }
    
    public ByteBuf setBytes(final int i, final ByteBuf byteBuf, final int i1) {
        return null;
    }
    
    public ByteBuf setBytes(final int i, final ByteBuf byteBuf, final int i1, final int i2) {
        return null;
    }
    
    public ByteBuf setBytes(final int i, final byte[] bytes) {
        return null;
    }
    
    public ByteBuf setBytes(final int i, final byte[] bytes, final int i1, final int i2) {
        return null;
    }
    
    public ByteBuf setBytes(final int i, final ByteBuffer byteBuffer) {
        return null;
    }
    
    public int setBytes(final int i, final InputStream inputStream, final int i1) {
        return 0;
    }
    
    public int setBytes(final int i, final ScatteringByteChannel scatteringByteChannel, final int i1) {
        return 0;
    }
    
    public ByteBuf setZero(final int i, final int i1) {
        return null;
    }
    
    public boolean readBoolean() {
        return false;
    }
    
    public byte readByte() {
        return 0;
    }
    
    public short readUnsignedByte() {
        return 255;
    }
    
    public short readShort() {
        return 0;
    }
    
    public int readUnsignedShort() {
        return 0;
    }
    
    public int readMedium() {
        return 0;
    }
    
    public int readUnsignedMedium() {
        return 0;
    }
    
    public int readInt() {
        return 0;
    }
    
    public long readUnsignedInt() {
        return 0L;
    }
    
    public long readLong() {
        return 0L;
    }
    
    public char readChar() {
        return '\0';
    }
    
    public float readFloat() {
        return 0.0f;
    }
    
    public double readDouble() {
        return 0.0;
    }
    
    public ByteBuf readBytes(final int i) {
        return null;
    }
    
    public ByteBuf readSlice(final int i) {
        return null;
    }
    
    public ByteBuf readBytes(final ByteBuf byteBuf) {
        return null;
    }
    
    public ByteBuf readBytes(final ByteBuf byteBuf, final int i) {
        return null;
    }
    
    public ByteBuf readBytes(final ByteBuf byteBuf, final int i, final int i1) {
        return null;
    }
    
    public ByteBuf readBytes(final byte[] bytes) {
        return null;
    }
    
    public ByteBuf readBytes(final byte[] bytes, final int i, final int i1) {
        return null;
    }
    
    public ByteBuf readBytes(final ByteBuffer byteBuffer) {
        return null;
    }
    
    public ByteBuf readBytes(final OutputStream outputStream, final int i) {
        return null;
    }
    
    public int readBytes(final GatheringByteChannel gatheringByteChannel, final int i) {
        return 0;
    }
    
    public ByteBuf skipBytes(final int i) {
        return null;
    }
    
    public ByteBuf writeBoolean(final boolean b) {
        return null;
    }
    
    public ByteBuf writeByte(final int i) {
        return null;
    }
    
    public ByteBuf writeShort(final int i) {
        return null;
    }
    
    public ByteBuf writeMedium(final int i) {
        return null;
    }
    
    public ByteBuf writeInt(final int i) {
        return null;
    }
    
    public ByteBuf writeLong(final long l) {
        return null;
    }
    
    public ByteBuf writeChar(final int i) {
        return null;
    }
    
    public ByteBuf writeFloat(final float v) {
        return null;
    }
    
    public ByteBuf writeDouble(final double v) {
        return null;
    }
    
    public ByteBuf writeBytes(final ByteBuf byteBuf) {
        return null;
    }
    
    public ByteBuf writeBytes(final ByteBuf byteBuf, final int i) {
        return null;
    }
    
    public ByteBuf writeBytes(final ByteBuf byteBuf, final int i, final int i1) {
        return null;
    }
    
    public ByteBuf writeBytes(final byte[] bytes) {
        return null;
    }
    
    public ByteBuf writeBytes(final byte[] bytes, final int i, final int i1) {
        return null;
    }
    
    public ByteBuf writeBytes(final ByteBuffer byteBuffer) {
        return null;
    }
    
    public int writeBytes(final InputStream inputStream, final int i) {
        return 0;
    }
    
    public int writeBytes(final ScatteringByteChannel scatteringByteChannel, final int i) {
        return 0;
    }
    
    public ByteBuf writeZero(final int i) {
        return null;
    }
    
    public int indexOf(final int i, final int i1, final byte b) {
        return 0;
    }
    
    public int bytesBefore(final byte b) {
        return 0;
    }
    
    public int bytesBefore(final int i, final byte b) {
        return 0;
    }
    
    public int bytesBefore(final int i, final int i1, final byte b) {
        return 0;
    }
    
    public int forEachByte(final ByteBufProcessor byteBufProcessor) {
        return 0;
    }
    
    public int forEachByte(final int i, final int i1, final ByteBufProcessor byteBufProcessor) {
        return 0;
    }
    
    public int forEachByteDesc(final ByteBufProcessor byteBufProcessor) {
        return 0;
    }
    
    public int forEachByteDesc(final int i, final int i1, final ByteBufProcessor byteBufProcessor) {
        return 0;
    }
    
    public ByteBuf copy() {
        return null;
    }
    
    public ByteBuf copy(final int i, final int i1) {
        return null;
    }
    
    public ByteBuf slice() {
        return null;
    }
    
    public ByteBuf slice(final int i, final int i1) {
        return null;
    }
    
    public ByteBuf duplicate() {
        return null;
    }
    
    public int nioBufferCount() {
        return 0;
    }
    
    public ByteBuffer nioBuffer() {
        return null;
    }
    
    public ByteBuffer nioBuffer(final int i, final int i1) {
        return null;
    }
    
    public ByteBuffer internalNioBuffer(final int i, final int i1) {
        return null;
    }
    
    public ByteBuffer[] nioBuffers() {
        return new ByteBuffer[0];
    }
    
    public ByteBuffer[] nioBuffers(final int i, final int i1) {
        return new ByteBuffer[0];
    }
    
    public boolean hasArray() {
        return false;
    }
    
    public byte[] array() {
        return new byte[0];
    }
    
    public int arrayOffset() {
        return 0;
    }
    
    public boolean hasMemoryAddress() {
        return false;
    }
    
    public long memoryAddress() {
        return 0L;
    }
    
    public String toString(final Charset charset) {
        return "";
    }
    
    public String toString(final int i, final int i1, final Charset charset) {
        return "";
    }
    
    public int hashCode() {
        return 0;
    }
    
    public boolean equals(final Object o) {
        return false;
    }
    
    public int compareTo(final ByteBuf byteBuf) {
        return 0;
    }
    
    public String toString() {
        return null;
    }
    
    public ByteBuf retain(final int i) {
        return null;
    }
    
    public boolean release() {
        return false;
    }
    
    public boolean release(final int i) {
        return false;
    }
    
    public int refCnt() {
        return 0;
    }
    
    public ByteBuf retain() {
        return null;
    }
}
