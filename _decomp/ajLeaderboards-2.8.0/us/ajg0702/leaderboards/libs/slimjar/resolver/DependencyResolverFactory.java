// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver;

import us.ajg0702.leaderboards.libs.slimjar.resolver.enquirer.RepositoryEnquirerFactory;
import java.util.Map;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import java.util.Collection;

@FunctionalInterface
public interface DependencyResolverFactory
{
    DependencyResolver create(final Collection<Repository> p0, final Map<String, ResolutionResult> p1, final RepositoryEnquirerFactory p2);
}
