// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.strategy;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import java.util.Locale;

public final class MavenChecksumPathResolutionStrategy implements PathResolutionStrategy
{
    private final PathResolutionStrategy resolutionStrategy;
    private final String algorithm;
    
    public MavenChecksumPathResolutionStrategy(final String algorithm, final PathResolutionStrategy resolutionStrategy) {
        this.algorithm = algorithm.replaceAll("[ -]", "").toLowerCase(Locale.ENGLISH);
        this.resolutionStrategy = resolutionStrategy;
    }
    
    @Override
    public Collection<String> pathTo(final Repository repository, final Dependency dependency) {
        return this.resolutionStrategy.pathTo(repository, dependency).stream().map(path -> path + "." + this.algorithm).collect((Collector<? super Object, ?, Collection<String>>)Collectors.toSet());
    }
}
