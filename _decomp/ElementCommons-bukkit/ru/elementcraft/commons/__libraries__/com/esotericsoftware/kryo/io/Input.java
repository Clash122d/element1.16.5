// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Pool;
import java.io.InputStream;

public class Input extends InputStream implements Pool.Poolable
{
    protected byte[] buffer;
    protected int position;
    protected int capacity;
    protected int limit;
    protected long total;
    protected char[] chars;
    protected InputStream inputStream;
    protected boolean varEncoding;
    
    public Input() {
        this.chars = new char[32];
        this.varEncoding = true;
    }
    
    public Input(final int bufferSize) {
        this.chars = new char[32];
        this.varEncoding = true;
        this.capacity = bufferSize;
        this.buffer = new byte[bufferSize];
    }
    
    public Input(final byte[] buffer) {
        this.chars = new char[32];
        this.varEncoding = true;
        this.setBuffer(buffer, 0, buffer.length);
    }
    
    public Input(final byte[] buffer, final int offset, final int count) {
        this.chars = new char[32];
        this.varEncoding = true;
        this.setBuffer(buffer, offset, count);
    }
    
    public Input(final InputStream inputStream) {
        this(4096);
        if (inputStream == null) {
            throw new IllegalArgumentException("inputStream cannot be null.");
        }
        this.inputStream = inputStream;
    }
    
    public Input(final InputStream inputStream, final int bufferSize) {
        this(bufferSize);
        if (inputStream == null) {
            throw new IllegalArgumentException("inputStream cannot be null.");
        }
        this.inputStream = inputStream;
    }
    
    public void setBuffer(final byte[] bytes) {
        this.setBuffer(bytes, 0, bytes.length);
    }
    
    public void setBuffer(final byte[] bytes, final int offset, final int count) {
        if (bytes == null) {
            throw new IllegalArgumentException("bytes cannot be null.");
        }
        this.buffer = bytes;
        this.position = offset;
        this.limit = offset + count;
        this.capacity = bytes.length;
        this.total = 0L;
        this.inputStream = null;
    }
    
    public byte[] getBuffer() {
        return this.buffer;
    }
    
    public InputStream getInputStream() {
        return this.inputStream;
    }
    
    public void setInputStream(final InputStream inputStream) {
        this.inputStream = inputStream;
        this.limit = 0;
        this.reset();
    }
    
    public boolean getVariableLengthEncoding() {
        return this.varEncoding;
    }
    
    public void setVariableLengthEncoding(final boolean varEncoding) {
        this.varEncoding = varEncoding;
    }
    
    public long total() {
        return this.total + this.position;
    }
    
    public void setTotal(final long total) {
        this.total = total;
    }
    
    public int position() {
        return this.position;
    }
    
    public void setPosition(final int position) {
        this.position = position;
    }
    
    public int limit() {
        return this.limit;
    }
    
    public void setLimit(final int limit) {
        this.limit = limit;
    }
    
    @Override
    public void reset() {
        this.position = 0;
        this.total = 0L;
    }
    
    public void skip(int count) throws KryoException {
        int skipCount = Math.min(this.limit - this.position, count);
        while (true) {
            this.position += skipCount;
            count -= skipCount;
            if (count == 0) {
                break;
            }
            skipCount = Math.min(count, this.capacity);
            this.require(skipCount);
        }
    }
    
    protected int fill(final byte[] buffer, final int offset, final int count) throws KryoException {
        if (this.inputStream == null) {
            return -1;
        }
        try {
            return this.inputStream.read(buffer, offset, count);
        }
        catch (final IOException ex) {
            throw new KryoException(ex);
        }
    }
    
