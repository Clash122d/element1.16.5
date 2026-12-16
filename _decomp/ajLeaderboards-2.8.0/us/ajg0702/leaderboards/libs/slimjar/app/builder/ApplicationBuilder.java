// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.app.builder;

import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.logging.MediatingProcessLogger;
import us.ajg0702.leaderboards.libs.slimjar.logging.LogDispatcher;
import us.ajg0702.leaderboards.libs.slimjar.app.Application;
import us.ajg0702.leaderboards.libs.slimjar.injector.helper.InjectionHelperFactory;
import us.ajg0702.leaderboards.libs.slimjar.injector.DependencyInjector;
import java.util.Collections;
import java.net.MalformedURLException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.mirrors.SimpleMirrorSelector;
import us.ajg0702.leaderboards.libs.slimjar.downloader.verify.ChecksumCalculator;
import us.ajg0702.leaderboards.libs.slimjar.downloader.output.OutputWriterFactory;
import us.ajg0702.leaderboards.libs.slimjar.downloader.verify.ChecksumDependencyVerifierFactory;
import us.ajg0702.leaderboards.libs.slimjar.downloader.verify.PassthroughDependencyVerifierFactory;
import us.ajg0702.leaderboards.libs.slimjar.downloader.output.DependencyOutputWriterFactory;
import us.ajg0702.leaderboards.libs.slimjar.downloader.strategy.ChecksumFilePathStrategy;
import us.ajg0702.leaderboards.libs.slimjar.downloader.URLDependencyDownloaderFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.strategy.PathResolutionStrategy;
import us.ajg0702.leaderboards.libs.slimjar.resolver.enquirer.PingingRepositoryEnquirerFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.strategy.MavenChecksumPathResolutionStrategy;
import us.ajg0702.leaderboards.libs.slimjar.resolver.strategy.MavenPomPathResolutionStrategy;
import us.ajg0702.leaderboards.libs.slimjar.resolver.strategy.MediatingPathResolutionStrategy;
import us.ajg0702.leaderboards.libs.slimjar.resolver.strategy.MavenSnapshotPathResolutionStrategy;
import us.ajg0702.leaderboards.libs.slimjar.resolver.strategy.MavenPathResolutionStrategy;
import us.ajg0702.leaderboards.libs.slimjar.resolver.pinger.URLPinger;
import us.ajg0702.leaderboards.libs.slimjar.resolver.CachingDependencyResolverFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.pinger.HttpURLPinger;
import us.ajg0702.leaderboards.libs.slimjar.injector.SimpleDependencyInjectorFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.meta.MetaMediatorFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.helper.VerifyingRelocationHelperFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.meta.FlatFileMetaMediatorFactory;
import us.ajg0702.leaderboards.libs.slimjar.downloader.strategy.FilePathStrategy;
import us.ajg0702.leaderboards.libs.slimjar.downloader.verify.FileChecksumCalculator;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.resolution.GsonPreResolutionDataProviderFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency.GsonDependencyDataProviderFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade.GsonFacadeFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency.ExternalDependencyDataProviderFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade.ReflectiveGsonFacadeFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.facade.JarRelocatorFacadeFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.JarFileRelocatorFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.facade.ReflectiveJarRelocatorFacadeFactory;
import us.ajg0702.leaderboards.libs.slimjar.injector.loader.Injectable;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.net.URISyntaxException;
import java.util.Objects;
import us.ajg0702.leaderboards.libs.slimjar.logging.ProcessLogger;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.resolver.mirrors.MirrorSelector;
import us.ajg0702.leaderboards.libs.slimjar.downloader.verify.DependencyVerifierFactory;
import us.ajg0702.leaderboards.libs.slimjar.downloader.DependencyDownloaderFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.enquirer.RepositoryEnquirerFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.DependencyResolverFactory;
import us.ajg0702.leaderboards.libs.slimjar.injector.DependencyInjectorFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.helper.RelocationHelperFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.resolution.PreResolutionDataProviderFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency.DependencyDataProviderFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.RelocatorFactory;
import java.net.URL;
import java.nio.file.Path;

