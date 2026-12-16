// 
// Decompiled by Procyon v0.6.0
// 

package clib.net.byteflux.libby.classloader;

import java.net.MalformedURLException;
import java.nio.file.Path;
import java.util.Objects;
import java.net.URL;
import java.net.URLClassLoader;

public class IsolatedClassLoader extends URLClassLoader
{
    public IsolatedClassLoader(final URL... urls) {
        super(Objects.requireNonNull(urls, "urls"), ClassLoader.getSystemClassLoader().getParent());
    }
    
    public void addURL(final URL url) {
        super.addURL(url);
    }
    
    public void addPath(final Path path) {
        try {
            this.addURL(Objects.requireNonNull(path, "path").toUri().toURL());
        }
        catch (final MalformedURLException e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    static {
        ClassLoader.registerAsParallelCapable();
    }
}
