// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.Environment;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

@Deprecated
public final class ConfigHelper
{
    private static final CoreMessageLogger LOG;
    
    public static URL locateConfig(final String path) {
        try {
            return new URL(path);
        }
        catch (final MalformedURLException e) {
            return findAsResource(path);
        }
    }
    
    public static URL findAsResource(final String path) {
        URL url = null;
        final ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            url = contextClassLoader.getResource(path);
        }
        if (url != null) {
            return url;
        }
        url = ConfigHelper.class.getClassLoader().getResource(path);
        if (url != null) {
            return url;
        }
        url = ClassLoader.getSystemClassLoader().getResource(path);
        return url;
    }
    
    public static InputStream getConfigStream(final String path) throws HibernateException {
        final URL url = locateConfig(path);
        if (url == null) {
            final String msg = ConfigHelper.LOG.unableToLocateConfigFile(path);
            ConfigHelper.LOG.error(msg);
            throw new HibernateException(msg);
        }
        try {
            return url.openStream();
        }
        catch (final IOException e) {
            throw new HibernateException("Unable to open config file: " + path, (Throwable)e);
        }
    }
    
    private ConfigHelper() {
    }
    
    public static InputStream getResourceAsStream(final String resource) {
        final String stripped = resource.startsWith("/") ? resource.substring(1) : resource;
        InputStream stream = null;
        final ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        if (classLoader != null) {
            stream = classLoader.getResourceAsStream(stripped);
        }
        if (stream == null) {
            stream = Environment.class.getResourceAsStream(resource);
        }
        if (stream == null) {
            stream = Environment.class.getClassLoader().getResourceAsStream(stripped);
        }
        if (stream == null) {
            throw new HibernateException(resource + " not found");
        }
        return stream;
    }
    
    public static InputStream getUserResourceAsStream(final String resource) {
        final boolean hasLeadingSlash = resource.startsWith("/");
        final String stripped = hasLeadingSlash ? resource.substring(1) : resource;
        InputStream stream = null;
        final ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        if (classLoader != null) {
            stream = classLoader.getResourceAsStream(resource);
            if (stream == null && hasLeadingSlash) {
                stream = classLoader.getResourceAsStream(stripped);
            }
        }
        if (stream == null) {
            stream = Environment.class.getClassLoader().getResourceAsStream(resource);
        }
        if (stream == null && hasLeadingSlash) {
            stream = Environment.class.getClassLoader().getResourceAsStream(stripped);
        }
        if (stream == null) {
            throw new HibernateException(resource + " not found");
        }
        return stream;
    }
    
    static {
        LOG = CoreLogging.messageLogger(ConfigHelper.class);
    }
}
