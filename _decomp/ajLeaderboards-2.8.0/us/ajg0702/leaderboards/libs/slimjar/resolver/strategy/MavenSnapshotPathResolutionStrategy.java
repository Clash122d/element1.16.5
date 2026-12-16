// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.strategy;

import java.util.Arrays;
import us.ajg0702.leaderboards.libs.slimjar.util.Repositories;
import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;

public final class MavenSnapshotPathResolutionStrategy implements PathResolutionStrategy
{
    private static final String PATH_FORMAT_ALT = "%s%s/%s/%s-SNAPSHOT/%4$s-%s/%3$s-%4$s-%5$s.jar";
    private static final String PATH_FORMAT = "%s%s/%s/%s-SNAPSHOT/%3$s-%4$s-%5$s.jar";
    
    @Override
    public Collection<String> pathTo(final Repository repository, final Dependency dependency) {
        final String repoUrl = Repositories.fetchFormattedUrl(repository);
        final String version = dependency.getVersion().replace("-SNAPSHOT", "");
        final String alt = String.format("%s%s/%s/%s-SNAPSHOT/%4$s-%s/%3$s-%4$s-%5$s.jar", repoUrl, dependency.getGroupId().replace('.', '/'), dependency.getArtifactId(), version, dependency.getSnapshotId());
        final String general = String.format("%s%s/%s/%s-SNAPSHOT/%3$s-%4$s-%5$s.jar", repoUrl, dependency.getGroupId().replace('.', '/'), dependency.getArtifactId(), version, dependency.getSnapshotId());
        return Arrays.asList(general, alt);
    }
}
