// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.maven;

import java.lang.reflect.Field;
import java.util.Collection;
import sun.misc.Unsafe;
import java.lang.reflect.Method;
import javax.annotation.Nonnull;
import java.net.URL;
import java.net.URLClassLoader;

public abstract class URLClassLoaderAccess
{
    private final URLClassLoader classLoader;
    
    static URLClassLoaderAccess create(final URLClassLoader classLoader) {
        if (isSupported()) {
            return new Reflection(classLoader);
        }
        if (isSupported()) {
            return new Unsafe(classLoader);
        }
        return Noop.INSTANCE;
    }
    
    protected URLClassLoaderAccess(final URLClassLoader classLoader) {
        this.classLoader = classLoader;
    }
    
    public abstract void addURL(@Nonnull final URL p0);
    
    private static class Reflection extends URLClassLoaderAccess
    {
        private static final Method ADD_URL_METHOD;
        
        private static boolean isSupported() {
            return Reflection.ADD_URL_METHOD != null;
        }
        
        Reflection(final URLClassLoader classLoader) {
            super(classLoader);
        }
        
        @Override
        public void addURL(@Nonnull final URL url) {
            try {
                Reflection.ADD_URL_METHOD.invoke(this.classLoader, url);
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
        
        static {
            Method addUrlMethod;
            try {
                addUrlMethod = URLClassLoader.class.getDeclaredMethod("addURL", URL.class);
                addUrlMethod.setAccessible(true);
            }
            catch (final Exception e) {
                addUrlMethod = null;
            }
            ADD_URL_METHOD = addUrlMethod;
        }
    }
    
    private static class Unsafe extends URLClassLoaderAccess
    {
        private static final sun.misc.Unsafe UNSAFE;
        private final Collection<URL> unopenedURLs;
        private final Collection<URL> pathURLs;
        
        private static boolean isSupported() {
            return Unsafe.UNSAFE != null;
        }
        
        Unsafe(final URLClassLoader classLoader) {
            super(classLoader);
            Collection<URL> unopenedURLs;
            Collection<URL> pathURLs;
            try {
                final Object ucp = fetchField(URLClassLoader.class, classLoader, "ucp");
                unopenedURLs = (Collection)fetchField(ucp.getClass(), ucp, "unopenedUrls");
                pathURLs = (Collection)fetchField(ucp.getClass(), ucp, "path");
            }
            catch (final Throwable e) {
                unopenedURLs = null;
                pathURLs = null;
            }
            this.unopenedURLs = unopenedURLs;
            this.pathURLs = pathURLs;
        }
        
        private static Object fetchField(final Class<?> clazz, final Object object, final String name) throws NoSuchFieldException {
            final Field field = clazz.getDeclaredField(name);
            final long offset = Unsafe.UNSAFE.objectFieldOffset(field);
            return Unsafe.UNSAFE.getObject(object, offset);
        }
        
        @Override
        public void addURL(@Nonnull final URL url) {
            this.unopenedURLs.add(url);
            this.pathURLs.add(url);
        }
        
        static {
            sun.misc.Unsafe unsafe;
            try {
                final Field unsafeField = sun.misc.Unsafe.class.getDeclaredField("theUnsafe");
                unsafeField.setAccessible(true);
                unsafe = (sun.misc.Unsafe)unsafeField.get(null);
            }
            catch (final Throwable t) {
                unsafe = null;
            }
            UNSAFE = unsafe;
        }
    }
    
    private static class Noop extends URLClassLoaderAccess
    {
        private static final Noop INSTANCE;
        
        private Noop() {
            super(null);
        }
        
        @Override
        public void addURL(@Nonnull final URL url) {
            throw new UnsupportedOperationException();
        }
        
        static {
            INSTANCE = new Noop();
        }
    }
}
