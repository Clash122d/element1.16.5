// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver;

import us.ajg0702.leaderboards.libs.slimjar.logging.LogDispatcher;
import java.net.URL;
import java.util.function.Predicate;
import java.util.Optional;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import us.ajg0702.leaderboards.libs.slimjar.resolver.enquirer.RepositoryEnquirerFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import java.util.Map;
import us.ajg0702.leaderboards.libs.slimjar.resolver.enquirer.RepositoryEnquirer;
import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.resolver.pinger.URLPinger;
import us.ajg0702.leaderboards.libs.slimjar.logging.ProcessLogger;

public final class CachingDependencyResolver implements DependencyResolver
{
    private static final String FAILED_RESOLUTION_MESSAGE = "[FAILED TO RESOLVE]";
    private static final ProcessLogger LOGGER;
    private final URLPinger urlPinger;
    private final Collection<RepositoryEnquirer> repositories;
    private final Map<Dependency, ResolutionResult> cachedResults;
    private final Map<String, ResolutionResult> preResolvedResults;
    
    public CachingDependencyResolver(final URLPinger urlPinger, final Collection<Repository> repositories, final RepositoryEnquirerFactory enquirerFactory, final Map<String, ResolutionResult> preResolvedResults) {
        this.cachedResults = new ConcurrentHashMap<Dependency, ResolutionResult>();
        this.urlPinger = urlPinger;
        this.preResolvedResults = new ConcurrentHashMap<String, ResolutionResult>(preResolvedResults);
        final Stream<Repository> stream = repositories.stream();
        Objects.requireNonNull(enquirerFactory);
        this.repositories = stream.map((Function<? super Repository, ?>)enquirerFactory::create).collect((Collector<? super Object, ?, Collection<RepositoryEnquirer>>)Collectors.toSet());
    }
    
    @Override
    public Optional<ResolutionResult> resolve(final Dependency dependency) {
        return Optional.ofNullable(this.cachedResults.computeIfAbsent(dependency, this::attemptResolve));
    }
    
    private ResolutionResult attemptResolve(final Dependency dependency) {
        final ResolutionResult preResolvedResult = this.preResolvedResults.get(dependency.toString());
        if (preResolvedResult != null) {
            if (preResolvedResult.isAggregator()) {
                return preResolvedResult;
            }
            final boolean isDependencyURLValid = this.urlPinger.ping(preResolvedResult.getDependencyURL());
            final URL checksumURL = preResolvedResult.getChecksumURL();
            final boolean isChecksumURLValid = checksumURL == null || this.urlPinger.ping(checksumURL);
            if (isDependencyURLValid && isChecksumURLValid) {
                return preResolvedResult;
            }
        }
        final Optional<ResolutionResult> result = this.repositories.stream().parallel().map(enquirer -> enquirer.enquire(dependency)).filter(Objects::nonNull).findFirst();
        final String resolvedResult = result.map((Function<? super ResolutionResult, ?>)ResolutionResult::getDependencyURL).map((Function<? super Object, ? extends String>)Objects::toString).orElse("[FAILED TO RESOLVE]");
        CachingDependencyResolver.LOGGER.log("Resolved {0} @ {1}", dependency.getArtifactId(), resolvedResult);
        return result.orElse(null);
    }
    
    static {
        LOGGER = LogDispatcher.getMediatingLogger();
    }
}
