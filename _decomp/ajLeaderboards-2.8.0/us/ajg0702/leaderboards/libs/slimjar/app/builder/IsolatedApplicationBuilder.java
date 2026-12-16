// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.app.builder;

import java.security.NoSuchAlgorithmException;
import java.net.URISyntaxException;
import java.io.IOException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.ResolutionResult;
import java.util.Map;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.resolution.PreResolutionDataProvider;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.DependencyData;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency.DependencyDataProvider;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.InjectableClassLoader;
import java.net.URL;
import us.ajg0702.leaderboards.libs.slimjar.injector.DependencyInjector;
import us.ajg0702.leaderboards.libs.slimjar.util.Parameters;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.Injectable;
import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.IsolatedInjectableClassLoader;
import java.util.Collections;
import us.ajg0702.leaderboards.libs.slimjar.util.Modules;
import us.ajg0702.leaderboards.libs.slimjar.app.Application;

public final class IsolatedApplicationBuilder extends ApplicationBuilder
{
    private final IsolationConfiguration isolationConfiguration;
    private final Object[] arguments;
    
    public IsolatedApplicationBuilder(final String applicationName, final IsolationConfiguration isolationConfiguration, final Object[] arguments) {
        super(applicationName);
        this.isolationConfiguration = isolationConfiguration;
        this.arguments = arguments.clone();
    }
    
    public Application buildApplication() throws IOException, ReflectiveOperationException, URISyntaxException, NoSuchAlgorithmException {
        final DependencyInjector injector = this.createInjector();
        final URL[] moduleUrls = Modules.extract(this.isolationConfiguration.getModuleExtractor(), this.isolationConfiguration.getModules());
        final InjectableClassLoader classLoader = new IsolatedInjectableClassLoader(moduleUrls, this.isolationConfiguration.getParentClassloader(), (Collection<Class<?>>)Collections.singleton(Application.class));
        final DependencyDataProvider dataProvider = this.getDataProviderFactory().create(this.getDependencyFileUrl());
        final DependencyData selfDependencyData = dataProvider.get();
        final PreResolutionDataProvider preResolutionDataProvider = this.getPreResolutionDataProviderFactory().create(this.getPreResolutionFileUrl());
        final Map<String, ResolutionResult> preResolutionResultMap = preResolutionDataProvider.get();
        injector.inject(classLoader, selfDependencyData, preResolutionResultMap);
        for (final URL module : moduleUrls) {
            final DependencyDataProvider moduleDataProvider = this.getModuleDataProviderFactory().create(module);
            final DependencyData dependencyData = moduleDataProvider.get();
            injector.inject(classLoader, dependencyData, preResolutionResultMap);
        }
        final Class<Application> applicationClass = (Class<Application>)Class.forName(this.isolationConfiguration.getApplicationClass(), true, classLoader);
        return applicationClass.getConstructor(Parameters.typesFrom(this.arguments)).newInstance(this.arguments);
    }
}
