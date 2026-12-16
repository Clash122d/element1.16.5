// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.net.URLConnection;
import java.io.IOException;
import java.io.InputStream;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.jodd.io.IOUtil;
import java.net.URL;

public class ResourcesUtil
{
    public static URL getResourceUrl(final String resourceName) {
        return getResourceUrl(resourceName, null);
    }
    
    public static URL getResourceUrl(String resourceName, final ClassLoader classLoader) {
        if (resourceName.startsWith("/")) {
            resourceName = resourceName.substring(1);
        }
        if (classLoader != null) {
            final URL resourceUrl = classLoader.getResource(resourceName);
            if (resourceUrl != null) {
                return resourceUrl;
            }
        }
        final ClassLoader currentThreadClassLoader = Thread.currentThread().getContextClassLoader();
        if (currentThreadClassLoader != null && currentThreadClassLoader != classLoader) {
            final URL resourceUrl = currentThreadClassLoader.getResource(resourceName);
            if (resourceUrl != null) {
                return resourceUrl;
            }
        }
        final Class callerClass = ClassUtil.getCallerClass(2);
        final ClassLoader callerClassLoader = callerClass.getClassLoader();
        if (callerClassLoader != classLoader && callerClassLoader != currentThreadClassLoader) {
            final URL resourceUrl = callerClassLoader.getResource(resourceName);
            if (resourceUrl != null) {
                return resourceUrl;
            }
        }
        return null;
    }
    
    public static String getResourceAsString(final String resourceName) throws IOException {
        final InputStream inputStream = getResourceAsStream(resourceName);
        try {
            final char[] data = IOUtil.readChars(inputStream);
            return new String(data);
        }
        finally {
            IOUtil.close(inputStream);
        }
    }
    
    public static InputStream getResourceAsStream(final String resourceName) throws IOException {
        return getResourceAsStream(resourceName, null);
    }
    
    public static InputStream getResourceAsStream(final String resourceName, final ClassLoader callingClass) throws IOException {
        final URL url = getResourceUrl(resourceName, callingClass);
        if (url != null) {
            return url.openStream();
        }
        return null;
    }
    
    public static InputStream getResourceAsStream(final String resourceName, final ClassLoader callingClass, final boolean useCache) throws IOException {
        final URL url = getResourceUrl(resourceName, callingClass);
        if (url != null) {
            final URLConnection urlConnection = url.openConnection();
            urlConnection.setUseCaches(useCache);
            return urlConnection.getInputStream();
        }
        return null;
    }
}
