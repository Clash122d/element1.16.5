// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.png;

import java.io.IOException;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutput;
import java.io.OutputStream;

class ChunkStream extends OutputStream implements DataOutput
{
    private String type;
    private ByteArrayOutputStream baos;
    private DataOutputStream dos;
    
    ChunkStream(final String type) throws IOException {
        this.type = type;
        this.baos = new ByteArrayOutputStream();
        this.dos = new DataOutputStream(this.baos);
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.dos.write(b);
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        this.dos.write(b, off, len);
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.dos.write(b);
    }
    
    @Override
    public void writeBoolean(final boolean v) throws IOException {
        this.dos.writeBoolean(v);
    }
    
    @Override
    public void writeByte(final int v) throws IOException {
        this.dos.writeByte(v);
    }
    
    @Override
    public void writeBytes(final String s) throws IOException {
        this.dos.writeBytes(s);
    }
    
    @Override
    public void writeChar(final int v) throws IOException {
        this.dos.writeChar(v);
    }
    
    @Override
    public void writeChars(final String s) throws IOException {
        this.dos.writeChars(s);
    }
    
    @Override
    public void writeDouble(final double v) throws IOException {
        this.dos.writeDouble(v);
    }
    
    @Override
    public void writeFloat(final float v) throws IOException {
        this.dos.writeFloat(v);
    }
    
    @Override
    public void writeInt(final int v) throws IOException {
        this.dos.writeInt(v);
    }
    
    @Override
    public void writeLong(final long v) throws IOException {
        this.dos.writeLong(v);
    }
    
    @Override
    public void writeShort(final int v) throws IOException {
        this.dos.writeShort(v);
    }
    
    @Override
    public void writeUTF(final String str) throws IOException {
        this.dos.writeUTF(str);
    }
    
    public void writeToStream(final DataOutputStream output) throws IOException {
        final byte[] typeSignature = { (byte)this.type.charAt(0), (byte)this.type.charAt(1), (byte)this.type.charAt(2), (byte)this.type.charAt(3) };
        this.dos.flush();
        this.baos.flush();
        final byte[] data = this.baos.toByteArray();
        final int len = data.length;
        output.writeInt(len);
        output.write(typeSignature);
        output.write(data, 0, len);
        int crc = -1;
        crc = CRC.updateCRC(crc, typeSignature, 0, 4);
        crc = CRC.updateCRC(crc, data, 0, len);
        output.writeInt(~crc);
    }
    
    @Override
    public void close() throws IOException {
        if (this.baos != null) {
            this.baos.close();
            this.baos = null;
        }
        if (this.dos != null) {
            this.dos.close();
            this.dos = null;
        }
    }
}
