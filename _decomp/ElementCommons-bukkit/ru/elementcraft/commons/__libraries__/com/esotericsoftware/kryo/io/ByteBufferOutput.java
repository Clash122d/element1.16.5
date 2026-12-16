// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.nio.Buffer;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class ByteBufferOutput extends Output
{
    private static final ByteOrder nativeOrder;
    protected ByteBuffer byteBuffer;
    
    public ByteBufferOutput() {
    }
    
    public ByteBufferOutput(final int bufferSize) {
        this(bufferSize, bufferSize);
    }
    
    public ByteBufferOutput(final int bufferSize, final int maxBufferSize) {
        if (maxBufferSize < -1) {
            throw new IllegalArgumentException("maxBufferSize cannot be < -1: " + maxBufferSize);
        }
        this.capacity = bufferSize;
        this.maxCapacity = ((maxBufferSize == -1) ? 2147483639 : maxBufferSize);
        this.byteBuffer = ByteBuffer.allocateDirect(bufferSize);
    }
    
    public ByteBufferOutput(final ByteBuffer buffer) {
        this.setBuffer(buffer);
    }
    
    public ByteBufferOutput(final ByteBuffer buffer, final int maxBufferSize) {
        this.setBuffer(buffer, maxBufferSize);
    }
    
    public ByteBufferOutput(final OutputStream outputStream) {
        this(4096, 4096);
        if (outputStream == null) {
            throw new IllegalArgumentException("outputStream cannot be null.");
        }
        this.outputStream = outputStream;
    }
    
    public ByteBufferOutput(final OutputStream outputStream, final int bufferSize) {
        this(bufferSize, bufferSize);
        if (outputStream == null) {
            throw new IllegalArgumentException("outputStream cannot be null.");
        }
        this.outputStream = outputStream;
    }
    
    @Override
    public OutputStream getOutputStream() {
        return this.outputStream;
    }
    
    @Override
    @Deprecated
    public byte[] getBuffer() {
        throw new UnsupportedOperationException("This buffer does not used a byte[], see #getByteBuffer().");
    }
    
    @Override
    @Deprecated
    public void setBuffer(final byte[] buffer) {
        throw new UnsupportedOperationException("This buffer does not used a byte[], see #setByteBuffer(ByteBuffer).");
    }
    
    @Override
    @Deprecated
    public void setBuffer(final byte[] buffer, final int maxBufferSize) {
        throw new UnsupportedOperationException("This buffer does not used a byte[], see #setByteBuffer(ByteBuffer).");
    }
    
    public void setBuffer(final byte[] bytes, final int offset, final int count) {
        final ByteBuffer buffer = ByteBuffer.allocateDirect(bytes.length);
        buffer.put(bytes, offset, count);
        this.setBufferPosition(buffer, 0);
        this.setBufferLimit(buffer, bytes.length);
        this.setBuffer(buffer);
    }
    
    public void setBuffer(final ByteBuffer buffer) {
        this.setBuffer(buffer, buffer.capacity());
    }
    
    public void setBuffer(final ByteBuffer buffer, final int maxBufferSize) {
        if (buffer == null) {
            throw new IllegalArgumentException("buffer cannot be null.");
        }
        if (maxBufferSize < -1) {
            throw new IllegalArgumentException("maxBufferSize cannot be < -1: " + maxBufferSize);
        }
        this.byteBuffer = buffer;
        this.maxCapacity = ((maxBufferSize == -1) ? 2147483639 : maxBufferSize);
        this.capacity = buffer.capacity();
        this.position = buffer.position();
        this.total = 0L;
        this.outputStream = null;
    }
    
    public ByteBuffer getByteBuffer() {
        return this.byteBuffer;
    }
    
    @Override
    public byte[] toBytes() {
        final byte[] newBuffer = new byte[this.position];
        this.setBufferPosition(this.byteBuffer, 0);
        this.byteBuffer.get(newBuffer, 0, this.position);
        return newBuffer;
    }
    
    @Override
    public void setPosition(final int position) {
        this.position = position;
        this.setBufferPosition(this.byteBuffer, position);
    }
    
    @Override
    public void reset() {
        super.reset();
        this.setBufferPosition(this.byteBuffer, 0);
    }
    
    private int getBufferPosition(final Buffer buffer) {
        return buffer.position();
    }
    
    private void setBufferPosition(final Buffer buffer, final int newPosition) {
        buffer.position(newPosition);
    }
    
    private void setBufferLimit(final Buffer buffer, final int length) {
        buffer.limit(length);
    }
    
    @Override
    protected boolean require(final int required) throws KryoException {
        if (this.capacity - this.position >= required) {
            return false;
        }
        this.flush();
        if (this.capacity - this.position >= required) {
            return true;
        }
        if (required <= this.maxCapacity - this.position) {
            if (this.capacity == 0) {
                this.capacity = 16;
            }
            do {
                this.capacity = Math.min(this.capacity * 2, this.maxCapacity);
            } while (this.capacity - this.position < required);
            final ByteBuffer newBuffer = this.byteBuffer.isDirect() ? ByteBuffer.allocateDirect(this.capacity) : ByteBuffer.allocate(this.capacity);
            this.setBufferPosition(this.byteBuffer, 0);
            this.setBufferLimit(this.byteBuffer, this.position);
            newBuffer.put(this.byteBuffer);
            newBuffer.order(this.byteBuffer.order());
            this.byteBuffer = newBuffer;
            return true;
        }
        if (required > this.maxCapacity) {
            throw new KryoBufferOverflowException("Buffer overflow. Max capacity: " + this.maxCapacity + ", required: " + required);
        }
        throw new KryoBufferOverflowException("Buffer overflow. Available: " + (this.maxCapacity - this.position) + ", required: " + required);
    }
    
    @Override
    public void flush() throws KryoException {
        if (this.outputStream == null) {
            return;
        }
        try {
            final byte[] tmp = new byte[this.position];
            this.setBufferPosition(this.byteBuffer, 0);
            this.byteBuffer.get(tmp);
            this.setBufferPosition(this.byteBuffer, 0);
            this.outputStream.write(tmp, 0, this.position);
        }
        catch (final IOException ex) {
            throw new KryoException(ex);
        }
        this.total += this.position;
        this.position = 0;
    }
    
    @Override
    public void close() throws KryoException {
        this.flush();
        if (this.outputStream != null) {
            try {
                this.outputStream.close();
            }
            catch (final IOException ex) {}
        }
    }
    
    @Override
    public void write(final int value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        this.byteBuffer.put((byte)value);
        ++this.position;
    }
    
    @Override
    public void write(final byte[] bytes) throws KryoException {
        if (bytes == null) {
            throw new IllegalArgumentException("bytes cannot be null.");
        }
        this.writeBytes(bytes, 0, bytes.length);
    }
    
    @Override
    public void write(final byte[] bytes, final int offset, final int length) throws KryoException {
        this.writeBytes(bytes, offset, length);
    }
    
    @Override
    public void writeByte(final byte value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        this.byteBuffer.put(value);
        ++this.position;
    }
    
    @Override
    public void writeByte(final int value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        this.byteBuffer.put((byte)value);
        ++this.position;
    }
    
    @Override
    public void writeBytes(final byte[] bytes) throws KryoException {
        if (bytes == null) {
            throw new IllegalArgumentException("bytes cannot be null.");
        }
        this.writeBytes(bytes, 0, bytes.length);
    }
    
    @Override
    public void writeBytes(final byte[] bytes, int offset, int count) throws KryoException {
        if (bytes == null) {
            throw new IllegalArgumentException("bytes cannot be null.");
        }
        int copyCount = Math.min(this.capacity - this.position, count);
        while (true) {
            this.byteBuffer.put(bytes, offset, copyCount);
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
    
    @Override
    public void writeInt(final int bytes, final int count) {
        if (count < 0 || count > 4) {
            throw new IllegalArgumentException("count must be >= 0 and <= 4: " + count);
        }
        this.require(count);
        this.position += count;
        final ByteBuffer byteBuffer = this.byteBuffer;
        switch (count) {
            case 1: {
                byteBuffer.put((byte)bytes);
                break;
            }
            case 2: {
                byteBuffer.put((byte)(bytes >> 8));
                byteBuffer.put((byte)bytes);
                break;
            }
            case 3: {
                byteBuffer.put((byte)(bytes >> 16));
                byteBuffer.put((byte)(bytes >> 8));
                byteBuffer.put((byte)bytes);
                break;
            }
            case 4: {
                byteBuffer.put((byte)(bytes >> 24));
                byteBuffer.put((byte)(bytes >> 16));
                byteBuffer.put((byte)(bytes >> 8));
                byteBuffer.put((byte)bytes);
                break;
            }
        }
    }
    
    @Override
    public void writeInt(final int value) throws KryoException {
        this.require(4);
        this.position += 4;
        final ByteBuffer byteBuffer = this.byteBuffer;
        byteBuffer.put((byte)value);
        byteBuffer.put((byte)(value >> 8));
        byteBuffer.put((byte)(value >> 16));
        byteBuffer.put((byte)(value >> 24));
    }
    
    @Override
    public int writeVarInt(int value, final boolean optimizePositive) throws KryoException {
        if (!optimizePositive) {
            value = (value << 1 ^ value >> 31);
        }
        if (value >>> 7 == 0) {
            if (this.position == this.capacity) {
                this.require(1);
            }
            ++this.position;
            this.byteBuffer.put((byte)value);
            return 1;
        }
        if (value >>> 14 == 0) {
            this.require(2);
            this.position += 2;
            this.byteBuffer.put((byte)((value & 0x7F) | 0x80));
            this.byteBuffer.put((byte)(value >>> 7));
            return 2;
        }
        if (value >>> 21 == 0) {
            this.require(3);
            this.position += 3;
            final ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)((value & 0x7F) | 0x80));
            byteBuffer.put((byte)(value >>> 7 | 0x80));
            byteBuffer.put((byte)(value >>> 14));
            return 3;
        }
        if (value >>> 28 == 0) {
            this.require(4);
            this.position += 4;
            final ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)((value & 0x7F) | 0x80));
            byteBuffer.put((byte)(value >>> 7 | 0x80));
            byteBuffer.put((byte)(value >>> 14 | 0x80));
            byteBuffer.put((byte)(value >>> 21));
            return 4;
        }
        this.require(5);
        this.position += 5;
        final ByteBuffer byteBuffer = this.byteBuffer;
        byteBuffer.put((byte)((value & 0x7F) | 0x80));
        byteBuffer.put((byte)(value >>> 7 | 0x80));
        byteBuffer.put((byte)(value >>> 14 | 0x80));
        byteBuffer.put((byte)(value >>> 21 | 0x80));
        byteBuffer.put((byte)(value >>> 28));
        return 5;
    }
    
    @Override
    public int writeVarIntFlag(final boolean flag, int value, final boolean optimizePositive) throws KryoException {
        if (!optimizePositive) {
            value = (value << 1 ^ value >> 31);
        }
        final int first = (value & 0x3F) | (flag ? 128 : 0);
        if (value >>> 6 == 0) {
            if (this.position == this.capacity) {
                this.require(1);
            }
            this.byteBuffer.put((byte)first);
            ++this.position;
            return 1;
        }
        if (value >>> 13 == 0) {
            this.require(2);
            this.position += 2;
            this.byteBuffer.put((byte)(first | 0x40));
            this.byteBuffer.put((byte)(value >>> 6));
            return 2;
        }
        if (value >>> 20 == 0) {
            this.require(3);
            this.position += 3;
            final ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(first | 0x40));
            byteBuffer.put((byte)(value >>> 6 | 0x80));
            byteBuffer.put((byte)(value >>> 13));
            return 3;
        }
        if (value >>> 27 == 0) {
            this.require(4);
            this.position += 4;
            final ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)(first | 0x40));
            byteBuffer.put((byte)(value >>> 6 | 0x80));
            byteBuffer.put((byte)(value >>> 13 | 0x80));
            byteBuffer.put((byte)(value >>> 20));
            return 4;
        }
        this.require(5);
        this.position += 5;
        final ByteBuffer byteBuffer = this.byteBuffer;
        byteBuffer.put((byte)(first | 0x40));
        byteBuffer.put((byte)(value >>> 6 | 0x80));
        byteBuffer.put((byte)(value >>> 13 | 0x80));
        byteBuffer.put((byte)(value >>> 20 | 0x80));
        byteBuffer.put((byte)(value >>> 27));
        return 5;
    }
    
    @Override
    public void writeLong(final long value) throws KryoException {
        this.require(8);
        this.position += 8;
        final ByteBuffer byteBuffer = this.byteBuffer;
        byteBuffer.put((byte)value);
        byteBuffer.put((byte)(value >>> 8));
        byteBuffer.put((byte)(value >>> 16));
        byteBuffer.put((byte)(value >>> 24));
        byteBuffer.put((byte)(value >>> 32));
        byteBuffer.put((byte)(value >>> 40));
        byteBuffer.put((byte)(value >>> 48));
        byteBuffer.put((byte)(value >>> 56));
    }
    
    @Override
    public int writeVarLong(long value, final boolean optimizePositive) throws KryoException {
        if (!optimizePositive) {
            value = (value << 1 ^ value >> 63);
        }
        if (value >>> 7 == 0L) {
            if (this.position == this.capacity) {
                this.require(1);
            }
            ++this.position;
            this.byteBuffer.put((byte)value);
            return 1;
        }
        if (value >>> 14 == 0L) {
            this.require(2);
            this.position += 2;
            this.byteBuffer.put((byte)((value & 0x7FL) | 0x80L));
            this.byteBuffer.put((byte)(value >>> 7));
            return 2;
        }
        if (value >>> 21 == 0L) {
            this.require(3);
            this.position += 3;
            final ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)((value & 0x7FL) | 0x80L));
            byteBuffer.put((byte)(value >>> 7 | 0x80L));
            byteBuffer.put((byte)(value >>> 14));
            return 3;
        }
        if (value >>> 28 == 0L) {
            this.require(4);
            this.position += 4;
            final ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)((value & 0x7FL) | 0x80L));
            byteBuffer.put((byte)(value >>> 7 | 0x80L));
            byteBuffer.put((byte)(value >>> 14 | 0x80L));
            byteBuffer.put((byte)(value >>> 21));
            return 4;
        }
        if (value >>> 35 == 0L) {
            this.require(5);
            this.position += 5;
            final ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)((value & 0x7FL) | 0x80L));
            byteBuffer.put((byte)(value >>> 7 | 0x80L));
            byteBuffer.put((byte)(value >>> 14 | 0x80L));
            byteBuffer.put((byte)(value >>> 21 | 0x80L));
            byteBuffer.put((byte)(value >>> 28));
            return 5;
        }
        if (value >>> 42 == 0L) {
            this.require(6);
            this.position += 6;
            final ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)((value & 0x7FL) | 0x80L));
            byteBuffer.put((byte)(value >>> 7 | 0x80L));
            byteBuffer.put((byte)(value >>> 14 | 0x80L));
            byteBuffer.put((byte)(value >>> 21 | 0x80L));
            byteBuffer.put((byte)(value >>> 28 | 0x80L));
            byteBuffer.put((byte)(value >>> 35));
            return 6;
        }
        if (value >>> 49 == 0L) {
            this.require(7);
            this.position += 7;
            final ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)((value & 0x7FL) | 0x80L));
            byteBuffer.put((byte)(value >>> 7 | 0x80L));
            byteBuffer.put((byte)(value >>> 14 | 0x80L));
            byteBuffer.put((byte)(value >>> 21 | 0x80L));
            byteBuffer.put((byte)(value >>> 28 | 0x80L));
            byteBuffer.put((byte)(value >>> 35 | 0x80L));
            byteBuffer.put((byte)(value >>> 42));
            return 7;
        }
        if (value >>> 56 == 0L) {
            this.require(8);
            this.position += 8;
            final ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.put((byte)((value & 0x7FL) | 0x80L));
            byteBuffer.put((byte)(value >>> 7 | 0x80L));
            byteBuffer.put((byte)(value >>> 14 | 0x80L));
            byteBuffer.put((byte)(value >>> 21 | 0x80L));
            byteBuffer.put((byte)(value >>> 28 | 0x80L));
            byteBuffer.put((byte)(value >>> 35 | 0x80L));
            byteBuffer.put((byte)(value >>> 42 | 0x80L));
            byteBuffer.put((byte)(value >>> 49));
            return 8;
        }
        this.require(9);
        this.position += 9;
        final ByteBuffer byteBuffer = this.byteBuffer;
        byteBuffer.put((byte)((value & 0x7FL) | 0x80L));
        byteBuffer.put((byte)(value >>> 7 | 0x80L));
        byteBuffer.put((byte)(value >>> 14 | 0x80L));
        byteBuffer.put((byte)(value >>> 21 | 0x80L));
        byteBuffer.put((byte)(value >>> 28 | 0x80L));
        byteBuffer.put((byte)(value >>> 35 | 0x80L));
        byteBuffer.put((byte)(value >>> 42 | 0x80L));
        byteBuffer.put((byte)(value >>> 49 | 0x80L));
        byteBuffer.put((byte)(value >>> 56));
        return 9;
    }
    
    @Override
    public void writeFloat(final float value) throws KryoException {
        this.require(4);
        final ByteBuffer byteBuffer = this.byteBuffer;
        this.position += 4;
        final int intValue = Float.floatToIntBits(value);
        byteBuffer.put((byte)intValue);
        byteBuffer.put((byte)(intValue >> 8));
        byteBuffer.put((byte)(intValue >> 16));
        byteBuffer.put((byte)(intValue >> 24));
    }
    
    @Override
    public void writeDouble(final double value) throws KryoException {
        this.require(8);
        this.position += 8;
        final ByteBuffer byteBuffer = this.byteBuffer;
        final long longValue = Double.doubleToLongBits(value);
        byteBuffer.put((byte)longValue);
        byteBuffer.put((byte)(longValue >>> 8));
        byteBuffer.put((byte)(longValue >>> 16));
        byteBuffer.put((byte)(longValue >>> 24));
        byteBuffer.put((byte)(longValue >>> 32));
        byteBuffer.put((byte)(longValue >>> 40));
        byteBuffer.put((byte)(longValue >>> 48));
        byteBuffer.put((byte)(longValue >>> 56));
    }
    
    @Override
    public void writeShort(final int value) throws KryoException {
        this.require(2);
        this.position += 2;
        this.byteBuffer.put((byte)value);
        this.byteBuffer.put((byte)(value >>> 8));
    }
    
    @Override
    public void writeChar(final char value) throws KryoException {
        this.require(2);
        this.position += 2;
        this.byteBuffer.put((byte)value);
        this.byteBuffer.put((byte)(value >>> 8));
    }
    
    @Override
    public void writeBoolean(final boolean value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        this.byteBuffer.put((byte)(value ? 1 : 0));
        ++this.position;
    }
    
    @Override
    public void writeString(final String value) throws KryoException {
        if (value == null) {
            this.writeByte(128);
            return;
        }
        final int charCount = value.length();
        if (charCount == 0) {
            this.writeByte(129);
            return;
        }
        Label_0165: {
            if (charCount > 1 && charCount <= 32) {
                for (int i = 0; i < charCount; ++i) {
                    if (value.charAt(i) > '\u007f') {
                        break Label_0165;
                    }
                }
                if (this.capacity - this.position < charCount) {
                    this.writeAscii_slow(value, charCount);
                }
                else {
                    for (int i = 0, n = value.length(); i < n; ++i) {
                        this.byteBuffer.put((byte)value.charAt(i));
                    }
                    this.position += charCount;
                }
                this.byteBuffer.put(this.position - 1, (byte)(this.byteBuffer.get(this.position - 1) | 0x80));
                return;
            }
        }
        this.writeVarIntFlag(true, charCount + 1, true);
        int charIndex = 0;
        if (this.capacity - this.position >= charCount) {
            final ByteBuffer byteBuffer = this.byteBuffer;
            while (true) {
                final int c = value.charAt(charIndex);
                if (c > 127) {
                    this.position = this.getBufferPosition(byteBuffer);
                    break;
                }
                byteBuffer.put((byte)c);
                if (++charIndex == charCount) {
                    this.position = this.getBufferPosition(byteBuffer);
                    return;
                }
            }
        }
        if (charIndex < charCount) {
            this.writeUtf8_slow(value, charCount, charIndex);
        }
    }
    
    @Override
    public void writeAscii(final String value) throws KryoException {
        if (value == null) {
            this.writeByte(128);
            return;
        }
        final int charCount = value.length();
        switch (charCount) {
            case 0: {
                this.writeByte(129);
                return;
            }
            case 1: {
                this.require(2);
                this.byteBuffer.put((byte)(-126));
                this.byteBuffer.put((byte)value.charAt(0));
                this.position += 2;
                return;
            }
            default: {
                if (this.capacity - this.position < charCount) {
                    this.writeAscii_slow(value, charCount);
                }
                else {
                    final ByteBuffer byteBuffer = this.byteBuffer;
                    for (int i = 0, n = value.length(); i < n; ++i) {
                        byteBuffer.put((byte)value.charAt(i));
                    }
                    this.position += charCount;
                }
                this.byteBuffer.put(this.position - 1, (byte)(this.byteBuffer.get(this.position - 1) | 0x80));
            }
        }
    }
    
    private void writeUtf8_slow(final String value, final int charCount, int charIndex) {
        while (charIndex < charCount) {
            if (this.position == this.capacity) {
                this.require(Math.min(this.capacity, charCount - charIndex));
            }
            ++this.position;
            final int c = value.charAt(charIndex);
            if (c <= 127) {
                this.byteBuffer.put((byte)c);
            }
            else if (c > 2047) {
                this.byteBuffer.put((byte)(0xE0 | (c >> 12 & 0xF)));
                this.require(2);
                this.position += 2;
                this.byteBuffer.put((byte)(0x80 | (c >> 6 & 0x3F)));
                this.byteBuffer.put((byte)(0x80 | (c & 0x3F)));
            }
            else {
                this.byteBuffer.put((byte)(0xC0 | (c >> 6 & 0x1F)));
                if (this.position == this.capacity) {
                    this.require(1);
                }
                ++this.position;
                this.byteBuffer.put((byte)(0x80 | (c & 0x3F)));
            }
            ++charIndex;
        }
    }
    
    private void writeAscii_slow(final String value, final int charCount) throws KryoException {
        ByteBuffer buffer = this.byteBuffer;
        int charIndex = 0;
        int charsToWrite = Math.min(charCount, this.capacity - this.position);
        while (charIndex < charCount) {
            final byte[] tmp = new byte[charCount];
            value.getBytes(charIndex, charIndex + charsToWrite, tmp, 0);
            buffer.put(tmp, 0, charsToWrite);
            charIndex += charsToWrite;
            this.position += charsToWrite;
            charsToWrite = Math.min(charCount - charIndex, this.capacity);
            if (this.require(charsToWrite)) {
                buffer = this.byteBuffer;
            }
        }
    }
    
    @Override
    public void writeInts(final int[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count << 2) {
            this.require(count << 2);
            final ByteBuffer byteBuffer = this.byteBuffer;
            for (int n = offset + count; offset < n; ++offset) {
                final int value = array[offset];
                byteBuffer.put((byte)value);
                byteBuffer.put((byte)(value >> 8));
                byteBuffer.put((byte)(value >> 16));
                byteBuffer.put((byte)(value >> 24));
            }
            this.position = this.getBufferPosition(byteBuffer);
        }
        else {
            for (int n2 = offset + count; offset < n2; ++offset) {
                this.writeInt(array[offset]);
            }
        }
    }
    
    @Override
    public void writeLongs(final long[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count << 3) {
            this.require(count << 3);
            final ByteBuffer byteBuffer = this.byteBuffer;
            for (int n = offset + count; offset < n; ++offset) {
                final long value = array[offset];
                byteBuffer.put((byte)value);
                byteBuffer.put((byte)(value >>> 8));
                byteBuffer.put((byte)(value >>> 16));
                byteBuffer.put((byte)(value >>> 24));
                byteBuffer.put((byte)(value >>> 32));
                byteBuffer.put((byte)(value >>> 40));
                byteBuffer.put((byte)(value >>> 48));
                byteBuffer.put((byte)(value >>> 56));
            }
            this.position = this.getBufferPosition(byteBuffer);
        }
        else {
            for (int n2 = offset + count; offset < n2; ++offset) {
                this.writeLong(array[offset]);
            }
        }
    }
    
    @Override
    public void writeFloats(final float[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count << 2) {
            this.require(count << 2);
            final ByteBuffer byteBuffer = this.byteBuffer;
            for (int n = offset + count; offset < n; ++offset) {
                final int value = Float.floatToIntBits(array[offset]);
                byteBuffer.put((byte)value);
                byteBuffer.put((byte)(value >> 8));
                byteBuffer.put((byte)(value >> 16));
                byteBuffer.put((byte)(value >> 24));
            }
            this.position = this.getBufferPosition(byteBuffer);
        }
        else {
            for (int n2 = offset + count; offset < n2; ++offset) {
                this.writeFloat(array[offset]);
            }
        }
    }
    
    @Override
    public void writeDoubles(final double[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count << 3) {
            this.require(count << 3);
            final ByteBuffer byteBuffer = this.byteBuffer;
            for (int n = offset + count; offset < n; ++offset) {
                final long value = Double.doubleToLongBits(array[offset]);
                byteBuffer.put((byte)value);
                byteBuffer.put((byte)(value >>> 8));
                byteBuffer.put((byte)(value >>> 16));
                byteBuffer.put((byte)(value >>> 24));
                byteBuffer.put((byte)(value >>> 32));
                byteBuffer.put((byte)(value >>> 40));
                byteBuffer.put((byte)(value >>> 48));
                byteBuffer.put((byte)(value >>> 56));
            }
            this.position = this.getBufferPosition(byteBuffer);
        }
        else {
            for (int n2 = offset + count; offset < n2; ++offset) {
                this.writeDouble(array[offset]);
            }
        }
    }
    
    @Override
    public void writeShorts(final short[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count << 1) {
            this.require(count << 1);
            for (int n = offset + count; offset < n; ++offset) {
                final int value = array[offset];
                this.byteBuffer.put((byte)value);
                this.byteBuffer.put((byte)(value >>> 8));
            }
            this.position = this.getBufferPosition(this.byteBuffer);
        }
        else {
            for (int n = offset + count; offset < n; ++offset) {
                this.writeShort(array[offset]);
            }
        }
    }
    
    @Override
    public void writeChars(final char[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count << 1) {
            this.require(count << 1);
            for (int n = offset + count; offset < n; ++offset) {
                final int value = array[offset];
                this.byteBuffer.put((byte)value);
                this.byteBuffer.put((byte)(value >>> 8));
            }
            this.position = this.getBufferPosition(this.byteBuffer);
        }
        else {
            for (int n = offset + count; offset < n; ++offset) {
                this.writeChar(array[offset]);
            }
        }
    }
    
    @Override
    public void writeBooleans(final boolean[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count) {
            this.require(count);
            for (int n = offset + count; offset < n; ++offset) {
                this.byteBuffer.put((byte)(array[offset] ? 1 : 0));
            }
            this.position = this.getBufferPosition(this.byteBuffer);
        }
        else {
            for (int n = offset + count; offset < n; ++offset) {
                this.writeBoolean(array[offset]);
            }
        }
    }
    
    static {
        nativeOrder = ByteOrder.nativeOrder();
    }
}
