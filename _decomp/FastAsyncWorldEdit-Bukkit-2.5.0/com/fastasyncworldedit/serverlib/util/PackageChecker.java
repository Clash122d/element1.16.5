// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.serverlib.util;

import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.net.URLConnection;
import java.util.Enumeration;
import java.io.IOException;
import java.util.logging.Level;
import java.util.zip.ZipEntry;
import java.net.JarURLConnection;
import java.net.URL;
import java.util.Iterator;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.logging.Logger;

public final class PackageChecker
{
    private static final Logger LOGGER;
    private static final String CLASS_EXTENSION = ".class";
    private static final Set<String> KNOWN_ENTRIES;
    
    private PackageChecker() {
    }
    
    private static void handleResource(final ImmutableSet.Builder<String> builder, final String resource) {
        if (resource.endsWith(".class")) {
            final int slash = resource.lastIndexOf("/");
            if (slash == -1) {
                return;
            }
            builder.add((Object)resource.substring(0, slash));
        }
        else if (resource.endsWith("/")) {
            builder.add((Object)resource.substring(0, resource.length() - 1));
        }
    }
    
    public static boolean packageExists(final String name) {
        final String path = name.replace(".", "/");
        for (final String knownEntry : PackageChecker.KNOWN_ENTRIES) {
            if (knownEntry.startsWith(path)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        LOGGER = Logger.getLogger(PackageChecker.class.getName());
        final ImmutableSet.Builder<String> builder = (ImmutableSet.Builder<String>)ImmutableSet.builder();
        try {
            final Enumeration<URL> urls = ClassLoader.getSystemClassLoader().getResources("META-INF");
            while (urls.hasMoreElements()) {
                final URL url = urls.nextElement();
                final URLConnection urlConnection = url.openConnection();
                if (!(urlConnection instanceof JarURLConnection)) {
                    continue;
                }
                final JarURLConnection connection = (JarURLConnection)urlConnection;
                try (final JarFile jar = connection.getJarFile()) {
                    final Enumeration<JarEntry> entries = jar.entries();
                    while (entries.hasMoreElements()) {
                        final ZipEntry entry = entries.nextElement();
                        final String resource = entry.toString();
                        if (resource.startsWith("/")) {
                            handleResource(builder, resource.substring(1));
                        }
                        else {
                            handleResource(builder, resource);
                        }
                    }
                    if (jar == null) {
                        continue;
                    }
                }
            }
        }
        catch (final IOException ex) {
            PackageChecker.LOGGER.log(Level.WARNING, "Couldn't scan for known JarEntries.", ex);
        }
        KNOWN_ENTRIES = (Set)builder.build();
    }
}
