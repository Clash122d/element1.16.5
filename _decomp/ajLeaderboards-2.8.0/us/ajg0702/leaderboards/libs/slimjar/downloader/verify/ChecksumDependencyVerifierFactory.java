// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.verify;

import java.util.logging.Level;
import us.ajg0702.leaderboards.libs.slimjar.resolver.DependencyResolver;
import us.ajg0702.leaderboards.libs.slimjar.downloader.output.OutputWriterFactory;
import java.util.logging.Logger;

public final class ChecksumDependencyVerifierFactory implements DependencyVerifierFactory
{
    private static final Logger LOGGER;
    private final OutputWriterFactory outputWriterFactory;
    private final DependencyVerifierFactory fallbackVerifierFactory;
    private final ChecksumCalculator checksumCalculator;
    
    public ChecksumDependencyVerifierFactory(final OutputWriterFactory outputWriterFactory, final DependencyVerifierFactory fallbackVerifierFactory, final ChecksumCalculator checksumCalculator) {
        this.outputWriterFactory = outputWriterFactory;
        this.fallbackVerifierFactory = fallbackVerifierFactory;
        this.checksumCalculator = checksumCalculator;
    }
    
    @Override
    public DependencyVerifier create(final DependencyResolver resolver) {
        ChecksumDependencyVerifierFactory.LOGGER.log(Level.FINEST, "Creating verifier...");
        return new ChecksumDependencyVerifier(resolver, this.outputWriterFactory, this.fallbackVerifierFactory.create(resolver), this.checksumCalculator);
    }
    
    static {
        LOGGER = Logger.getLogger(ChecksumDependencyVerifierFactory.class.getName());
    }
}
