// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.impl;

import java.io.IOException;
import java.util.zip.DeflaterOutputStream;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableByte;
import java.io.OutputStream;

public class CompressOutputStream extends OutputStream
{
    private static final int MIN_COMPRESSION_SIZE = 1536;
    private final OutputStream out;
    private final MutableByte sequence;
    private final byte[] header;
    private byte[] longPacketBuffer;
    
    public CompressOutputStream(final OutputStream out, final MutableByte compressionSequence) {
        this.header = new byte[7];
        this.longPacketBuffer = null;
        this.out = out;
        this.sequence = compressionSequence;
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        if (len + ((this.longPacketBuffer != null) ? this.longPacketBuffer.length : 0) < 1536) {
            if (this.longPacketBuffer != null) {
                this.header[0] = (byte)(len + this.longPacketBuffer.length);
                this.header[1] = (byte)(len + this.longPacketBuffer.length >>> 8);
                this.header[2] = 0;
                this.header[3] = this.sequence.incrementAndGet();
                this.header[4] = 0;
                this.header[5] = 0;
                this.header[6] = 0;
                this.out.write(this.header, 0, 7);
                this.out.write(this.longPacketBuffer, 0, this.longPacketBuffer.length);
                this.out.write(b, off, len);
                this.longPacketBuffer = null;
                return;
            }
            this.header[0] = (byte)len;
            this.header[1] = (byte)(len >>> 8);
            this.header[2] = 0;
            this.header[3] = this.sequence.incrementAndGet();
            this.header[4] = 0;
            this.header[5] = 0;
            this.header[6] = 0;
            this.out.write(this.header, 0, 7);
            this.out.write(b, off, len);
        }
        else {
            int sent = 0;
            try (final ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                try (final DeflaterOutputStream deflater = new DeflaterOutputStream(baos)) {
                    if (this.longPacketBuffer != null) {
                        deflater.write(this.longPacketBuffer, 0, this.longPacketBuffer.length);
                        sent = this.longPacketBuffer.length;
                        this.longPacketBuffer = null;
                    }
                    if (len + sent > 16777215) {
                        final int remaining = len + sent - 16777215;
                        System.arraycopy(b, off + 16777215 - sent, this.longPacketBuffer = new byte[remaining], 0, remaining);
                    }
                    final int bufLenSent = Math.min(16777215 - sent, len);
                    deflater.write(b, off, bufLenSent);
                    sent += bufLenSent;
                    deflater.finish();
                }
                final byte[] compressedBytes = baos.toByteArray();
                final int compressLen = compressedBytes.length;
                this.header[0] = (byte)compressLen;
                this.header[1] = (byte)(compressLen >>> 8);
                this.header[2] = (byte)(compressLen >>> 16);
                this.header[3] = this.sequence.incrementAndGet();
                this.header[4] = (byte)sent;
                this.header[5] = (byte)(sent >>> 8);
                this.header[6] = (byte)(sent >>> 16);
                this.out.write(this.header, 0, 7);
                this.out.write(compressedBytes, 0, compressLen);
                this.out.flush();
            }
        }
    }
    
    @Override
    public void flush() throws IOException {
        if (this.longPacketBuffer != null) {
            final byte[] b = this.longPacketBuffer;
            this.longPacketBuffer = null;
            this.write(b, 0, b.length);
        }
        this.out.flush();
        this.sequence.set((byte)(-1));
    }
    
    @Override
    public void close() throws IOException {
        this.out.close();
    }
    
    @Override
    public void write(final int b) throws IOException {
        throw new IOException("NOT EXPECTED !");
    }
}
