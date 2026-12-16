// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.app.builder;

import us.ajg0702.leaderboards.libs.slimjar.injector.loader.InjectableFactory;
import java.security.NoSuchAlgorithmException;
import java.net.URISyntaxException;
import java.io.IOException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.ResolutionResult;
import java.util.Map;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.resolution.PreResolutionDataProvider;
import us.ajg0702.leaderboards.libs.slimjar.injector.DependencyInjector;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.DependencyData;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency.DependencyDataProvider;
import us.ajg0702.leaderboards.libs.slimjar.app.AppendingApplication;
import us.ajg0702.leaderboards.libs.slimjar.app.Application;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.Injectable;
import java.util.function.Function;

public final class InjectingApplicationBuilder extends ApplicationBuilder
{
    private final Function<ApplicationBuilder, Injectable> injectableSupplier;
    
    public InjectingApplicationBuilder(final String applicationName, final Injectable injectable) {
        this(applicationName, it -> injectable);
    }
    
    public InjectingApplicationBuilder(final String applicationName, final Function<ApplicationBuilder, Injectable> injectableSupplier) {
        super(applicationName);
        this.injectableSupplier = injectableSupplier;
    }
    
    public Application buildApplication() throws IOException, ReflectiveOperationException, URISyntaxException, NoSuchAlgorithmException {
        final DependencyDataProvider dataProvider = this.getDataProviderFactory().create(this.getDependencyFileUrl());
        final DependencyData dependencyData = dataProvider.get();
        final DependencyInjector dependencyInjector = this.createInjector();
        final PreResolutionDataProvider preResolutionDataProvider = this.getPreResolutionDataProviderFactory().create(this.getPreResolutionFileUrl());
        final Map<String, ResolutionResult> preResolutionResultMap = preResolutionDataProvider.get();
        dependencyInjector.inject(this.injectableSupplier.apply(this), dependencyData, preResolutionResultMap);
        return new AppendingApplication();
    }
    
    public static ApplicationBuilder createAppending(final String applicationName) throws ReflectiveOperationException, NoSuchAlgorithmException, IOException, URISyntaxException {
        final ClassLoader classLoader = ApplicationBuilder.class.getClassLoader();
        return createAppending(applicationName, classLoader);
    }
    
    public static ApplicationBuilder createAppending(final String applicationName, final ClassLoader classLoader) throws ReflectiveOperationException, NoSuchAlgorithmException, IOException, URISyntaxException {
        return new InjectingApplicationBuilder(applicationName, builder -> {
            try {
                return InjectableFactory.create(builder.getDownloadDirectoryPath(), builder.getInternalRepositories(), classLoader);
            }
            catch (final URISyntaxException | ReflectiveOperationException | NoSuchAlgorithmException | IOException exception) {
                exception.printStackTrace();
                return null;
            }
        });
    }
}
