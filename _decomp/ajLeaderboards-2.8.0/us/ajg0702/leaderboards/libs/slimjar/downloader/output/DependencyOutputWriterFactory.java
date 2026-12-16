// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.output;

import java.io.File;
import java.util.logging.Level;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import us.ajg0702.leaderboards.libs.slimjar.downloader.strategy.FilePathStrategy;
import java.util.logging.Logger;

public final class DependencyOutputWriterFactory implements OutputWriterFactory
{
    private static final Logger LOGGER;
    private final FilePathStrategy outputFilePathStrategy;
    
    public DependencyOutputWriterFactory(final FilePathStrategy filePathStrategy) {
        this.outputFilePathStrategy = filePathStrategy;
    }
    
    @Override
    public OutputWriter create(final Dependency dependency) {
        DependencyOutputWriterFactory.LOGGER.log(Level.FINEST, "Creating OutputWriter for {0}", dependency.getArtifactId());
        final File outputFile = this.outputFilePathStrategy.selectFileFor(dependency);
        outputFile.getParentFile().mkdirs();
        return new ChanneledFileOutputWriter(outputFile);
    }
    
    @Override
    public FilePathStrategy getStrategy() {
        return this.outputFilePathStrategy;
    }
    
    static {
        LOGGER = Logger.getLogger(DependencyOutputWriterFactory.class.getName());
    }
}
