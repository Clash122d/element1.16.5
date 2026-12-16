// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader;

import us.ajg0702.leaderboards.libs.slimjar.logging.LogDispatcher;
import java.io.IOException;
import us.ajg0702.leaderboards.libs.slimjar.downloader.output.OutputWriter;
import java.io.InputStream;
import java.net.URLConnection;
import java.net.URL;
import us.ajg0702.leaderboards.libs.slimjar.util.Connections;
import java.nio.file.OpenOption;
import us.ajg0702.leaderboards.libs.slimjar.resolver.UnresolvedDependencyException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.ResolutionResult;
import java.util.Arrays;
import java.nio.file.Files;
import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import us.ajg0702.leaderboards.libs.slimjar.downloader.verify.DependencyVerifier;
import us.ajg0702.leaderboards.libs.slimjar.resolver.DependencyResolver;
import us.ajg0702.leaderboards.libs.slimjar.downloader.output.OutputWriterFactory;
import us.ajg0702.leaderboards.libs.slimjar.logging.ProcessLogger;

public final class URLDependencyDownloader implements DependencyDownloader
{
    private static final byte[] BOM_BYTES;
    private static final ProcessLogger LOGGER;
    private final OutputWriterFactory outputWriterProducer;
    private final DependencyResolver dependencyResolver;
    private final DependencyVerifier verifier;
    
    public URLDependencyDownloader(final OutputWriterFactory outputWriterProducer, final DependencyResolver dependencyResolver, final DependencyVerifier verifier) {
        this.outputWriterProducer = outputWriterProducer;
        this.dependencyResolver = dependencyResolver;
        this.verifier = verifier;
    }
    
    @Override
    public File download(final Dependency dependency) throws IOException {
        final File expectedOutputFile = this.outputWriterProducer.getStrategy().selectFileFor(dependency);
        if (expectedOutputFile.exists() && expectedOutputFile.length() == URLDependencyDownloader.BOM_BYTES.length && Arrays.equals(Files.readAllBytes(expectedOutputFile.toPath()), URLDependencyDownloader.BOM_BYTES)) {
            return null;
        }
        if (this.verifier.verify(expectedOutputFile, dependency)) {
            return expectedOutputFile;
        }
        final ResolutionResult result = this.dependencyResolver.resolve(dependency).orElseThrow(() -> new UnresolvedDependencyException(dependency));
        if (result.isAggregator()) {
            expectedOutputFile.getParentFile().mkdirs();
            expectedOutputFile.createNewFile();
            Files.write(expectedOutputFile.toPath(), URLDependencyDownloader.BOM_BYTES, new OpenOption[0]);
            return null;
        }
        expectedOutputFile.delete();
        final File checksumFile = this.verifier.getChecksumFile(dependency);
        if (checksumFile != null) {
            checksumFile.delete();
        }
        URLDependencyDownloader.LOGGER.log("Downloading {0}...", dependency.getArtifactId());
        final URL url = result.getDependencyURL();
        URLDependencyDownloader.LOGGER.debug("Connecting to {0}", url);
        final URLConnection connection = Connections.createDownloadConnection(url);
        final InputStream inputStream = connection.getInputStream();
        URLDependencyDownloader.LOGGER.debug("Connection successful! Downloading {0}", dependency.getArtifactId() + "...");
        final OutputWriter outputWriter = this.outputWriterProducer.create(dependency);
        URLDependencyDownloader.LOGGER.debug("{0}.Size = {1}", dependency.getArtifactId(), connection.getContentLength());
        final File downloadResult = outputWriter.writeFrom(inputStream, connection.getContentLength());
        Connections.tryDisconnect(connection);
        this.verifier.verify(downloadResult, dependency);
        URLDependencyDownloader.LOGGER.debug("Artifact {0} downloaded successfully!", dependency.getArtifactId());
        URLDependencyDownloader.LOGGER.log("Downloaded {0} successfully!", dependency.getArtifactId());
        return downloadResult;
    }
    
    static {
        BOM_BYTES = "bom-file".getBytes();
        LOGGER = LogDispatcher.getMediatingLogger();
    }
}