public abstract class ApplicationBuilder
{
    private static final Path DEFAULT_DOWNLOAD_DIRECTORY;
    private final String applicationName;
    private URL dependencyFileUrl;
    private URL preResolutionFileUrl;
    private Path downloadDirectoryPath;
    private RelocatorFactory relocatorFactory;
    private DependencyDataProviderFactory moduleDataProviderFactory;
    private DependencyDataProviderFactory dataProviderFactory;
    private PreResolutionDataProviderFactory preResolutionDataProviderFactory;
    private RelocationHelperFactory relocationHelperFactory;
    private DependencyInjectorFactory injectorFactory;
    private DependencyResolverFactory resolverFactory;
    private RepositoryEnquirerFactory enquirerFactory;
    private DependencyDownloaderFactory downloaderFactory;
    private DependencyVerifierFactory verifierFactory;
    private MirrorSelector mirrorSelector;
    private Collection<Repository> internalRepositories;
    private ProcessLogger logger;
    
    protected ApplicationBuilder(final String applicationName) {
        this.applicationName = Objects.requireNonNull(applicationName, "Requires non-null application name!");
    }
    
    public static ApplicationBuilder isolated(final String name, final IsolationConfiguration config, final Object[] args) {
        return new IsolatedApplicationBuilder(name, config, args);
    }
    
    public static ApplicationBuilder appending(final String name) throws URISyntaxException, ReflectiveOperationException, NoSuchAlgorithmException, IOException {
        return InjectingApplicationBuilder.createAppending(name);
    }
    
    public static ApplicationBuilder injecting(final String name, final Injectable injectable) {
        return new InjectingApplicationBuilder(name, injectable);
    }
    
    public final ApplicationBuilder dependencyFileUrl(final URL dependencyFileUrl) {
        this.dependencyFileUrl = dependencyFileUrl;
        return this;
    }
    
    public final ApplicationBuilder preResolutionFileUrl(final URL preResolutionFileUrl) {
        this.preResolutionFileUrl = preResolutionFileUrl;
        return this;
    }
    
    public final ApplicationBuilder downloadDirectoryPath(final Path downloadDirectoryPath) {
        this.downloadDirectoryPath = downloadDirectoryPath;
        return this;
    }
    
    public final ApplicationBuilder relocatorFactory(final RelocatorFactory relocatorFactory) {
        this.relocatorFactory = relocatorFactory;
        return this;
    }
    
    public final ApplicationBuilder moduleDataProviderFactory(final DependencyDataProviderFactory moduleDataProviderFactory) {
        this.moduleDataProviderFactory = moduleDataProviderFactory;
        return this;
    }
    
    public final ApplicationBuilder dataProviderFactory(final DependencyDataProviderFactory dataProviderFactory) {
        this.dataProviderFactory = dataProviderFactory;
        return this;
    }
    
    public final ApplicationBuilder preResolutionDataProviderFactory(final PreResolutionDataProviderFactory preResolutionDataProviderFactory) {
        this.preResolutionDataProviderFactory = preResolutionDataProviderFactory;
        return this;
    }
    
    public final ApplicationBuilder relocationHelperFactory(final RelocationHelperFactory relocationHelperFactory) {
        this.relocationHelperFactory = relocationHelperFactory;
        return this;
    }
    
    public final ApplicationBuilder injectorFactory(final DependencyInjectorFactory injectorFactory) {
        this.injectorFactory = injectorFactory;
        return this;
    }
    
    public final ApplicationBuilder resolverFactory(final DependencyResolverFactory resolverFactory) {
        this.resolverFactory = resolverFactory;
        return this;
    }
    
    public final ApplicationBuilder enquirerFactory(final RepositoryEnquirerFactory enquirerFactory) {
        this.enquirerFactory = enquirerFactory;
        return this;
    }
    
    public final ApplicationBuilder downloaderFactory(final DependencyDownloaderFactory downloaderFactory) {
        this.downloaderFactory = downloaderFactory;
        return this;
    }
    
    public final ApplicationBuilder verifierFactory(final DependencyVerifierFactory verifierFactory) {
        this.verifierFactory = verifierFactory;
        return this;
    }
    
    public final ApplicationBuilder mirrorSelector(final MirrorSelector mirrorSelector) {
        this.mirrorSelector = mirrorSelector;
        return this;
    }
    
    public final ApplicationBuilder internalRepositories(final Collection<Repository> repositories) {
        this.internalRepositories = repositories;
        return this;
    }
    
