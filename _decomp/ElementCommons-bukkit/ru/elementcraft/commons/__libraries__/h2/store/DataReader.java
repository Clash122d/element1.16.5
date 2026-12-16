// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

public class DataReader extends Reader
{
    private final InputStream in;
    
    public DataReader(final InputStream in) {
        this.in = in;
    }
    
    public byte readByte() throws IOException {
        final int read = this.in.read();
        if (read < 0) {
            throw new FastEOFException();
        }
        return (byte)read;
    }
    
    public int readVarInt() throws IOException {
        final byte byte1 = this.readByte();
        if (byte1 >= 0) {
            return byte1;
        }
        final int n = byte1 & 0x7F;
        final byte byte2 = this.readByte();
        if (byte2 >= 0) {
            return n | byte2 << 7;
        }
        final int n2 = n | (byte2 & 0x7F) << 7;
        final byte byte3 = this.readByte();
        if (byte3 >= 0) {
            return n2 | byte3 << 14;
        }
        final int n3 = n2 | (byte3 & 0x7F) << 14;
        final byte byte4 = this.readByte();
        if (byte4 >= 0) {
            return n3 | byte4 << 21;
        }
        return n3 | (byte4 & 0x7F) << 21 | this.readByte() << 28;
    }
    
    private char readChar() throws IOException {
        final int n = this.readByte() & 0xFF;
        if (n < 128) {
            return (char)n;
        }
        if (n >= 224) {
            return (char)(((n & 0xF) << 12) + ((this.readByte() & 0x3F) << 6) + (this.readByte() & 0x3F));
        }
        return (char)(((n & 0x1F) << 6) + (this.readByte() & 0x3F));
    }
    
    @Override
    public void close() throws IOException {
    }
    
    @Override
    public int read(final char[] array, final int n, final int n2) throws IOException {
        if (n2 == 0) {
            return 0;
        }
        int i = 0;
        try {
            while (i < n2) {
                array[n + i] = this.readChar();
                ++i;
            }
            return n2;
        }
        catch (final EOFException ex) {
            if (i == 0) {
                return -1;
            }
            return i;
        }
    }
    
    static class FastEOFException extends EOFException
    {
        private static final long serialVersionUID = 1L;
        
        @Override
        public synchronized Throwable fillInStackTrace() {
            return null;
        }
    }
}
