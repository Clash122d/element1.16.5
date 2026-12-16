// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import java.io.ObjectInput;

public class KryoObjectInput extends KryoDataInput implements ObjectInput
{
    private final Kryo kryo;
    
    public KryoObjectInput(final Kryo kryo, final Input input) {
        super(input);
        this.kryo = kryo;
    }
    
    @Override
    public Object readObject() throws ClassNotFoundException, IOException {
        return this.kryo.readClassAndObject(this.input);
    }
    
    @Override
    public int read() throws IOException {
        return this.input.read();
    }
    
    @Override
    public int read(final byte[] b) throws IOException {
        return this.input.read(b);
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        return this.input.read(b, off, len);
    }
    
    @Override
    public long skip(final long n) throws IOException {
        return this.input.skip(n);
    }
    
    @Override
    public int available() throws IOException {
        return 0;
    }
    
    @Override
    public void close() throws IOException {
        this.input.close();
    }
}
