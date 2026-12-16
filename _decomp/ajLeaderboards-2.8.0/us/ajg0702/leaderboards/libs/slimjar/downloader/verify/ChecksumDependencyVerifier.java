// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.verify;

import us.ajg0702.leaderboards.libs.slimjar.logging.LogDispatcher;
import us.ajg0702.leaderboards.libs.slimjar.downloader.output.OutputWriter;
import java.io.InputStream;
import java.net.URLConnection;
import java.net.URL;
import java.util.Optional;
import us.ajg0702.leaderboards.libs.slimjar.util.Connections;
import us.ajg0702.leaderboards.libs.slimjar.resolver.ResolutionResult;
import java.io.IOException;
import java.util.Objects;
import java.nio.file.Files;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.downloader.output.OutputWriterFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.DependencyResolver;
import us.ajg0702.leaderboards.libs.slimjar.logging.ProcessLogger;

public final class ChecksumDependencyVerifier implements DependencyVerifier
{
    private static final ProcessLogger LOGGER;
    private final DependencyResolver resolver;
    private final OutputWriterFactory outputWriterFactory;
    private final DependencyVerifier fallbackVerifier;
    private final ChecksumCalculator checksumCalculator;
    
    public ChecksumDependencyVerifier(final DependencyResolver resolver, final OutputWriterFactory outputWriterFactory, final DependencyVerifier fallbackVerifier, final ChecksumCalculator checksumCalculator) {
        this.resolver = resolver;
        this.outputWriterFactory = outputWriterFactory;
        this.fallbackVerifier = fallbackVerifier;
        this.checksumCalculator = checksumCalculator;
    }
    
    @Override
    public boolean verify(final File file, final Dependency dependency) throws IOException {
        if (!file.exists()) {
            return false;
        }
        ChecksumDependencyVerifier.LOGGER.log("Verifying checksum for {0}", dependency.getArtifactId());
        final File checksumFile = this.outputWriterFactory.getStrategy().selectFileFor(dependency);
        checksumFile.getParentFile().mkdirs();
        if (!checksumFile.exists() && !this.prepareChecksumFile(checksumFile, dependency)) {
            ChecksumDependencyVerifier.LOGGER.log("Unable to resolve checksum for {0}, falling back to fallbackVerifier!", dependency.getArtifactId());
            return this.fallbackVerifier.verify(file, dependency);
        }
        if (checksumFile.length() == 0L) {
            ChecksumDependencyVerifier.LOGGER.log("Required checksum not found for {0}, using fallbackVerifier!", dependency.getArtifactId());
            return this.fallbackVerifier.verify(file, dependency);
        }
        final String actualChecksum = this.checksumCalculator.calculate(file);
        final String expectedChecksum = new String(Files.readAllBytes(checksumFile.toPath())).trim();
        ChecksumDependencyVerifier.LOGGER.debug("{0} -> Actual checksum: {1};", dependency.getArtifactId(), actualChecksum);
        ChecksumDependencyVerifier.LOGGER.debug("{0} -> Expected checksum: {1};", dependency.getArtifactId(), expectedChecksum);
        final boolean match = Objects.equals(actualChecksum, expectedChecksum);
        ChecksumDependencyVerifier.LOGGER.log("Checksum {0} for {1}", match ? "matched" : "match failed", dependency.getArtifactId());
        return Objects.equals(actualChecksum, expectedChecksum);
    }
    
    @Override
    public File getChecksumFile(final Dependency dependency) {
        final File checksumFile = this.outputWriterFactory.getStrategy().selectFileFor(dependency);
        checksumFile.getParentFile().mkdirs();
        return checksumFile;
    }
    
    private boolean prepareChecksumFile(final File checksumFile, final Dependency dependency) throws IOException {
        final Optional<ResolutionResult> result = this.resolver.resolve(dependency);
        if (!result.isPresent()) {
            return false;
        }
        final URL checkSumUrl = result.get().getChecksumURL();
        ChecksumDependencyVerifier.LOGGER.log("Resolved checksum URL for {0} as {1}", dependency.getArtifactId(), checkSumUrl);
        if (checkSumUrl == null) {
            checksumFile.createNewFile();
            return true;
        }
        final URLConnection connection = Connections.createDownloadConnection(checkSumUrl);
        final InputStream inputStream = connection.getInputStream();
        final OutputWriter outputWriter = this.outputWriterFactory.create(dependency);
        outputWriter.writeFrom(inputStream, connection.getContentLength());
        Connections.tryDisconnect(connection);
        ChecksumDependencyVerifier.LOGGER.log("Downloaded checksum for {0}", dependency.getArtifactId());
        return true;
    }
    
    static {
        LOGGER = LogDispatcher.getMediatingLogger();
    }
}
