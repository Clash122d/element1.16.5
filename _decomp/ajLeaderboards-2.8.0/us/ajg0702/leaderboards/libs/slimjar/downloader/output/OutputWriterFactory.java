// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.output;

import us.ajg0702.leaderboards.libs.slimjar.downloader.strategy.FilePathStrategy;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;

public interface OutputWriterFactory
{
    OutputWriter create(final Dependency p0);
    
    FilePathStrategy getStrategy();
}
