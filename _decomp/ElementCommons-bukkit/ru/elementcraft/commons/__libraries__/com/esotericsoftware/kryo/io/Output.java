// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Pool;
import java.io.OutputStream;

public class Output extends OutputStream implements AutoCloseable, Pool.Poolable
{
    protected int maxCapacity;
    protected long total;
    protected int position;
    protected int capacity;
    protected byte[] buffer;
    protected OutputStream outputStream;
    protected boolean varEncoding;
    
    public Output() {
        this.varEncoding = true;
    }
    
    public Output(final int bufferSize) {
        this(bufferSize, bufferSize);
    }
    
    public Output(final int bufferSize, final int maxBufferSize) {
        this.varEncoding = true;
        if (bufferSize > maxBufferSize && maxBufferSize != -1) {
            throw new IllegalArgumentException("bufferSize: " + bufferSize + " cannot be greater than maxBufferSize: " + maxBufferSize);
        }
        if (maxBufferSize < -1) {
            throw new IllegalArgumentException("maxBufferSize cannot be < -1: " + maxBufferSize);
        }
        this.capacity = bufferSize;
        this.maxCapacity = ((maxBufferSize == -1) ? 2147483639 : maxBufferSize);
        this.buffer = new byte[bufferSize];
    }
    
    public Output(final byte[] buffer) {
        this(buffer, buffer.length);
    }
    
    public Output(final byte[] buffer, final int maxBufferSize) {
        this.varEncoding = true;
        if (buffer == null) {
            throw new IllegalArgumentException("buffer cannot be null.");
        }
        this.setBuffer(buffer, maxBufferSize);
    }
    
    public Output(final OutputStream outputStream) {
        this(4096, 4096);
        if (outputStream == null) {
            throw new IllegalArgumentException("outputStream cannot be null.");
        }
        this.outputStream = outputStream;
    }
    
    public Output(final OutputStream outputStream, final int bufferSize) {
        this(bufferSize, bufferSize);
        if (outputStream == null) {
            throw new IllegalArgumentException("outputStream cannot be null.");
        }
        this.outputStream = outputStream;
    }
    
    public OutputStream getOutputStream() {
        return this.outputStream;
    }
    
    public void setOutputStream(final OutputStream outputStream) {
        this.outputStream = outputStream;
        this.reset();
    }
    
    public void setBuffer(final byte[] buffer) {
        this.setBuffer(buffer, buffer.length);
    }
    
    public void setBuffer(final byte[] buffer, final int maxBufferSize) {
        if (buffer == null) {
            throw new IllegalArgumentException("buffer cannot be null.");
        }
        if (buffer.length > maxBufferSize && maxBufferSize != -1) {
            throw new IllegalArgumentException("buffer has length: " + buffer.length + " cannot be greater than maxBufferSize: " + maxBufferSize);
        }
        if (maxBufferSize < -1) {
            throw new IllegalArgumentException("maxBufferSize cannot be < -1: " + maxBufferSize);
        }
        this.buffer = buffer;
        this.maxCapacity = ((maxBufferSize == -1) ? 2147483639 : maxBufferSize);
        this.capacity = buffer.length;
        this.position = 0;
        this.total = 0L;
        this.outputStream = null;
    }
    
    public byte[] getBuffer() {
        return this.buffer;
    }
    
    public byte[] toBytes() {
        final byte[] newBuffer = new byte[this.position];
        System.arraycopy(this.buffer, 0, newBuffer, 0, this.position);
        return newBuffer;
    }
    
    public boolean getVariableLengthEncoding() {
        return this.varEncoding;
    }
    
    public void setVariableLengthEncoding(final boolean varEncoding) {
        this.varEncoding = varEncoding;
    }
    
    public int position() {
        return this.position;
    }
    
    public void setPosition(final int position) {
        this.position = position;
    }
    
    public long total() {
        return this.total + this.position;
    }
    
    public int getMaxCapacity() {
        return this.maxCapacity;
    }
    
    @Override
    public void reset() {
        this.position = 0;
        this.total = 0L;
    }
    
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
            final byte[] newBuffer = new byte[this.capacity];
            System.arraycopy(this.buffer, 0, newBuffer, 0, this.position);
            this.buffer = newBuffer;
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
            this.outputStream.write(this.buffer, 0, this.position);
            this.outputStream.flush();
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
        this.buffer[this.position++] = (byte)value;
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
    