    public final ApplicationBuilder logger(final ProcessLogger logger) {
        this.logger = logger;
        return this;
    }
    
    protected final String getApplicationName() {
        return this.applicationName;
    }
    
    protected final URL getDependencyFileUrl() {
        if (this.dependencyFileUrl == null) {
            this.dependencyFileUrl = this.getClass().getClassLoader().getResource("slimjar.json");
        }
        return this.dependencyFileUrl;
    }
    
    protected final URL getPreResolutionFileUrl() {
        if (this.preResolutionFileUrl == null) {
            this.preResolutionFileUrl = this.getClass().getClassLoader().getResource("slimjar-resolutions.json");
        }
        return this.preResolutionFileUrl;
    }
    
    protected final Path getDownloadDirectoryPath() {
        if (this.downloadDirectoryPath == null) {
            this.downloadDirectoryPath = ApplicationBuilder.DEFAULT_DOWNLOAD_DIRECTORY;
        }
        return this.downloadDirectoryPath;
    }
    
    protected final RelocatorFactory getRelocatorFactory() throws ReflectiveOperationException, NoSuchAlgorithmException, IOException, URISyntaxException {
        if (this.relocatorFactory == null) {
            final JarRelocatorFacadeFactory jarRelocatorFacadeFactory = ReflectiveJarRelocatorFacadeFactory.create(this.getDownloadDirectoryPath(), this.getInternalRepositories());
            this.relocatorFactory = new JarFileRelocatorFactory(jarRelocatorFacadeFactory);
        }
        return this.relocatorFactory;
    }
    
    protected final DependencyDataProviderFactory getModuleDataProviderFactory() throws URISyntaxException, ReflectiveOperationException, NoSuchAlgorithmException, IOException {
        if (this.moduleDataProviderFactory == null) {
            final GsonFacadeFactory gsonFacadeFactory = ReflectiveGsonFacadeFactory.create(this.getDownloadDirectoryPath(), this.getInternalRepositories());
            this.moduleDataProviderFactory = new ExternalDependencyDataProviderFactory(gsonFacadeFactory);
        }
        return this.moduleDataProviderFactory;
    }
    
    protected final DependencyDataProviderFactory getDataProviderFactory() throws URISyntaxException, ReflectiveOperationException, NoSuchAlgorithmException, IOException {
        if (this.dataProviderFactory == null) {
            final GsonFacadeFactory gsonFacadeFactory = ReflectiveGsonFacadeFactory.create(this.getDownloadDirectoryPath(), this.getInternalRepositories());
            this.dataProviderFactory = new GsonDependencyDataProviderFactory(gsonFacadeFactory);
        }
        return this.dataProviderFactory;
    }
    
    protected final PreResolutionDataProviderFactory getPreResolutionDataProviderFactory() throws URISyntaxException, ReflectiveOperationException, NoSuchAlgorithmException, IOException {
        if (this.preResolutionDataProviderFactory == null) {
            final GsonFacadeFactory gsonFacadeFactory = ReflectiveGsonFacadeFactory.create(this.getDownloadDirectoryPath(), this.getInternalRepositories());
            this.preResolutionDataProviderFactory = new GsonPreResolutionDataProviderFactory(gsonFacadeFactory);
        }
        return this.preResolutionDataProviderFactory;
    }
    
    protected final RelocationHelperFactory getRelocationHelperFactory() throws NoSuchAlgorithmException, IOException, URISyntaxException {
        if (this.relocationHelperFactory == null) {
            final FileChecksumCalculator checksumCalculator = new FileChecksumCalculator("SHA-256");
            final FilePathStrategy pathStrategy = FilePathStrategy.createRelocationStrategy(this.getDownloadDirectoryPath().toFile(), this.getApplicationName());
            final MetaMediatorFactory mediatorFactory = new FlatFileMetaMediatorFactory();
            this.relocationHelperFactory = new VerifyingRelocationHelperFactory(checksumCalculator, pathStrategy, mediatorFactory);
        }
        return this.relocationHelperFactory;
    }
    
    protected final DependencyInjectorFactory getInjectorFactory() {
        if (this.injectorFactory == null) {
            this.injectorFactory = new SimpleDependencyInjectorFactory();
        }
        return this.injectorFactory;
    }
    
