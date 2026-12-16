// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader;

import java.io.IOException;
import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;

public interface DependencyDownloader
{
    File download(final Dependency p0) throws IOException;
}
