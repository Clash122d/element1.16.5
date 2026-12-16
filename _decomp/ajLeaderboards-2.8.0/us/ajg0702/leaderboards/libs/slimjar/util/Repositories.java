// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.util;

import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;

public final class Repositories
{
    private Repositories() {
    }
    
    public static String fetchFormattedUrl(final Repository repository) {
        String repoUrl = repository.getUrl().toString();
        if (!repoUrl.endsWith("/")) {
            repoUrl += "/";
        }
        return repoUrl;
    }
}
