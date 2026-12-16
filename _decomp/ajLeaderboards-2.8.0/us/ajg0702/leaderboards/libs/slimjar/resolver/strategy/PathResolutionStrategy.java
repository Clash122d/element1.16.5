// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.strategy;

import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;

public interface PathResolutionStrategy
{
    Collection<String> pathTo(final Repository p0, final Dependency p1);
}
