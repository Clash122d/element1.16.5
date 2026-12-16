// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.output;

import java.io.IOException;
import java.nio.channels.ReadableByteChannel;
import java.io.FileOutputStream;
import java.nio.channels.Channels;
import java.util.logging.Level;
import java.io.InputStream;
import java.io.File;
import java.util.logging.Logger;

public final class ChanneledFileOutputWriter implements OutputWriter
{
    private static final Logger LOGGER;
    private final File outputFile;
    
    public ChanneledFileOutputWriter(final File outputFile) {
        this.outputFile = outputFile;
    }
    
    @Override
    public File writeFrom(final InputStream inputStream, final long length) throws IOException {
        ChanneledFileOutputWriter.LOGGER.log(Level.FINE, "Attempting to write from inputStream...");
        if (!this.outputFile.exists()) {
            ChanneledFileOutputWriter.LOGGER.log(Level.FINE, "Writing {0} bytes...", length);
            try (final ReadableByteChannel channel = Channels.newChannel(inputStream);
                 final FileOutputStream output = new FileOutputStream(this.outputFile)) {
                output.getChannel().transferFrom(channel, 0L, length);
            }
        }
        inputStream.close();
        return this.outputFile;
    }
    
    static {
        LOGGER = Logger.getLogger(ChanneledFileOutputWriter.class.getName());
    }
}
