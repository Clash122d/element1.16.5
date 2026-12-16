// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3;

import java.util.Arrays;
import java.util.Objects;
import java.net.URLClassLoader;
import java.net.URL;

public class ClassLoaderUtils
{
    private static final URL[] EMPTY_URL_ARRAY;
    
    public static URL[] getSystemURLs() {
        return getURLs(ClassLoader.getSystemClassLoader());
    }
    
    public static URL[] getThreadURLs() {
        return getURLs(Thread.currentThread().getContextClassLoader());
    }
    
    private static URL[] getURLs(final ClassLoader cl) {
        return (cl instanceof URLClassLoader) ? ((URLClassLoader)cl).getURLs() : ClassLoaderUtils.EMPTY_URL_ARRAY;
    }
    
    public static String toString(final ClassLoader classLoader) {
        if (classLoader instanceof URLClassLoader) {
            return toString((URLClassLoader)classLoader);
        }
        return Objects.toString(classLoader);
    }
    
    public static String toString(final URLClassLoader classLoader) {
        return (classLoader != null) ? (classLoader + Arrays.toString(classLoader.getURLs())) : "null";
    }
    
    @Deprecated
    public ClassLoaderUtils() {
    }
    
    static {
        EMPTY_URL_ARRAY = new URL[0];
    }
}
