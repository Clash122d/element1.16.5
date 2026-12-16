// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.unsafe;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;

public class UnsafeOutput extends Output
{
    public UnsafeOutput() {
    }
    
    public UnsafeOutput(final int bufferSize) {
        this(bufferSize, bufferSize);
    }
    
    public UnsafeOutput(final int bufferSize, final int maxBufferSize) {
        super(bufferSize, maxBufferSize);
    }
    
    public UnsafeOutput(final byte[] buffer) {
        this(buffer, buffer.length);
    }
    
    public UnsafeOutput(final byte[] buffer, final int maxBufferSize) {
        super(buffer, maxBufferSize);
    }
    
    public UnsafeOutput(final OutputStream outputStream) {
        super(outputStream);
    }
    
    public UnsafeOutput(final OutputStream outputStream, final int bufferSize) {
        super(outputStream, bufferSize);
    }
    
    @Override
    public void write(final int value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        UnsafeUtil.unsafe.putByte(this.buffer, UnsafeUtil.byteArrayBaseOffset + this.position++, (byte)value);
    }
    
    @Override
    public void writeByte(final byte value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        UnsafeUtil.unsafe.putByte(this.buffer, UnsafeUtil.byteArrayBaseOffset + this.position++, value);
    }
    
    @Override
    public void writeByte(final int value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        UnsafeUtil.unsafe.putByte(this.buffer, UnsafeUtil.byteArrayBaseOffset + this.position++, (byte)value);
    }
    
    @Override
    public void writeInt(final int value) throws KryoException {
        this.require(4);
        UnsafeUtil.unsafe.putInt(this.buffer, UnsafeUtil.byteArrayBaseOffset + this.position, value);
        this.position += 4;
    }
    
    @Override
    public void writeLong(final long value) throws KryoException {
        this.require(8);
        UnsafeUtil.unsafe.putLong(this.buffer, UnsafeUtil.byteArrayBaseOffset + this.position, value);
        this.position += 8;
    }
    
    @Override
    public void writeFloat(final float value) throws KryoException {
        this.require(4);
        UnsafeUtil.unsafe.putFloat(this.buffer, UnsafeUtil.byteArrayBaseOffset + this.position, value);
        this.position += 4;
    }
    
    @Override
    public void writeDouble(final double value) throws KryoException {
        this.require(8);
        UnsafeUtil.unsafe.putDouble(this.buffer, UnsafeUtil.byteArrayBaseOffset + this.position, value);
        this.position += 8;
    }
    
    @Override
    public void writeShort(final int value) throws KryoException {
        this.require(2);
        UnsafeUtil.unsafe.putShort(this.buffer, UnsafeUtil.byteArrayBaseOffset + this.position, (short)value);
        this.position += 2;
    }
    
    @Override
    public void writeChar(final char value) throws KryoException {
        this.require(2);
        UnsafeUtil.unsafe.putChar(this.buffer, UnsafeUtil.byteArrayBaseOffset + this.position, value);
        this.position += 2;
    }
    
    @Override
    public void writeBoolean(final boolean value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        UnsafeUtil.unsafe.putByte(this.buffer, UnsafeUtil.byteArrayBaseOffset + this.position++, (byte)(value ? 1 : 0));
    }
    
    @Override
    public void writeInts(final int[] array, final int offset, final int count) throws KryoException {
        this.writeBytes(array, UnsafeUtil.intArrayBaseOffset, array.length << 2);
    }
    
    @Override
    public void writeLongs(final long[] array, final int offset, final int count) throws KryoException {
        this.writeBytes(array, UnsafeUtil.longArrayBaseOffset, array.length << 3);
    }
    
    @Override
    public void writeFloats(final float[] array, final int offset, final int count) throws KryoException {
        this.writeBytes(array, UnsafeUtil.floatArrayBaseOffset, array.length << 2);
    }
    
    @Override
    public void writeDoubles(final double[] array, final int offset, final int count) throws KryoException {
        this.writeBytes(array, UnsafeUtil.doubleArrayBaseOffset, array.length << 3);
    }
    
    @Override
    public void writeShorts(final short[] array, final int offset, final int count) throws KryoException {
        this.writeBytes(array, UnsafeUtil.shortArrayBaseOffset, array.length << 1);
    }
    
    @Override
    public void writeChars(final char[] array, final int offset, final int count) throws KryoException {
        this.writeBytes(array, UnsafeUtil.charArrayBaseOffset, array.length << 1);
    }
    
    @Override
    public void writeBooleans(final boolean[] array, final int offset, final int count) throws KryoException {
        this.writeBytes(array, UnsafeUtil.booleanArrayBaseOffset, array.length);
    }
    
    @Override
    public void writeBytes(final byte[] array, final int offset, final int count) throws KryoException {
        this.writeBytes(array, UnsafeUtil.byteArrayBaseOffset + offset, count);
    }
    
    public void writeBytes(final Object from, long offset, int count) throws KryoException {
        int copyCount = Math.min(this.capacity - this.position, count);
        while (true) {
            UnsafeUtil.unsafe.copyMemory(from, offset, this.buffer, UnsafeUtil.byteArrayBaseOffset + this.position, copyCount);
            this.position += copyCount;
            count -= copyCount;
            if (count == 0) {
                break;
            }
            offset += copyCount;
            copyCount = Math.min(this.capacity, count);
            this.require(copyCount);
        }
    }
}
