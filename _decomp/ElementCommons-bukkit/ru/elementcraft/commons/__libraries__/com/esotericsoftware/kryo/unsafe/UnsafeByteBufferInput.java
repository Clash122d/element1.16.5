// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.unsafe;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.nio.Buffer;
import sun.nio.ch.DirectBuffer;
import java.io.InputStream;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.ByteBufferInput;

public class UnsafeByteBufferInput extends ByteBufferInput
{
    private long bufferAddress;
    
    public UnsafeByteBufferInput() {
    }
    
    public UnsafeByteBufferInput(final int bufferSize) {
        super(bufferSize);
        this.updateBufferAddress();
    }
    
    public UnsafeByteBufferInput(final byte[] bytes) {
        super(bytes);
        this.updateBufferAddress();
    }
    
    public UnsafeByteBufferInput(final byte[] bytes, final int offset, final int count) {
        super(bytes, offset, count);
        this.updateBufferAddress();
    }
    
    public UnsafeByteBufferInput(final ByteBuffer buffer) {
        super(buffer);
        this.updateBufferAddress();
    }
    
    public UnsafeByteBufferInput(final long address, final int size) {
        super(UnsafeUtil.newDirectBuffer(address, size));
        this.updateBufferAddress();
    }
    
    public UnsafeByteBufferInput(final InputStream inputStream) {
        super(inputStream);
        this.updateBufferAddress();
    }
    
    public UnsafeByteBufferInput(final InputStream inputStream, final int bufferSize) {
        super(inputStream, bufferSize);
        this.updateBufferAddress();
    }
    
    @Override
    public void setBuffer(final ByteBuffer buffer) {
        if (!(buffer instanceof DirectBuffer)) {
            throw new IllegalArgumentException("buffer must be direct.");
        }
        if (buffer != this.byteBuffer) {
            UnsafeUtil.dispose(this.byteBuffer);
        }
        super.setBuffer(buffer);
        this.updateBufferAddress();
    }
    
    private void updateBufferAddress() {
        this.bufferAddress = ((DirectBuffer)this.byteBuffer).address();
    }
    
    private void setBufferPosition(final Buffer buffer, final int position) {
        buffer.position(position);
    }
    
    @Override
    public int read() throws KryoException {
        if (this.optional(1) <= 0) {
            return -1;
        }
        final int result = UnsafeUtil.unsafe.getByte(this.bufferAddress + this.position++) & 0xFF;
        this.setBufferPosition(this.byteBuffer, this.position);
        return result;
    }
    
    @Override
    public byte readByte() throws KryoException {
        if (this.position == this.limit) {
            this.require(1);
        }
        final byte result = UnsafeUtil.unsafe.getByte(this.bufferAddress + this.position++);
        this.setBufferPosition(this.byteBuffer, this.position);
        return result;
    }
    
    @Override
    public int readByteUnsigned() throws KryoException {
        if (this.position == this.limit) {
            this.require(1);
        }
        final int result = UnsafeUtil.unsafe.getByte(this.bufferAddress + this.position++) & 0xFF;
        this.setBufferPosition(this.byteBuffer, this.position);
        return result;
    }
    
    @Override
    public int readInt() throws KryoException {
        this.require(4);
        final int result = UnsafeUtil.unsafe.getInt(this.bufferAddress + this.position);
        this.position += 4;
        this.setBufferPosition(this.byteBuffer, this.position);
        return result;
    }
    
    @Override
    public long readLong() throws KryoException {
        this.require(8);
        final long result = UnsafeUtil.unsafe.getLong(this.bufferAddress + this.position);
        this.position += 8;
        this.setBufferPosition(this.byteBuffer, this.position);
        return result;
    }
    
    @Override
    public float readFloat() throws KryoException {
        this.require(4);
        final float result = UnsafeUtil.unsafe.getFloat(this.bufferAddress + this.position);
        this.position += 4;
        this.setBufferPosition(this.byteBuffer, this.position);
        return result;
    }
    
    @Override
    public double readDouble() throws KryoException {
        this.require(8);
        final double result = UnsafeUtil.unsafe.getDouble(this.bufferAddress + this.position);
        this.position += 8;
        this.setBufferPosition(this.byteBuffer, this.position);
        return result;
    }
    
    @Override
    public short readShort() throws KryoException {
        this.require(2);
        final short result = UnsafeUtil.unsafe.getShort(this.bufferAddress + this.position);
        this.position += 2;
        this.setBufferPosition(this.byteBuffer, this.position);
        return result;
    }
    
    @Override
    public char readChar() throws KryoException {
        this.require(2);
        final char result = UnsafeUtil.unsafe.getChar(this.bufferAddress + this.position);
        this.position += 2;
        this.setBufferPosition(this.byteBuffer, this.position);
        return result;
    }
    
    @Override
    public boolean readBoolean() throws KryoException {
        if (this.position == this.limit) {
            this.require(1);
        }
        final boolean result = UnsafeUtil.unsafe.getByte(this.bufferAddress + this.position++) != 0;
        this.setBufferPosition(this.byteBuffer, this.position);
        return result;
    }
    
    @Override
    public int[] readInts(final int length) throws KryoException {
        final int[] array = new int[length];
        this.readBytes(array, UnsafeUtil.intArrayBaseOffset, length << 2);
        return array;
    }
    
    @Override
    public long[] readLongs(final int length) throws KryoException {
        final long[] array = new long[length];
        this.readBytes(array, UnsafeUtil.longArrayBaseOffset, length << 3);
        return array;
    }
    
    @Override
    public float[] readFloats(final int length) throws KryoException {
        final float[] array = new float[length];
        this.readBytes(array, UnsafeUtil.floatArrayBaseOffset, length << 2);
        return array;
    }
    
    @Override
    public double[] readDoubles(final int length) throws KryoException {
        final double[] array = new double[length];
        this.readBytes(array, UnsafeUtil.doubleArrayBaseOffset, length << 3);
        return array;
    }
    
    @Override
    public short[] readShorts(final int length) throws KryoException {
        final short[] array = new short[length];
        this.readBytes(array, UnsafeUtil.shortArrayBaseOffset, length << 1);
        return array;
    }
    
    @Override
    public char[] readChars(final int length) throws KryoException {
        final char[] array = new char[length];
        this.readBytes(array, UnsafeUtil.charArrayBaseOffset, length << 1);
        return array;
    }
    
    @Override
    public boolean[] readBooleans(final int length) throws KryoException {
        final boolean[] array = new boolean[length];
        this.readBytes(array, UnsafeUtil.booleanArrayBaseOffset, length);
        return array;
    }
    
    @Override
    public void readBytes(final byte[] bytes, final int offset, final int count) throws KryoException {
        this.readBytes(bytes, UnsafeUtil.byteArrayBaseOffset + offset, count);
    }
    
    public void readBytes(final Object to, long offset, int count) throws KryoException {
        int copyCount = Math.min(this.limit - this.position, count);
        while (true) {
            UnsafeUtil.unsafe.copyMemory(null, this.bufferAddress + this.position, to, offset, copyCount);
            this.position += copyCount;
            count -= copyCount;
            if (count == 0) {
                break;
            }
            offset += copyCount;
            copyCount = Math.min(count, this.capacity);
            this.require(copyCount);
        }
        this.setBufferPosition(this.byteBuffer, this.position);
    }
}
