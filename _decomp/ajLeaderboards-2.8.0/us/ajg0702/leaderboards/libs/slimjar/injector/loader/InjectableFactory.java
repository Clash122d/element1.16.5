// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector.loader;

import us.ajg0702.leaderboards.libs.slimjar.app.builder.ApplicationBuilder;
import java.net.URLClassLoader;
import java.net.URISyntaxException;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import java.util.Collection;
import java.nio.file.Path;

public final class InjectableFactory
{
    private InjectableFactory() {
    }
    
    public static Injectable create(final Path downloadPath, final Collection<Repository> repositories) throws ReflectiveOperationException, NoSuchAlgorithmException, IOException, URISyntaxException {
        return create(downloadPath, repositories, InjectableFactory.class.getClassLoader());
    }
    
    public static Injectable create(final Path downloadPath, final Collection<Repository> repositories, final ClassLoader classLoader) throws URISyntaxException, ReflectiveOperationException, NoSuchAlgorithmException, IOException {
        final boolean isJigsawActive = isJigsawActive();
        Injectable injectable = null;
        if (isJigsawActive && classLoader instanceof URLClassLoader) {
            injectable = new WrappedInjectableClassLoader((URLClassLoader)ApplicationBuilder.class.getClassLoader());
        }
        else if (isUnsafeAvailable() && classLoader instanceof URLClassLoader) {
            try {
                injectable = UnsafeInjectable.create((URLClassLoader)classLoader);
            }
            catch (final Exception ex) {}
        }
        if (injectable == null) {
            injectable = InstrumentationInjectable.create(downloadPath, repositories);
        }
        return injectable;
    }
    
    private static boolean isJigsawActive() {
        try {
            Class.forName("java.lang.Module");
        }
        catch (final ClassNotFoundException e) {
            return true;
        }
        return false;
    }
    
    private static boolean isUnsafeAvailable() {
        try {
            Class.forName("sun.misc.Unsafe");
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
        return true;
    }
}
