// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.config;

import java.io.InputStream;

public class ContextClassLoaderResourceLoader implements ResourceLoader
{
    @Override
    public InputStream getInputStream(final String filepath) {
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        if (classLoader == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        return classLoader.getResourceAsStream(filepath);
    }
}
