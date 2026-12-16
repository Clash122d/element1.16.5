// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector.loader;

import java.util.Iterator;
import java.util.HashMap;
import java.util.Collection;
import java.util.Collections;
import java.net.URL;
import java.util.Map;

public final class IsolatedInjectableClassLoader extends InjectableClassLoader
{
    private final Map<String, Class<?>> delegatesMap;
    
    public IsolatedInjectableClassLoader() {
        this(new URL[0]);
    }
    
    public IsolatedInjectableClassLoader(final URL... urls) {
        this(urls, (Collection<Class<?>>)Collections.emptySet());
    }
    
    public IsolatedInjectableClassLoader(final URL[] urls, final Collection<Class<?>> delegates) {
        this(urls, ClassLoader.getSystemClassLoader().getParent(), delegates);
    }
    
    public IsolatedInjectableClassLoader(final URL[] urls, final ClassLoader parent, final Collection<Class<?>> delegates) {
        super(urls, parent);
        this.delegatesMap = new HashMap<String, Class<?>>();
        for (final Class<?> clazz : delegates) {
            this.delegatesMap.put(clazz.getName(), clazz);
        }
    }
    
    @Override
    protected Class<?> loadClass(final String name, final boolean resolve) throws ClassNotFoundException {
        final Class<?> loaded = this.findLoadedClass(name);
        if (loaded != null) {
            return loaded;
        }
        final Class<?> delegate = this.delegatesMap.get(name);
        if (delegate != null) {
            return delegate;
        }
        return super.loadClass(name, resolve);
    }
}
