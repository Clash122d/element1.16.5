// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector.loader;

import java.net.URL;
import java.net.URLClassLoader;

public abstract class InjectableClassLoader extends URLClassLoader implements Injectable
{
    public InjectableClassLoader(final URL[] urls, final ClassLoader parent) {
        super(urls, parent);
    }
    
    @Override
    public void inject(final URL url) {
        this.addURL(url);
    }
    
    static {
        registerAsParallelCapable();
    }
}
