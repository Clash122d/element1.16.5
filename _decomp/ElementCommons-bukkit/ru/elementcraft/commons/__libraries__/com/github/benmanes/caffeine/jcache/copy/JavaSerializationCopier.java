// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.copy;

import java.io.ObjectStreamClass;
import java.util.Objects;
import java.io.ObjectInputStream;
import ru.elementcraft.commons.__libraries__.javax.cache.CacheException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayOutputStream;
import java.util.function.Function;
import java.util.Map;
import java.util.Set;

public class JavaSerializationCopier extends AbstractCopier<byte[]>
{
    public JavaSerializationCopier() {
    }
    
    public JavaSerializationCopier(final Set<Class<?>> immutableClasses, final Map<Class<?>, Function<Object, Object>> deepCopyStrategies) {
        super(immutableClasses, deepCopyStrategies);
    }
    
    @Override
    protected byte[] serialize(final Object object) {
        final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (final ObjectOutputStream output = new ObjectOutputStream(bytes)) {
            output.writeObject(object);
        }
        catch (final IOException e) {
            throw new UncheckedIOException("Failed to serialize " + object.getClass(), e);
        }
        return bytes.toByteArray();
    }
    
    @Override
    protected Object deserialize(final byte[] data, final ClassLoader classLoader) {
        try (final ByteArrayInputStream bytes = new ByteArrayInputStream(data);
             final ObjectInputStream input = this.newInputStream(bytes, classLoader)) {
            return input.readObject();
        }
        catch (final IOException e) {
            throw new CacheException("Failed to deserialize", e);
        }
        catch (final ClassNotFoundException e2) {
            throw new CacheException("Failed to resolve a deserialized class", e2);
        }
    }
    
    ObjectInputStream newInputStream(final InputStream in, final ClassLoader classLoader) throws IOException {
        return new ClassLoaderAwareObjectInputStream(in, classLoader);
    }
    
    protected static class ClassLoaderAwareObjectInputStream extends ObjectInputStream
    {
        private final ClassLoader classLoader;
        
        public ClassLoaderAwareObjectInputStream(final InputStream in, final ClassLoader classLoader) throws IOException {
            super(in);
            this.classLoader = Objects.requireNonNull(classLoader);
        }
        
        protected ClassLoader getClassLoader() {
            return this.classLoader;
        }
        
        @Override
        protected Class<?> resolveClass(final ObjectStreamClass desc) throws IOException, ClassNotFoundException {
            try {
                return Class.forName(desc.getName(), false, this.getClassLoader());
            }
            catch (final ClassNotFoundException ex) {
                return super.resolveClass(desc);
            }
        }
    }
}
