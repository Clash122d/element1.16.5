// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl;

import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.io.EOFException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableByte;
import java.io.InputStream;

public class CompressInputStream extends InputStream
{
    private final InputStream in;
    private final MutableByte sequence;
    private final byte[] header;
    private int end;
    private int pos;
    private volatile byte[] buf;
    
    public CompressInputStream(final InputStream in, final MutableByte compressionSequence) {
        this.header = new byte[7];
        this.in = in;
        this.sequence = compressionSequence;
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        if (len == 0) {
            return 0;
        }
        int totalReads = 0;
        do {
            if (this.end - this.pos <= 0) {
                this.retrieveBuffer();
            }
            final int copyLength = Math.min(len - totalReads, this.end - this.pos);
            System.arraycopy(this.buf, this.pos, b, off + totalReads, copyLength);
            this.pos += copyLength;
            totalReads += copyLength;
        } while (totalReads < len && super.available() > 0);
        return totalReads;
    }
    
    private void retrieveBuffer() throws IOException {
        int remaining = 7;
        int readOffset = 0;
        do {
            final int count = this.in.read(this.header, readOffset, remaining);
            if (count < 0) {
                throw new EOFException("unexpected end of stream, read " + readOffset + " bytes from 7 (socket was closed by server)");
            }
            remaining -= count;
            readOffset += count;
        } while (remaining > 0);
        final int compressedPacketLength = (this.header[0] & 0xFF) + ((this.header[1] & 0xFF) << 8) + ((this.header[2] & 0xFF) << 16);
        this.sequence.set(this.header[3]);
        final int packetLength = (this.header[4] & 0xFF) + ((this.header[5] & 0xFF) << 8) + ((this.header[6] & 0xFF) << 16);
        final boolean compressed = packetLength != 0;
        remaining = compressedPacketLength;
        final byte[] intermediaryBuf = new byte[remaining];
        readOffset = 0;
        do {
            final int count2 = this.in.read(intermediaryBuf, readOffset, remaining);
            if (count2 < 0) {
                throw new EOFException("unexpected end of stream, read " + ((compressed ? compressedPacketLength : packetLength) - remaining) + " bytes from " + (compressed ? compressedPacketLength : packetLength) + " (socket was closed by server)");
            }
            remaining -= count2;
            readOffset += count2;
        } while (remaining > 0);
        if (compressed) {
            this.buf = new byte[packetLength];
            final Inflater inflater = new Inflater();
            inflater.setInput(intermediaryBuf);
            try {
                final int actualUncompressBytes = inflater.inflate(this.buf);
                if (actualUncompressBytes != packetLength) {
                    throw new IOException("Invalid exception length after decompression " + actualUncompressBytes + ",expected " + packetLength);
                }
            }
            catch (final DataFormatException dfe) {
                throw new IOException(dfe);
            }
            inflater.end();
            this.end = packetLength;
        }
        else {
            this.buf = intermediaryBuf;
            this.end = compressedPacketLength;
        }
        this.pos = 0;
    }
    
    @Override
    public long skip(final long n) throws IOException {
        return this.read(new byte[(int)n], 0, (int)n);
    }
    
    @Override
    public int available() throws IOException {
        return this.in.available();
    }
    
    @Override
    public void close() throws IOException {
        this.in.close();
    }
    
    @Override
    public void mark(final int readlimit) {
        this.in.mark(readlimit);
    }
    
    @Override
    public void reset() throws IOException {
        this.in.reset();
    }
    
    @Override
    public boolean markSupported() {
        return this.in.markSupported();
    }
    
    @Override
    public int read() throws IOException {
        throw new IOException("NOT IMPLEMENTED !");
    }
}
