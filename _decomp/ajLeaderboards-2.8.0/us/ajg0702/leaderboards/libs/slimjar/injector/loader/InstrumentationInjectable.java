// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector.loader;

import java.security.NoSuchAlgorithmException;
import us.ajg0702.leaderboards.libs.slimjar.injector.agent.InstrumentationFactory;
import us.ajg0702.leaderboards.libs.slimjar.injector.agent.ByteBuddyInstrumentationFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.facade.ReflectiveJarRelocatorFacadeFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import java.util.Collection;
import java.nio.file.Path;
import java.net.URISyntaxException;
import java.io.IOException;
import java.util.jar.JarFile;
import java.io.File;
import java.net.URL;
import java.lang.instrument.Instrumentation;

public final class InstrumentationInjectable implements Injectable
{
    private final Instrumentation instrumentation;
    
    public InstrumentationInjectable(final Instrumentation instrumentation) {
        this.instrumentation = instrumentation;
    }
    
    @Override
    public void inject(final URL url) throws IOException, URISyntaxException {
        this.instrumentation.appendToSystemClassLoaderSearch(new JarFile(new File(url.toURI())));
    }
    
    public static Injectable create(final Path downloadPath, final Collection<Repository> repositories) throws IOException, NoSuchAlgorithmException, ReflectiveOperationException, URISyntaxException {
        return create(new ByteBuddyInstrumentationFactory(ReflectiveJarRelocatorFacadeFactory.create(downloadPath, repositories)));
    }
    
    public static Injectable create(final InstrumentationFactory factory) throws IOException, NoSuchAlgorithmException, ReflectiveOperationException, URISyntaxException {
        return new InstrumentationInjectable(factory.create());
    }
}
