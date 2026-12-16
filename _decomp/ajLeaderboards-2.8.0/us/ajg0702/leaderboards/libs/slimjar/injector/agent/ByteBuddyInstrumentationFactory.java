// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector.agent;

import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency.DependencyDataProvider;
import us.ajg0702.leaderboards.libs.slimjar.relocation.helper.RelocationHelper;
import java.util.UUID;
import java.net.MalformedURLException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Mirror;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.DependencyData;
import java.lang.reflect.Method;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.InjectableClassLoader;
import us.ajg0702.leaderboards.libs.slimjar.relocation.Relocator;
import us.ajg0702.leaderboards.libs.slimjar.relocation.PassthroughRelocator;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.Injectable;
import us.ajg0702.leaderboards.libs.slimjar.app.builder.ApplicationBuilder;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.manifest.JarManifestGenerator;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.IsolatedInjectableClassLoader;
import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.relocation.JarFileRelocator;
import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.relocation.RelocationRule;
import java.util.Collections;
import us.ajg0702.leaderboards.libs.slimjar.util.Packages;
import java.lang.instrument.Instrumentation;
import java.net.URISyntaxException;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import us.ajg0702.leaderboards.libs.slimjar.app.module.TemporaryModuleExtractor;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.InstrumentationInjectable;
import us.ajg0702.leaderboards.libs.slimjar.relocation.facade.JarRelocatorFacadeFactory;
import us.ajg0702.leaderboards.libs.slimjar.app.module.ModuleExtractor;
import java.net.URL;

public final class ByteBuddyInstrumentationFactory implements InstrumentationFactory
{
    public static final String AGENT_JAR = "loader-agent.isolated-jar";
    private static final String AGENT_PACKAGE = "io#github#slimjar#injector#agent";
    private static final String AGENT_CLASS = "ClassLoaderAgent";
    private static final String BYTE_BUDDY_AGENT_CLASS = "net#bytebuddy#agent#ByteBuddyAgent";
    private final URL agentJarUrl;
    private final ModuleExtractor extractor;
    private final JarRelocatorFacadeFactory relocatorFacadeFactory;
    
    public ByteBuddyInstrumentationFactory(final JarRelocatorFacadeFactory relocatorFacadeFactory) throws ReflectiveOperationException, NoSuchAlgorithmException, IOException, URISyntaxException {
        this.relocatorFacadeFactory = relocatorFacadeFactory;
        this.agentJarUrl = InstrumentationInjectable.class.getClassLoader().getResource("loader-agent.isolated-jar");
        this.extractor = new TemporaryModuleExtractor();
    }
    
    public ByteBuddyInstrumentationFactory(final URL agentJarUrl, final ModuleExtractor extractor, final JarRelocatorFacadeFactory relocatorFacadeFactory) {
        this.agentJarUrl = agentJarUrl;
        this.extractor = extractor;
        this.relocatorFacadeFactory = relocatorFacadeFactory;
    }
    
    @Override
    public Instrumentation create() throws IOException, ReflectiveOperationException, URISyntaxException, NoSuchAlgorithmException {
        final URL extractedURL = this.extractor.extractModule(this.agentJarUrl, "loader-agent");
        final String pattern = generatePattern();
        final String relocatedAgentClass = String.format("%s.%s", pattern, "ClassLoaderAgent");
        final RelocationRule relocationRule = new RelocationRule(Packages.fix("io#github#slimjar#injector#agent"), pattern, (Collection<String>)Collections.emptySet(), (Collection<String>)Collections.emptySet());
        final Relocator relocator = new JarFileRelocator(Collections.singleton(relocationRule), this.relocatorFacadeFactory);
        final File inputFile = new File(extractedURL.toURI());
        final File relocatedFile = File.createTempFile("slimjar-agent", ".jar");
        final InjectableClassLoader classLoader = new IsolatedInjectableClassLoader();
        relocator.relocate(inputFile, relocatedFile);
        JarManifestGenerator.with(relocatedFile.toURI()).attribute("Manifest-Version", "1.0").attribute("Agent-Class", relocatedAgentClass).generate();
        ApplicationBuilder.injecting("SlimJar-Agent", classLoader).dataProviderFactory(dataUrl -> ByteBuddyInstrumentationFactory::getDependency).relocatorFactory(rules -> new PassthroughRelocator()).relocationHelperFactory(rel -> (dependency, file) -> file).build();
        final Class<?> byteBuddyAgentClass = Class.forName(Packages.fix("net#bytebuddy#agent#ByteBuddyAgent"), true, classLoader);
        final Method attachMethod = byteBuddyAgentClass.getMethod("attach", File.class, String.class, String.class);
        final Class<?> processHandle = Class.forName("java.lang.ProcessHandle");
        final Method currentMethod = processHandle.getMethod("current", (Class<?>[])new Class[0]);
        final Method pidMethod = processHandle.getMethod("pid", (Class<?>[])new Class[0]);
        final Object currentProcess = currentMethod.invoke(processHandle, new Object[0]);
        final Long processId = (Long)pidMethod.invoke(currentProcess, new Object[0]);
        attachMethod.invoke(null, relocatedFile, String.valueOf(processId), "");
        final Class<?> agentClass = Class.forName(relocatedAgentClass, true, ClassLoader.getSystemClassLoader());
        final Method instrMethod = agentClass.getMethod("getInstrumentation", (Class<?>[])new Class[0]);
        return (Instrumentation)instrMethod.invoke(null, new Object[0]);
    }
    
    private static DependencyData getDependency() throws MalformedURLException {
        final Dependency byteBuddy = new Dependency("net.bytebuddy", "byte-buddy-agent", "1.11.0", null, (Collection<Dependency>)Collections.emptyList());
        final Repository centralRepository = new Repository(new URL("https://repo.maven.apache.org/maven2/"));
        return new DependencyData((Collection<Mirror>)Collections.emptySet(), Collections.singleton(centralRepository), Collections.singleton(byteBuddy), (Collection<RelocationRule>)Collections.emptyList());
    }
    
    private static String generatePattern() {
        return String.format("slimjar.%s", UUID.randomUUID().toString());
    }
}
