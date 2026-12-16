// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import java.io.ObjectOutput;

public class KryoObjectOutput extends KryoDataOutput implements ObjectOutput
{
    private final Kryo kryo;
    
    public KryoObjectOutput(final Kryo kryo, final Output output) {
        super(output);
        this.kryo = kryo;
    }
    
    @Override
    public void writeObject(final Object object) throws IOException {
        this.kryo.writeClassAndObject(this.output, object);
    }
    
    @Override
    public void flush() throws IOException {
        this.output.flush();
    }
    
    @Override
    public void close() throws IOException {
        this.output.close();
    }
}
