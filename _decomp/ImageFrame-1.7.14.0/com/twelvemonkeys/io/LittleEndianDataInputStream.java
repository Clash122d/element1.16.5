// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.DataInputStream;
import java.io.UTFDataFormatException;
import java.io.IOException;
import java.io.EOFException;
import com.twelvemonkeys.lang.Validate;
import java.io.InputStream;
import java.io.DataInput;
import java.io.FilterInputStream;

public class LittleEndianDataInputStream extends FilterInputStream implements DataInput
{
    public LittleEndianDataInputStream(final InputStream inputStream) {
        super(Validate.notNull(inputStream, "stream"));
    }
    
    @Override
    public boolean readBoolean() throws IOException {
        final int read = this.in.read();
        if (read < 0) {
            throw new EOFException();
        }
        return read != 0;
    }
    
    @Override
    public byte readByte() throws IOException {
        final int read = this.in.read();
        if (read < 0) {
            throw new EOFException();
        }
        return (byte)read;
    }
    
    @Override
    public int readUnsignedByte() throws IOException {
        final int read = this.in.read();
        if (read < 0) {
            throw new EOFException();
        }
        return read;
    }
    
    @Override
    public short readShort() throws IOException {
        final int read = this.in.read();
        final int read2 = this.in.read();
        if (read2 < 0) {
            throw new EOFException();
        }
        return (short)(read2 << 24 >>> 16 | read << 24 >>> 24);
    }
    
    @Override
    public int readUnsignedShort() throws IOException {
        final int read = this.in.read();
        final int read2 = this.in.read();
        if (read2 < 0) {
            throw new EOFException();
        }
        return (read2 << 8) + read;
    }
    
    @Override
    public char readChar() throws IOException {
        final int read = this.in.read();
        final int read2 = this.in.read();
        if (read2 < 0) {
            throw new EOFException();
        }
        return (char)(read2 << 24 >>> 16 | read << 24 >>> 24);
    }
    
    @Override
    public int readInt() throws IOException {
        final int read = this.in.read();
        final int read2 = this.in.read();
        final int read3 = this.in.read();
        final int read4 = this.in.read();
        if (read4 < 0) {
            throw new EOFException();
        }
        return read4 << 24 | read3 << 24 >>> 8 | read2 << 24 >>> 16 | read << 24 >>> 24;
    }
    
    @Override
    public long readLong() throws IOException {
        final long n = this.in.read();
        final long n2 = this.in.read();
        final long n3 = this.in.read();
        final long n4 = this.in.read();
        final long n5 = this.in.read();
        final long n6 = this.in.read();
        final long n7 = this.in.read();
        final long n8 = this.in.read();
        if (n8 < 0L) {
            throw new EOFException();
        }
        return n8 << 56 | n7 << 56 >>> 8 | n6 << 56 >>> 16 | n5 << 56 >>> 24 | n4 << 56 >>> 32 | n3 << 56 >>> 40 | n2 << 56 >>> 48 | n << 56 >>> 56;
    }
    
    @Override
    public String readUTF() throws IOException {
        final int read = this.in.read();
        final int read2 = this.in.read();
        if (read2 < 0) {
            throw new EOFException();
        }
        final int n = (read << 8) + read2;
        final char[] value = new char[n];
        int i = 0;
        int count = 0;
        while (i < n) {
            final int unsignedByte = this.readUnsignedByte();
            final int n2 = unsignedByte >> 4;
            if (n2 < 8) {
                ++i;
                value[count++] = (char)unsignedByte;
            }
            else if (n2 == 12 || n2 == 13) {
                i += 2;
                if (i > n) {
                    throw new UTFDataFormatException();
                }
                final int unsignedByte2 = this.readUnsignedByte();
                if ((unsignedByte2 & 0xC0) != 0x80) {
                    throw new UTFDataFormatException();
                }
                value[count++] = (char)((unsignedByte & 0x1F) << 6 | (unsignedByte2 & 0x3F));
            }
            else {
                if (n2 != 14) {
                    throw new UTFDataFormatException();
                }
                i += 3;
                if (i > n) {
                    throw new UTFDataFormatException();
                }
                final int unsignedByte3 = this.readUnsignedByte();
                final int unsignedByte4 = this.readUnsignedByte();
                if ((unsignedByte3 & 0xC0) != 0x80 || (unsignedByte4 & 0xC0) != 0x80) {
                    throw new UTFDataFormatException();
                }
                value[count++] = (char)((unsignedByte & 0xF) << 12 | (unsignedByte3 & 0x3F) << 6 | (unsignedByte4 & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
    
    @Override
    public final double readDouble() throws IOException {
        return Double.longBitsToDouble(this.readLong());
    }
    
    @Override
    public final float readFloat() throws IOException {
        return Float.intBitsToFloat(this.readInt());
    }
    
    @Override
    public final int skipBytes(final int n) throws IOException {
        int n2;
        int n3;
        for (n2 = 0; n2 < n && (n3 = (int)this.in.skip(n - n2)) > 0; n2 += n3) {}
        return n2;
    }
    
    @Override
    public final void readFully(final byte[] array) throws IOException {
        this.readFully(array, 0, array.length);
    }
    
    @Override
    public final void readFully(final byte[] b, final int n, final int n2) throws IOException {
        if (n2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        int read;
        for (int i = 0; i < n2; i += read) {
            read = this.in.read(b, n + i, n2 - i);
            if (read < 0) {
                throw new EOFException();
            }
        }
    }
    
    @Deprecated
    @Override
    public String readLine() throws IOException {
        return new DataInputStream(this.in).readLine();
    }
}
