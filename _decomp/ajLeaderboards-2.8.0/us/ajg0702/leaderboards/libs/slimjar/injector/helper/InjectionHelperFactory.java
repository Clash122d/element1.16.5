// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector.helper;

import java.net.URISyntaxException;
import java.security.NoSuchAlgorithmException;
import java.io.IOException;
import us.ajg0702.leaderboards.libs.slimjar.downloader.DependencyDownloader;
import us.ajg0702.leaderboards.libs.slimjar.resolver.DependencyResolver;
import us.ajg0702.leaderboards.libs.slimjar.downloader.output.OutputWriterFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.helper.RelocationHelper;
import us.ajg0702.leaderboards.libs.slimjar.relocation.Relocator;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.downloader.output.DependencyOutputWriterFactory;
import us.ajg0702.leaderboards.libs.slimjar.downloader.strategy.FilePathStrategy;
import us.ajg0702.leaderboards.libs.slimjar.resolver.ResolutionResult;
import java.util.Map;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.DependencyData;
import us.ajg0702.leaderboards.libs.slimjar.injector.DependencyInjectorFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency.DependencyDataProviderFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.mirrors.MirrorSelector;
import us.ajg0702.leaderboards.libs.slimjar.downloader.verify.DependencyVerifierFactory;
import us.ajg0702.leaderboards.libs.slimjar.downloader.DependencyDownloaderFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.enquirer.RepositoryEnquirerFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.DependencyResolverFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.helper.RelocationHelperFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.RelocatorFactory;
import java.nio.file.Path;

public final class InjectionHelperFactory
{
    private final Path downloadDirectoryPath;
    private final RelocatorFactory relocatorFactory;
    private final RelocationHelperFactory relocationHelperFactory;
    private final DependencyResolverFactory resolverFactory;
    private final RepositoryEnquirerFactory enquirerFactory;
    private final DependencyDownloaderFactory downloaderFactory;
    private final DependencyVerifierFactory verifier;
    private final MirrorSelector mirrorSelector;
    
    public InjectionHelperFactory(final Path downloadDirectoryPath, final RelocatorFactory relocatorFactory, final DependencyDataProviderFactory dataProviderFactory, final RelocationHelperFactory relocationHelperFactory, final DependencyInjectorFactory injectorFactory, final DependencyResolverFactory resolverFactory, final RepositoryEnquirerFactory enquirerFactory, final DependencyDownloaderFactory downloaderFactory, final DependencyVerifierFactory verifier, final MirrorSelector mirrorSelector) {
        this.downloadDirectoryPath = downloadDirectoryPath;
        this.relocatorFactory = relocatorFactory;
        this.relocationHelperFactory = relocationHelperFactory;
        this.resolverFactory = resolverFactory;
        this.enquirerFactory = enquirerFactory;
        this.downloaderFactory = downloaderFactory;
        this.verifier = verifier;
        this.mirrorSelector = mirrorSelector;
    }
    
    public InjectionHelper create(final DependencyData data, final Map<String, ResolutionResult> preResolvedResults) throws IOException, NoSuchAlgorithmException, URISyntaxException {
        final Collection<Repository> repositories = this.mirrorSelector.select(data.getRepositories(), data.getMirrors());
        final Relocator relocator = this.relocatorFactory.create(data.getRelocations());
        final RelocationHelper relocationHelper = this.relocationHelperFactory.create(relocator);
        final FilePathStrategy filePathStrategy = FilePathStrategy.createDefault(this.downloadDirectoryPath.toFile());
        final OutputWriterFactory outputWriterFactory = new DependencyOutputWriterFactory(filePathStrategy);
        final DependencyResolver resolver = this.resolverFactory.create(repositories, preResolvedResults, this.enquirerFactory);
        final DependencyDownloader downloader = this.downloaderFactory.create(outputWriterFactory, resolver, this.verifier.create(resolver));
        return new InjectionHelper(downloader, relocationHelper);
    }
}
