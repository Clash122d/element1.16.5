// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.enquirer;

import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;

@FunctionalInterface
public interface RepositoryEnquirerFactory
{
    RepositoryEnquirer create(final Repository p0);
}
