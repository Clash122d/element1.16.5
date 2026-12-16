// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector.loader;

import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.lang.reflect.Method;
import java.net.URLClassLoader;

public final class WrappedInjectableClassLoader implements Injectable
{
    private final URLClassLoader urlClassLoader;
    private final Method addURLMethod;
    
    public WrappedInjectableClassLoader(final URLClassLoader urlClassLoader) {
        this.urlClassLoader = urlClassLoader;
        Method methodDefer;
        try {
            methodDefer = URLClassLoader.class.getDeclaredMethod("addURL", URL.class);
        }
        catch (final NoSuchMethodException e) {
            e.printStackTrace();
            methodDefer = null;
        }
        this.addURLMethod = methodDefer;
    }
    
    @Override
    public void inject(final URL url) throws InvocationTargetException, IllegalAccessException {
        this.addURLMethod.setAccessible(true);
        this.addURLMethod.invoke(this.urlClassLoader, url);
    }
}
