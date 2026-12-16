// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

import java.util.function.Supplier;
import javax.annotation.Nullable;
import java.util.jar.Manifest;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.JarURLConnection;
import java.net.URL;
import java.util.jar.Attributes;

public class WorldEditManifest
{
    public static final String WORLD_EDIT_VERSION = "WorldEdit-Version";
    public static final String WORLD_EDIT_KIND = "WorldEdit-Kind";
    private final String worldEditVersion;
    private final Kind worldEditKind;
    
    public static WorldEditManifest load() {
        final Attributes attributes = readAttributes();
        Kind kind;
        try {
            kind = Kind.valueOf(readAttribute(attributes, "WorldEdit-Kind", () -> "UNKNOWN"));
        }
        catch (final IllegalArgumentException e) {
            kind = Kind.UNKNOWN;
        }
        return new WorldEditManifest(readAttribute(attributes, "WorldEdit-Version", () -> "(unknown)"), kind);
    }
    
    @Nullable
    private static Attributes readAttributes() {
        final Class<WorldEditManifest> clazz = WorldEditManifest.class;
        final String className = clazz.getSimpleName() + ".class";
        final String classPath = clazz.getResource(className).toString();
        if (!classPath.startsWith("jar")) {
            return null;
        }
        try {
            final URL url = new URL(classPath);
            final JarURLConnection jarConnection = (JarURLConnection)url.openConnection();
            final Manifest manifest = jarConnection.getManifest();
            return manifest.getMainAttributes();
        }
        catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }
    
    private static String readAttribute(@Nullable final Attributes attributes, final String name, final Supplier<String> defaultAction) {
        if (attributes == null) {
            return defaultAction.get();
        }
        final String value = attributes.getValue(name);
        return (value != null) ? value : defaultAction.get();
    }
    
    private WorldEditManifest(final String worldEditVersion, final Kind worldEditKind) {
        this.worldEditVersion = worldEditVersion;
        this.worldEditKind = worldEditKind;
    }
    
    public String getWorldEditVersion() {
        return this.worldEditVersion;
    }
    
    public Kind getWorldEditKind() {
        return this.worldEditKind;
    }
    
    public enum Kind
    {
        MOD("mods"), 
        PLUGIN("plugins"), 
        UNKNOWN("mods/plugins");
        
        public final String folderName;
        
        private Kind(final String folderName) {
            this.folderName = folderName;
        }
    }
}
