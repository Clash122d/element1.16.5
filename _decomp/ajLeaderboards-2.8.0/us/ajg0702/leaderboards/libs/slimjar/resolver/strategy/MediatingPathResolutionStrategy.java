// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.strategy;

import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;

public final class MediatingPathResolutionStrategy implements PathResolutionStrategy
{
    private final PathResolutionStrategy releaseStrategy;
    private final PathResolutionStrategy snapshotStrategy;
    
    public MediatingPathResolutionStrategy(final PathResolutionStrategy releaseStrategy, final PathResolutionStrategy snapshotStrategy) {
        this.releaseStrategy = releaseStrategy;
        this.snapshotStrategy = snapshotStrategy;
    }
    
    @Override
    public Collection<String> pathTo(final Repository repository, final Dependency dependency) {
        if (dependency.getSnapshotId() != null) {
            return this.snapshotStrategy.pathTo(repository, dependency);
        }
        return this.releaseStrategy.pathTo(repository, dependency);
    }
}
