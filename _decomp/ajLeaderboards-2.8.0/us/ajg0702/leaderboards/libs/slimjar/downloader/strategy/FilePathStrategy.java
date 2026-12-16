// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.strategy;

import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;

public interface FilePathStrategy
{
    File selectFileFor(final Dependency p0);
    
    default FilePathStrategy createDefault(final File root) {
        return FolderedFilePathStrategy.createStrategy(root);
    }
    
    default FilePathStrategy createRelocationStrategy(final File root, final String applicationName) {
        return RelocationFilePathStrategy.createStrategy(root, applicationName);
    }
}
