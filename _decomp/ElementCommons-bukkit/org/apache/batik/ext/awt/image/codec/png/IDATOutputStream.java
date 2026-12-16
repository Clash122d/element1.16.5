// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.png;

import java.io.IOException;
import java.io.OutputStream;
import java.io.FilterOutputStream;

class IDATOutputStream extends FilterOutputStream
{
    private static final byte[] typeSignature;
    private int bytesWritten;
    private int segmentLength;
    byte[] buffer;
    
    public IDATOutputStream(final OutputStream output, final int segmentLength) {
        super(output);
        this.bytesWritten = 0;
        this.segmentLength = segmentLength;
        this.buffer = new byte[segmentLength];
    }
    
    @Override
    public void close() throws IOException {
        this.flush();
    }
    
    private void writeInt(final int x) throws IOException {
        this.out.write(x >> 24);
        this.out.write(x >> 16 & 0xFF);
        this.out.write(x >> 8 & 0xFF);
        this.out.write(x & 0xFF);
    }
    
    @Override
    public void flush() throws IOException {
        if (this.bytesWritten == 0) {
            return;
        }
        this.writeInt(this.bytesWritten);
        this.out.write(IDATOutputStream.typeSignature);
        this.out.write(this.buffer, 0, this.bytesWritten);
        int crc = -1;
        crc = CRC.updateCRC(crc, IDATOutputStream.typeSignature, 0, 4);
        crc = CRC.updateCRC(crc, this.buffer, 0, this.bytesWritten);
        this.writeInt(~crc);
        this.bytesWritten = 0;
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.write(b, 0, b.length);
    }
    
    @Override
    public void write(final byte[] b, int off, int len) throws IOException {
        while (len > 0) {
            final int bytes = Math.min(this.segmentLength - this.bytesWritten, len);
            System.arraycopy(b, off, this.buffer, this.bytesWritten, bytes);
            off += bytes;
            len -= bytes;
            this.bytesWritten += bytes;
            if (this.bytesWritten == this.segmentLength) {
                this.flush();
            }
        }
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.buffer[this.bytesWritten++] = (byte)b;
        if (this.bytesWritten == this.segmentLength) {
            this.flush();
        }
    }
    
    static {
        typeSignature = new byte[] { 73, 68, 65, 84 };
    }
}
