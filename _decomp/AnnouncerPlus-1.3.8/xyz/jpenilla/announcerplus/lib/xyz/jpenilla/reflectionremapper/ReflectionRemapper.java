// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper;

import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.util.Util;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree.MappingTree;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.io.Reader;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree.MemoryMappingTree;
import java.io.InputStream;
import java.util.function.UnaryOperator;
import java.util.Objects;

public interface ReflectionRemapper
{
    String remapClassName(final String className);
    
    String remapFieldName(final Class<?> holdingClass, final String fieldName);
    
    String remapMethodName(final Class<?> holdingClass, final String methodName, final Class<?>... paramTypes);
    
    default String remapClassOrArrayName(final String name) {
        Objects.requireNonNull(name, "name");
        if (name.isEmpty()) {
            return name;
        }
        if (name.charAt(0) == '[') {
            final int last = name.lastIndexOf(91);
            try {
                if (name.charAt(last + 1) == 'L') {
                    final String cls = name.substring(last + 2, name.length() - 1);
                    return name.substring(0, last + 2) + this.remapClassName(cls) + ';';
                }
            }
            catch (final IndexOutOfBoundsException ex) {
                return name;
            }
            return name;
        }
        return this.remapClassName(name);
    }
    
    default ReflectionRemapper withClassNamePreprocessor(final UnaryOperator<String> preprocessor) {
        return new ClassNamePreprocessingReflectionRemapper(this, preprocessor);
    }
    
    default ReflectionRemapper noop() {
        return NoopReflectionRemapper.INSTANCE;
    }
    
    default ReflectionRemapper forMappings(final InputStream mappings, final String fromNamespace, final String toNamespace) {
        try {
            final MemoryMappingTree tree = new MemoryMappingTree(true);
            tree.setSrcNamespace(fromNamespace);
            tree.setDstNamespaces(new ArrayList<String>(Collections.singletonList(toNamespace)));
            MappingReader.read(new InputStreamReader(mappings, StandardCharsets.UTF_8), tree);
            return ReflectionRemapperImpl.fromMappingTree(tree, fromNamespace, toNamespace);
        }
        catch (final IOException ex) {
            throw new RuntimeException("Failed to read mappings.", ex);
        }
    }
    
    default ReflectionRemapper forMappings(final Path mappings, final String fromNamespace, final String toNamespace) {
        try (final InputStream stream = Files.newInputStream(mappings, new OpenOption[0])) {
            return forMappings(stream, fromNamespace, toNamespace);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    default ReflectionRemapper forPaperReobfMappings(final Path mappings) {
        if (Util.mojangMapped()) {
            return noop();
        }
        return forMappings(mappings, "mojang+yarn", "spigot");
    }
    
    default ReflectionRemapper forPaperReobfMappings(final InputStream mappings) {
        if (Util.mojangMapped()) {
            return noop();
        }
        return forMappings(mappings, "mojang+yarn", "spigot");
    }
    
    default ReflectionRemapper forReobfMappingsInPaperJar() {
        if (Util.mojangMapped()) {
            return noop();
        }
        Class<?> craftServerClass;
        try {
            final Class<?> bukkitClass = Class.forName("org.bukkit.Bukkit");
            final Method getServerMethod = bukkitClass.getDeclaredMethod("getServer", (Class<?>[])new Class[0]);
            craftServerClass = getServerMethod.invoke(null, new Object[0]).getClass();
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
        try (final InputStream reobfIn = craftServerClass.getClassLoader().getResourceAsStream("META-INF/mappings/reobf.tiny")) {
            if (reobfIn == null) {
                throw new IllegalStateException("Could not find mappings in expected location.");
            }
            return forPaperReobfMappings(reobfIn);
        }
        catch (final IOException e2) {
            throw new RuntimeException(e2);
        }
    }
}
