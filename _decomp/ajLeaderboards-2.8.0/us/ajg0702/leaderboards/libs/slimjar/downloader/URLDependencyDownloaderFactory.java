// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader;

import us.ajg0702.leaderboards.libs.slimjar.downloader.verify.DependencyVerifier;
import us.ajg0702.leaderboards.libs.slimjar.resolver.DependencyResolver;
import us.ajg0702.leaderboards.libs.slimjar.downloader.output.OutputWriterFactory;

public final class URLDependencyDownloaderFactory implements DependencyDownloaderFactory
{
    @Override
    public DependencyDownloader create(final OutputWriterFactory outputWriterFactory, final DependencyResolver resolver, final DependencyVerifier verifier) {
        return new URLDependencyDownloader(outputWriterFactory, resolver, verifier);
    }
}
