// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.unsafe;

import java.nio.Buffer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import sun.nio.ch.DirectBuffer;
import java.nio.ByteBuffer;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.ByteBufferOutput;

public class UnsafeByteBufferOutput extends ByteBufferOutput
{
    private long bufferAddress;
    
    public UnsafeByteBufferOutput() {
    }
    
    public UnsafeByteBufferOutput(final int bufferSize) {
        super(bufferSize);
        this.updateBufferAddress();
    }
    
    public UnsafeByteBufferOutput(final int bufferSize, final int maxBufferSize) {
        super(bufferSize, maxBufferSize);
        this.updateBufferAddress();
    }
    
    public UnsafeByteBufferOutput(final OutputStream outputStream) {
        super(outputStream);
        this.updateBufferAddress();
    }
    
    public UnsafeByteBufferOutput(final OutputStream outputStream, final int bufferSize) {
        super(outputStream, bufferSize);
        this.updateBufferAddress();
    }
    
    public UnsafeByteBufferOutput(final long address, final int size) {
        super(UnsafeUtil.newDirectBuffer(address, size));
        this.updateBufferAddress();
    }
    
    @Override
    public void setBuffer(final ByteBuffer buffer, final int maxBufferSize) {
        if (!(buffer instanceof DirectBuffer)) {
            throw new IllegalArgumentException("buffer must be direct.");
        }
        if (buffer != this.byteBuffer) {
            UnsafeUtil.dispose(this.byteBuffer);
        }
        super.setBuffer(buffer, maxBufferSize);
        this.updateBufferAddress();
    }
    
    private void updateBufferAddress() {
        this.bufferAddress = ((DirectBuffer)this.byteBuffer).address();
    }
    
    @Override
    protected boolean require(final int required) throws KryoException {
        final ByteBuffer oldBuffer = this.byteBuffer;
        final boolean result = super.require(required);
        if (this.byteBuffer != oldBuffer) {
            UnsafeUtil.dispose(oldBuffer);
            this.updateBufferAddress();
        }
        return result;
    }
    
    public void dispose() {
        UnsafeUtil.dispose(this.byteBuffer);
        this.byteBuffer = null;
        this.bufferAddress = 0L;
    }
    
    private void setBufferPosition(final Buffer buffer, final int position) {
        buffer.position(position);
    }
    
    @Override
    public void write(final int value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        UnsafeUtil.unsafe.putByte(this.bufferAddress + this.position++, (byte)value);
        this.setBufferPosition(this.byteBuffer, this.position);
    }
    
    @Override
    public void writeByte(final byte value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        UnsafeUtil.unsafe.putByte(this.bufferAddress + this.position++, value);
        this.setBufferPosition(this.byteBuffer, this.position);
    }
    
    @Override
    public void writeByte(final int value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        UnsafeUtil.unsafe.putByte(this.bufferAddress + this.position++, (byte)value);
        this.setBufferPosition(this.byteBuffer, this.position);
    }
    
    @Override
    public void writeInt(final int value) throws KryoException {
        this.require(4);
        UnsafeUtil.unsafe.putInt(this.bufferAddress + this.position, value);
        this.position += 4;
        this.setBufferPosition(this.byteBuffer, this.position);
    }
    
    @Override
    public void writeLong(final long value) throws KryoException {
        this.require(8);
        UnsafeUtil.unsafe.putLong(this.bufferAddress + this.position, value);
        this.position += 8;
        this.setBufferPosition(this.byteBuffer, this.position);
    }
    
    @Override
    public void writeFloat(final float value) throws KryoException {
        this.require(4);
        UnsafeUtil.unsafe.putFloat(this.bufferAddress + this.position, value);
        this.position += 4;
        this.setBufferPosition(this.byteBuffer, this.position);
    }
    
    @Override
    public void writeDouble(final double value) throws KryoException {
        this.require(8);
        UnsafeUtil.unsafe.putDouble(this.bufferAddress + this.position, value);
        this.position += 8;
        this.setBufferPosition(this.byteBuffer, this.position);
    }
    
    @Override
    public void writeShort(final int value) throws KryoException {
        this.require(2);
        UnsafeUtil.unsafe.putShort(this.bufferAddress + this.position, (short)value);
        this.position += 2;
        this.setBufferPosition(this.byteBuffer, this.position);
    }
    
    @Override
    public void writeChar(final char value) throws KryoException {
        this.require(2);
        UnsafeUtil.unsafe.putChar(this.bufferAddress + this.position, value);
        this.position += 2;
        this.setBufferPosition(this.byteBuffer, this.position);
    }
    
    @Override
    public void writeBoolean(final boolean value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        UnsafeUtil.unsafe.putByte(this.bufferAddress + this.position++, (byte)(value ? 1 : 0));
        this.setBufferPosition(this.byteBuffer, this.position);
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
            UnsafeUtil.unsafe.copyMemory(from, offset, null, this.bufferAddress + this.position, copyCount);
            this.position += copyCount;
            count -= copyCount;
            if (count == 0) {
                break;
            }
            offset += copyCount;
            copyCount = Math.min(this.capacity, count);
            this.require(copyCount);
        }
        this.setBufferPosition(this.byteBuffer, this.position);
    }
}
