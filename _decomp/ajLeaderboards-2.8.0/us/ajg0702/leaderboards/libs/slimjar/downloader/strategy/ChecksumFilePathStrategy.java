// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.strategy;

import java.util.logging.Level;
import java.util.Optional;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import java.util.Locale;
import java.io.File;
import java.util.logging.Logger;

public final class ChecksumFilePathStrategy implements FilePathStrategy
{
    private static final Logger LOGGER;
    private static final String DEPENDENCY_FILE_FORMAT = "%s/%s/%s/%s/%3$s-%4$s.jar.%5$s";
    private final File rootDirectory;
    private final String algorithm;
    
    private ChecksumFilePathStrategy(final File rootDirectory, final String algorithm) {
        this.rootDirectory = rootDirectory;
        this.algorithm = algorithm.replaceAll("[ -]", "").toLowerCase(Locale.ENGLISH);
    }
    
    @Override
    public File selectFileFor(final Dependency dependency) {
        final String extendedVersion = Optional.ofNullable(dependency.getSnapshotId()).map(s -> "-" + s).orElse("");
        final String path = String.format("%s/%s/%s/%s/%3$s-%4$s.jar.%5$s", this.rootDirectory.getPath(), dependency.getGroupId().replace('.', '/'), dependency.getArtifactId(), dependency.getVersion() + extendedVersion, this.algorithm);
        ChecksumFilePathStrategy.LOGGER.log(Level.FINEST, "Selected checksum file for " + dependency.getArtifactId() + " at " + path);
        return new File(path);
    }
    
    public static FilePathStrategy createStrategy(final File rootDirectory, final String algorithm) throws IllegalArgumentException {
        if (!rootDirectory.exists()) {
            final boolean created = rootDirectory.mkdirs();
            if (!created) {
                throw new IllegalArgumentException("Could not create specified directory: " + rootDirectory);
            }
        }
        if (!rootDirectory.isDirectory()) {
            throw new IllegalArgumentException("Expecting a directory for download root! " + rootDirectory);
        }
        return new ChecksumFilePathStrategy(rootDirectory, algorithm);
    }
    
    static {
        LOGGER = Logger.getLogger(FolderedFilePathStrategy.class.getName());
    }
}
