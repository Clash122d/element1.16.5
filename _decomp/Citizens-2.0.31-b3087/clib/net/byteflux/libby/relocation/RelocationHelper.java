// 
// Decompiled by Procyon v0.6.0
// 

package clib.net.byteflux.libby.relocation;

import java.util.Iterator;
import java.util.List;
import java.util.LinkedList;
import java.nio.file.Path;
import java.util.Collection;
import java.io.File;
import clib.net.byteflux.libby.Library;
import clib.net.byteflux.libby.classloader.IsolatedClassLoader;
import java.net.URL;
import java.util.Objects;
import clib.net.byteflux.libby.LibraryManager;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;

public class RelocationHelper
{
    private final Constructor<?> jarRelocatorConstructor;
    private final Method jarRelocatorRunMethod;
    private final Constructor<?> relocationConstructor;
    
    public RelocationHelper(final LibraryManager libraryManager) {
        Objects.requireNonNull(libraryManager, "libraryManager");
        final IsolatedClassLoader classLoader = new IsolatedClassLoader(new URL[0]);
        classLoader.addPath(libraryManager.downloadLibrary(Library.builder().groupId("org.ow2.asm").artifactId("asm-commons").version("9.2").checksum("vkzlMTiiOLtSLNeBz5Hzulzi9sqT7GLUahYqEnIl4KY=").repository("https://repo1.maven.org/maven2/").build()));
        classLoader.addPath(libraryManager.downloadLibrary(Library.builder().groupId("org.ow2.asm").artifactId("asm").version("9.2").checksum("udT+TXGTjfOIOfDspCqqpkz4sxPWeNoDbwyzyhmbR/U=").repository("https://repo1.maven.org/maven2/").build()));
        classLoader.addPath(libraryManager.downloadLibrary(Library.builder().groupId("me.lucko").artifactId("jar-relocator").version("1.5").checksum("0D6eM99gKpEYFNDydgnto3Df0ygZGdRVqy5ahtj0oIs=").repository("https://repo1.maven.org/maven2/").build()));
        try {
            final Class<?> jarRelocatorClass = classLoader.loadClass("me.lucko.jarrelocator.JarRelocator");
            final Class<?> relocationClass = classLoader.loadClass("me.lucko.jarrelocator.Relocation");
            this.jarRelocatorConstructor = jarRelocatorClass.getConstructor(File.class, File.class, Collection.class);
            this.jarRelocatorRunMethod = jarRelocatorClass.getMethod("run", (Class<?>[])new Class[0]);
            this.relocationConstructor = relocationClass.getConstructor(String.class, String.class, Collection.class, Collection.class);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    public void relocate(final Path in, final Path out, final Collection<Relocation> relocations) {
        Objects.requireNonNull(in, "in");
        Objects.requireNonNull(out, "out");
        Objects.requireNonNull(relocations, "relocations");
        try {
            final List<Object> rules = new LinkedList<Object>();
            for (final Relocation relocation : relocations) {
                rules.add(this.relocationConstructor.newInstance(relocation.getPattern(), relocation.getRelocatedPattern(), relocation.getIncludes(), relocation.getExcludes()));
            }
            this.jarRelocatorRunMethod.invoke(this.jarRelocatorConstructor.newInstance(in.toFile(), out.toFile(), rules), new Object[0]);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
}