    public void writeByte(final byte value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        this.buffer[this.position++] = value;
    }
    
    public void writeByte(final int value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        this.buffer[this.position++] = (byte)value;
    }
    
    public void writeBytes(final byte[] bytes) throws KryoException {
        if (bytes == null) {
            throw new IllegalArgumentException("bytes cannot be null.");
        }
        this.writeBytes(bytes, 0, bytes.length);
    }
    
    public void writeBytes(final byte[] bytes, int offset, int count) throws KryoException {
        if (bytes == null) {
            throw new IllegalArgumentException("bytes cannot be null.");
        }
        int copyCount = Math.min(this.capacity - this.position, count);
        while (true) {
            System.arraycopy(bytes, offset, this.buffer, this.position, copyCount);
            this.position += copyCount;
            count -= copyCount;
            if (count == 0) {
                break;
            }
            offset += copyCount;
            copyCount = Math.min(Math.max(this.capacity, 1), count);
            this.require(copyCount);
        }
    }
    
    public void writeInt(final int bytes, final int count) {
        if (count < 0 || count > 4) {
            throw new IllegalArgumentException("count must be >= 0 and <= 4: " + count);
        }
        this.require(count);
        final int p = this.position;
        this.position = p + count;
        switch (count) {
            case 1: {
                this.buffer[p] = (byte)bytes;
                break;
            }
            case 2: {
                this.buffer[p] = (byte)(bytes >> 8);
                this.buffer[p + 1] = (byte)bytes;
                break;
            }
            case 3: {
                this.buffer[p] = (byte)(bytes >> 16);
                this.buffer[p + 1] = (byte)(bytes >> 8);
                this.buffer[p + 2] = (byte)bytes;
                break;
            }
            case 4: {
                this.buffer[p] = (byte)(bytes >> 24);
                this.buffer[p + 1] = (byte)(bytes >> 16);
                this.buffer[p + 2] = (byte)(bytes >> 8);
                this.buffer[p + 3] = (byte)bytes;
                break;
            }
        }
    }
    
    public void writeLong(final long bytes, final int count) {
        if (count < 0 || count > 8) {
            throw new IllegalArgumentException("count must be >= 0 and <= 8: " + count);
        }
        if (count <= 4) {
            this.writeInt((int)bytes, count);
        }
        else {
            this.require(count);
            this.writeInt((int)(bytes >> 32), count - 4);
            this.writeInt((int)bytes, 4);
        }
    }
    
    public void writeInt(final int value) throws KryoException {
        this.require(4);
        final byte[] buffer = this.buffer;
        final int p = this.position;
        this.position = p + 4;
        buffer[p] = (byte)value;
        buffer[p + 1] = (byte)(value >> 8);
        buffer[p + 2] = (byte)(value >> 16);
        buffer[p + 3] = (byte)(value >> 24);
    }
    
    public int writeInt(final int value, final boolean optimizePositive) throws KryoException {
        if (this.varEncoding) {
            return this.writeVarInt(value, optimizePositive);
        }
        this.writeInt(value);
        return 4;
    }
    
