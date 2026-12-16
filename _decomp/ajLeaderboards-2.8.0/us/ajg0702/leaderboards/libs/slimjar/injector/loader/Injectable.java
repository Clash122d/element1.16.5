// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector.loader;

import java.net.URLClassLoader;
import java.net.URISyntaxException;
import java.lang.reflect.InvocationTargetException;
import java.io.IOException;
import java.net.URL;

public interface Injectable
{
    void inject(final URL p0) throws IOException, InvocationTargetException, IllegalAccessException, URISyntaxException;
    
    default WrappedInjectableClassLoader wrap(final URLClassLoader classLoader) {
        return new WrappedInjectableClassLoader(classLoader);
    }
}
