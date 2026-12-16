// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import org.slf4j.LoggerFactory;
import java.io.InputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.ArrayList;
import java.util.List;
import java.net.URL;
import org.slf4j.Logger;

public final class ClassLoaderUtils
{
    private static final Logger LOG;
    
    private ClassLoaderUtils() {
    }
    
    public static URL getResource(final String resourceName, final Class<?> callingClass) {
        URL url = Thread.currentThread().getContextClassLoader().getResource(resourceName);
        if (url == null && resourceName.charAt(0) == '/') {
            url = Thread.currentThread().getContextClassLoader().getResource(resourceName.substring(1));
        }
        ClassLoader cluClassloader = ClassLoaderUtils.class.getClassLoader();
        if (cluClassloader == null) {
            cluClassloader = ClassLoader.getSystemClassLoader();
        }
        if (url == null) {
            url = cluClassloader.getResource(resourceName);
        }
        if (url == null && resourceName.charAt(0) == '/') {
            url = cluClassloader.getResource(resourceName.substring(1));
        }
        if (url == null) {
            final ClassLoader cl = callingClass.getClassLoader();
            if (cl != null) {
                url = cl.getResource(resourceName);
            }
        }
        if (url == null) {
            url = callingClass.getResource(resourceName);
        }
        if (url == null && resourceName.charAt(0) != '/') {
            return getResource('/' + resourceName, callingClass);
        }
        return url;
    }
    
    public static List<URL> getResources(final String resourceName, final Class<?> callingClass) {
        final List<URL> ret = new ArrayList<URL>();
        Enumeration<URL> urls = new Enumeration<URL>() {
            @Override
            public boolean hasMoreElements() {
                return false;
            }
            
            @Override
            public URL nextElement() {
                return null;
            }
        };
        try {
            urls = Thread.currentThread().getContextClassLoader().getResources(resourceName);
        }
        catch (final IOException e) {
            ClassLoaderUtils.LOG.debug(e.getMessage(), (Throwable)e);
        }
        if (!urls.hasMoreElements() && resourceName.charAt(0) == '/') {
            try {
                urls = Thread.currentThread().getContextClassLoader().getResources(resourceName.substring(1));
            }
            catch (final IOException e) {
                ClassLoaderUtils.LOG.debug(e.getMessage(), (Throwable)e);
            }
        }
        ClassLoader cluClassloader = ClassLoaderUtils.class.getClassLoader();
        if (cluClassloader == null) {
            cluClassloader = ClassLoader.getSystemClassLoader();
        }
        if (!urls.hasMoreElements()) {
            try {
                urls = cluClassloader.getResources(resourceName);
            }
            catch (final IOException e2) {
                ClassLoaderUtils.LOG.debug(e2.getMessage(), (Throwable)e2);
            }
        }
        if (!urls.hasMoreElements() && resourceName.charAt(0) == '/') {
            try {
                urls = cluClassloader.getResources(resourceName.substring(1));
            }
            catch (final IOException e2) {
                ClassLoaderUtils.LOG.debug(e2.getMessage(), (Throwable)e2);
            }
        }
        if (!urls.hasMoreElements()) {
            final ClassLoader cl = callingClass.getClassLoader();
            if (cl != null) {
                try {
                    urls = cl.getResources(resourceName);
                }
                catch (final IOException e3) {
                    ClassLoaderUtils.LOG.debug(e3.getMessage(), (Throwable)e3);
                }
            }
        }
        if (!urls.hasMoreElements()) {
            final URL url = callingClass.getResource(resourceName);
            if (url != null) {
                ret.add(url);
            }
        }
        while (urls.hasMoreElements()) {
            ret.add(urls.nextElement());
        }
        if (ret.isEmpty() && resourceName != null && resourceName.charAt(0) != '/') {
            return getResources('/' + resourceName, callingClass);
        }
        return ret;
    }
    
    public static InputStream getResourceAsStream(final String resourceName, final Class<?> callingClass) {
        final URL url = getResource(resourceName, callingClass);
        try {
            return (url != null) ? url.openStream() : null;
        }
        catch (final IOException e) {
            ClassLoaderUtils.LOG.debug(e.getMessage(), (Throwable)e);
            return null;
        }
    }
    
    public static Class<?> loadClass(final String className, final Class<?> callingClass) throws ClassNotFoundException {
        try {
            final ClassLoader cl = Thread.currentThread().getContextClassLoader();
            if (cl != null) {
                return cl.loadClass(className);
            }
        }
        catch (final ClassNotFoundException e) {
            ClassLoaderUtils.LOG.debug(e.getMessage(), (Throwable)e);
        }
        return loadClass2(className, callingClass);
    }
    
    private static Class<?> loadClass2(final String className, final Class<?> callingClass) throws ClassNotFoundException {
        try {
            return Class.forName(className);
        }
        catch (final ClassNotFoundException ex) {
            try {
                if (ClassLoaderUtils.class.getClassLoader() != null) {
                    return ClassLoaderUtils.class.getClassLoader().loadClass(className);
                }
            }
            catch (final ClassNotFoundException exc) {
                if (callingClass != null && callingClass.getClassLoader() != null) {
                    return callingClass.getClassLoader().loadClass(className);
                }
            }
            ClassLoaderUtils.LOG.debug(ex.getMessage(), (Throwable)ex);
            throw ex;
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)ClassLoaderUtils.class);
    }
}