    public int writeVarInt(int value, final boolean optimizePositive) throws KryoException {
        if (!optimizePositive) {
            value = (value << 1 ^ value >> 31);
        }
        if (value >>> 7 == 0) {
            if (this.position == this.capacity) {
                this.require(1);
            }
            this.buffer[this.position++] = (byte)value;
            return 1;
        }
        if (value >>> 14 == 0) {
            this.require(2);
            final int p = this.position;
            this.position = p + 2;
            this.buffer[p] = (byte)((value & 0x7F) | 0x80);
            this.buffer[p + 1] = (byte)(value >>> 7);
            return 2;
        }
        if (value >>> 21 == 0) {
            this.require(3);
            final int p = this.position;
            this.position = p + 3;
            final byte[] buffer = this.buffer;
            buffer[p] = (byte)((value & 0x7F) | 0x80);
            buffer[p + 1] = (byte)(value >>> 7 | 0x80);
            buffer[p + 2] = (byte)(value >>> 14);
            return 3;
        }
        if (value >>> 28 == 0) {
            this.require(4);
            final int p = this.position;
            this.position = p + 4;
            final byte[] buffer = this.buffer;
            buffer[p] = (byte)((value & 0x7F) | 0x80);
            buffer[p + 1] = (byte)(value >>> 7 | 0x80);
            buffer[p + 2] = (byte)(value >>> 14 | 0x80);
            buffer[p + 3] = (byte)(value >>> 21);
            return 4;
        }
        this.require(5);
        final int p = this.position;
        this.position = p + 5;
        final byte[] buffer = this.buffer;
        buffer[p] = (byte)((value & 0x7F) | 0x80);
        buffer[p + 1] = (byte)(value >>> 7 | 0x80);
        buffer[p + 2] = (byte)(value >>> 14 | 0x80);
        buffer[p + 3] = (byte)(value >>> 21 | 0x80);
        buffer[p + 4] = (byte)(value >>> 28);
        return 5;
    }
    
    public int writeVarIntFlag(final boolean flag, int value, final boolean optimizePositive) throws KryoException {
        if (!optimizePositive) {
            value = (value << 1 ^ value >> 31);
        }
        final int first = (value & 0x3F) | (flag ? 128 : 0);
        if (value >>> 6 == 0) {
            if (this.position == this.capacity) {
                this.require(1);
            }
            this.buffer[this.position++] = (byte)first;
            return 1;
        }
        if (value >>> 13 == 0) {
            this.require(2);
            final int p = this.position;
            this.position = p + 2;
            this.buffer[p] = (byte)(first | 0x40);
            this.buffer[p + 1] = (byte)(value >>> 6);
            return 2;
        }
        if (value >>> 20 == 0) {
            this.require(3);
            final byte[] buffer = this.buffer;
            final int p2 = this.position;
            this.position = p2 + 3;
            buffer[p2] = (byte)(first | 0x40);
            buffer[p2 + 1] = (byte)(value >>> 6 | 0x80);
            buffer[p2 + 2] = (byte)(value >>> 13);
            return 3;
        }
        if (value >>> 27 == 0) {
            this.require(4);
            final byte[] buffer = this.buffer;
            final int p2 = this.position;
            this.position = p2 + 4;
            buffer[p2] = (byte)(first | 0x40);
            buffer[p2 + 1] = (byte)(value >>> 6 | 0x80);
            buffer[p2 + 2] = (byte)(value >>> 13 | 0x80);
            buffer[p2 + 3] = (byte)(value >>> 20);
            return 4;
        }
        this.require(5);
        final byte[] buffer = this.buffer;
        final int p2 = this.position;
        this.position = p2 + 5;
        buffer[p2] = (byte)(first | 0x40);
        buffer[p2 + 1] = (byte)(value >>> 6 | 0x80);
        buffer[p2 + 2] = (byte)(value >>> 13 | 0x80);
        buffer[p2 + 3] = (byte)(value >>> 20 | 0x80);
        buffer[p2 + 4] = (byte)(value >>> 27);
        return 5;
    }
    
    public int intLength(final int value, final boolean optimizePositive) {
        if (this.varEncoding) {
            return varIntLength(value, optimizePositive);
        }
        return 4;
    }
    
    public void writeLong(final long value) throws KryoException {
        this.require(8);
        final byte[] buffer = this.buffer;
        final int p = this.position;
        this.position = p + 8;
        buffer[p] = (byte)value;
        buffer[p + 1] = (byte)(value >>> 8);
        buffer[p + 2] = (byte)(value >>> 16);
        buffer[p + 3] = (byte)(value >>> 24);
        buffer[p + 4] = (byte)(value >>> 32);
        buffer[p + 5] = (byte)(value >>> 40);
        buffer[p + 6] = (byte)(value >>> 48);
        buffer[p + 7] = (byte)(value >>> 56);
    }
    
    public int writeLong(final long value, final boolean optimizePositive) throws KryoException {
        if (this.varEncoding) {
            return this.writeVarLong(value, optimizePositive);
        }
        this.writeLong(value);
        return 8;
    }
    
