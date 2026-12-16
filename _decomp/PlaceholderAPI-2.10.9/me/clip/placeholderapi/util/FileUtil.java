// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.util;

import org.jetbrains.annotations.Nullable;
import java.io.IOException;
import java.util.Iterator;
import java.util.jar.JarEntry;
import java.util.List;
import java.net.URLClassLoader;
import java.net.URL;
import java.util.jar.JarInputStream;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import java.io.File;

public class FileUtil
{
    @Nullable
    public static <T> Class<? extends T> findClass(@NotNull final File file, @NotNull final Class<T> clazz) throws IOException, ClassNotFoundException {
        if (!file.exists()) {
            return null;
        }
        final URL jar = file.toURI().toURL();
        final List<String> matches = new ArrayList<String>();
        final List<Class<? extends T>> classes = new ArrayList<Class<? extends T>>();
        try (final JarInputStream stream = new JarInputStream(jar.openStream());
             final URLClassLoader loader = new URLClassLoader(new URL[] { jar }, clazz.getClassLoader())) {
            JarEntry entry;
            while ((entry = stream.getNextJarEntry()) != null) {
                final String name = entry.getName();
                if (name != null && !name.isEmpty()) {
                    if (!name.endsWith(".class")) {
                        continue;
                    }
                    matches.add(name.substring(0, name.lastIndexOf(46)).replace('/', '.'));
                }
            }
            for (final String match : matches) {
                try {
                    final Class<?> loaded = loader.loadClass(match);
                    if (!clazz.isAssignableFrom(loaded)) {
                        continue;
                    }
                    classes.add(loaded.asSubclass(clazz));
                }
                catch (final NoClassDefFoundError noClassDefFoundError) {}
            }
        }
        return classes.isEmpty() ? null : classes.get(0);
    }
}
