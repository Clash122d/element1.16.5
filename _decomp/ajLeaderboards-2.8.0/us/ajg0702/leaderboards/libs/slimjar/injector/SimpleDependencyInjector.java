// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector;

import java.io.File;
import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import java.util.Collection;
import java.net.URISyntaxException;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import us.ajg0702.leaderboards.libs.slimjar.injector.helper.InjectionHelper;
import us.ajg0702.leaderboards.libs.slimjar.resolver.ResolutionResult;
import java.util.Map;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.DependencyData;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.Injectable;
import us.ajg0702.leaderboards.libs.slimjar.injector.helper.InjectionHelperFactory;

public final class SimpleDependencyInjector implements DependencyInjector
{
    private final InjectionHelperFactory injectionHelperFactory;
    
    public SimpleDependencyInjector(final InjectionHelperFactory injectionHelperFactory) {
        this.injectionHelperFactory = injectionHelperFactory;
    }
    
    @Override
    public void inject(final Injectable injectable, final DependencyData data, final Map<String, ResolutionResult> preResolvedResults) throws ReflectiveOperationException, NoSuchAlgorithmException, IOException, URISyntaxException {
        final InjectionHelper helper = this.injectionHelperFactory.create(data, preResolvedResults);
        this.injectDependencies(injectable, helper, data.getDependencies());
    }
    
    private void injectDependencies(final Injectable injectable, final InjectionHelper injectionHelper, final Collection<Dependency> dependencies) throws ReflectiveOperationException {
        for (final Dependency dependency : dependencies) {
            try {
                final File depJar = injectionHelper.fetch(dependency);
                if (depJar == null) {
                    continue;
                }
                injectable.inject(depJar.toURI().toURL());
                this.injectDependencies(injectable, injectionHelper, dependency.getTransitive());
            }
            catch (final IOException e) {
                throw new InjectionFailedException(dependency, e);
            }
            catch (final IllegalAccessException | InvocationTargetException | URISyntaxException e2) {
                e2.printStackTrace();
            }
        }
    }
}