    protected int require(final int required) throws KryoException {
        int remaining = this.limit - this.position;
        if (remaining >= required) {
            return remaining;
        }
        if (required > this.capacity) {
            throw new KryoException("Buffer too small: capacity: " + this.capacity + ", required: " + required);
        }
        if (remaining > 0) {
            final int count = this.fill(this.buffer, this.limit, this.capacity - this.limit);
            if (count == -1) {
                throw new KryoBufferUnderflowException("Buffer underflow.");
            }
            remaining += count;
            if (remaining >= required) {
                this.limit += count;
                return remaining;
            }
        }
        System.arraycopy(this.buffer, this.position, this.buffer, 0, remaining);
        this.total += this.position;
        this.position = 0;
        do {
            final int count = this.fill(this.buffer, remaining, this.capacity - remaining);
            if (count == -1) {
                if (remaining >= required) {
                    break;
                }
                throw new KryoBufferUnderflowException("Buffer underflow.");
            }
            else {
                remaining += count;
            }
        } while (remaining < required);
        return this.limit = remaining;
    }
    
    protected int optional(int optional) throws KryoException {
        int remaining = this.limit - this.position;
        if (remaining >= optional) {
            return optional;
        }
        optional = Math.min(optional, this.capacity);
        int count = this.fill(this.buffer, this.limit, this.capacity - this.limit);
        if (count == -1) {
            return (remaining == 0) ? -1 : Math.min(remaining, optional);
        }
        remaining += count;
        if (remaining >= optional) {
            this.limit += count;
            return optional;
        }
        System.arraycopy(this.buffer, this.position, this.buffer, 0, remaining);
        this.total += this.position;
        this.position = 0;
        do {
            count = this.fill(this.buffer, remaining, this.capacity - remaining);
            if (count == -1) {
                break;
            }
            remaining += count;
        } while (remaining < optional);
        this.limit = remaining;
        return (remaining == 0) ? -1 : Math.min(remaining, optional);
    }
    
    public boolean end() {
        return this.optional(1) <= 0;
    }
    
    @Override
    public int available() throws IOException {
        return this.limit - this.position + ((this.inputStream != null) ? this.inputStream.available() : 0);
    }
    
    @Override
    public int read() throws KryoException {
        if (this.optional(1) <= 0) {
            return -1;
        }
        return this.buffer[this.position++] & 0xFF;
    }
    
    @Override
    public int read(final byte[] bytes) throws KryoException {
        return this.read(bytes, 0, bytes.length);
    }
    
    @Override
    public int read(final byte[] bytes, int offset, int count) throws KryoException {
        if (bytes == null) {
            throw new IllegalArgumentException("bytes cannot be null.");
        }
        final int startingCount = count;
        int copyCount = Math.min(this.limit - this.position, count);
        do {
            System.arraycopy(this.buffer, this.position, bytes, offset, copyCount);
            this.position += copyCount;
            count -= copyCount;
            if (count == 0) {
                break;
            }
            offset += copyCount;
            copyCount = this.optional(count);
            if (copyCount != -1) {
                continue;
            }
            if (startingCount == count) {
                return -1;
            }
            break;
        } while (this.position != this.limit);
        return startingCount - count;
    }
    
    @Override
    public long skip(final long count) throws KryoException {
        int skip;
        for (long remaining = count; remaining > 0L; remaining -= skip) {
            skip = (int)Math.min(2147483639L, remaining);
            this.skip(skip);
        }
        return count;
    }
    
    @Override
    public void close() throws KryoException {
        if (this.inputStream != null) {
            try {
                this.inputStream.close();
            }
            catch (final IOException ex) {}
        }
    }
    
    public byte readByte() throws KryoException {
        if (this.position == this.limit) {
            this.require(1);
        }
        return this.buffer[this.position++];
    }
    
    public int readByteUnsigned() throws KryoException {
        if (this.position == this.limit) {
            this.require(1);
        }
        return this.buffer[this.position++] & 0xFF;
    }
    
    public byte[] readBytes(final int length) throws KryoException {
        final byte[] bytes = new byte[length];
        this.readBytes(bytes, 0, length);
        return bytes;
    }
    
