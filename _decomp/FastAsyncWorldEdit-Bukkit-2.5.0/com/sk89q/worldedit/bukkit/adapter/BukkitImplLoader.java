// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.Iterator;
import java.net.URL;
import java.io.IOException;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import com.sk89q.worldedit.util.io.Closer;
import java.io.File;
import com.fastasyncworldedit.bukkit.util.MinecraftVersion;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;

public class BukkitImplLoader
{
    private static final Logger LOGGER;
    private final List<String> adapterCandidates;
    private final String minorMCVersion;
    private int zeroth;
    private String customCandidate;
    private static final String SEARCH_PACKAGE = "com.sk89q.worldedit.bukkit.adapter.impl.fawe";
    private static final String SEARCH_PACKAGE_DOT = "com.sk89q.worldedit.bukkit.adapter.impl.fawe.";
    private static final String SEARCH_PATH;
    private static final String CLASS_SUFFIX = ".class";
    private static final String LOAD_ERROR_MESSAGE = "\n**********************************************\n** This FastAsyncWorldEdit version does not fully support your version of Bukkit.\n** You can fix this by:\n** - Updating your server version (Check /version to see how many versions you are behind)\n** - Updating FAWE\n**\n** When working with blocks or undoing, chests will be empty, signs\n** will be blank, and so on. There will be no support for entity\n** and block property-related functions.\n**********************************************\n";
    
    public BukkitImplLoader() {
        this.adapterCandidates = new ArrayList<String>();
        this.minorMCVersion = String.valueOf(MinecraftVersion.getCurrent().getMinor());
        this.zeroth = 0;
        this.addDefaults();
    }
    
    private void addDefaults() {
        final String className = System.getProperty("worldedit.bukkit.adapter");
        if (className != null) {
            this.customCandidate = className;
            this.zeroth = 1;
            this.adapterCandidates.add(className);
            BukkitImplLoader.LOGGER.info("-Dworldedit.bukkit.adapter used to add " + className + " to the list of available Bukkit adapters");
        }
    }
    
    public void addFromJar(final File file) throws IOException {
        final Closer closer = Closer.create();
        final JarFile jar = closer.register(new JarFile(file));
        try {
            final Enumeration<JarEntry> entries = jar.entries();
            while (entries.hasMoreElements()) {
                final JarEntry jarEntry = entries.nextElement();
                String className = jarEntry.getName().replaceAll("[/\\\\]+", ".");
                if (className.startsWith("com.sk89q.worldedit.bukkit.adapter.impl.fawe.")) {
                    if (jarEntry.isDirectory()) {
                        continue;
                    }
                    final int beginIndex = 0;
                    final int endIndex = className.length() - ".class".length();
                    className = className.substring(beginIndex, endIndex);
                    if (className.contains(this.minorMCVersion)) {
                        this.adapterCandidates.add(this.zeroth, className);
                    }
                    else {
                        this.adapterCandidates.add(className);
                    }
                }
            }
        }
        finally {
            closer.close();
        }
    }
    
    public void addFromPath(final ClassLoader classLoader) throws IOException {
        final Enumeration<URL> resources = classLoader.getResources(BukkitImplLoader.SEARCH_PATH);
        while (resources.hasMoreElements()) {
            final File file = new File(resources.nextElement().getFile());
            this.addFromPath(file);
        }
    }
    
    private void addFromPath(final File file) {
        final String resource = "com.sk89q.worldedit.bukkit.adapter.impl.fawe." + file.getName();
        if (file.isDirectory()) {
            final File[] files = file.listFiles();
            if (files != null) {
                for (final File child : files) {
                    this.addFromPath(child);
                }
            }
        }
        else if (resource.endsWith(".class")) {
            final int beginIndex = 0;
            final int endIndex = resource.length() - ".class".length();
            final String className = resource.substring(beginIndex, endIndex);
            if (className.contains(this.minorMCVersion)) {
                this.adapterCandidates.add(this.zeroth, className);
            }
            else {
                this.adapterCandidates.add(className);
            }
        }
    }
    
    public BukkitImplAdapter loadAdapter() throws AdapterLoadException {
        for (String className : this.adapterCandidates) {
            try {
                final Class<?> cls = Class.forName(className);
                if (cls.isSynthetic()) {
                    continue;
                }
                if (BukkitImplAdapter.class.isAssignableFrom(cls)) {
                    return (BukkitImplAdapter)cls.newInstance();
                }
                continue;
            }
            catch (final ClassNotFoundException e) {
                BukkitImplLoader.LOGGER.warn("Failed to load the Bukkit adapter class '" + className + "' that is not supposed to be missing", (Throwable)e);
            }
            catch (final IllegalAccessException e2) {
                BukkitImplLoader.LOGGER.warn("Failed to load the Bukkit adapter class '" + className + "' that is not supposed to be raising this error", (Throwable)e2);
            }
            catch (final Throwable e3) {
                if (!className.equals(this.customCandidate)) {
                    continue;
                }
                BukkitImplLoader.LOGGER.warn("Failed to load the Bukkit adapter class '" + className, e3);
            }
        }
        throw new AdapterLoadException("\n**********************************************\n** This FastAsyncWorldEdit version does not fully support your version of Bukkit.\n** You can fix this by:\n** - Updating your server version (Check /version to see how many versions you are behind)\n** - Updating FAWE\n**\n** When working with blocks or undoing, chests will be empty, signs\n** will be blank, and so on. There will be no support for entity\n** and block property-related functions.\n**********************************************\n");
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        SEARCH_PATH = "com.sk89q.worldedit.bukkit.adapter.impl.fawe".replace(".", "/");
    }
}