    public int writeVarLong(long value, final boolean optimizePositive) throws KryoException {
        if (!optimizePositive) {
            value = (value << 1 ^ value >> 63);
        }
        if (value >>> 7 == 0L) {
            if (this.position == this.capacity) {
                this.require(1);
            }
            this.buffer[this.position++] = (byte)value;
            return 1;
        }
        if (value >>> 14 == 0L) {
            this.require(2);
            final int p = this.position;
            this.position = p + 2;
            this.buffer[p] = (byte)((value & 0x7FL) | 0x80L);
            this.buffer[p + 1] = (byte)(value >>> 7);
            return 2;
        }
        if (value >>> 21 == 0L) {
            this.require(3);
            final int p = this.position;
            this.position = p + 3;
            final byte[] buffer = this.buffer;
            buffer[p] = (byte)((value & 0x7FL) | 0x80L);
            buffer[p + 1] = (byte)(value >>> 7 | 0x80L);
            buffer[p + 2] = (byte)(value >>> 14);
            return 3;
        }
        if (value >>> 28 == 0L) {
            this.require(4);
            final int p = this.position;
            this.position = p + 4;
            final byte[] buffer = this.buffer;
            buffer[p] = (byte)((value & 0x7FL) | 0x80L);
            buffer[p + 1] = (byte)(value >>> 7 | 0x80L);
            buffer[p + 2] = (byte)(value >>> 14 | 0x80L);
            buffer[p + 3] = (byte)(value >>> 21);
            return 4;
        }
        if (value >>> 35 == 0L) {
            this.require(5);
            final int p = this.position;
            this.position = p + 5;
            final byte[] buffer = this.buffer;
            buffer[p] = (byte)((value & 0x7FL) | 0x80L);
            buffer[p + 1] = (byte)(value >>> 7 | 0x80L);
            buffer[p + 2] = (byte)(value >>> 14 | 0x80L);
            buffer[p + 3] = (byte)(value >>> 21 | 0x80L);
            buffer[p + 4] = (byte)(value >>> 28);
            return 5;
        }
        if (value >>> 42 == 0L) {
            this.require(6);
            final int p = this.position;
            this.position = p + 6;
            final byte[] buffer = this.buffer;
            buffer[p] = (byte)((value & 0x7FL) | 0x80L);
            buffer[p + 1] = (byte)(value >>> 7 | 0x80L);
            buffer[p + 2] = (byte)(value >>> 14 | 0x80L);
            buffer[p + 3] = (byte)(value >>> 21 | 0x80L);
            buffer[p + 4] = (byte)(value >>> 28 | 0x80L);
            buffer[p + 5] = (byte)(value >>> 35);
            return 6;
        }
        if (value >>> 49 == 0L) {
            this.require(7);
            final int p = this.position;
            this.position = p + 7;
            final byte[] buffer = this.buffer;
            buffer[p] = (byte)((value & 0x7FL) | 0x80L);
            buffer[p + 1] = (byte)(value >>> 7 | 0x80L);
            buffer[p + 2] = (byte)(value >>> 14 | 0x80L);
            buffer[p + 3] = (byte)(value >>> 21 | 0x80L);
            buffer[p + 4] = (byte)(value >>> 28 | 0x80L);
            buffer[p + 5] = (byte)(value >>> 35 | 0x80L);
            buffer[p + 6] = (byte)(value >>> 42);
            return 7;
        }
        if (value >>> 56 == 0L) {
            this.require(8);
            final int p = this.position;
            this.position = p + 8;
            final byte[] buffer = this.buffer;
            buffer[p] = (byte)((value & 0x7FL) | 0x80L);
            buffer[p + 1] = (byte)(value >>> 7 | 0x80L);
            buffer[p + 2] = (byte)(value >>> 14 | 0x80L);
            buffer[p + 3] = (byte)(value >>> 21 | 0x80L);
            buffer[p + 4] = (byte)(value >>> 28 | 0x80L);
            buffer[p + 5] = (byte)(value >>> 35 | 0x80L);
            buffer[p + 6] = (byte)(value >>> 42 | 0x80L);
            buffer[p + 7] = (byte)(value >>> 49);
            return 8;
        }
        this.require(9);
        final int p = this.position;
        this.position = p + 9;
        final byte[] buffer = this.buffer;
        buffer[p] = (byte)((value & 0x7FL) | 0x80L);
        buffer[p + 1] = (byte)(value >>> 7 | 0x80L);
        buffer[p + 2] = (byte)(value >>> 14 | 0x80L);
        buffer[p + 3] = (byte)(value >>> 21 | 0x80L);
        buffer[p + 4] = (byte)(value >>> 28 | 0x80L);
        buffer[p + 5] = (byte)(value >>> 35 | 0x80L);
        buffer[p + 6] = (byte)(value >>> 42 | 0x80L);
        buffer[p + 7] = (byte)(value >>> 49 | 0x80L);
        buffer[p + 8] = (byte)(value >>> 56);
        return 9;
    }
    
