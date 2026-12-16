// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.enquirer;

import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import us.ajg0702.leaderboards.libs.slimjar.resolver.pinger.URLPinger;
import us.ajg0702.leaderboards.libs.slimjar.resolver.strategy.PathResolutionStrategy;

public final class PingingRepositoryEnquirerFactory implements RepositoryEnquirerFactory
{
    private final PathResolutionStrategy pathResolutionStrategy;
    private final PathResolutionStrategy checksumURLCreationStrategy;
    private final PathResolutionStrategy pomURLCreationStrategy;
    private final URLPinger urlPinger;
    
    public PingingRepositoryEnquirerFactory(final PathResolutionStrategy pathResolutionStrategy, final PathResolutionStrategy checksumURLCreationStrategy, final PathResolutionStrategy pomURLCreationStrategy, final URLPinger urlPinger) {
        this.pathResolutionStrategy = pathResolutionStrategy;
        this.checksumURLCreationStrategy = checksumURLCreationStrategy;
        this.pomURLCreationStrategy = pomURLCreationStrategy;
        this.urlPinger = urlPinger;
    }
    
    public PathResolutionStrategy getPathResolutionStrategy() {
        return this.pathResolutionStrategy;
    }
    
    public PathResolutionStrategy getChecksumURLCreationStrategy() {
        return this.checksumURLCreationStrategy;
    }
    
    public PathResolutionStrategy getPomURLCreationStrategy() {
        return this.pomURLCreationStrategy;
    }
    
    @Override
    public RepositoryEnquirer create(final Repository repository) {
        return new PingingRepositoryEnquirer(repository, this.pathResolutionStrategy, this.checksumURLCreationStrategy, this.pomURLCreationStrategy, this.urlPinger);
    }
}
