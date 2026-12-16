// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.luckperms.common.loader;

import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.io.IOException;
import java.nio.file.attribute.FileAttribute;
import java.lang.reflect.Constructor;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.net.URL;
import java.net.URLClassLoader;

public class JarInJarClassLoader extends URLClassLoader
{
    public JarInJarClassLoader(final ClassLoader loaderClassLoader, final String jarResourcePath) throws LoadingException {
        super(new URL[] { extractJar(loaderClassLoader, jarResourcePath) }, loaderClassLoader);
    }
    
    public void addJarToClasspath(final URL url) {
        this.addURL(url);
    }
    
    public void deleteJarResource() {
        final URL[] urls = this.getURLs();
        if (urls.length == 0) {
            return;
        }
        try {
            final Path path = Paths.get(urls[0].toURI());
            Files.deleteIfExists(path);
        }
        catch (final Exception ex) {}
    }
    
    public <T> LoaderBootstrap instantiatePlugin(final String bootstrapClass, final Class<T> loaderPluginType, final T loaderPlugin) throws LoadingException {
        Class<? extends LoaderBootstrap> plugin;
        try {
            plugin = this.loadClass(bootstrapClass).asSubclass(LoaderBootstrap.class);
        }
        catch (final ReflectiveOperationException e) {
            throw new LoadingException("Unable to load bootstrap class", e);
        }
        Constructor<? extends LoaderBootstrap> constructor;
        try {
            constructor = plugin.getConstructor(loaderPluginType);
        }
        catch (final ReflectiveOperationException e2) {
            throw new LoadingException("Unable to get bootstrap constructor", e2);
        }
        try {
            return (LoaderBootstrap)constructor.newInstance(loaderPlugin);
        }
        catch (final ReflectiveOperationException e2) {
            throw new LoadingException("Unable to create bootstrap plugin instance", e2);
        }
    }
    
    private static URL extractJar(final ClassLoader loaderClassLoader, final String jarResourcePath) throws LoadingException {
        final URL jarInJar = loaderClassLoader.getResource(jarResourcePath);
        if (jarInJar == null) {
            throw new LoadingException("Could not locate jar-in-jar");
        }
        Path path;
        try {
            path = Files.createTempFile("luckperms-jarinjar", ".jar.tmp", (FileAttribute<?>[])new FileAttribute[0]);
        }
        catch (final IOException e) {
            throw new LoadingException("Unable to create a temporary file", e);
        }
        path.toFile().deleteOnExit();
        try (final InputStream in = jarInJar.openStream()) {
            Files.copy(in, path, StandardCopyOption.REPLACE_EXISTING);
        }
        catch (final IOException e) {
            throw new LoadingException("Unable to copy jar-in-jar to temporary path", e);
        }
        try {
            return path.toUri().toURL();
        }
        catch (final MalformedURLException e2) {
            throw new LoadingException("Unable to get URL from path", e2);
        }
    }
    
    static {
        ClassLoader.registerAsParallelCapable();
    }
}
