// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.verify;

import java.io.IOException;
import java.io.FileInputStream;
import java.util.logging.Level;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.util.logging.Logger;

public final class FileChecksumCalculator implements ChecksumCalculator
{
    private static final String DIRECTORY_HASH = "DIRECTORY";
    private static final Logger LOGGER;
    private final MessageDigest digest;
    
    public FileChecksumCalculator(final String algorithm) throws NoSuchAlgorithmException {
        this.digest = MessageDigest.getInstance(algorithm);
    }
    
    @Override
    public String calculate(final File file) throws IOException {
        FileChecksumCalculator.LOGGER.log(Level.FINEST, "Calculating hash for {0}", file.getPath());
        if (file.isDirectory()) {
            return "DIRECTORY";
        }
        this.digest.reset();
        try (final FileInputStream fis = new FileInputStream(file)) {
            final byte[] byteArray = new byte[1024];
            int bytesCount;
            while ((bytesCount = fis.read(byteArray)) != -1) {
                this.digest.update(byteArray, 0, bytesCount);
            }
        }
        final byte[] bytes = this.digest.digest();
        final StringBuilder sb = new StringBuilder();
        for (final byte b : bytes) {
            sb.append(Integer.toString((b & 0xFF) + 256, 16).substring(1));
        }
        sb.trimToSize();
        final String result = sb.toString();
        FileChecksumCalculator.LOGGER.log(Level.FINEST, "Hash for {0} -> {1}", new Object[] { file.getPath(), result });
        return result;
    }
    
    static {
        LOGGER = Logger.getLogger(FileChecksumCalculator.class.getName());
    }
}
