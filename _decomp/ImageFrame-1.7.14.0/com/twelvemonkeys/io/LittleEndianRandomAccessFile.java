// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.UTFDataFormatException;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.nio.channels.FileChannel;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.io.DataOutput;
import java.io.DataInput;

public class LittleEndianRandomAccessFile implements DataInput, DataOutput
{
    private RandomAccessFile file;
    
    public LittleEndianRandomAccessFile(final String s, final String s2) throws FileNotFoundException {
        this(FileUtil.resolve(s), s2);
    }
    
    public LittleEndianRandomAccessFile(final File file, final String mode) throws FileNotFoundException {
        this.file = new RandomAccessFile(file, mode);
    }
    
    public void close() throws IOException {
        this.file.close();
    }
    
    public FileChannel getChannel() {
        return this.file.getChannel();
    }
    
    public FileDescriptor getFD() throws IOException {
        return this.file.getFD();
    }
    
    public long getFilePointer() throws IOException {
        return this.file.getFilePointer();
    }
    
    public long length() throws IOException {
        return this.file.length();
    }
    
    public int read() throws IOException {
        return this.file.read();
    }
    
    public int read(final byte[] b) throws IOException {
        return this.file.read(b);
    }
    
    public int read(final byte[] b, final int off, final int len) throws IOException {
        return this.file.read(b, off, len);
    }
    
    @Override
    public void readFully(final byte[] b) throws IOException {
        this.file.readFully(b);
    }
    
    @Override
    public void readFully(final byte[] b, final int off, final int len) throws IOException {
        this.file.readFully(b, off, len);
    }
    
    @Override
    public String readLine() throws IOException {
        return this.file.readLine();
    }
    
    @Override
    public boolean readBoolean() throws IOException {
        final int read = this.file.read();
        if (read < 0) {
            throw new EOFException();
        }
        return read != 0;
    }
    
    @Override
    public byte readByte() throws IOException {
        final int read = this.file.read();
        if (read < 0) {
            throw new EOFException();
        }
        return (byte)read;
    }
    
    @Override
    public int readUnsignedByte() throws IOException {
        final int read = this.file.read();
        if (read < 0) {
            throw new EOFException();
        }
        return read;
    }
    
    @Override
    public short readShort() throws IOException {
        final int read = this.file.read();
        final int read2 = this.file.read();
        if (read2 < 0) {
            throw new EOFException();
        }
        return (short)((read2 << 24 >>> 16) + (read << 24) >>> 24);
    }
    
    @Override
    public int readUnsignedShort() throws IOException {
        final int read = this.file.read();
        final int read2 = this.file.read();
        if (read2 < 0) {
            throw new EOFException();
        }
        return (read2 << 8) + read;
    }
    
    @Override
    public char readChar() throws IOException {
        final int read = this.file.read();
        final int read2 = this.file.read();
        if (read2 < 0) {
            throw new EOFException();
        }
        return (char)((read2 << 24 >>> 16) + (read << 24 >>> 24));
    }
    
    @Override
    public int readInt() throws IOException {
        final int read = this.file.read();
        final int read2 = this.file.read();
        final int read3 = this.file.read();
        final int read4 = this.file.read();
        if (read4 < 0) {
            throw new EOFException();
        }
        return (read4 << 24) + (read3 << 24 >>> 8) + (read2 << 24 >>> 16) + (read << 24 >>> 24);
    }
    
    @Override
    public long readLong() throws IOException {
        final long n = this.file.read();
        final long n2 = this.file.read();
        final long n3 = this.file.read();
        final long n4 = this.file.read();
        final long n5 = this.file.read();
        final long n6 = this.file.read();
        final long n7 = this.file.read();
        final long n8 = this.file.read();
        if (n8 < 0L) {
            throw new EOFException();
        }
        return (n8 << 56) + (n7 << 56 >>> 8) + (n6 << 56 >>> 16) + (n5 << 56 >>> 24) + (n4 << 56 >>> 32) + (n3 << 56 >>> 40) + (n2 << 56 >>> 48) + (n << 56 >>> 56);
    }
    
