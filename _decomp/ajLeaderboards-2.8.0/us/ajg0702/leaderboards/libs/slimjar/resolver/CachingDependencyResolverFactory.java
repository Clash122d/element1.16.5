// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver;

import us.ajg0702.leaderboards.libs.slimjar.resolver.enquirer.RepositoryEnquirerFactory;
import java.util.Map;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.resolver.pinger.URLPinger;

public final class CachingDependencyResolverFactory implements DependencyResolverFactory
{
    private final URLPinger urlPinger;
    
    public CachingDependencyResolverFactory(final URLPinger urlPinger) {
        this.urlPinger = urlPinger;
    }
    
    @Override
    public DependencyResolver create(final Collection<Repository> repositories, final Map<String, ResolutionResult> preResolvedResults, final RepositoryEnquirerFactory enquirerFactory) {
        return new CachingDependencyResolver(this.urlPinger, repositories, enquirerFactory, preResolvedResults);
    }
}
