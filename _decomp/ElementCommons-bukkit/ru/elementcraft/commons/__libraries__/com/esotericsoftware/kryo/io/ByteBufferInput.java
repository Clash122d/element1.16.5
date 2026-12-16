// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class ByteBufferInput extends Input
{
    private static final ByteOrder nativeOrder;
    protected ByteBuffer byteBuffer;
    private byte[] tempBuffer;
    
    public ByteBufferInput() {
    }
    
    public ByteBufferInput(final int bufferSize) {
        this.capacity = bufferSize;
        this.byteBuffer = ByteBuffer.allocateDirect(bufferSize);
    }
    
    public ByteBufferInput(final byte[] bytes) {
        this(bytes, 0, bytes.length);
    }
    
    public ByteBufferInput(final byte[] bytes, final int offset, final int count) {
        if (bytes == null) {
            throw new IllegalArgumentException("bytes cannot be null.");
        }
        final ByteBuffer buffer = ByteBuffer.allocateDirect(bytes.length);
        buffer.put(bytes);
        this.flipBuffer(buffer);
        this.setBuffer(buffer);
    }
    
    public ByteBufferInput(final ByteBuffer buffer) {
        this.setBuffer(buffer);
    }
    
    public ByteBufferInput(final InputStream inputStream) {
        this(4096);
        if (inputStream == null) {
            throw new IllegalArgumentException("inputStream cannot be null.");
        }
        this.inputStream = inputStream;
    }
    
    public ByteBufferInput(final InputStream inputStream, final int bufferSize) {
        this(bufferSize);
        if (inputStream == null) {
            throw new IllegalArgumentException("inputStream cannot be null.");
        }
        this.inputStream = inputStream;
    }
    
    @Override
    @Deprecated
    public byte[] getBuffer() {
        throw new UnsupportedOperationException("This input does not used a byte[], see #getByteBuffer().");
    }
    
    @Override
    @Deprecated
    public void setBuffer(final byte[] bytes) {
        throw new UnsupportedOperationException("This input does not used a byte[], see #setByteBuffer(ByteBuffer).");
    }
    
    @Override
    @Deprecated
    public void setBuffer(final byte[] bytes, final int offset, final int count) {
        throw new UnsupportedOperationException("This input does not used a byte[], see #setByteBufferByteBuffer().");
    }
    
    public void setBuffer(final ByteBuffer buffer) {
        if (buffer == null) {
            throw new IllegalArgumentException("buffer cannot be null.");
        }
        this.byteBuffer = buffer;
        this.position = buffer.position();
        this.limit = buffer.limit();
        this.capacity = buffer.capacity();
        this.total = 0L;
        this.inputStream = null;
    }
    
    public ByteBuffer getByteBuffer() {
        return this.byteBuffer;
    }
    
    @Override
    public void setInputStream(final InputStream inputStream) {
        this.inputStream = inputStream;
        this.limit = 0;
        this.reset();
    }
    
    @Override
    public void reset() {
        super.reset();
        this.setBufferPosition(this.byteBuffer, 0);
    }
    
    protected int fill(final ByteBuffer buffer, final int offset, int count) throws KryoException {
        if (this.inputStream == null) {
            return -1;
        }
        try {
            if (this.tempBuffer == null) {
                this.tempBuffer = new byte[2048];
            }
            this.setBufferPosition(buffer, offset);
            int total = 0;
            while (count > 0) {
                final int read = this.inputStream.read(this.tempBuffer, 0, Math.min(this.tempBuffer.length, count));
                if (read == -1) {
                    if (total == 0) {
                        return -1;
                    }
                    break;
                }
                else {
                    buffer.put(this.tempBuffer, 0, read);
                    count -= read;
                    total += read;
                }
            }
            return total;
        }
        catch (final IOException ex) {
            throw new KryoException(ex);
        }
    }
    
    @Override
    protected int require(final int required) throws KryoException {
        int remaining = this.limit - this.position;
        if (remaining >= required) {
            return remaining;
        }
        if (required > this.capacity) {
            throw new KryoException("Buffer too small: capacity: " + this.capacity + ", required: " + required);
        }
        if (remaining > 0) {
            final int count = this.fill(this.byteBuffer, this.limit, this.capacity - this.limit);
            if (count == -1) {
                throw new KryoBufferUnderflowException("Buffer underflow.");
            }
            this.setBufferPosition(this.byteBuffer, this.position);
            remaining += count;
            if (remaining >= required) {
                this.limit += count;
                return remaining;
            }
        }
        this.byteBuffer.compact();
        this.total += this.position;
        this.position = 0;
        do {
            final int count = this.fill(this.byteBuffer, remaining, this.capacity - remaining);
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
        this.limit = remaining;
        this.setBufferPosition(this.byteBuffer, 0);
        return remaining;
    }
    
    @Override
    protected int optional(int optional) throws KryoException {
        int remaining = this.limit - this.position;
        if (remaining >= optional) {
            return optional;
        }
        optional = Math.min(optional, this.capacity);
        int count = this.fill(this.byteBuffer, this.limit, this.capacity - this.limit);
        this.setBufferPosition(this.byteBuffer, this.position);
        if (count == -1) {
            return (remaining == 0) ? -1 : Math.min(remaining, optional);
        }
        remaining += count;
        if (remaining >= optional) {
            this.limit += count;
            return optional;
        }
        this.byteBuffer.compact();
        this.total += this.position;
        this.position = 0;
        do {
            count = this.fill(this.byteBuffer, remaining, this.capacity - remaining);
            if (count == -1) {
                break;
            }
            remaining += count;
        } while (remaining < optional);
        this.limit = remaining;
        this.setBufferPosition(this.byteBuffer, 0);
        return (remaining == 0) ? -1 : Math.min(remaining, optional);
    }
    
    @Override
    public int read() throws KryoException {
        if (this.optional(1) <= 0) {
            return -1;
        }
        ++this.position;
        return this.byteBuffer.get() & 0xFF;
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
            this.byteBuffer.get(bytes, offset, copyCount);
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
    public void setPosition(final int position) {
        this.position = position;
        this.setBufferPosition(this.byteBuffer, position);
    }
    
    @Override
    public void setLimit(final int limit) {
        this.limit = limit;
        this.setBufferLimit(this.byteBuffer, limit);
    }
    
    @Override
    public void skip(final int count) throws KryoException {
        super.skip(count);
        this.setBufferPosition(this.byteBuffer, this.position);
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
    
    private int getBufferPosition(final Buffer buffer) {
        return buffer.position();
    }
    
    private void setBufferPosition(final Buffer buffer, final int position) {
        buffer.position(position);
    }
    
    private void setBufferLimit(final Buffer buffer, final int limit) {
        buffer.limit(limit);
    }
    
    private void flipBuffer(final Buffer buffer) {
        buffer.flip();
    }
    
    @Override
    public byte readByte() throws KryoException {
        if (this.position == this.limit) {
            this.require(1);
        }
        ++this.position;
        return this.byteBuffer.get();
    }
    
    @Override
    public int readByteUnsigned() throws KryoException {
        if (this.position == this.limit) {
            this.require(1);
        }
        ++this.position;
        return this.byteBuffer.get() & 0xFF;
    }
    
    @Override
    public byte[] readBytes(final int length) throws KryoException {
        final byte[] bytes = new byte[length];
        this.readBytes(bytes, 0, length);
        return bytes;
    }
    
    @Override
    public void readBytes(final byte[] bytes, int offset, int count) throws KryoException {
        if (bytes == null) {
            throw new IllegalArgumentException("bytes cannot be null.");
        }
        int copyCount = Math.min(this.limit - this.position, count);
        while (true) {
            this.byteBuffer.get(bytes, offset, copyCount);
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
    
    @Override
    public int readInt(final int count) {
        if (count < 0 || count > 4) {
            throw new IllegalArgumentException("count must be >= 0 and <= 4: " + count);
        }
        this.require(count);
        this.position += count;
        final ByteBuffer byteBuffer = this.byteBuffer;
        switch (count) {
            case 1: {
                return byteBuffer.get();
            }
            case 2: {
                return byteBuffer.get() << 8 | (byteBuffer.get() & 0xFF);
            }
            case 3: {
                return byteBuffer.get() << 16 | (byteBuffer.get() & 0xFF) << 8 | (byteBuffer.get() & 0xFF);
            }
            case 4: {
                return byteBuffer.get() << 24 | (byteBuffer.get() & 0xFF) << 16 | (byteBuffer.get() & 0xFF) << 8 | (byteBuffer.get() & 0xFF);
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
    
    @Override
    public int readInt() throws KryoException {
        this.require(4);
        this.position += 4;
        final ByteBuffer byteBuffer = this.byteBuffer;
        return (byteBuffer.get() & 0xFF) | (byteBuffer.get() & 0xFF) << 8 | (byteBuffer.get() & 0xFF) << 16 | (byteBuffer.get() & 0xFF) << 24;
    }
    
    @Override
    public int readVarInt(final boolean optimizePositive) throws KryoException {
        if (this.require(1) < 5) {
            return this.readVarInt_slow(optimizePositive);
        }
        int b = this.byteBuffer.get();
        int result = b & 0x7F;
        if ((b & 0x80) != 0x0) {
            final ByteBuffer byteBuffer = this.byteBuffer;
            b = byteBuffer.get();
            result |= (b & 0x7F) << 7;
            if ((b & 0x80) != 0x0) {
                b = byteBuffer.get();
                result |= (b & 0x7F) << 14;
                if ((b & 0x80) != 0x0) {
                    b = byteBuffer.get();
                    result |= (b & 0x7F) << 21;
                    if ((b & 0x80) != 0x0) {
                        b = byteBuffer.get();
                        result |= (b & 0x7F) << 28;
                    }
                }
            }
        }
        this.position = this.getBufferPosition(this.byteBuffer);
        return optimizePositive ? result : (result >>> 1 ^ -(result & 0x1));
    }
    
    private int readVarInt_slow(final boolean optimizePositive) {
        ++this.position;
        int b = this.byteBuffer.get();
        int result = b & 0x7F;
        if ((b & 0x80) != 0x0) {
            if (this.position == this.limit) {
                this.require(1);
            }
            final ByteBuffer byteBuffer = this.byteBuffer;
            ++this.position;
            b = byteBuffer.get();
            result |= (b & 0x7F) << 7;
            if ((b & 0x80) != 0x0) {
                if (this.position == this.limit) {
                    this.require(1);
                }
                ++this.position;
                b = byteBuffer.get();
                result |= (b & 0x7F) << 14;
                if ((b & 0x80) != 0x0) {
                    if (this.position == this.limit) {
                        this.require(1);
                    }
                    ++this.position;
                    b = byteBuffer.get();
                    result |= (b & 0x7F) << 21;
                    if ((b & 0x80) != 0x0) {
                        if (this.position == this.limit) {
                            this.require(1);
                        }
                        ++this.position;
                        b = byteBuffer.get();
                        result |= (b & 0x7F) << 28;
                    }
                }
            }
        }
        return optimizePositive ? result : (result >>> 1 ^ -(result & 0x1));
    }
    
    @Override
    public boolean canReadVarInt() throws KryoException {
        if (this.limit - this.position >= 5) {
            return true;
        }
        if (this.optional(5) <= 0) {
            return false;
        }
        int p = this.position;
        final int limit = this.limit;
        final ByteBuffer byteBuffer = this.byteBuffer;
        return (byteBuffer.get(p++) & 0x80) == 0x0 || (p != limit && ((byteBuffer.get(p++) & 0x80) == 0x0 || (p != limit && ((byteBuffer.get(p++) & 0x80) == 0x0 || (p != limit && ((byteBuffer.get(p++) & 0x80) == 0x0 || p != limit))))));
    }
    
    @Override
    public boolean readVarIntFlag() {
        if (this.position == this.limit) {
            this.require(1);
        }
        return (this.byteBuffer.get(this.position) & 0x80) != 0x0;
    }
    
    @Override
    public int readVarIntFlag(final boolean optimizePositive) {
        if (this.require(1) < 5) {
            return this.readVarIntFlag_slow(optimizePositive);
        }
        int b = this.byteBuffer.get();
        int result = b & 0x3F;
        if ((b & 0x40) != 0x0) {
            final ByteBuffer byteBuffer = this.byteBuffer;
            b = byteBuffer.get();
            result |= (b & 0x7F) << 6;
            if ((b & 0x80) != 0x0) {
                b = byteBuffer.get();
                result |= (b & 0x7F) << 13;
                if ((b & 0x80) != 0x0) {
                    b = byteBuffer.get();
                    result |= (b & 0x7F) << 20;
                    if ((b & 0x80) != 0x0) {
                        b = byteBuffer.get();
                        result |= (b & 0x7F) << 27;
                    }
                }
            }
        }
        this.position = this.getBufferPosition(this.byteBuffer);
        return optimizePositive ? result : (result >>> 1 ^ -(result & 0x1));
    }
    
    private int readVarIntFlag_slow(final boolean optimizePositive) {
        ++this.position;
        int b = this.byteBuffer.get();
        int result = b & 0x3F;
        if ((b & 0x40) != 0x0) {
            if (this.position == this.limit) {
                this.require(1);
            }
            ++this.position;
            final ByteBuffer byteBuffer = this.byteBuffer;
            b = byteBuffer.get();
            result |= (b & 0x7F) << 6;
            if ((b & 0x80) != 0x0) {
                if (this.position == this.limit) {
                    this.require(1);
                }
                ++this.position;
                b = byteBuffer.get();
                result |= (b & 0x7F) << 13;
                if ((b & 0x80) != 0x0) {
                    if (this.position == this.limit) {
                        this.require(1);
                    }
                    ++this.position;
                    b = byteBuffer.get();
                    result |= (b & 0x7F) << 20;
                    if ((b & 0x80) != 0x0) {
                        if (this.position == this.limit) {
                            this.require(1);
                        }
                        ++this.position;
                        b = byteBuffer.get();
                        result |= (b & 0x7F) << 27;
                    }
                }
            }
        }
        return optimizePositive ? result : (result >>> 1 ^ -(result & 0x1));
    }
    
    @Override
    public long readLong() throws KryoException {
        this.require(8);
        this.position += 8;
        final ByteBuffer byteBuffer = this.byteBuffer;
        return (long)((byteBuffer.get() & 0xFF) | (byteBuffer.get() & 0xFF) << 8 | (byteBuffer.get() & 0xFF) << 16) | (long)(byteBuffer.get() & 0xFF) << 24 | (long)(byteBuffer.get() & 0xFF) << 32 | (long)(byteBuffer.get() & 0xFF) << 40 | (long)(byteBuffer.get() & 0xFF) << 48 | (long)byteBuffer.get() << 56;
    }
    
    @Override
    public long readVarLong(final boolean optimizePositive) throws KryoException {
        if (this.require(1) < 9) {
            return this.readVarLong_slow(optimizePositive);
        }
        int b = this.byteBuffer.get();
        long result = b & 0x7F;
        if ((b & 0x80) != 0x0) {
            final ByteBuffer byteBuffer = this.byteBuffer;
            b = byteBuffer.get();
            result |= (b & 0x7F) << 7;
            if ((b & 0x80) != 0x0) {
                b = byteBuffer.get();
                result |= (b & 0x7F) << 14;
                if ((b & 0x80) != 0x0) {
                    b = byteBuffer.get();
                    result |= (b & 0x7F) << 21;
                    if ((b & 0x80) != 0x0) {
                        b = byteBuffer.get();
                        result |= (long)(b & 0x7F) << 28;
                        if ((b & 0x80) != 0x0) {
                            b = byteBuffer.get();
                            result |= (long)(b & 0x7F) << 35;
                            if ((b & 0x80) != 0x0) {
                                b = byteBuffer.get();
                                result |= (long)(b & 0x7F) << 42;
                                if ((b & 0x80) != 0x0) {
                                    b = byteBuffer.get();
                                    result |= (long)(b & 0x7F) << 49;
                                    if ((b & 0x80) != 0x0) {
                                        b = byteBuffer.get();
                                        result |= (long)b << 56;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        this.position = this.getBufferPosition(this.byteBuffer);
        return optimizePositive ? result : (result >>> 1 ^ -(result & 0x1L));
    }
    
    private long readVarLong_slow(final boolean optimizePositive) {
        ++this.position;
        int b = this.byteBuffer.get();
        long result = b & 0x7F;
        if ((b & 0x80) != 0x0) {
            if (this.position == this.limit) {
                this.require(1);
            }
            final ByteBuffer byteBuffer = this.byteBuffer;
            ++this.position;
            b = byteBuffer.get();
            result |= (b & 0x7F) << 7;
            if ((b & 0x80) != 0x0) {
                if (this.position == this.limit) {
                    this.require(1);
                }
                ++this.position;
                b = byteBuffer.get();
                result |= (b & 0x7F) << 14;
                if ((b & 0x80) != 0x0) {
                    if (this.position == this.limit) {
                        this.require(1);
                    }
                    ++this.position;
                    b = byteBuffer.get();
                    result |= (b & 0x7F) << 21;
                    if ((b & 0x80) != 0x0) {
                        if (this.position == this.limit) {
                            this.require(1);
                        }
                        ++this.position;
                        b = byteBuffer.get();
                        result |= (long)(b & 0x7F) << 28;
                        if ((b & 0x80) != 0x0) {
                            if (this.position == this.limit) {
                                this.require(1);
                            }
                            ++this.position;
                            b = byteBuffer.get();
                            result |= (long)(b & 0x7F) << 35;
                            if ((b & 0x80) != 0x0) {
                                if (this.position == this.limit) {
                                    this.require(1);
                                }
                                ++this.position;
                                b = byteBuffer.get();
                                result |= (long)(b & 0x7F) << 42;
                                if ((b & 0x80) != 0x0) {
                                    if (this.position == this.limit) {
                                        this.require(1);
                                    }
                                    ++this.position;
                                    b = byteBuffer.get();
                                    result |= (long)(b & 0x7F) << 49;
                                    if ((b & 0x80) != 0x0) {
                                        if (this.position == this.limit) {
                                            this.require(1);
                                        }
                                        ++this.position;
                                        b = byteBuffer.get();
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
    
    @Override
    public boolean canReadVarLong() throws KryoException {
        if (this.limit - this.position >= 9) {
            return true;
        }
        if (this.optional(5) <= 0) {
            return false;
        }
        int p = this.position;
        final int limit = this.limit;
        final ByteBuffer byteBuffer = this.byteBuffer;
        return (byteBuffer.get(p++) & 0x80) == 0x0 || (p != limit && ((byteBuffer.get(p++) & 0x80) == 0x0 || (p != limit && ((byteBuffer.get(p++) & 0x80) == 0x0 || (p != limit && ((byteBuffer.get(p++) & 0x80) == 0x0 || (p != limit && ((byteBuffer.get(p++) & 0x80) == 0x0 || (p != limit && ((byteBuffer.get(p++) & 0x80) == 0x0 || (p != limit && ((byteBuffer.get(p++) & 0x80) == 0x0 || (p != limit && ((byteBuffer.get(p++) & 0x80) == 0x0 || p != limit))))))))))))));
    }
    
    @Override
    public float readFloat() throws KryoException {
        this.require(4);
        final ByteBuffer byteBuffer = this.byteBuffer;
        final int p = this.position;
        this.position = p + 4;
        return Float.intBitsToFloat((byteBuffer.get() & 0xFF) | (byteBuffer.get() & 0xFF) << 8 | (byteBuffer.get() & 0xFF) << 16 | (byteBuffer.get() & 0xFF) << 24);
    }
    
    @Override
    public double readDouble() throws KryoException {
        this.require(8);
        final ByteBuffer byteBuffer = this.byteBuffer;
        final int p = this.position;
        this.position = p + 8;
        return Double.longBitsToDouble((long)((byteBuffer.get() & 0xFF) | (byteBuffer.get() & 0xFF) << 8 | (byteBuffer.get() & 0xFF) << 16) | (long)(byteBuffer.get() & 0xFF) << 24 | (long)(byteBuffer.get() & 0xFF) << 32 | (long)(byteBuffer.get() & 0xFF) << 40 | (long)(byteBuffer.get() & 0xFF) << 48 | (long)byteBuffer.get() << 56);
    }
    
    @Override
    public boolean readBoolean() throws KryoException {
        if (this.position == this.limit) {
            this.require(1);
        }
        ++this.position;
        return this.byteBuffer.get() == 1;
    }
    
    @Override
    public short readShort() throws KryoException {
        this.require(2);
        this.position += 2;
        return (short)((this.byteBuffer.get() & 0xFF) | (this.byteBuffer.get() & 0xFF) << 8);
    }
    
    @Override
    public int readShortUnsigned() throws KryoException {
        this.require(2);
        this.position += 2;
        return (this.byteBuffer.get() & 0xFF) | (this.byteBuffer.get() & 0xFF) << 8;
    }
    
    @Override
    public char readChar() throws KryoException {
        this.require(2);
        this.position += 2;
        return (char)((this.byteBuffer.get() & 0xFF) | (this.byteBuffer.get() & 0xFF) << 8);
    }
    
    @Override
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
    
    @Override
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
                return new StringBuilder("");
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
        final char[] chars = this.chars;
        final ByteBuffer byteBuffer = this.byteBuffer;
        int charIndex = 0;
        int b;
        for (int count = Math.min(this.require(1), charCount); charIndex < count; chars[charIndex++] = (char)b) {
            b = byteBuffer.get();
            if (b < 0) {
                break;
            }
        }
        this.position += charIndex;
        if (charIndex < charCount) {
            this.setBufferPosition(byteBuffer, this.position);
            this.readUtf8Chars_slow(charCount, charIndex);
        }
    }
    
    private void readUtf8Chars_slow(final int charCount, int charIndex) {
        final ByteBuffer byteBuffer = this.byteBuffer;
        final char[] chars = this.chars;
        while (charIndex < charCount) {
            if (this.position == this.limit) {
                this.require(1);
            }
            ++this.position;
            final int b = byteBuffer.get() & 0xFF;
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
                    ++this.position;
                    chars[charIndex] = (char)((b & 0x1F) << 6 | (byteBuffer.get() & 0x3F));
                    break;
                }
                case 14: {
                    this.require(2);
                    this.position += 2;
                    final int b2 = byteBuffer.get();
                    final int b3 = byteBuffer.get();
                    chars[charIndex] = (char)((b & 0xF) << 12 | (b2 & 0x3F) << 6 | (b3 & 0x3F));
                    break;
                }
            }
            ++charIndex;
        }
    }
    
    private String readAsciiString() {
        final char[] chars = this.chars;
        final ByteBuffer byteBuffer = this.byteBuffer;
        int charCount = 0;
        for (int n = Math.min(chars.length, this.limit - this.position); charCount < n; ++charCount) {
            final int b = byteBuffer.get();
            if ((b & 0x80) == 0x80) {
                this.position = this.getBufferPosition(byteBuffer);
                chars[charCount] = (char)(b & 0x7F);
                return new String(chars, 0, charCount + 1);
            }
            chars[charCount] = (char)b;
        }
        this.position = this.getBufferPosition(byteBuffer);
        return this.readAscii_slow(charCount);
    }
    
    private String readAscii_slow(int charCount) {
        char[] chars = this.chars;
        final ByteBuffer byteBuffer = this.byteBuffer;
        int b;
        while (true) {
            if (this.position == this.limit) {
                this.require(1);
            }
            ++this.position;
            b = byteBuffer.get();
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
    
    @Override
    public int[] readInts(final int length) throws KryoException {
        final int[] array = new int[length];
        if (this.optional(length << 2) == length << 2) {
            final ByteBuffer byteBuffer = this.byteBuffer;
            for (int i = 0; i < length; ++i) {
                array[i] = ((byteBuffer.get() & 0xFF) | (byteBuffer.get() & 0xFF) << 8 | (byteBuffer.get() & 0xFF) << 16 | (byteBuffer.get() & 0xFF) << 24);
            }
            this.position = this.getBufferPosition(byteBuffer);
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readInt();
            }
        }
        return array;
    }
    
    @Override
    public long[] readLongs(final int length) throws KryoException {
        final long[] array = new long[length];
        if (this.optional(length << 3) == length << 3) {
            final ByteBuffer byteBuffer = this.byteBuffer;
            for (int i = 0; i < length; ++i) {
                array[i] = ((long)((byteBuffer.get() & 0xFF) | (byteBuffer.get() & 0xFF) << 8 | (byteBuffer.get() & 0xFF) << 16) | (long)(byteBuffer.get() & 0xFF) << 24 | (long)(byteBuffer.get() & 0xFF) << 32 | (long)(byteBuffer.get() & 0xFF) << 40 | (long)(byteBuffer.get() & 0xFF) << 48 | (long)byteBuffer.get() << 56);
            }
            this.position = this.getBufferPosition(byteBuffer);
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readLong();
            }
        }
        return array;
    }
    
    @Override
    public float[] readFloats(final int length) throws KryoException {
        final float[] array = new float[length];
        if (this.optional(length << 2) == length << 2) {
            final ByteBuffer byteBuffer = this.byteBuffer;
            for (int i = 0; i < length; ++i) {
                array[i] = Float.intBitsToFloat((byteBuffer.get() & 0xFF) | (byteBuffer.get() & 0xFF) << 8 | (byteBuffer.get() & 0xFF) << 16 | (byteBuffer.get() & 0xFF) << 24);
            }
            this.position = this.getBufferPosition(byteBuffer);
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readFloat();
            }
        }
        return array;
    }
    
    @Override
    public double[] readDoubles(final int length) throws KryoException {
        final double[] array = new double[length];
        if (this.optional(length << 3) == length << 3) {
            final ByteBuffer byteBuffer = this.byteBuffer;
            for (int i = 0; i < length; ++i) {
                array[i] = Double.longBitsToDouble((long)((byteBuffer.get() & 0xFF) | (byteBuffer.get() & 0xFF) << 8 | (byteBuffer.get() & 0xFF) << 16) | (long)(byteBuffer.get() & 0xFF) << 24 | (long)(byteBuffer.get() & 0xFF) << 32 | (long)(byteBuffer.get() & 0xFF) << 40 | (long)(byteBuffer.get() & 0xFF) << 48 | (long)byteBuffer.get() << 56);
            }
            this.position = this.getBufferPosition(byteBuffer);
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readDouble();
            }
        }
        return array;
    }
    
    @Override
    public short[] readShorts(final int length) throws KryoException {
        final short[] array = new short[length];
        if (this.optional(length << 1) == length << 1) {
            final ByteBuffer byteBuffer = this.byteBuffer;
            for (int i = 0; i < length; ++i) {
                array[i] = (short)((byteBuffer.get() & 0xFF) | (byteBuffer.get() & 0xFF) << 8);
            }
            this.position = this.getBufferPosition(byteBuffer);
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readShort();
            }
        }
        return array;
    }
    
    @Override
    public char[] readChars(final int length) throws KryoException {
        final char[] array = new char[length];
        if (this.optional(length << 1) == length << 1) {
            final ByteBuffer byteBuffer = this.byteBuffer;
            for (int i = 0; i < length; ++i) {
                array[i] = (char)((byteBuffer.get() & 0xFF) | (byteBuffer.get() & 0xFF) << 8);
            }
            this.position = this.getBufferPosition(byteBuffer);
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readChar();
            }
        }
        return array;
    }
    
    @Override
    public boolean[] readBooleans(final int length) throws KryoException {
        final boolean[] array = new boolean[length];
        if (this.optional(length) == length) {
            final ByteBuffer byteBuffer = this.byteBuffer;
            for (int i = 0; i < length; ++i) {
                array[i] = (byteBuffer.get() != 0);
            }
            this.position = this.getBufferPosition(byteBuffer);
        }
        else {
            for (int j = 0; j < length; ++j) {
                array[j] = this.readBoolean();
            }
        }
        return array;
    }
    
    static {
        nativeOrder = ByteOrder.nativeOrder();
    }
}
