// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade;

import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency.DependencyDataProvider;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.resolution.PreResolutionDataProvider;
import java.net.URL;
import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.relocation.helper.RelocationHelper;
import us.ajg0702.leaderboards.libs.slimjar.relocation.Relocator;
import java.net.MalformedURLException;
import us.ajg0702.leaderboards.libs.slimjar.relocation.RelocationRule;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Mirror;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.DependencyData;
import java.lang.reflect.Type;
import java.io.Reader;
import us.ajg0702.leaderboards.libs.slimjar.util.Packages;
import java.util.Collections;
import us.ajg0702.leaderboards.libs.slimjar.relocation.PassthroughRelocator;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.Injectable;
import us.ajg0702.leaderboards.libs.slimjar.app.builder.ApplicationBuilder;
import java.net.URISyntaxException;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.InjectableClassLoader;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.IsolatedInjectableClassLoader;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import java.util.Collection;
import java.nio.file.Path;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;

public final class ReflectiveGsonFacadeFactory implements GsonFacadeFactory
{
    private static final String GSON_PACKAGE = "com#google#gson#Gson";
    private static final String GSON_TYPES_PACKAGE = "com#google#gson#internal#$Gson$Types";
    private final Constructor<?> gsonConstructor;
    private final Method gsonFromJsonMethod;
    private final Method gsonFromJsonTypeMethod;
    private final Method canonicalizeMethod;
    
    private ReflectiveGsonFacadeFactory(final Constructor<?> gsonConstructor, final Method gsonFromJsonMethod, final Method gsonFromJsonTypeMethod, final Method canonicalizeMethod) {
        this.gsonConstructor = gsonConstructor;
        this.gsonFromJsonMethod = gsonFromJsonMethod;
        this.gsonFromJsonTypeMethod = gsonFromJsonTypeMethod;
        this.canonicalizeMethod = canonicalizeMethod;
    }
    
    @Override
    public GsonFacade createFacade() throws ReflectiveOperationException {
        final Object gson = this.gsonConstructor.newInstance(new Object[0]);
        return new ReflectiveGsonFacade(gson, this.gsonFromJsonMethod, this.gsonFromJsonTypeMethod, this.canonicalizeMethod);
    }
    
    public static GsonFacadeFactory create(final Path downloadPath, final Collection<Repository> repositories) throws ReflectiveOperationException, NoSuchAlgorithmException, IOException, URISyntaxException {
        final InjectableClassLoader classLoader = new IsolatedInjectableClassLoader();
        return create(downloadPath, repositories, classLoader);
    }
    
    public static GsonFacadeFactory create(final Path downloadPath, final Collection<Repository> repositories, final InjectableClassLoader classLoader) throws ReflectiveOperationException, NoSuchAlgorithmException, IOException, URISyntaxException {
        ApplicationBuilder.injecting("SlimJar", classLoader).downloadDirectoryPath(downloadPath).dataProviderFactory(url -> () -> getGsonDependency(repositories)).relocatorFactory(rules -> new PassthroughRelocator()).preResolutionDataProviderFactory(a -> Collections::emptyMap).relocationHelperFactory(relocator -> (dependency, file) -> file).build();
        final Class<?> gsonClass = Class.forName(Packages.fix("com#google#gson#Gson"), true, classLoader);
        final Constructor<?> gsonConstructor = gsonClass.getConstructor((Class<?>[])new Class[0]);
        final Method gsonFromJsonMethod = gsonClass.getMethod("fromJson", Reader.class, Class.class);
        final Method gsonFromJsonTypeMethod = gsonClass.getMethod("fromJson", Reader.class, Type.class);
        final Class<?> gsonTypesClass = Class.forName(Packages.fix("com#google#gson#internal#$Gson$Types"), true, classLoader);
        final Method canonicalizeMethod = gsonTypesClass.getMethod("canonicalize", Type.class);
        return new ReflectiveGsonFacadeFactory(gsonConstructor, gsonFromJsonMethod, gsonFromJsonTypeMethod, canonicalizeMethod);
    }
    
    private static DependencyData getGsonDependency(final Collection<Repository> repositories) throws MalformedURLException {
        final Dependency gson = new Dependency(Packages.fix("com#google#code#gson"), "gson", "2.8.6", null, (Collection<Dependency>)Collections.emptyList());
        return new DependencyData((Collection<Mirror>)Collections.emptySet(), repositories, Collections.singleton(gson), (Collection<RelocationRule>)Collections.emptyList());
    }
}
