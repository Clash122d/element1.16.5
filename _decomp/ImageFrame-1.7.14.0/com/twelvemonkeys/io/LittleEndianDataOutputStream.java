// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.UTFDataFormatException;
import java.io.IOException;
import com.twelvemonkeys.lang.Validate;
import java.io.OutputStream;
import java.io.DataOutput;
import java.io.FilterOutputStream;

public class LittleEndianDataOutputStream extends FilterOutputStream implements DataOutput
{
    protected int bytesWritten;
    
    public LittleEndianDataOutputStream(final OutputStream outputStream) {
        super(Validate.notNull(outputStream, "stream"));
    }
    
    @Override
    public synchronized void write(final int n) throws IOException {
        this.out.write(n);
        ++this.bytesWritten;
    }
    
    @Override
    public synchronized void write(final byte[] b, final int off, final int len) throws IOException {
        this.out.write(b, off, len);
        this.bytesWritten += len;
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
    public void writeByte(final int n) throws IOException {
        this.out.write(n);
        ++this.bytesWritten;
    }
    
    @Override
    public void writeShort(final int n) throws IOException {
        this.out.write(n & 0xFF);
        this.out.write(n >>> 8 & 0xFF);
        this.bytesWritten += 2;
    }
    
    @Override
    public void writeChar(final int n) throws IOException {
        this.out.write(n & 0xFF);
        this.out.write(n >>> 8 & 0xFF);
        this.bytesWritten += 2;
    }
    
    @Override
    public void writeInt(final int n) throws IOException {
        this.out.write(n & 0xFF);
        this.out.write(n >>> 8 & 0xFF);
        this.out.write(n >>> 16 & 0xFF);
        this.out.write(n >>> 24 & 0xFF);
        this.bytesWritten += 4;
    }
    
    @Override
    public void writeLong(final long n) throws IOException {
        this.out.write((int)n & 0xFF);
        this.out.write((int)(n >>> 8) & 0xFF);
        this.out.write((int)(n >>> 16) & 0xFF);
        this.out.write((int)(n >>> 24) & 0xFF);
        this.out.write((int)(n >>> 32) & 0xFF);
        this.out.write((int)(n >>> 40) & 0xFF);
        this.out.write((int)(n >>> 48) & 0xFF);
        this.out.write((int)(n >>> 56) & 0xFF);
        this.bytesWritten += 8;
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
        final int length = s.length();
        for (int i = 0; i < length; ++i) {
            this.out.write((byte)s.charAt(i));
        }
        this.bytesWritten += length;
    }
    
    @Override
    public void writeChars(final String s) throws IOException {
        final int length = s.length();
        for (int i = 0; i < length; ++i) {
            final char char1 = s.charAt(i);
            this.out.write(char1 & '\u00ff');
            this.out.write(char1 >>> 8 & 0xFF);
        }
        this.bytesWritten += length * 2;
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
        this.out.write(n >>> 8 & 0xFF);
        this.out.write(n & 0xFF);
        for (int j = 0; j < length; ++j) {
            final char char2 = s.charAt(j);
            if (char2 >= '\u0001' && char2 <= '\u007f') {
                this.out.write(char2);
            }
            else if (char2 > '\u07ff') {
                this.out.write(0xE0 | (char2 >> 12 & 0xF));
                this.out.write(0x80 | (char2 >> 6 & 0x3F));
                this.out.write(0x80 | (char2 & '?'));
                this.bytesWritten += 2;
            }
            else {
                this.out.write(0xC0 | (char2 >> 6 & 0x1F));
                this.out.write(0x80 | (char2 & '?'));
                ++this.bytesWritten;
            }
        }
        this.bytesWritten += length + 2;
    }
    
    public int size() {
        return this.bytesWritten;
    }
}