    public void readBytes(final byte[] bytes) throws KryoException {
        this.readBytes(bytes, 0, bytes.length);
    }
    
    public void readBytes(final byte[] bytes, int offset, int count) throws KryoException {
        if (bytes == null) {
            throw new IllegalArgumentException("bytes cannot be null.");
        }
        int copyCount = Math.min(this.limit - this.position, count);
        while (true) {
            System.arraycopy(this.buffer, this.position, bytes, offset, copyCount);
            this.position += copyCount;
            count -= copyCount;
            if (count == 0) {
                break;
            }
            offset += copyCount;
            copyCount = Math.min(count, this.capacity);
            this.require(copyCount);
        }
    }
    
    public int readInt(final int count) {
        if (count < 0 || count > 4) {
            throw new IllegalArgumentException("count must be >= 0 and <= 4: " + count);
        }
        this.require(count);
        final int p = this.position;
        this.position = p + count;
        switch (count) {
            case 1: {
                return this.buffer[p];
            }
            case 2: {
                return this.buffer[p] << 8 | (this.buffer[p + 1] & 0xFF);
            }
            case 3: {
                return this.buffer[p] << 16 | (this.buffer[p + 1] & 0xFF) << 8 | (this.buffer[p + 2] & 0xFF);
            }
            case 4: {
                return this.buffer[p] << 24 | (this.buffer[p + 1] & 0xFF) << 16 | (this.buffer[p + 2] & 0xFF) << 8 | (this.buffer[p + 3] & 0xFF);
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
    
    public long readLong(final int count) {
        if (count < 0 || count > 8) {
            throw new IllegalArgumentException("count must be >= 0 and <= 8: " + count);
        }
        if (count <= 4) {
            return this.readInt(count);
        }
        this.require(count);
        final long highBytes = (long)this.readInt(count - 4) << 32;
        final long lowBytes = (long)this.readInt(4) & 0xFFFFFFFFL;
        return highBytes | lowBytes;
    }
    
    public int readInt() throws KryoException {
        this.require(4);
        final byte[] buffer = this.buffer;
        final int p = this.position;
        this.position = p + 4;
        return (buffer[p] & 0xFF) | (buffer[p + 1] & 0xFF) << 8 | (buffer[p + 2] & 0xFF) << 16 | (buffer[p + 3] & 0xFF) << 24;
    }
    
    public int readInt(final boolean optimizePositive) throws KryoException {
        if (this.varEncoding) {
            return this.readVarInt(optimizePositive);
        }
        return this.readInt();
    }
    
    public boolean canReadInt() throws KryoException {
        if (this.varEncoding) {
            return this.canReadVarInt();
        }
        return this.limit - this.position >= 4 || this.optional(4) == 4;
    }
    
    public int readVarInt(final boolean optimizePositive) throws KryoException {
        if (this.require(1) < 5) {
            return this.readVarInt_slow(optimizePositive);
        }
        int b = this.buffer[this.position++];
        int result = b & 0x7F;
        if ((b & 0x80) != 0x0) {
            final byte[] buffer = this.buffer;
            int p = this.position;
            b = buffer[p++];
            result |= (b & 0x7F) << 7;
            if ((b & 0x80) != 0x0) {
                b = buffer[p++];
                result |= (b & 0x7F) << 14;
                if ((b & 0x80) != 0x0) {
                    b = buffer[p++];
                    result |= (b & 0x7F) << 21;
                    if ((b & 0x80) != 0x0) {
                        b = buffer[p++];
                        result |= (b & 0x7F) << 28;
                    }
                }
            }
            this.position = p;
        }
        return optimizePositive ? result : (result >>> 1 ^ -(result & 0x1));
    }
    
    private int readVarInt_slow(final boolean optimizePositive) {
        int b = this.buffer[this.position++];
        int result = b & 0x7F;
        if ((b & 0x80) != 0x0) {
            if (this.position == this.limit) {
                this.require(1);
            }
            final byte[] buffer = this.buffer;
            b = buffer[this.position++];
            result |= (b & 0x7F) << 7;
            if ((b & 0x80) != 0x0) {
                if (this.position == this.limit) {
                    this.require(1);
                }
                b = buffer[this.position++];
                result |= (b & 0x7F) << 14;
                if ((b & 0x80) != 0x0) {
                    if (this.position == this.limit) {
                        this.require(1);
                    }
                    b = buffer[this.position++];
                    result |= (b & 0x7F) << 21;
                    if ((b & 0x80) != 0x0) {
                        if (this.position == this.limit) {
                            this.require(1);
                        }
                        b = buffer[this.position++];
                        result |= (b & 0x7F) << 28;
                    }
                }
            }
        }
        return optimizePositive ? result : (result >>> 1 ^ -(result & 0x1));
    }
    
    public boolean canReadVarInt() throws KryoException {
        if (this.limit - this.position >= 5) {
            return true;
        }
        if (this.optional(5) <= 0) {
            return false;
        }
        int p = this.position;
        final int limit = this.limit;
        final byte[] buffer = this.buffer;
        return (buffer[p++] & 0x80) == 0x0 || (p != limit && ((buffer[p++] & 0x80) == 0x0 || (p != limit && ((buffer[p++] & 0x80) == 0x0 || (p != limit && ((buffer[p++] & 0x80) == 0x0 || p != limit))))));
    }
    
    public boolean readVarIntFlag() {
        if (this.position == this.limit) {
            this.require(1);
        }
        return (this.buffer[this.position] & 0x80) != 0x0;
    }
    
    public int readVarIntFlag(final boolean optimizePositive) {
        if (this.require(1) < 5) {
            return this.readVarIntFlag_slow(optimizePositive);
        }
        int b = this.buffer[this.position++];
        int result = b & 0x3F;
        if ((b & 0x40) != 0x0) {
            final byte[] buffer = this.buffer;
            int p = this.position;
            b = buffer[p++];
            result |= (b & 0x7F) << 6;
            if ((b & 0x80) != 0x0) {
                b = buffer[p++];
                result |= (b & 0x7F) << 13;
                if ((b & 0x80) != 0x0) {
                    b = buffer[p++];
                    result |= (b & 0x7F) << 20;
                    if ((b & 0x80) != 0x0) {
                        b = buffer[p++];
                        result |= (b & 0x7F) << 27;
                    }
                }
            }
            this.position = p;
        }
        return optimizePositive ? result : (result >>> 1 ^ -(result & 0x1));
    }
    
    private int readVarIntFlag_slow(final boolean optimizePositive) {
        int b = this.buffer[this.position++];
        int result = b & 0x3F;
        if ((b & 0x40) != 0x0) {
            if (this.position == this.limit) {
                this.require(1);
            }
            final byte[] buffer = this.buffer;
            b = buffer[this.position++];
            result |= (b & 0x7F) << 6;
            if ((b & 0x80) != 0x0) {
                if (this.position == this.limit) {
                    this.require(1);
                }
                b = buffer[this.position++];
                result |= (b & 0x7F) << 13;
                if ((b & 0x80) != 0x0) {
                    if (this.position == this.limit) {
                        this.require(1);
                    }
                    b = buffer[this.position++];
                    result |= (b & 0x7F) << 20;
                    if ((b & 0x80) != 0x0) {
                        if (this.position == this.limit) {
                            this.require(1);
                        }
                        b = buffer[this.position++];
                        result |= (b & 0x7F) << 27;
                    }
                }
            }
        }
        return optimizePositive ? result : (result >>> 1 ^ -(result & 0x1));
    }
    
    public long readLong() throws KryoException {
        this.require(8);
        final byte[] buffer = this.buffer;
        final int p = this.position;
        this.position = p + 8;
        return (long)((buffer[p] & 0xFF) | (buffer[p + 1] & 0xFF) << 8 | (buffer[p + 2] & 0xFF) << 16) | (long)(buffer[p + 3] & 0xFF) << 24 | (long)(buffer[p + 4] & 0xFF) << 32 | (long)(buffer[p + 5] & 0xFF) << 40 | (long)(buffer[p + 6] & 0xFF) << 48 | (long)buffer[p + 7] << 56;
    }
    
    public long readLong(final boolean optimizePositive) throws KryoException {
        if (this.varEncoding) {
            return this.readVarLong(optimizePositive);
        }
        return this.readLong();
    }
    
    public long readVarLong(final boolean optimizePositive) throws KryoException {
        if (this.require(1) < 9) {
            return this.readVarLong_slow(optimizePositive);
        }
        int p = this.position;
        int b = this.buffer[p++];
        long result = b & 0x7F;
        if ((b & 0x80) != 0x0) {
            final byte[] buffer = this.buffer;
            b = buffer[p++];
            result |= (b & 0x7F) << 7;
            if ((b & 0x80) != 0x0) {
                b = buffer[p++];
                result |= (b & 0x7F) << 14;
                if ((b & 0x80) != 0x0) {
                    b = buffer[p++];
                    result |= (b & 0x7F) << 21;
                    if ((b & 0x80) != 0x0) {
                        b = buffer[p++];
                        result |= (long)(b & 0x7F) << 28;
                        if ((b & 0x80) != 0x0) {
                            b = buffer[p++];
                            result |= (long)(b & 0x7F) << 35;
                            if ((b & 0x80) != 0x0) {
                                b = buffer[p++];
                                result |= (long)(b & 0x7F) << 42;
                                if ((b & 0x80) != 0x0) {
                                    b = buffer[p++];
                                    result |= (long)(b & 0x7F) << 49;
                                    if ((b & 0x80) != 0x0) {
                                        b = buffer[p++];
                                        result |= (long)b << 56;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        this.position = p;
        return optimizePositive ? result : (result >>> 1 ^ -(result & 0x1L));
    }
    
    private long readVarLong_slow(final boolean optimizePositive) {
        int b = this.buffer[this.position++];
        long result = b & 0x7F;
        if ((b & 0x80) != 0x0) {
            if (this.position == this.limit) {
                this.require(1);
            }
            final byte[] buffer = this.buffer;
            b = buffer[this.position++];
            result |= (b & 0x7F) << 7;
            if ((b & 0x80) != 0x0) {
                if (this.position == this.limit) {
                    this.require(1);
                }
                b = buffer[this.position++];
                result |= (b & 0x7F) << 14;
                if ((b & 0x80) != 0x0) {
                    if (this.position == this.limit) {
                        this.require(1);
                    }
                    b = buffer[this.position++];
                    result |= (b & 0x7F) << 21;
                    if ((b & 0x80) != 0x0) {
                        if (this.position == this.limit) {
                            this.require(1);
                        }
                        b = buffer[this.position++];
                        result |= (long)(b & 0x7F) << 28;
                        if ((b & 0x80) != 0x0) {
                            if (this.position == this.limit) {
                                this.require(1);
                            }
                            b = buffer[this.position++];
                            result |= (long)(b & 0x7F) << 35;
                            if ((b & 0x80) != 0x0) {
                                if (this.position == this.limit) {
                                    this.require(1);
                                }
                                b = buffer[this.position++];
                                result |= (long)(b & 0x7F) << 42;
                                if ((b & 0x80) != 0x0) {
                                    if (this.position == this.limit) {
                                        this.require(1);
                                    }
                                    b = buffer[this.position++];
                                    result |= (long)(b & 0x7F) << 49;
                                    if ((b & 0x80) != 0x0) {
                                        if (this.position == this.limit) {
                                            this.require(1);
                                        }
                                        b = buffer[this.position++];
                                        result |= (long)b << 56;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return optimizePositive ? result : (result >>> 1 ^ -(result & 0x1L));
    }
    
    public boolean canReadLong() throws KryoException {
        if (this.varEncoding) {
            return this.canReadVarLong();
        }
        return this.limit - this.position >= 8 || this.optional(8) == 8;
    }
    
    public boolean canReadVarLong() throws KryoException {
        if (this.limit - this.position >= 9) {
            return true;
        }
        if (this.optional(5) <= 0) {
            return false;
        }
        int p = this.position;
        final int limit = this.limit;
        final byte[] buffer = this.buffer;
        return (buffer[p++] & 0x80) == 0x0 || (p != limit && ((buffer[p++] & 0x80) == 0x0 || (p != limit && ((buffer[p++] & 0x80) == 0x0 || (p != limit && ((buffer[p++] & 0x80) == 0x0 || (p != limit && ((buffer[p++] & 0x80) == 0x0 || (p != limit && ((buffer[p++] & 0x80) == 0x0 || (p != limit && ((buffer[p++] & 0x80) == 0x0 || (p != limit && ((buffer[p++] & 0x80) == 0x0 || p != limit))))))))))))));
    }
    
    public float readFloat() throws KryoException {
        this.require(4);
        final byte[] buffer = this.buffer;
        final int p = this.position;
        this.position = p + 4;
        return Float.intBitsToFloat((buffer[p] & 0xFF) | (buffer[p + 1] & 0xFF) << 8 | (buffer[p + 2] & 0xFF) << 16 | (buffer[p + 3] & 0xFF) << 24);
    }
    
    public float readVarFloat(final float precision, final boolean optimizePositive) throws KryoException {
        return this.readVarInt(optimizePositive) / precision;
    }
    
    public double readDouble() throws KryoException {
        this.require(8);
        final byte[] buffer = this.buffer;
        final int p = this.position;
        this.position = p + 8;
        return Double.longBitsToDouble((long)((buffer[p] & 0xFF) | (buffer[p + 1] & 0xFF) << 8 | (buffer[p + 2] & 0xFF) << 16) | (long)(buffer[p + 3] & 0xFF) << 24 | (long)(buffer[p + 4] & 0xFF) << 32 | (long)(buffer[p + 5] & 0xFF) << 40 | (long)(buffer[p + 6] & 0xFF) << 48 | (long)buffer[p + 7] << 56);
    }
    
    public double readVarDouble(final double precision, final boolean optimizePositive) throws KryoException {
        return this.readVarLong(optimizePositive) / precision;
    }
    
    public short readShort() throws KryoException {
        this.require(2);
        final int p = this.position;
        this.position = p + 2;
        return (short)((this.buffer[p] & 0xFF) | (this.buffer[p + 1] & 0xFF) << 8);
    }
    
    public int readShortUnsigned() throws KryoException {
        this.require(2);
        final int p = this.position;
        this.position = p + 2;
        return (this.buffer[p] & 0xFF) | (this.buffer[p + 1] & 0xFF) << 8;
    }
    
    public char readChar() throws KryoException {
        this.require(2);
        final int p = this.position;
        this.position = p + 2;
        return (char)((this.buffer[p] & 0xFF) | (this.buffer[p + 1] & 0xFF) << 8);
    }
    
    public boolean readBoolean() throws KryoException {
        if (this.position == this.limit) {
            this.require(1);
        }
        return this.buffer[this.position++] == 1;
    }
    
    public String readString() {
        if (!this.readVarIntFlag()) {
            return this.readAsciiString();
        }
        int charCount = this.readVarIntFlag(true);
        switch (charCount) {
            case 0: {
                return null;
            }
            case 1: {
                return "";
            }
            default: {
                --charCount;
                this.readUtf8Chars(charCount);
                return new String(this.chars, 0, charCount);
            }
        }
    }
    
    public StringBuilder readStringBuilder() {
        if (!this.readVarIntFlag()) {
            return new StringBuilder(this.readAsciiString());
        }
        int charCount = this.readVarIntFlag(true);
        switch (charCount) {
            case 0: {
                return null;
            }
            case 1: {
                return new StringBuilder(0);
            }
            default: {
                --charCount;
                this.readUtf8Chars(charCount);
                final StringBuilder builder = new StringBuilder(charCount);
                builder.append(this.chars, 0, charCount);
                return builder;
            }
        }
    }
    
    private void readUtf8Chars(final int charCount) {
        if (this.chars.length < charCount) {
            this.chars = new char[charCount];
        }
        final byte[] buffer = this.buffer;
        final char[] chars = this.chars;
        int charIndex = 0;
        final int count = Math.min(this.require(1), charCount);
        int p = this.position;
        while (charIndex < count) {
            final int b = buffer[p++];
            if (b < 0) {
                --p;
                break;
            }
            chars[charIndex++] = (char)b;
        }
        this.position = p;
        if (charIndex < charCount) {
            this.readUtf8Chars_slow(charCount, charIndex);
        }
    }
    
    private void readUtf8Chars_slow(final int charCount, int charIndex) {
        final char[] chars = this.chars;
        final byte[] buffer = this.buffer;
        while (charIndex < charCount) {
            if (this.position == this.limit) {
                this.require(1);
            }
            final int b = buffer[this.position++] & 0xFF;
            switch (b >> 4) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7: {
                    chars[charIndex] = (char)b;
                    break;
                }
                case 12:
                case 13: {
                    if (this.position == this.limit) {
                        this.require(1);
                    }
                    chars[charIndex] = (char)((b & 0x1F) << 6 | (buffer[this.position++] & 0x3F));
                    break;
                }
                case 14: {
                    this.require(2);
                    final int p = this.position;
                    this.position = p + 2;
                    chars[charIndex] = (char)((b & 0xF) << 12 | (buffer[p] & 0x3F) << 6 | (buffer[p + 1] & 0x3F));
                    break;
                }
            }
            ++charIndex;
        }
    }
    
    private String readAsciiString() {
        final char[] chars = this.chars;
        final byte[] buffer = this.buffer;
        int p = this.position;
        int charCount = 0;
        for (int n = Math.min(chars.length, this.limit - this.position); charCount < n; ++charCount, ++p) {
            final int b = buffer[p];
            if ((b & 0x80) == 0x80) {
                this.position = p + 1;
                chars[charCount] = (char)(b & 0x7F);
                return new String(chars, 0, charCount + 1);
            }
            chars[charCount] = (char)b;
        }
        this.position = p;
        return this.readAscii_slow(charCount);
    }
    
    private String readAscii_slow(int charCount) {
        char[] chars = this.chars;
        final byte[] buffer = this.buffer;
        int b;
        while (true) {
            if (this.position == this.limit) {
                this.require(1);
            }
            b = buffer[this.position++];
            if (charCount == chars.length) {
                final char[] newChars = new char[charCount * 2];
                System.arraycopy(chars, 0, newChars, 0, charCount);
                chars = newChars;
                this.chars = newChars;
            }
            if ((b & 0x80) == 0x80) {
                break;
            }
            chars[charCount++] = (char)b;
        }
        chars[charCount] = (char)(b & 0x7F);
        return new String(chars, 0, charCount + 1);
    }
    
    public int[] readInts(final int length) throws KryoException {
        final int[] array = new int[length];
        if (this.optional(length << 2) == length << 2) {
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int i = 0; i < length; ++i, p += 4) {
                array[i] = ((buffer[p] & 0xFF) | (buffer[p + 1] & 0xFF) << 8 | (buffer[p + 2] & 0xFF) << 16 | (buffer[p + 3] & 0xFF) << 24);
            }
            this.position = p;
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readInt();
            }
        }
        return array;
    }
    
    public int[] readInts(final int length, final boolean optimizePositive) throws KryoException {
        if (this.varEncoding) {
            final int[] array = new int[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.readVarInt(optimizePositive);
            }
            return array;
        }
        return this.readInts(length);
    }
    
    public long[] readLongs(final int length) throws KryoException {
        final long[] array = new long[length];
        if (this.optional(length << 3) == length << 3) {
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int i = 0; i < length; ++i, p += 8) {
                array[i] = ((long)((buffer[p] & 0xFF) | (buffer[p + 1] & 0xFF) << 8 | (buffer[p + 2] & 0xFF) << 16) | (long)(buffer[p + 3] & 0xFF) << 24 | (long)(buffer[p + 4] & 0xFF) << 32 | (long)(buffer[p + 5] & 0xFF) << 40 | (long)(buffer[p + 6] & 0xFF) << 48 | (long)buffer[p + 7] << 56);
            }
            this.position = p;
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readLong();
            }
        }
        return array;
    }
    
    public long[] readLongs(final int length, final boolean optimizePositive) throws KryoException {
        if (this.varEncoding) {
            final long[] array = new long[length];
            for (int i = 0; i < length; ++i) {
                array[i] = this.readVarLong(optimizePositive);
            }
            return array;
        }
        return this.readLongs(length);
    }
    
    public float[] readFloats(final int length) throws KryoException {
        final float[] array = new float[length];
        if (this.optional(length << 2) == length << 2) {
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int i = 0; i < length; ++i, p += 4) {
                array[i] = Float.intBitsToFloat((buffer[p] & 0xFF) | (buffer[p + 1] & 0xFF) << 8 | (buffer[p + 2] & 0xFF) << 16 | (buffer[p + 3] & 0xFF) << 24);
            }
            this.position = p;
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readFloat();
            }
        }
        return array;
    }
    
    public double[] readDoubles(final int length) throws KryoException {
        final double[] array = new double[length];
        if (this.optional(length << 3) == length << 3) {
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int i = 0; i < length; ++i, p += 8) {
                array[i] = Double.longBitsToDouble((long)((buffer[p] & 0xFF) | (buffer[p + 1] & 0xFF) << 8 | (buffer[p + 2] & 0xFF) << 16) | (long)(buffer[p + 3] & 0xFF) << 24 | (long)(buffer[p + 4] & 0xFF) << 32 | (long)(buffer[p + 5] & 0xFF) << 40 | (long)(buffer[p + 6] & 0xFF) << 48 | (long)buffer[p + 7] << 56);
            }
            this.position = p;
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readDouble();
            }
        }
        return array;
    }
    
    public short[] readShorts(final int length) throws KryoException {
        final short[] array = new short[length];
        if (this.optional(length << 1) == length << 1) {
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int i = 0; i < length; ++i, p += 2) {
                array[i] = (short)((buffer[p] & 0xFF) | (buffer[p + 1] & 0xFF) << 8);
            }
            this.position = p;
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readShort();
            }
        }
        return array;
    }
    
    public char[] readChars(final int length) throws KryoException {
        final char[] array = new char[length];
        if (this.optional(length << 1) == length << 1) {
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int i = 0; i < length; ++i, p += 2) {
                array[i] = (char)((buffer[p] & 0xFF) | (buffer[p + 1] & 0xFF) << 8);
            }
            this.position = p;
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readChar();
            }
        }
        return array;
    }
    
    public boolean[] readBooleans(final int length) throws KryoException {
        final boolean[] array = new boolean[length];
        if (this.optional(length) == length) {
            final byte[] buffer = this.buffer;
            int p = this.position;
            for (int i = 0; i < length; ++i, ++p) {
                array[i] = (buffer[p] != 0);
            }
            this.position = p;
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readBoolean();
            }
        }
        return array;
    }
}