    protected final DependencyResolverFactory getResolverFactory() {
        if (this.resolverFactory == null) {
            final URLPinger pinger = new HttpURLPinger();
            this.resolverFactory = new CachingDependencyResolverFactory(pinger);
        }
        return this.resolverFactory;
    }
    
    protected final RepositoryEnquirerFactory getEnquirerFactory() {
        if (this.enquirerFactory == null) {
            final PathResolutionStrategy releaseStrategy = new MavenPathResolutionStrategy();
            final PathResolutionStrategy snapshotStrategy = new MavenSnapshotPathResolutionStrategy();
            final PathResolutionStrategy resolutionStrategy = new MediatingPathResolutionStrategy(releaseStrategy, snapshotStrategy);
            final PathResolutionStrategy pomURLCreationStrategy = new MavenPomPathResolutionStrategy();
            final PathResolutionStrategy checksumResolutionStrategy = new MavenChecksumPathResolutionStrategy("SHA-1", resolutionStrategy);
            final URLPinger urlPinger = new HttpURLPinger();
            this.enquirerFactory = new PingingRepositoryEnquirerFactory(resolutionStrategy, checksumResolutionStrategy, pomURLCreationStrategy, urlPinger);
        }
        return this.enquirerFactory;
    }
    
    protected final DependencyDownloaderFactory getDownloaderFactory() {
        if (this.downloaderFactory == null) {
            this.downloaderFactory = new URLDependencyDownloaderFactory();
        }
        return this.downloaderFactory;
    }
    
    protected final DependencyVerifierFactory getVerifierFactory() throws NoSuchAlgorithmException {
        if (this.verifierFactory == null) {
            final FilePathStrategy filePathStrategy = ChecksumFilePathStrategy.createStrategy(this.getDownloadDirectoryPath().toFile(), "SHA-1");
            final OutputWriterFactory checksumOutputFactory = new DependencyOutputWriterFactory(filePathStrategy);
            final DependencyVerifierFactory fallback = new PassthroughDependencyVerifierFactory();
            final ChecksumCalculator checksumCalculator = new FileChecksumCalculator("SHA-1");
            this.verifierFactory = new ChecksumDependencyVerifierFactory(checksumOutputFactory, fallback, checksumCalculator);
        }
        return this.verifierFactory;
    }
    
    protected final MirrorSelector getMirrorSelector() throws MalformedURLException {
        if (this.mirrorSelector == null) {
            this.mirrorSelector = new SimpleMirrorSelector(this.getInternalRepositories());
        }
        return this.mirrorSelector;
    }
    
    protected final Collection<Repository> getInternalRepositories() throws MalformedURLException {
        if (this.internalRepositories == null) {
            this.internalRepositories = Collections.singleton(new Repository(new URL("https://repo1.maven.org/maven2/")));
        }
        return this.internalRepositories;
    }
    
    protected final ProcessLogger getLogger() {
        if (this.logger == null) {
            this.logger = ((msg, args) -> {});
        }
        return this.logger;
    }
    
    protected final DependencyInjector createInjector() throws IOException, URISyntaxException, NoSuchAlgorithmException, ReflectiveOperationException {
        final InjectionHelperFactory injectionHelperFactory = new InjectionHelperFactory(this.getDownloadDirectoryPath(), this.getRelocatorFactory(), this.getDataProviderFactory(), this.getRelocationHelperFactory(), this.getInjectorFactory(), this.getResolverFactory(), this.getEnquirerFactory(), this.getDownloaderFactory(), this.getVerifierFactory(), this.getMirrorSelector());
        return this.getInjectorFactory().create(injectionHelperFactory);
    }
    
    public final Application build() throws IOException, ReflectiveOperationException, URISyntaxException, NoSuchAlgorithmException {
        final MediatingProcessLogger mediatingLogger = LogDispatcher.getMediatingLogger();
        final ProcessLogger logger = this.getLogger();
        mediatingLogger.addLogger(logger);
        final Application result = this.buildApplication();
        mediatingLogger.removeLogger(logger);
        return result;
    }
    
    protected abstract Application buildApplication() throws IOException, ReflectiveOperationException, URISyntaxException, NoSuchAlgorithmException;
    
    static {
        final String userHome = System.getProperty("user.home");
        final String defaultPath = String.format("%s/.slimjar", userHome);
        DEFAULT_DOWNLOAD_DIRECTORY = new File(defaultPath).toPath();
    }
}
