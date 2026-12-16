// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import java.io.ObjectStreamClass;
import java.io.ObjectInputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SerializationException;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public final class SerializationHelper
{
    private static final CoreMessageLogger LOG;
    
    private SerializationHelper() {
    }
    
    public static Object clone(final Serializable object) throws SerializationException {
        SerializationHelper.LOG.trace("Starting clone through serialization");
        if (object == null) {
            return null;
        }
        return deserialize(serialize(object), object.getClass().getClassLoader());
    }
    
    public static void serialize(final Serializable obj, final OutputStream outputStream) throws SerializationException {
        if (outputStream == null) {
            throw new IllegalArgumentException("The OutputStream must not be null");
        }
        if (SerializationHelper.LOG.isTraceEnabled()) {
            if (Hibernate.isInitialized(obj)) {
                SerializationHelper.LOG.tracev("Starting serialization of object [{0}]", obj);
            }
            else {
                SerializationHelper.LOG.trace("Starting serialization of [uninitialized proxy]");
            }
        }
        ObjectOutputStream out = null;
        try {
            out = new ObjectOutputStream(outputStream);
            out.writeObject(obj);
        }
        catch (final IOException ex) {
            throw new SerializationException("could not serialize", ex);
        }
        finally {
            try {
                if (out != null) {
                    out.close();
                }
            }
            catch (final IOException ex2) {}
        }
    }
    
    public static byte[] serialize(final Serializable obj) throws SerializationException {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        serialize(obj, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
    
    public static <T> T deserialize(final InputStream inputStream) throws SerializationException {
        return doDeserialize(inputStream, defaultClassLoader(), hibernateClassLoader(), null);
    }
    
    public static ClassLoader defaultClassLoader() {
        return Thread.currentThread().getContextClassLoader();
    }
    
    public static ClassLoader hibernateClassLoader() {
        return SerializationHelper.class.getClassLoader();
    }
    
    public static Object deserialize(final InputStream inputStream, final ClassLoader loader) throws SerializationException {
        return doDeserialize(inputStream, loader, defaultClassLoader(), hibernateClassLoader());
    }
    
    public static <T> T doDeserialize(final InputStream inputStream, final ClassLoader loader, final ClassLoader fallbackLoader1, final ClassLoader fallbackLoader2) throws SerializationException {
        if (inputStream == null) {
            throw new IllegalArgumentException("The InputStream must not be null");
        }
        SerializationHelper.LOG.trace("Starting deserialization of object");
        try {
            final CustomObjectInputStream in = new CustomObjectInputStream(inputStream, loader, fallbackLoader1, fallbackLoader2);
            try {
                return (T)in.readObject();
            }
            catch (final ClassNotFoundException e) {
                throw new SerializationException("could not deserialize", e);
            }
            catch (final IOException e2) {
                throw new SerializationException("could not deserialize", e2);
            }
            finally {
                try {
                    in.close();
                }
                catch (final IOException ex) {}
            }
        }
        catch (final IOException e3) {
            throw new SerializationException("could not deserialize", e3);
        }
    }
    
    public static Object deserialize(final byte[] objectData) throws SerializationException {
        return doDeserialize(wrap(objectData), defaultClassLoader(), hibernateClassLoader(), null);
    }
    
    private static InputStream wrap(final byte[] objectData) {
        if (objectData == null) {
            throw new IllegalArgumentException("The byte[] must not be null");
        }
        return new ByteArrayInputStream(objectData);
    }
    
    public static Object deserialize(final byte[] objectData, final ClassLoader loader) throws SerializationException {
        return doDeserialize(wrap(objectData), loader, defaultClassLoader(), hibernateClassLoader());
    }
    
    static {
        LOG = CoreLogging.messageLogger(SerializationHelper.class);
    }
    
    private static final class CustomObjectInputStream extends ObjectInputStream
    {
        private final ClassLoader loader1;
        private final ClassLoader loader2;
        private final ClassLoader loader3;
        
        private CustomObjectInputStream(final InputStream in, final ClassLoader loader1, final ClassLoader loader2, final ClassLoader loader3) throws IOException {
            super(in);
            this.loader1 = loader1;
            this.loader2 = loader2;
            this.loader3 = loader3;
        }
        
        @Override
        protected Class resolveClass(final ObjectStreamClass v) throws IOException, ClassNotFoundException {
            final String className = v.getName();
            SerializationHelper.LOG.tracev("Attempting to locate class [{0}]", className);
            try {
                return Class.forName(className, false, this.loader1);
            }
            catch (final ClassNotFoundException e) {
                SerializationHelper.LOG.trace("Unable to locate class using given classloader");
                if (this.different(this.loader1, this.loader2)) {
                    try {
                        return Class.forName(className, false, this.loader2);
                    }
                    catch (final ClassNotFoundException e) {
                        SerializationHelper.LOG.trace("Unable to locate class using given classloader");
                    }
                }
                if (this.different(this.loader1, this.loader3) && this.different(this.loader2, this.loader3)) {
                    try {
                        return Class.forName(className, false, this.loader3);
                    }
                    catch (final ClassNotFoundException e) {
                        SerializationHelper.LOG.trace("Unable to locate class using given classloader");
                    }
                }
                return super.resolveClass(v);
            }
        }
        
        private boolean different(final ClassLoader one, final ClassLoader other) {
            if (one == null) {
                return other != null;
            }
            return !one.equals(other);
        }
    }
}
