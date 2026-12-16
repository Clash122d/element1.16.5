// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import java.lang.reflect.Method;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.io.Externalizable;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.KryoObjectOutput;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.KryoObjectInput;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.ObjectMap;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;

public class ExternalizableSerializer extends Serializer
{
    private ObjectMap<Class, JavaSerializer> javaSerializerByType;
    private KryoObjectInput objectInput;
    private KryoObjectOutput objectOutput;
    
    public ExternalizableSerializer() {
        this.objectInput = null;
        this.objectOutput = null;
    }
    
    @Override
    public void write(final Kryo kryo, final Output output, final Object object) {
        final JavaSerializer serializer = this.getJavaSerializerIfRequired(object.getClass());
        if (serializer == null) {
            this.writeExternal(kryo, output, object);
        }
        else {
            serializer.write(kryo, output, object);
        }
    }
    
    @Override
    public Object read(final Kryo kryo, final Input input, final Class type) {
        final JavaSerializer serializer = this.getJavaSerializerIfRequired(type);
        if (serializer == null) {
            return this.readExternal(kryo, input, type);
        }
        return serializer.read(kryo, input, type);
    }
    
    private void writeExternal(final Kryo kryo, final Output output, final Object object) {
        try {
            ((Externalizable)object).writeExternal(this.getObjectOutput(kryo, output));
        }
        catch (final Exception ex) {
            throw new KryoException(ex);
        }
    }
    
    private Object readExternal(final Kryo kryo, final Input input, final Class type) {
        try {
            final Externalizable object = kryo.newInstance((Class<Externalizable>)type);
            object.readExternal(this.getObjectInput(kryo, input));
            return object;
        }
        catch (final Exception ex) {
            throw new KryoException(ex);
        }
    }
    
    private ObjectOutput getObjectOutput(final Kryo kryo, final Output output) {
        if (this.objectOutput == null) {
            this.objectOutput = new KryoObjectOutput(kryo, output);
        }
        else {
            this.objectOutput.setOutput(output);
        }
        return this.objectOutput;
    }
    
    private ObjectInput getObjectInput(final Kryo kryo, final Input input) {
        if (this.objectInput == null) {
            this.objectInput = new KryoObjectInput(kryo, input);
        }
        else {
            this.objectInput.setInput(input);
        }
        return this.objectInput;
    }
    
    private JavaSerializer getJavaSerializerIfRequired(final Class type) {
        JavaSerializer javaSerializer = this.getCachedSerializer(type);
        if (javaSerializer == null && this.isJavaSerializerRequired(type)) {
            javaSerializer = new JavaSerializer();
        }
        return javaSerializer;
    }
    
    private JavaSerializer getCachedSerializer(final Class type) {
        if (this.javaSerializerByType == null) {
            this.javaSerializerByType = new ObjectMap<Class, JavaSerializer>();
            return null;
        }
        return this.javaSerializerByType.get(type);
    }
    
    private boolean isJavaSerializerRequired(final Class type) {
        return hasInheritableReplaceMethod(type, "writeReplace") || hasInheritableReplaceMethod(type, "readResolve");
    }
    
    private static boolean hasInheritableReplaceMethod(final Class type, final String methodName) {
        Method method = null;
        Class current = type;
        while (current != null) {
            try {
                method = current.getDeclaredMethod(methodName, (Class[])new Class[0]);
            }
            catch (final NoSuchMethodException ex) {
                current = current.getSuperclass();
                continue;
            }
            break;
        }
        return method != null && method.getReturnType() == Object.class;
    }
}
