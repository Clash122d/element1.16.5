// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.io.EOFException;
import java.io.IOException;
import java.io.DataInput;

public class KryoDataInput implements DataInput, AutoCloseable
{
    protected Input input;
    
    public KryoDataInput(final Input input) {
        this.input = input;
    }
    
    public void setInput(final Input input) {
        this.input = input;
    }
    
    @Override
    public void readFully(final byte[] b) throws IOException {
        this.readFully(b, 0, b.length);
    }
    
    @Override
    public void readFully(final byte[] b, final int off, final int len) throws IOException {
        try {
            this.input.readBytes(b, off, len);
        }
        catch (final KryoException ex) {
            throw new EOFException(ex.getMessage());
        }
    }
    
    @Override
    public int skipBytes(final int n) throws IOException {
        return (int)this.input.skip((long)n);
    }
    
    @Override
    public boolean readBoolean() throws IOException {
        return this.input.readBoolean();
    }
    
    @Override
    public byte readByte() throws IOException {
        return this.input.readByte();
    }
    
    @Override
    public int readUnsignedByte() throws IOException {
        return this.input.readByteUnsigned();
    }
    
    @Override
    public short readShort() throws IOException {
        return this.input.readShort();
    }
    
    @Override
    public int readUnsignedShort() throws IOException {
        return this.input.readShortUnsigned();
    }
    
    @Override
    public char readChar() throws IOException {
        return this.input.readChar();
    }
    
    @Override
    public int readInt() throws IOException {
        return this.input.readInt();
    }
    
    @Override
    public long readLong() throws IOException {
        return this.input.readLong();
    }
    
    @Override
    public float readFloat() throws IOException {
        return this.input.readFloat();
    }
    
    @Override
    public double readDouble() throws IOException {
        return this.input.readDouble();
    }
    
    @Override
    @Deprecated
    public String readLine() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public String readUTF() throws IOException {
        return this.input.readString();
    }
    
    @Override
    public void close() throws Exception {
        this.input.close();
    }
}
