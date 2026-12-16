// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation;

import java.util.Enumeration;
import java.util.List;
import java.util.ArrayList;
import java.net.URL;
import java.security.PrivilegedActionException;
import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import java.io.InputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;

class SecuritySupport
{
    private SecuritySupport() {
    }
    
    public static ClassLoader getContextClassLoader() {
        return AccessController.doPrivileged((PrivilegedAction<ClassLoader>)new PrivilegedAction<ClassLoader>() {
            @Override
            public ClassLoader run() {
                ClassLoader cl = null;
                try {
                    cl = Thread.currentThread().getContextClassLoader();
                }
                catch (final SecurityException ex) {}
                return cl;
            }
        });
    }
    
    public static InputStream getResourceAsStream(final Class<?> c, final String name) throws IOException {
        try {
            return AccessController.doPrivileged((PrivilegedExceptionAction<InputStream>)new PrivilegedExceptionAction<InputStream>() {
                @Override
                public InputStream run() throws IOException {
                    return c.getResourceAsStream(name);
                }
            });
        }
        catch (final PrivilegedActionException e) {
            throw (IOException)e.getException();
        }
    }
    
    public static URL[] getResources(final ClassLoader cl, final String name) {
        return AccessController.doPrivileged((PrivilegedAction<URL[]>)new PrivilegedAction<URL[]>() {
            @Override
            public URL[] run() {
                URL[] ret = null;
                try {
                    final List<URL> v = new ArrayList<URL>();
                    final Enumeration<URL> e = cl.getResources(name);
                    while (e != null && e.hasMoreElements()) {
                        final URL url = e.nextElement();
                        if (url != null) {
                            v.add(url);
                        }
                    }
                    if (v.size() > 0) {
                        ret = new URL[v.size()];
                        ret = v.toArray(ret);
                    }
                }
                catch (final IOException ex) {}
                catch (final SecurityException ex2) {}
                return ret;
            }
        });
    }
    
    public static URL[] getSystemResources(final String name) {
        return AccessController.doPrivileged((PrivilegedAction<URL[]>)new PrivilegedAction<URL[]>() {
            @Override
            public URL[] run() {
                URL[] ret = null;
                try {
                    final List<URL> v = new ArrayList<URL>();
                    final Enumeration<URL> e = ClassLoader.getSystemResources(name);
                    while (e != null && e.hasMoreElements()) {
                        final URL url = e.nextElement();
                        if (url != null) {
                            v.add(url);
                        }
                    }
                    if (v.size() > 0) {
                        ret = new URL[v.size()];
                        ret = v.toArray(ret);
                    }
                }
                catch (final IOException ex) {}
                catch (final SecurityException ex2) {}
                return ret;
            }
        });
    }
    
    public static InputStream openStream(final URL url) throws IOException {
        try {
            return AccessController.doPrivileged((PrivilegedExceptionAction<InputStream>)new PrivilegedExceptionAction<InputStream>() {
                @Override
                public InputStream run() throws IOException {
                    return url.openStream();
                }
            });
        }
        catch (final PrivilegedActionException e) {
            throw (IOException)e.getException();
        }
    }
}
