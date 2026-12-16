// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util;

import java.util.HashMap;
import java.io.InputStream;
import java.util.Enumeration;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.IOUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.io.IOException;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class Service
{
    static Map<String, List<String>> classMap;
    static Map<String, List<Object>> instanceMap;
    
    private Service() {
    }
    
    public static synchronized Iterator<Object> providers(final Class<?> cls) {
        final String serviceFile = getServiceFilename(cls);
        List<Object> l = Service.instanceMap.get(serviceFile);
        if (l != null) {
            return l.iterator();
        }
        l = new ArrayList<Object>();
        Service.instanceMap.put(serviceFile, l);
        final ClassLoader cl = getClassLoader(cls);
        if (cl != null) {
            final List<String> names = getProviderNames(cls, cl);
            for (final String name : names) {
                try {
                    final Object obj = cl.loadClass(name).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                    l.add(obj);
                }
                catch (final Exception ex) {}
            }
        }
        return l.iterator();
    }
    
    public static synchronized Iterator<String> providerNames(final Class<?> cls) {
        final String serviceFile = getServiceFilename(cls);
        List<String> l = Service.classMap.get(serviceFile);
        if (l != null) {
            return l.iterator();
        }
        l = new ArrayList<String>();
        Service.classMap.put(serviceFile, l);
        l.addAll(getProviderNames(cls));
        return l.iterator();
    }
    
    @Deprecated
    public static Iterator<?> providers(final Class<?> cls, final boolean returnInstances) {
        return (Iterator<?>)(returnInstances ? providers(cls) : providerNames(cls));
    }
    
    private static List<String> getProviderNames(final Class<?> cls) {
        return getProviderNames(cls, getClassLoader(cls));
    }
    
    private static List<String> getProviderNames(final Class<?> cls, final ClassLoader cl) {
        final List<String> l = new ArrayList<String>();
        if (cl == null) {
            return l;
        }
        Enumeration<URL> e;
        try {
            e = cl.getResources(getServiceFilename(cls));
        }
        catch (final IOException ioe) {
            return l;
        }
        while (e.hasMoreElements()) {
            try {
                final URL u = e.nextElement();
                final InputStream is = u.openStream();
                final Reader r = new InputStreamReader(is, "UTF-8");
                final BufferedReader br = new BufferedReader(r);
                try {
                    for (String line = br.readLine(); line != null; line = br.readLine()) {
                        final int idx = line.indexOf(35);
                        if (idx != -1) {
                            line = line.substring(0, idx);
                        }
                        line = line.trim();
                        if (line.length() != 0) {
                            l.add(line);
                        }
                    }
                }
                finally {
                    IOUtils.closeQuietly(br);
                    IOUtils.closeQuietly(is);
                }
            }
            catch (final Exception ex) {}
        }
        return l;
    }
    
    private static ClassLoader getClassLoader(final Class<?> cls) {
        ClassLoader cl = null;
        try {
            cl = cls.getClassLoader();
        }
        catch (final SecurityException ex) {}
        if (cl == null) {
            cl = Service.class.getClassLoader();
        }
        if (cl == null) {
            cl = ClassLoader.getSystemClassLoader();
        }
        return cl;
    }
    
    private static String getServiceFilename(final Class<?> cls) {
        return "META-INF/services/" + cls.getName();
    }
    
    static {
        Service.classMap = new HashMap<String, List<String>>();
        Service.instanceMap = new HashMap<String, List<Object>>();
    }
}
