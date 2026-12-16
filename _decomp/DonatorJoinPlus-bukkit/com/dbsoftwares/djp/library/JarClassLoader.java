// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.library;

import com.dbsoftwares.djp.DonatorJoinCore;
import java.net.MalformedURLException;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.lang.reflect.Method;
import java.net.URLClassLoader;

public class JarClassLoader
{
    private static final URLClassLoader classLoader;
    private static Method ADD_URL;
    
    public static void loadJar(final URL url) {
        try {
            JarClassLoader.ADD_URL.invoke(JarClassLoader.classLoader, url);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    public static void loadJar(final File file) {
        try {
            loadJar(file.toURI().toURL());
        }
        catch (final MalformedURLException e) {
            e.printStackTrace();
        }
    }
    
    static {
        try {
            (JarClassLoader.ADD_URL = URLClassLoader.class.getDeclaredMethod("addURL", URL.class)).setAccessible(true);
        }
        catch (final NoSuchMethodException e) {
            JarClassLoader.ADD_URL = null;
        }
        final ClassLoader loader = DonatorJoinCore.class.getClassLoader();
        if (loader instanceof final URLClassLoader urlClassLoader) {
            classLoader = urlClassLoader;
            return;
        }
        throw new IllegalStateException("Plugin ClassLoader is not instance of URLClassLoader");
    }
}
