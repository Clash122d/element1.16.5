// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation.facade;

import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.resolution.PreResolutionDataProvider;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency.DependencyDataProvider;
import java.net.URL;
import us.ajg0702.leaderboards.libs.slimjar.relocation.helper.RelocationHelper;
import us.ajg0702.leaderboards.libs.slimjar.relocation.Relocator;
import us.ajg0702.leaderboards.libs.slimjar.relocation.PassthroughRelocator;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.Injectable;
import us.ajg0702.leaderboards.libs.slimjar.app.builder.ApplicationBuilder;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.net.URISyntaxException;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.InjectableClassLoader;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.IsolatedInjectableClassLoader;
import java.nio.file.Path;
import java.net.MalformedURLException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Mirror;
import java.util.Arrays;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import java.util.Collections;
import us.ajg0702.leaderboards.libs.slimjar.util.Packages;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.DependencyData;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.HashSet;
import us.ajg0702.leaderboards.libs.slimjar.relocation.RelocationRule;
import java.util.Collection;
import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;

public final class ReflectiveJarRelocatorFacadeFactory implements JarRelocatorFacadeFactory
{
    private static final String JAR_RELOCATOR_PACKAGE = "me#lucko#jarrelocator#JarRelocator";
    private static final String RELOCATION_PACKAGE = "me#lucko#jarrelocator#Relocation";
    private final Constructor<?> jarRelocatorConstructor;
    private final Constructor<?> relocationConstructor;
    private final Method jarRelocatorRunMethod;
    
    private ReflectiveJarRelocatorFacadeFactory(final Constructor<?> jarRelocatorConstructor, final Constructor<?> relocationConstructor, final Method jarRelocatorRunMethod) {
        this.jarRelocatorConstructor = jarRelocatorConstructor;
        this.relocationConstructor = relocationConstructor;
        this.jarRelocatorRunMethod = jarRelocatorRunMethod;
    }
    
    @Override
    public JarRelocatorFacade createFacade(final File input, final File output, final Collection<RelocationRule> relocationRules) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        final Collection<Object> relocations = new HashSet<Object>();
        for (final RelocationRule rule : relocationRules) {
            relocations.add(createRelocation(this.relocationConstructor, rule));
        }
        final Object relocator = createRelocator(this.jarRelocatorConstructor, input, output, relocations);
        return new ReflectiveJarRelocatorFacade(relocator, this.jarRelocatorRunMethod);
    }
    
    private static Object createRelocation(final Constructor<?> relocationConstructor, final RelocationRule rule) throws IllegalAccessException, InvocationTargetException, InstantiationException {
        return relocationConstructor.newInstance(rule.getOriginalPackagePattern(), rule.getRelocatedPackagePattern(), rule.getExclusions(), rule.getInclusions());
    }
    
    private static Object createRelocator(final Constructor<?> jarRelocatorConstructor, final File input, final File output, final Collection<Object> rules) throws IllegalAccessException, InvocationTargetException, InstantiationException {
        return jarRelocatorConstructor.newInstance(input, output, rules);
    }
    
    private static DependencyData getJarRelocatorDependency(final Collection<Repository> repositories) throws MalformedURLException {
        final Dependency asm = new Dependency(Packages.fix("org#ow2#asm"), "asm", "9.1", null, (Collection<Dependency>)Collections.emptyList());
        final Dependency asmCommons = new Dependency(Packages.fix("org#ow2#asm"), "asm-commons", "9.1", null, (Collection<Dependency>)Collections.emptyList());
        final Dependency jarRelocator = new Dependency(Packages.fix("me#lucko"), "jar-relocator", "1.4", null, Arrays.asList(asm, asmCommons));
        return new DependencyData((Collection<Mirror>)Collections.emptySet(), repositories, Collections.singleton(jarRelocator), (Collection<RelocationRule>)Collections.emptyList());
    }
    
    public static JarRelocatorFacadeFactory create(final Path downloadPath, final Collection<Repository> repositories) throws URISyntaxException, ReflectiveOperationException, NoSuchAlgorithmException, IOException {
        final InjectableClassLoader classLoader = new IsolatedInjectableClassLoader();
        return create(downloadPath, repositories, classLoader);
    }
    
    public static JarRelocatorFacadeFactory create(final Path downloadPath, final Collection<Repository> repositories, final InjectableClassLoader classLoader) throws URISyntaxException, ReflectiveOperationException, NoSuchAlgorithmException, IOException {
        ApplicationBuilder.injecting("SlimJar", classLoader).downloadDirectoryPath(downloadPath).preResolutionDataProviderFactory(a -> Collections::emptyMap).dataProviderFactory(url -> () -> getJarRelocatorDependency(repositories)).relocatorFactory(rules -> new PassthroughRelocator()).relocationHelperFactory(relocator -> (dependency, file) -> file).build();
        final Class<?> jarRelocatorClass = Class.forName(Packages.fix("me#lucko#jarrelocator#JarRelocator"), true, classLoader);
        final Class<?> relocationClass = Class.forName(Packages.fix("me#lucko#jarrelocator#Relocation"), true, classLoader);
        final Constructor<?> jarRelocatorConstructor = jarRelocatorClass.getConstructor(File.class, File.class, Collection.class);
        final Constructor<?> relocationConstructor = relocationClass.getConstructor(String.class, String.class, Collection.class, Collection.class);
        final Method runMethod = jarRelocatorClass.getMethod("run", (Class<?>[])new Class[0]);
        return new ReflectiveJarRelocatorFacadeFactory(jarRelocatorConstructor, relocationConstructor, runMethod);
    }
}
