// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver;

import java.util.Optional;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;

@FunctionalInterface
public interface DependencyResolver
{
    Optional<ResolutionResult> resolve(final Dependency p0);
}
