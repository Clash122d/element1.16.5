// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3;

import java.util.HashMap;
import java.io.ObjectStreamClass;
import java.util.Map;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.Serializable;

public class SerializationUtils
{
    public static <T extends Serializable> T clone(final T t) {
        if (t == null) {
            return null;
        }
        final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(serialize(t));
        try (final ClassLoaderAwareObjectInputStream classLoaderAwareObjectInputStream = new ClassLoaderAwareObjectInputStream(byteArrayInputStream, t.getClass().getClassLoader())) {
            return (T)classLoaderAwareObjectInputStream.readObject();
        }
        catch (final ClassNotFoundException ex) {
            throw new SerializationException("ClassNotFoundException while reading cloned object data", ex);
        }
        catch (final IOException ex2) {
            throw new SerializationException("IOException while reading or closing cloned object data", ex2);
        }
    }
    
    public static <T> T deserialize(final byte[] buf) {
        Validate.notNull(buf, "objectData", new Object[0]);
        return deserialize(new ByteArrayInputStream(buf));
    }
    
    public static <T> T deserialize(final InputStream in) {
        Validate.notNull(in, "inputStream", new Object[0]);
        try (final ObjectInputStream objectInputStream = new ObjectInputStream(in)) {
            return (T)objectInputStream.readObject();
        }
        catch (final ClassNotFoundException | IOException ex) {
            throw new SerializationException((Throwable)ex);
        }
    }
    
    public static <T extends Serializable> T roundtrip(final T t) {
        return deserialize(serialize(t));
    }
    
    public static byte[] serialize(final Serializable s) {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        serialize(s, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
    
    public static void serialize(final Serializable obj, final OutputStream out) {
        Validate.notNull(out, "outputStream", new Object[0]);
        try (final ObjectOutputStream objectOutputStream = new ObjectOutputStream(out)) {
            objectOutputStream.writeObject(obj);
        }
        catch (final IOException ex) {
            throw new SerializationException(ex);
        }
    }
    
    static class ClassLoaderAwareObjectInputStream extends ObjectInputStream
    {
        private static final Map<String, Class<?>> primitiveTypes;
        private final ClassLoader classLoader;
        
        ClassLoaderAwareObjectInputStream(final InputStream in, final ClassLoader classLoader) {
            super(in);
            this.classLoader = classLoader;
        }
        
        @Override
        protected Class<?> resolveClass(final ObjectStreamClass objectStreamClass) {
            final String name = objectStreamClass.getName();
            try {
                return Class.forName(name, false, this.classLoader);
            }
            catch (final ClassNotFoundException ex) {
                try {
                    return Class.forName(name, false, Thread.currentThread().getContextClassLoader());
                }
                catch (final ClassNotFoundException ex2) {
                    final Class clazz = ClassLoaderAwareObjectInputStream.primitiveTypes.get(name);
                    if (clazz != null) {
                        return clazz;
                    }
                    throw ex2;
                }
            }
        }
        
        static {
            (primitiveTypes = new HashMap<String, Class<?>>()).put("byte", Byte.TYPE);
            ClassLoaderAwareObjectInputStream.primitiveTypes.put("short", Short.TYPE);
            ClassLoaderAwareObjectInputStream.primitiveTypes.put("int", Integer.TYPE);
            ClassLoaderAwareObjectInputStream.primitiveTypes.put("long", Long.TYPE);
            ClassLoaderAwareObjectInputStream.primitiveTypes.put("float", Float.TYPE);
            ClassLoaderAwareObjectInputStream.primitiveTypes.put("double", Double.TYPE);
            ClassLoaderAwareObjectInputStream.primitiveTypes.put("boolean", Boolean.TYPE);
            ClassLoaderAwareObjectInputStream.primitiveTypes.put("char", Character.TYPE);
            ClassLoaderAwareObjectInputStream.primitiveTypes.put("void", Void.TYPE);
        }
    }
}
