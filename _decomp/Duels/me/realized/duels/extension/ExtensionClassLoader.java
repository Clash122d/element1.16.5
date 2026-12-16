// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.extension;

import lombok.Generated;
import java.util.Enumeration;
import java.security.CodeSigner;
import java.io.InputStream;
import java.util.jar.JarEntry;
import java.security.CodeSource;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.google.common.io.ByteStreams;
import java.util.zip.ZipEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.io.File;
import me.realized.duels.api.extension.DuelsExtension;
import java.util.Map;
import java.net.URL;
import java.util.jar.Manifest;
import java.util.jar.JarFile;
import java.net.URLClassLoader;

public class ExtensionClassLoader extends URLClassLoader
{
    private final JarFile jar;
    private final Manifest manifest;
    private final URL url;
    private final Map<String, Class<?>> classes;
    private final DuelsExtension extension;
    
    ExtensionClassLoader(final File file, final ExtensionInfo info, final ClassLoader parent) throws Exception {
        super(new URL[] { file.toURI().toURL() }, parent);
        this.classes = new ConcurrentHashMap<String, Class<?>>();
        this.jar = new JarFile(file);
        this.manifest = this.jar.getManifest();
        this.url = file.toURI().toURL();
        final Class<?> mainClass = Class.forName(info.getMain(), true, this);
        if (!DuelsExtension.class.isAssignableFrom(mainClass)) {
            throw new RuntimeException(mainClass.getName() + " does not extend DuelsExtension");
        }
        this.extension = (DuelsExtension)mainClass.asSubclass(DuelsExtension.class).newInstance();
    }
    
    @Override
    protected Class<?> findClass(final String name) throws ClassNotFoundException {
        Class<?> result = this.classes.get(name);
        if (result == null) {
            final String path = name.replace('.', '/').concat(".class");
            final JarEntry entry = this.jar.getJarEntry(path);
            if (entry != null) {
                byte[] classBytes;
                try (final InputStream inputStream = this.jar.getInputStream(entry)) {
                    classBytes = ByteStreams.toByteArray(inputStream);
                }
                catch (final IOException ex) {
                    throw new ClassNotFoundException(name, ex);
                }
                final int dot = name.lastIndexOf(46);
                if (dot != -1) {
                    final String pkgName = name.substring(0, dot);
                    if (this.getPackage(pkgName) == null) {
                        try {
                            if (this.manifest != null) {
                                this.definePackage(pkgName, this.manifest, this.url);
                            }
                            else {
                                this.definePackage(pkgName, null, null, null, null, null, null, null);
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            if (this.getPackage(pkgName) == null) {
                                throw new IllegalStateException("Cannot find package " + pkgName);
                            }
                        }
                    }
                }
                final CodeSigner[] signers = entry.getCodeSigners();
                final CodeSource source = new CodeSource(this.url, signers);
                result = this.defineClass(name, classBytes, 0, classBytes.length, source);
                if (result == null) {
                    result = super.findClass(name);
                }
                this.classes.put(name, result);
            }
        }
        return result;
    }
    
    @Override
    public URL getResource(final String name) {
        return this.findResource(name);
    }
    
    @Override
    public Enumeration<URL> getResources(final String name) throws IOException {
        return this.findResources(name);
    }
    
    @Override
    public void close() throws IOException {
        try {
            super.close();
        }
        finally {
            this.jar.close();
        }
    }
    
    @Generated
    public DuelsExtension getExtension() {
        return this.extension;
    }
}
