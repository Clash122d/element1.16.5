// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.enquirer;

import us.ajg0702.leaderboards.libs.slimjar.logging.LogDispatcher;
import java.util.Optional;
import java.util.stream.Stream;
import java.util.function.Predicate;
import java.util.Objects;
import java.net.MalformedURLException;
import java.net.URL;
import us.ajg0702.leaderboards.libs.slimjar.resolver.ResolutionResult;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import us.ajg0702.leaderboards.libs.slimjar.resolver.pinger.URLPinger;
import us.ajg0702.leaderboards.libs.slimjar.resolver.strategy.PathResolutionStrategy;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import us.ajg0702.leaderboards.libs.slimjar.logging.ProcessLogger;

public final class PingingRepositoryEnquirer implements RepositoryEnquirer
{
    private static final ProcessLogger LOGGER;
    private final Repository repository;
    private final PathResolutionStrategy dependencyURLCreationStrategy;
    private final PathResolutionStrategy checksumURLCreationStrategy;
    private final PathResolutionStrategy pomURLCreationStrategy;
    private final URLPinger urlPinger;
    
    public PingingRepositoryEnquirer(final Repository repository, final PathResolutionStrategy urlCreationStrategy, final PathResolutionStrategy checksumURLCreationStrategy, final PathResolutionStrategy pomURLCreationStrategy, final URLPinger urlPinger) {
        this.repository = repository;
        this.dependencyURLCreationStrategy = urlCreationStrategy;
        this.checksumURLCreationStrategy = checksumURLCreationStrategy;
        this.pomURLCreationStrategy = pomURLCreationStrategy;
        this.urlPinger = urlPinger;
    }
    
    @Override
    public ResolutionResult enquire(final Dependency dependency) {
        PingingRepositoryEnquirer.LOGGER.debug("Enquiring repositories to find {0}", dependency.getArtifactId());
        final Stream<Object> map = this.dependencyURLCreationStrategy.pathTo(this.repository, dependency).stream().map(path -> {
            try {
                return new URL(path);
            }
            catch (final MalformedURLException e) {
                return null;
            }
        });
        final URLPinger urlPinger = this.urlPinger;
        Objects.requireNonNull(urlPinger);
        final Optional<URL> resolvedDependency = map.filter((Predicate<? super URL>)urlPinger::ping).findFirst();
        if (!resolvedDependency.isPresent()) {
            final Stream<Object> map2 = this.pomURLCreationStrategy.pathTo(this.repository, dependency).stream().map(path -> {
                try {
                    return new URL(path);
                }
                catch (final MalformedURLException e2) {
                    return null;
                }
            });
            final URLPinger urlPinger2 = this.urlPinger;
            Objects.requireNonNull(urlPinger2);
            return map2.filter((Predicate<? super Object>)urlPinger2::ping).findFirst().map(url -> new ResolutionResult(this.repository, null, null, true)).orElse(null);
        }
        final Stream<Object> map3 = this.checksumURLCreationStrategy.pathTo(this.repository, dependency).stream().map(path -> {
            try {
                return new URL(path);
            }
            catch (final MalformedURLException e3) {
                return null;
            }
        });
        final URLPinger urlPinger3 = this.urlPinger;
        Objects.requireNonNull(urlPinger3);
        final Optional<URL> resolvedChecksum = map3.filter((Predicate<? super URL>)urlPinger3::ping).findFirst();
        return new ResolutionResult(this.repository, resolvedDependency.get(), resolvedChecksum.orElse(null), false);
    }
    
    static {
        LOGGER = LogDispatcher.getMediatingLogger();
    }
}
