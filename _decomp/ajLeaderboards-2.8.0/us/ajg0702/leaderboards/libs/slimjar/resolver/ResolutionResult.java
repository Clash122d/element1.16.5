// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver;

import java.util.Objects;
import java.net.URL;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;

public final class ResolutionResult
{
    private final Repository repository;
    private final URL dependencyURL;
    private final URL checksumURL;
    private final boolean isAggregator;
    
    public ResolutionResult(final Repository repository, final URL dependencyURL, final URL checksumURL, final boolean isAggregator) {
        this.repository = repository;
        this.dependencyURL = dependencyURL;
        this.checksumURL = checksumURL;
        if (!(this.isAggregator = isAggregator)) {
            Objects.requireNonNull(dependencyURL, "Resolved URL must not be null for non-aggregator dependencies");
        }
    }
    
    public Repository getRepository() {
        return this.repository;
    }
    
    public URL getDependencyURL() {
        return this.dependencyURL;
    }
    
    public URL getChecksumURL() {
        return this.checksumURL;
    }
    
    public boolean isAggregator() {
        return this.isAggregator;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ResolutionResult that = (ResolutionResult)o;
        return this.dependencyURL.toString().equals(that.toString()) && Objects.equals(this.checksumURL.toString(), that.getChecksumURL().toString()) && this.isAggregator == that.isAggregator;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.dependencyURL.toString(), this.checksumURL.toString(), this.isAggregator);
    }
}
