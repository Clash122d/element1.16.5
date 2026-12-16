// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.util;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.DataInput;
import java.io.InputStream;

public abstract class SeekableStream extends InputStream implements DataInput
{
    protected long markPos;
    private byte[] ruileBuf;
    
    public SeekableStream() {
        this.markPos = -1L;
        this.ruileBuf = new byte[4];
    }
    
    public static SeekableStream wrapInputStream(final InputStream is, final boolean canSeekBackwards) {
        SeekableStream stream = null;
        if (canSeekBackwards) {
            try {
                stream = new FileCacheSeekableStream(is);
            }
            catch (final Exception e) {
                stream = new MemoryCacheSeekableStream(is);
            }
        }
        else {
            stream = new ForwardSeekableStream(is);
        }
        return stream;
    }
    
    @Override
    public abstract int read() throws IOException;
    
    @Override
    public abstract int read(final byte[] p0, final int p1, final int p2) throws IOException;
    
    @Override
    public synchronized void mark(final int readLimit) {
        try {
            this.markPos = this.getFilePointer();
        }
        catch (final IOException e) {
            this.markPos = -1L;
        }
    }
    
    @Override
    public synchronized void reset() throws IOException {
        if (this.markPos != -1L) {
            this.seek(this.markPos);
        }
    }
    
    @Override
    public boolean markSupported() {
        return this.canSeekBackwards();
    }
    
    public boolean canSeekBackwards() {
        return false;
    }
    
    public abstract long getFilePointer() throws IOException;
    
    public abstract void seek(final long p0) throws IOException;
    
    @Override
    public final void readFully(final byte[] b) throws IOException {
        this.readFully(b, 0, b.length);
    }
    
    @Override
    public final void readFully(final byte[] b, final int off, final int len) throws IOException {
        int n = 0;
        do {
            final int count = this.read(b, off + n, len - n);
            if (count < 0) {
                throw new EOFException();
            }
            n += count;
        } while (n < len);
    }
    
    @Override
    public int skipBytes(final int n) throws IOException {
        if (n <= 0) {
            return 0;
        }
        return (int)this.skip(n);
    }
    
    @Override
    public final boolean readBoolean() throws IOException {
        final int ch = this.read();
        if (ch < 0) {
            throw new EOFException();
        }
        return ch != 0;
    }
    
    @Override
    public final byte readByte() throws IOException {
        final int ch = this.read();
        if (ch < 0) {
            throw new EOFException();
        }
        return (byte)ch;
    }
    
    @Override
    public final int readUnsignedByte() throws IOException {
        final int ch = this.read();
        if (ch < 0) {
            throw new EOFException();
        }
        return ch;
    }
    
    @Override
    public final short readShort() throws IOException {
        final int ch1 = this.read();
        final int ch2 = this.read();
        if ((ch1 | ch2) < 0) {
            throw new EOFException();
        }
        return (short)((ch1 << 8) + (ch2 << 0));
    }
    
    public final short readShortLE() throws IOException {
        final int ch1 = this.read();
        final int ch2 = this.read();
        if ((ch1 | ch2) < 0) {
            throw new EOFException();
        }
        return (short)((ch2 << 8) + (ch1 << 0));
    }
    
    @Override
    public final int readUnsignedShort() throws IOException {
        final int ch1 = this.read();
        final int ch2 = this.read();
        if ((ch1 | ch2) < 0) {
            throw new EOFException();
        }
        return (ch1 << 8) + (ch2 << 0);
    }
    
    public final int readUnsignedShortLE() throws IOException {
        final int ch1 = this.read();
        final int ch2 = this.read();
        if ((ch1 | ch2) < 0) {
            throw new EOFException();
        }
        return (ch2 << 8) + (ch1 << 0);
    }
    
    @Override
    public final char readChar() throws IOException {
        final int ch1 = this.read();
        final int ch2 = this.read();
        if ((ch1 | ch2) < 0) {
            throw new EOFException();
        }
        return (char)((ch1 << 8) + (ch2 << 0));
    }
    
    public final char readCharLE() throws IOException {
        final int ch1 = this.read();
        final int ch2 = this.read();
        if ((ch1 | ch2) < 0) {
            throw new EOFException();
        }
        return (char)((ch2 << 8) + (ch1 << 0));
    }
    
    @Override
    public final int readInt() throws IOException {
        final int ch1 = this.read();
        final int ch2 = this.read();
        final int ch3 = this.read();
        final int ch4 = this.read();
        if ((ch1 | ch2 | ch3 | ch4) < 0) {
            throw new EOFException();
        }
        return (ch1 << 24) + (ch2 << 16) + (ch3 << 8) + (ch4 << 0);
    }
    
    public final int readIntLE() throws IOException {
        final int ch1 = this.read();
        final int ch2 = this.read();
        final int ch3 = this.read();
        final int ch4 = this.read();
        if ((ch1 | ch2 | ch3 | ch4) < 0) {
            throw new EOFException();
        }
        return (ch4 << 24) + (ch3 << 16) + (ch2 << 8) + (ch1 << 0);
    }
    
    public final long readUnsignedInt() throws IOException {
        final long ch1 = this.read();
        final long ch2 = this.read();
        final long ch3 = this.read();
        final long ch4 = this.read();
        if ((ch1 | ch2 | ch3 | ch4) < 0L) {
            throw new EOFException();
        }
        return (ch1 << 24) + (ch2 << 16) + (ch3 << 8) + (ch4 << 0);
    }
    
    public final long readUnsignedIntLE() throws IOException {
        this.readFully(this.ruileBuf);
        final long ch1 = this.ruileBuf[0] & 0xFF;
        final long ch2 = this.ruileBuf[1] & 0xFF;
        final long ch3 = this.ruileBuf[2] & 0xFF;
        final long ch4 = this.ruileBuf[3] & 0xFF;
        return (ch4 << 24) + (ch3 << 16) + (ch2 << 8) + (ch1 << 0);
    }
    
    @Override
    public final long readLong() throws IOException {
        return ((long)this.readInt() << 32) + ((long)this.readInt() & 0xFFFFFFFFL);
    }
    
    public final long readLongLE() throws IOException {
        final int i1 = this.readIntLE();
        final int i2 = this.readIntLE();
        return ((long)i2 << 32) + ((long)i1 & 0xFFFFFFFFL);
    }
    
    @Override
    public final float readFloat() throws IOException {
        return Float.intBitsToFloat(this.readInt());
    }
    
    public final float readFloatLE() throws IOException {
        return Float.intBitsToFloat(this.readIntLE());
    }
    
    @Override
    public final double readDouble() throws IOException {
        return Double.longBitsToDouble(this.readLong());
    }
    
    public final double readDoubleLE() throws IOException {
        return Double.longBitsToDouble(this.readLongLE());
    }
    
    @Override
    public final String readLine() throws IOException {
        final StringBuffer input = new StringBuffer();
        int c = -1;
        boolean eol = false;
        while (!eol) {
            c = this.read();
            switch (c) {
                case -1:
                case 10: {
                    eol = true;
                    continue;
                }
                case 13: {
                    eol = true;
                    final long cur = this.getFilePointer();
                    if (this.read() != 10) {
                        this.seek(cur);
                        continue;
                    }
                    continue;
                }
                default: {
                    input.append((char)c);
                    continue;
                }
            }
        }
        if (c == -1 && input.length() == 0) {
            return null;
        }
        return input.toString();
    }
    
    @Override
    public final String readUTF() throws IOException {
        return DataInputStream.readUTF(this);
    }
    
    @Override
    protected void finalize() throws Throwable {
        super.finalize();
        this.close();
    }
}
