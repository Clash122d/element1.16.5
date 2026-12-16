// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader;

import us.ajg0702.leaderboards.libs.slimjar.downloader.verify.DependencyVerifier;
import us.ajg0702.leaderboards.libs.slimjar.resolver.DependencyResolver;
import us.ajg0702.leaderboards.libs.slimjar.downloader.output.OutputWriterFactory;

@FunctionalInterface
public interface DependencyDownloaderFactory
{
    DependencyDownloader create(final OutputWriterFactory p0, final DependencyResolver p1, final DependencyVerifier p2);
}
