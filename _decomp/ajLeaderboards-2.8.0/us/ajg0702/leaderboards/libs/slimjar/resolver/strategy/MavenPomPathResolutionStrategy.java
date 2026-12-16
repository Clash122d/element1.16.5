// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.strategy;

import java.util.Collections;
import us.ajg0702.leaderboards.libs.slimjar.util.Repositories;
import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;

public final class MavenPomPathResolutionStrategy implements PathResolutionStrategy
{
    private static final String PATH_FORMAT = "%s%s/%s/%s/%3$s-%4$s.pom";
    
    @Override
    public Collection<String> pathTo(final Repository repository, final Dependency dependency) {
        final String repoUrl = Repositories.fetchFormattedUrl(repository);
        return Collections.singleton(String.format("%s%s/%s/%s/%3$s-%4$s.pom", repoUrl, dependency.getGroupId().replace('.', '/'), dependency.getArtifactId(), dependency.getVersion()));
    }
}
