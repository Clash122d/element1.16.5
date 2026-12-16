// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import java.lang.invoke.SerializedLambda;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;

public class ClosureSerializer extends Serializer
{
    private static Method readResolve;
    private static Field capturingClass;
    
    public ClosureSerializer() {
        if (ClosureSerializer.readResolve == null) {
            try {
                (ClosureSerializer.readResolve = SerializedLambda.class.getDeclaredMethod("readResolve", (Class<?>[])new Class[0])).setAccessible(true);
            }
            catch (final Exception ex) {
                ClosureSerializer.readResolve = null;
                Log.warn("Unable to obtain SerializedLambda#readResolve via reflection. Falling back on resolving lambdas via capturing class.", ex);
            }
        }
        if (ClosureSerializer.capturingClass == null) {
            try {
                (ClosureSerializer.capturingClass = SerializedLambda.class.getDeclaredField("capturingClass")).setAccessible(true);
            }
            catch (final Exception ex) {
                ClosureSerializer.capturingClass = null;
                Log.warn("Unable to obtain SerializedLambda#capturingClass via reflection. Falling back to resolving capturing class via Class.forName.", ex);
            }
        }
    }
    
    @Override
    public void write(final Kryo kryo, final Output output, final Object object) {
        final SerializedLambda serializedLambda = this.toSerializedLambda(object);
        final int count = serializedLambda.getCapturedArgCount();
        output.writeVarInt(count, true);
        for (int i = 0; i < count; ++i) {
            kryo.writeClassAndObject(output, serializedLambda.getCapturedArg(i));
        }
        try {
            kryo.writeClass(output, getCapturingClass(serializedLambda));
        }
        catch (final ClassNotFoundException ex) {
            throw new KryoException("Error writing closure.", ex);
        }
        output.writeString(serializedLambda.getFunctionalInterfaceClass());
        output.writeString(serializedLambda.getFunctionalInterfaceMethodName());
        output.writeString(serializedLambda.getFunctionalInterfaceMethodSignature());
        output.writeVarInt(serializedLambda.getImplMethodKind(), true);
        output.writeString(serializedLambda.getImplClass());
        output.writeString(serializedLambda.getImplMethodName());
        output.writeString(serializedLambda.getImplMethodSignature());
        output.writeString(serializedLambda.getInstantiatedMethodType());
    }
    
    @Override
    public Object read(final Kryo kryo, final Input input, final Class type) {
        final int count = input.readVarInt(true);
        final Object[] capturedArgs = new Object[count];
        for (int i = 0; i < count; ++i) {
            capturedArgs[i] = kryo.readClassAndObject(input);
        }
        final Class<?> capturingClass = kryo.readClass(input).getType();
        final SerializedLambda serializedLambda = new SerializedLambda(capturingClass, input.readString(), input.readString(), input.readString(), input.readVarInt(true), input.readString(), input.readString(), input.readString(), input.readString(), capturedArgs);
        try {
            return this.readResolve(capturingClass, serializedLambda);
        }
        catch (final Exception ex) {
            throw new KryoException("Error reading closure.", ex);
        }
    }
    
    @Override
    public Object copy(final Kryo kryo, final Object original) {
        try {
            final SerializedLambda lambda = this.toSerializedLambda(original);
            final Class<?> capturingClass = getCapturingClass(lambda);
            return this.readResolve(capturingClass, lambda);
        }
        catch (final Exception ex) {
            throw new KryoException("Error copying closure.", ex);
        }
    }
    
    private Object readResolve(final Class<?> capturingClass, final SerializedLambda lambda) throws Exception {
        if (ClosureSerializer.readResolve != null) {
            return ClosureSerializer.readResolve.invoke(lambda, new Object[0]);
        }
        final Method m = capturingClass.getDeclaredMethod("$deserializeLambda$", SerializedLambda.class);
        m.setAccessible(true);
        return m.invoke(null, lambda);
    }
    
    private SerializedLambda toSerializedLambda(final Object object) {
        Object replacement;
        try {
            final Method writeReplace = object.getClass().getDeclaredMethod("writeReplace", (Class<?>[])new Class[0]);
            writeReplace.setAccessible(true);
            replacement = writeReplace.invoke(object, new Object[0]);
        }
        catch (final Exception ex) {
            if (object instanceof Serializable) {
                throw new KryoException("Error serializing closure.", ex);
            }
            throw new KryoException("Closure must implement java.io.Serializable.", ex);
        }
        try {
            return (SerializedLambda)replacement;
        }
        catch (final Exception ex) {
            throw new KryoException("writeReplace must return a SerializedLambda: " + Util.className(replacement.getClass()), ex);
        }
    }
    
    private static Class<?> getCapturingClass(final SerializedLambda serializedLambda) throws ClassNotFoundException {
        if (ClosureSerializer.capturingClass != null) {
            try {
                return (Class)ClosureSerializer.capturingClass.get(serializedLambda);
            }
            catch (final IllegalAccessException ex) {}
        }
        return Class.forName(serializedLambda.getCapturingClass().replace('/', '.'));
    }
    
    public static class Closure
    {
    }
}
