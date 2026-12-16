// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency;

import java.net.URL;

@FunctionalInterface
public interface DependencyDataProviderFactory
{
    DependencyDataProvider create(final URL p0);
}