    @Override
    public String readUTF() throws IOException {
        final int read = this.file.read();
        final int read2 = this.file.read();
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
    
    public void seek(final long pos) throws IOException {
        this.file.seek(pos);
    }
    
    public void setLength(final long length) throws IOException {
        this.file.setLength(length);
    }
    
    @Override
    public int skipBytes(final int n) throws IOException {
        return this.file.skipBytes(n);
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.file.write(b);
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        this.file.write(b, off, len);
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.file.write(b);
    }
    
    @Override
    public void writeBoolean(final boolean b) throws IOException {
        if (b) {
            this.write(1);
        }
        else {
            this.write(0);
        }
    }
    
    @Override
    public void writeByte(final int b) throws IOException {
        this.file.write(b);
    }
    
    @Override
    public void writeShort(final int n) throws IOException {
        this.file.write(n & 0xFF);
        this.file.write(n >>> 8 & 0xFF);
    }
    
    @Override
    public void writeChar(final int n) throws IOException {
        this.file.write(n & 0xFF);
        this.file.write(n >>> 8 & 0xFF);
    }
    
    @Override
    public void writeInt(final int n) throws IOException {
        this.file.write(n & 0xFF);
        this.file.write(n >>> 8 & 0xFF);
        this.file.write(n >>> 16 & 0xFF);
        this.file.write(n >>> 24 & 0xFF);
    }
    
    @Override
    public void writeLong(final long n) throws IOException {
        this.file.write((int)n & 0xFF);
        this.file.write((int)(n >>> 8) & 0xFF);
        this.file.write((int)(n >>> 16) & 0xFF);
        this.file.write((int)(n >>> 24) & 0xFF);
        this.file.write((int)(n >>> 32) & 0xFF);
        this.file.write((int)(n >>> 40) & 0xFF);
        this.file.write((int)(n >>> 48) & 0xFF);
        this.file.write((int)(n >>> 56) & 0xFF);
    }
    
    @Override
    public final void writeFloat(final float value) throws IOException {
        this.writeInt(Float.floatToIntBits(value));
    }
    
    @Override
    public final void writeDouble(final double value) throws IOException {
        this.writeLong(Double.doubleToLongBits(value));
    }
    
    @Override
    public void writeBytes(final String s) throws IOException {
        for (int length = s.length(), i = 0; i < length; ++i) {
            this.file.write((byte)s.charAt(i));
        }
    }
    
    @Override
    public void writeChars(final String s) throws IOException {
        for (int length = s.length(), i = 0; i < length; ++i) {
            final char char1 = s.charAt(i);
            this.file.write(char1 & '\u00ff');
            this.file.write(char1 >>> 8 & 0xFF);
        }
    }
    
    @Override
    public void writeUTF(final String s) throws IOException {
        final int length = s.length();
        int n = 0;
        for (int i = 0; i < length; ++i) {
            final char char1 = s.charAt(i);
            if (char1 >= '\u0001' && char1 <= '\u007f') {
                ++n;
            }
            else if (char1 > '\u07ff') {
                n += 3;
            }
            else {
                n += 2;
            }
        }
        if (n > 65535) {
            throw new UTFDataFormatException();
        }
        this.file.write(n >>> 8 & 0xFF);
        this.file.write(n & 0xFF);
        for (int j = 0; j < length; ++j) {
            final char char2 = s.charAt(j);
            if (char2 >= '\u0001' && char2 <= '\u007f') {
                this.file.write(char2);
            }
            else if (char2 > '\u07ff') {
                this.file.write(0xE0 | (char2 >> 12 & 0xF));
                this.file.write(0x80 | (char2 >> 6 & 0x3F));
                this.file.write(0x80 | (char2 & '?'));
            }
            else {
                this.file.write(0xC0 | (char2 >> 6 & 0x1F));
                this.file.write(0x80 | (char2 & '?'));
            }
        }
    }
}