    public int longLength(final int value, final boolean optimizePositive) {
        if (this.varEncoding) {
            return varLongLength(value, optimizePositive);
        }
        return 8;
    }
    
    public void writeFloat(final float value) throws KryoException {
        this.require(4);
        final byte[] buffer = this.buffer;
        final int p = this.position;
        this.position = p + 4;
        final int intValue = Float.floatToIntBits(value);
        buffer[p] = (byte)intValue;
        buffer[p + 1] = (byte)(intValue >> 8);
        buffer[p + 2] = (byte)(intValue >> 16);
        buffer[p + 3] = (byte)(intValue >> 24);
    }
    
    public int writeVarFloat(final float value, final float precision, final boolean optimizePositive) throws KryoException {
        return this.writeVarInt((int)(value * precision), optimizePositive);
    }
    
    public void writeDouble(final double value) throws KryoException {
        this.require(8);
        final byte[] buffer = this.buffer;
        final int p = this.position;
        this.position = p + 8;
        final long longValue = Double.doubleToLongBits(value);
        buffer[p] = (byte)longValue;
        buffer[p + 1] = (byte)(longValue >>> 8);
        buffer[p + 2] = (byte)(longValue >>> 16);
        buffer[p + 3] = (byte)(longValue >>> 24);
        buffer[p + 4] = (byte)(longValue >>> 32);
        buffer[p + 5] = (byte)(longValue >>> 40);
        buffer[p + 6] = (byte)(longValue >>> 48);
        buffer[p + 7] = (byte)(longValue >>> 56);
    }
    
    public int writeVarDouble(final double value, final double precision, final boolean optimizePositive) throws KryoException {
        return this.writeVarLong((long)(value * precision), optimizePositive);
    }
    
    public void writeShort(final int value) throws KryoException {
        this.require(2);
        final int p = this.position;
        this.position = p + 2;
        this.buffer[p] = (byte)value;
        this.buffer[p + 1] = (byte)(value >>> 8);
    }
    
    public void writeChar(final char value) throws KryoException {
        this.require(2);
        final int p = this.position;
        this.position = p + 2;
        this.buffer[p] = (byte)value;
        this.buffer[p + 1] = (byte)(value >>> 8);
    }
    
