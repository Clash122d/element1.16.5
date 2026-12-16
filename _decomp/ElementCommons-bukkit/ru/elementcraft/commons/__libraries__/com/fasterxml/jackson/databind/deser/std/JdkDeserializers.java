// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import java.util.HashSet;

public class JdkDeserializers
{
    private static final HashSet<String> _classNames;
    
    @Deprecated
    public static JsonDeserializer<?> find(final Class<?> rawType, final String clsName) throws JsonMappingException {
        return find(null, rawType, clsName);
    }
    
    public static JsonDeserializer<?> find(final DeserializationContext ctxt, final Class<?> rawType, final String clsName) throws JsonMappingException {
        if (JdkDeserializers._classNames.contains(clsName)) {
            final JsonDeserializer<?> d = FromStringDeserializer.findDeserializer(rawType);
            if (d != null) {
                return d;
            }
            if (rawType == UUID.class) {
                return new UUIDDeserializer();
            }
            if (rawType == StackTraceElement.class) {
                return StackTraceElementDeserializer.construct(ctxt);
            }
            if (rawType == AtomicBoolean.class) {
                return new AtomicBooleanDeserializer();
            }
            if (rawType == AtomicInteger.class) {
                return new AtomicIntegerDeserializer();
            }
            if (rawType == AtomicLong.class) {
                return new AtomicLongDeserializer();
            }
            if (rawType == ByteBuffer.class) {
                return new ByteBufferDeserializer();
            }
            if (rawType == Void.class) {
                return NullifyingDeserializer.instance;
            }
        }
        return null;
    }
    
    public static boolean hasDeserializerFor(final Class<?> rawType) {
        return JdkDeserializers._classNames.contains(rawType.getName());
    }
    
    static {
        _classNames = new HashSet<String>();
        final Class[] array;
        final Class<?>[] types = array = new Class[] { UUID.class, AtomicBoolean.class, AtomicInteger.class, AtomicLong.class, StackTraceElement.class, ByteBuffer.class, Void.class };
        for (final Class<?> cls : array) {
            JdkDeserializers._classNames.add(cls.getName());
        }
        for (final Class<?> cls : FromStringDeserializer.types()) {
            JdkDeserializers._classNames.add(cls.getName());
        }
    }
}
