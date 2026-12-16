// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util;

import java.util.Collections;
import java.util.Vector;
import java.util.List;
import java.util.Enumeration;
import java.util.Iterator;
import java.io.IOException;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

public final class ClasspathResource
{
    private final Map contentMappings;
    private static final String MANIFEST_PATH = "META-INF/MANIFEST.MF";
    private static final String CONTENT_TYPE_KEY = "Content-Type";
    private static ClasspathResource classpathResource;
    
    private ClasspathResource() {
        this.contentMappings = new HashMap();
        this.loadManifests();
    }
    
    public static synchronized ClasspathResource getInstance() {
        if (ClasspathResource.classpathResource == null) {
            ClasspathResource.classpathResource = new ClasspathResource();
        }
        return ClasspathResource.classpathResource;
    }
    
    private Set getClassLoadersForResources() {
        final Set v = new HashSet();
        try {
            final ClassLoader l = ClassLoader.getSystemClassLoader();
            if (l != null) {
                v.add(l);
            }
        }
        catch (final SecurityException ex) {}
        try {
            final ClassLoader l = Thread.currentThread().getContextClassLoader();
            if (l != null) {
                v.add(l);
            }
        }
        catch (final SecurityException ex2) {}
        try {
            final ClassLoader l = ClasspathResource.class.getClassLoader();
            if (l != null) {
                v.add(l);
            }
        }
        catch (final SecurityException ex3) {}
        return v;
    }
    
    private void loadManifests() {
        try {
            for (final Object o1 : this.getClassLoadersForResources()) {
                final ClassLoader classLoader = (ClassLoader)o1;
                final Enumeration e = classLoader.getResources("META-INF/MANIFEST.MF");
                while (e.hasMoreElements()) {
                    final URL u = e.nextElement();
                    try {
                        final Manifest manifest = new Manifest(u.openStream());
                        final Map entries = manifest.getEntries();
                        for (final Object o2 : entries.entrySet()) {
                            final Map.Entry entry = (Map.Entry)o2;
                            final String name = entry.getKey();
                            final Attributes attributes = entry.getValue();
                            final String contentType = attributes.getValue("Content-Type");
                            if (contentType != null) {
                                this.addToMapping(contentType, name, classLoader);
                            }
                        }
                    }
                    catch (final IOException ex) {}
                }
            }
        }
        catch (final IOException ex2) {}
    }
    
    private void addToMapping(final String contentType, final String name, final ClassLoader classLoader) {
        List existingFiles = this.contentMappings.get(contentType);
        if (existingFiles == null) {
            existingFiles = new Vector();
            this.contentMappings.put(contentType, existingFiles);
        }
        final URL url = classLoader.getResource(name);
        if (url != null) {
            existingFiles.add(url);
        }
    }
    
    public List listResourcesOfMimeType(final String mimeType) {
        final List content = this.contentMappings.get(mimeType);
        if (content == null) {
            return Collections.EMPTY_LIST;
        }
        return content;
    }
}