    public void writeBoolean(final boolean value) throws KryoException {
        if (this.position == this.capacity) {
            this.require(1);
        }
        this.buffer[this.position++] = (byte)(value ? 1 : 0);
    }
    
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
        Label_0131: {
            if (charCount > 1 && charCount <= 32) {
                for (int i = 0; i < charCount; ++i) {
                    if (value.charAt(i) > '\u007f') {
                        break Label_0131;
                    }
                }
                if (this.capacity - this.position < charCount) {
                    this.writeAscii_slow(value, charCount);
                }
                else {
                    value.getBytes(0, charCount, this.buffer, this.position);
                    this.position += charCount;
                }
                final byte[] buffer2 = this.buffer;
                final int n = this.position - 1;
                buffer2[n] |= (byte)128;
                return;
            }
        }
        this.writeVarIntFlag(true, charCount + 1, true);
        int charIndex = 0;
        if (this.capacity - this.position >= charCount) {
            final byte[] buffer = this.buffer;
            int p = this.position;
            while (true) {
                final int c = value.charAt(charIndex);
                if (c > 127) {
                    this.position = p;
                    break;
                }
                buffer[p++] = (byte)c;
                if (++charIndex == charCount) {
                    this.position = p;
                    return;
                }
            }
        }
        if (charIndex < charCount) {
            this.writeUtf8_slow(value, charCount, charIndex);
        }
    }
    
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
                this.buffer[this.position++] = -126;
                this.buffer[this.position++] = (byte)value.charAt(0);
                return;
            }
            default: {
                if (this.capacity - this.position < charCount) {
                    this.writeAscii_slow(value, charCount);
                }
                else {
                    value.getBytes(0, charCount, this.buffer, this.position);
                    this.position += charCount;
                }
                final byte[] buffer = this.buffer;
                final int n = this.position - 1;
                buffer[n] |= (byte)128;
            }
        }
    }
    
    private void writeUtf8_slow(final String value, final int charCount, int charIndex) {
        while (charIndex < charCount) {
            if (this.position == this.capacity) {
                this.require(Math.min(this.capacity, charCount - charIndex));
            }
            final int c = value.charAt(charIndex);
            if (c <= 127) {
                this.buffer[this.position++] = (byte)c;
            }
            else if (c > 2047) {
                this.buffer[this.position++] = (byte)(0xE0 | (c >> 12 & 0xF));
                this.require(2);
                this.buffer[this.position++] = (byte)(0x80 | (c >> 6 & 0x3F));
                this.buffer[this.position++] = (byte)(0x80 | (c & 0x3F));
            }
            else {
                this.buffer[this.position++] = (byte)(0xC0 | (c >> 6 & 0x1F));
                if (this.position == this.capacity) {
                    this.require(1);
                }
                this.buffer[this.position++] = (byte)(0x80 | (c & 0x3F));
            }
            ++charIndex;
        }
    }
    
    private void writeAscii_slow(final String value, final int charCount) throws KryoException {
        if (charCount == 0) {
            return;
        }
        if (this.position == this.capacity) {
            this.require(1);
        }
        int charIndex = 0;
        byte[] buffer = this.buffer;
        int charsToWrite = Math.min(charCount, this.capacity - this.position);
        while (charIndex < charCount) {
            value.getBytes(charIndex, charIndex + charsToWrite, buffer, this.position);
            charIndex += charsToWrite;
            this.position += charsToWrite;
            charsToWrite = Math.min(charCount - charIndex, this.capacity);
            if (this.require(charsToWrite)) {
                buffer = this.buffer;
            }
        }
    }
    
    public void writeInts(final int[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count << 2) {
            this.require(count << 2);
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int n = offset + count; offset < n; ++offset, p += 4) {
                final int value = array[offset];
                buffer[p] = (byte)value;
                buffer[p + 1] = (byte)(value >> 8);
                buffer[p + 2] = (byte)(value >> 16);
                buffer[p + 3] = (byte)(value >> 24);
            }
            this.position = p;
        }
        else {
            for (int n2 = offset + count; offset < n2; ++offset) {
                this.writeInt(array[offset]);
            }
        }
    }
    
    public void writeInts(final int[] array, int offset, final int count, final boolean optimizePositive) throws KryoException {
        if (this.varEncoding) {
            for (int n = offset + count; offset < n; ++offset) {
                this.writeVarInt(array[offset], optimizePositive);
            }
        }
        else {
            this.writeInts(array, offset, count);
        }
    }
    
    public void writeLongs(final long[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count << 3) {
            this.require(count << 3);
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int n = offset + count; offset < n; ++offset, p += 8) {
                final long value = array[offset];
                buffer[p] = (byte)value;
                buffer[p + 1] = (byte)(value >>> 8);
                buffer[p + 2] = (byte)(value >>> 16);
                buffer[p + 3] = (byte)(value >>> 24);
                buffer[p + 4] = (byte)(value >>> 32);
                buffer[p + 5] = (byte)(value >>> 40);
                buffer[p + 6] = (byte)(value >>> 48);
                buffer[p + 7] = (byte)(value >>> 56);
            }
            this.position = p;
        }
        else {
            for (int n2 = offset + count; offset < n2; ++offset) {
                this.writeLong(array[offset]);
            }
        }
    }
    
    public void writeLongs(final long[] array, int offset, final int count, final boolean optimizePositive) throws KryoException {
        if (this.varEncoding) {
            for (int n = offset + count; offset < n; ++offset) {
                this.writeVarLong(array[offset], optimizePositive);
            }
        }
        else {
            this.writeLongs(array, offset, count);
        }
    }
    
    public void writeFloats(final float[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count << 2) {
            this.require(count << 2);
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int n = offset + count; offset < n; ++offset, p += 4) {
                final int value = Float.floatToIntBits(array[offset]);
                buffer[p] = (byte)value;
                buffer[p + 1] = (byte)(value >> 8);
                buffer[p + 2] = (byte)(value >> 16);
                buffer[p + 3] = (byte)(value >> 24);
            }
            this.position = p;
        }
        else {
            for (int n2 = offset + count; offset < n2; ++offset) {
                this.writeFloat(array[offset]);
            }
        }
    }
    
    public void writeDoubles(final double[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count << 3) {
            this.require(count << 3);
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int n = offset + count; offset < n; ++offset, p += 8) {
                final long value = Double.doubleToLongBits(array[offset]);
                buffer[p] = (byte)value;
                buffer[p + 1] = (byte)(value >>> 8);
                buffer[p + 2] = (byte)(value >>> 16);
                buffer[p + 3] = (byte)(value >>> 24);
                buffer[p + 4] = (byte)(value >>> 32);
                buffer[p + 5] = (byte)(value >>> 40);
                buffer[p + 6] = (byte)(value >>> 48);
                buffer[p + 7] = (byte)(value >>> 56);
            }
            this.position = p;
        }
        else {
            for (int n2 = offset + count; offset < n2; ++offset) {
                this.writeDouble(array[offset]);
            }
        }
    }
    
    public void writeShorts(final short[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count << 1) {
            this.require(count << 1);
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int n = offset + count; offset < n; ++offset, p += 2) {
                final int value = array[offset];
                buffer[p] = (byte)value;
                buffer[p + 1] = (byte)(value >>> 8);
            }
            this.position = p;
        }
        else {
            for (int n2 = offset + count; offset < n2; ++offset) {
                this.writeShort(array[offset]);
            }
        }
    }
    
    public void writeChars(final char[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count << 1) {
            this.require(count << 1);
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int n = offset + count; offset < n; ++offset, p += 2) {
                final int value = array[offset];
                buffer[p] = (byte)value;
                buffer[p + 1] = (byte)(value >>> 8);
            }
            this.position = p;
        }
        else {
            for (int n2 = offset + count; offset < n2; ++offset) {
                this.writeChar(array[offset]);
            }
        }
    }
    
    public void writeBooleans(final boolean[] array, int offset, final int count) throws KryoException {
        if (this.capacity >= count) {
            this.require(count);
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int n = offset + count; offset < n; ++offset, ++p) {
                buffer[p] = (byte)(array[offset] ? 1 : 0);
            }
            this.position = p;
        }
        else {
            for (int n2 = offset + count; offset < n2; ++offset) {
                this.writeBoolean(array[offset]);
            }
        }
    }
    
    public static int varIntLength(int value, final boolean optimizePositive) {
        if (!optimizePositive) {
            value = (value << 1 ^ value >> 31);
        }
        if (value >>> 7 == 0) {
            return 1;
        }
        if (value >>> 14 == 0) {
            return 2;
        }
        if (value >>> 21 == 0) {
            return 3;
        }
        if (value >>> 28 == 0) {
            return 4;
        }
        return 5;
    }
    
    public static int varLongLength(long value, final boolean optimizePositive) {
        if (!optimizePositive) {
            value = (value << 1 ^ value >> 63);
        }
        if (value >>> 7 == 0L) {
            return 1;
        }
        if (value >>> 14 == 0L) {
            return 2;
        }
        if (value >>> 21 == 0L) {
            return 3;
        }
        if (value >>> 28 == 0L) {
            return 4;
        }
        if (value >>> 35 == 0L) {
            return 5;
        }
        if (value >>> 42 == 0L) {
            return 6;
        }
        if (value >>> 49 == 0L) {
            return 7;
        }
        if (value >>> 56 == 0L) {
            return 8;
        }
        return 9;
    }
}
