// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.data;

import java.util.Objects;
import java.util.Collection;

public final class Dependency
{
    private final String groupId;
    private final String artifactId;
    private final String version;
    private final String snapshotId;
    private final Collection<Dependency> transitive;
    
    public Dependency(final String groupId, final String artifactId, final String version, final String snapshotId, final Collection<Dependency> transitive) {
        this.groupId = groupId;
        this.artifactId = artifactId;
        this.version = version;
        this.snapshotId = snapshotId;
        this.transitive = transitive;
    }
    
    public String getGroupId() {
        return this.groupId;
    }
    
    public String getArtifactId() {
        return this.artifactId;
    }
    
    public String getVersion() {
        return this.version;
    }
    
    public String getSnapshotId() {
        return this.snapshotId;
    }
    
    public Collection<Dependency> getTransitive() {
        return this.transitive;
    }
    
    @Override
    public String toString() {
        final String snapshotId = this.getSnapshotId();
        final String suffix = (snapshotId != null && snapshotId.length() > 0) ? (":" + snapshotId) : "";
        return this.getGroupId() + ":" + this.getArtifactId() + ":" + this.getVersion() + suffix;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Dependency that = (Dependency)o;
        return this.groupId.equals(that.groupId) && this.artifactId.equals(that.artifactId) && this.version.equals(that.version);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.groupId, this.artifactId, this.version);
    }
}
