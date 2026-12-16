// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.resolution;

import java.net.URL;

@FunctionalInterface
public interface PreResolutionDataProviderFactory
{
    PreResolutionDataProvider create(final URL p0);
}
