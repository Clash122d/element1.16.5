// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import java.io.ObjectStreamClass;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.ObjectMap;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;

public class JavaSerializer extends Serializer
{
    @Override
    public void write(final Kryo kryo, final Output output, final Object object) {
        try {
            final ObjectMap graphContext = kryo.getGraphContext();
            ObjectOutputStream objectStream = graphContext.get(this);
            if (objectStream == null) {
                objectStream = new ObjectOutputStream(output);
                graphContext.put(this, objectStream);
            }
            objectStream.writeObject(object);
            objectStream.flush();
        }
        catch (final Exception ex) {
            throw new KryoException("Error during Java serialization.", ex);
        }
    }
    
    @Override
    public Object read(final Kryo kryo, final Input input, final Class type) {
        try {
            final ObjectMap graphContext = kryo.getGraphContext();
            ObjectInputStream objectStream = graphContext.get(this);
            if (objectStream == null) {
                objectStream = new ObjectInputStreamWithKryoClassLoader(input, kryo);
                graphContext.put(this, objectStream);
            }
            return objectStream.readObject();
        }
        catch (final Exception ex) {
            throw new KryoException("Error during Java deserialization.", ex);
        }
    }
    
    private static class ObjectInputStreamWithKryoClassLoader extends ObjectInputStream
    {
        private final Kryo kryo;
        
        ObjectInputStreamWithKryoClassLoader(final InputStream in, final Kryo kryo) throws IOException {
            super(in);
            this.kryo = kryo;
        }
        
        @Override
        protected Class resolveClass(final ObjectStreamClass type) {
            try {
                return Class.forName(type.getName(), false, this.kryo.getClassLoader());
            }
            catch (final ClassNotFoundException ex3) {
                try {
                    return super.resolveClass(type);
                }
                catch (final ClassNotFoundException ex) {
                    throw new KryoException("Class not found: " + type.getName(), ex);
                }
                catch (final IOException ex2) {
                    throw new KryoException("Could not load class: " + type.getName(), ex2);
                }
            }
        }
    }
}
