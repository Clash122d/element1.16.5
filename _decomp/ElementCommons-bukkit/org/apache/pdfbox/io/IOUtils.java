// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.io;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public final class IOUtils
{
    private IOUtils() {
    }
    
    public static byte[] toByteArray(final InputStream in) throws IOException {
        final ByteArrayOutputStream baout = new ByteArrayOutputStream();
        copy(in, baout);
        return baout.toByteArray();
    }
    
    public static long copy(final InputStream input, final OutputStream output) throws IOException {
        final byte[] buffer = new byte[4096];
        long count = 0L;
        int n = 0;
        while (-1 != (n = input.read(buffer))) {
            output.write(buffer, 0, n);
            count += n;
        }
        return count;
    }
    
    public static long populateBuffer(final InputStream in, final byte[] buffer) throws IOException {
        int remaining;
        int bytesRead;
        for (remaining = buffer.length; remaining > 0; remaining -= bytesRead) {
            final int bufferWritePos = buffer.length - remaining;
            bytesRead = in.read(buffer, bufferWritePos, remaining);
            if (bytesRead < 0) {
                break;
            }
        }
        return buffer.length - remaining;
    }
    
    public static void closeQuietly(final Closeable closeable) {
        try {
            if (closeable != null) {
                closeable.close();
            }
        }
        catch (final IOException ex) {}
    }
    
    public static IOException closeAndLogException(final Closeable closeable, final Log logger, final String resourceName, final IOException initialException) {
        try {
            closeable.close();
        }
        catch (final IOException ioe) {
            logger.warn("Error closing " + resourceName, ioe);
            if (initialException == null) {
                return ioe;
            }
        }
        return initialException;
    }
}
