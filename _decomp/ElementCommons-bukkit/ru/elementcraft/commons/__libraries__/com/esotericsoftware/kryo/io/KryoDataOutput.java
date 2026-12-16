// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import java.io.IOException;
import java.io.DataOutput;

public class KryoDataOutput implements DataOutput, AutoCloseable
{
    protected Output output;
    
    public KryoDataOutput(final Output output) {
        this.output = output;
    }
    
    public void setOutput(final Output output) {
        this.output = output;
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.output.write(b);
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.output.write(b);
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        this.output.write(b, off, len);
    }
    
    @Override
    public void writeBoolean(final boolean v) throws IOException {
        this.output.writeBoolean(v);
    }
    
    @Override
    public void writeByte(final int v) throws IOException {
        this.output.writeByte(v);
    }
    
    @Override
    public void writeShort(final int v) throws IOException {
        this.output.writeShort(v);
    }
    
    @Override
    public void writeChar(final int v) throws IOException {
        this.output.writeChar((char)v);
    }
    
    @Override
    public void writeInt(final int v) throws IOException {
        this.output.writeInt(v);
    }
    
    @Override
    public void writeLong(final long v) throws IOException {
        this.output.writeLong(v);
    }
    
    @Override
    public void writeFloat(final float v) throws IOException {
        this.output.writeFloat(v);
    }
    
    @Override
    public void writeDouble(final double v) throws IOException {
        this.output.writeDouble(v);
    }
    
    @Override
    public void writeBytes(final String s) throws IOException {
        for (int len = s.length(), i = 0; i < len; ++i) {
            this.output.write((byte)s.charAt(i));
        }
    }
    
    @Override
    public void writeChars(final String s) throws IOException {
        for (int len = s.length(), i = 0; i < len; ++i) {
            final int v = s.charAt(i);
            this.output.write(v & 0xFF);
            this.output.write(v >>> 8 & 0xFF);
        }
    }
    
    @Override
    public void writeUTF(final String s) throws IOException {
        this.output.writeString(s);
    }
    
    @Override
    public void close() throws Exception {
        this.output.close();
    }
}
