// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core;

import java.util.Iterator;
import org.by1337.blib.unsafe.PluginClasspathUtil;
import java.util.List;
import org.by1337.blib.core.unsafe.BLibUnsafeImpl;
import org.by1337.blib.net.RepositoryUtil;
import java.util.ArrayList;
import org.bukkit.plugin.Plugin;
import java.nio.file.Path;

public class LibLoader
{
    private static final String MAVEN_REPO = "https://repo1.maven.org/maven2";
    
    static void load(final Path libraries, final Plugin plugin) {
        final List<Path> files = new ArrayList<Path>();
        if (!isClassExist("org.objectweb.asm.tree.ClassNode")) {
            files.add(RepositoryUtil.downloadIfNotExist("https://repo1.maven.org/maven2", "org.ow2.asm", "asm-tree", "9.7.1", libraries));
            files.add(RepositoryUtil.downloadIfNotExist("https://repo1.maven.org/maven2", "org.ow2.asm", "asm", "9.7.1", libraries));
            files.add(RepositoryUtil.downloadIfNotExist("https://repo1.maven.org/maven2", "org.ow2.asm", "asm-commons", "9.7.1", libraries));
        }
        if (!isClassExist("org.joml.Vector3f")) {
            files.add(RepositoryUtil.downloadIfNotExist("https://repo1.maven.org/maven2", "org.joml", "joml", "1.10.8", libraries));
        }
        final PluginClasspathUtil pathUtil = BLibUnsafeImpl.INSTANCE.getPluginClasspathUtil();
        for (final Path file : files) {
            pathUtil.addUrl(plugin, file.toFile());
        }
    }
    
    private static boolean isClassExist(final String name) {
        try {
            Class.forName(name);
            return true;
        }
        catch (final Throwable t) {
            return false;
        }
    }
}
