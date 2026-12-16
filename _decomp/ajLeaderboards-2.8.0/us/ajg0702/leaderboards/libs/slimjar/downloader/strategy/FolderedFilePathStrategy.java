// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.strategy;

import java.util.logging.Level;
import java.util.Optional;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import java.io.File;
import java.util.logging.Logger;

public final class FolderedFilePathStrategy implements FilePathStrategy
{
    private static final Logger LOGGER;
    private static final String DEPENDENCY_FILE_FORMAT = "%s/%s/%s/%s/%3$s-%4$s.jar";
    private final File rootDirectory;
    
    private FolderedFilePathStrategy(final File rootDirectory) {
        this.rootDirectory = rootDirectory;
    }
    
    @Override
    public File selectFileFor(final Dependency dependency) {
        final String extendedVersion = Optional.ofNullable(dependency.getSnapshotId()).map(s -> "-" + s).orElse("");
        final String path = String.format("%s/%s/%s/%s/%3$s-%4$s.jar", this.rootDirectory.getPath(), dependency.getGroupId().replace('.', '/'), dependency.getArtifactId(), dependency.getVersion() + extendedVersion);
        FolderedFilePathStrategy.LOGGER.log(Level.FINEST, "Selected jar file for " + dependency.getArtifactId() + " at " + path);
        return new File(path);
    }
    
    public static FilePathStrategy createStrategy(final File rootDirectory) throws IllegalArgumentException {
        if (!rootDirectory.exists()) {
            final boolean created = rootDirectory.mkdirs();
            if (!created) {
                throw new IllegalArgumentException("Could not create specified directory: " + rootDirectory);
            }
        }
        if (!rootDirectory.isDirectory()) {
            throw new IllegalArgumentException("Expecting a directory for download root! " + rootDirectory);
        }
        return new FolderedFilePathStrategy(rootDirectory);
    }
    
    static {
        LOGGER = Logger.getLogger(FolderedFilePathStrategy.class.getName());
    }
}
