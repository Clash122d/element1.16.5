// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.util;

import java.util.zip.GZIPOutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.util.function.LongConsumer;
import java.nio.file.Path;

public enum Compression
{
    GZIP {
        @Override
        public Path compress(final Path file, final LongConsumer progressHandler) throws IOException {
            final Path compressedFile = file.getParent().resolve(file.getFileName().toString() + ".gz");
            try (final InputStream in = Files.newInputStream(file, new OpenOption[0]);
                 final OutputStream out = Files.newOutputStream(compressedFile, new OpenOption[0]);
                 final GZIPOutputStream compressionOut = new GZIPOutputStream(out, 65536)) {
                copy(in, compressionOut, progressHandler);
            }
            return compressedFile;
        }
    };
    
    public abstract Path compress(final Path p0, final LongConsumer p1) throws IOException;
    
    private static long copy(final InputStream from, final OutputStream to, final LongConsumer progress) throws IOException {
        final byte[] buf = new byte[65536];
        long total = 0L;
        long iterations = 0L;
        while (true) {
            final int r = from.read(buf);
            if (r == -1) {
                break;
            }
            to.write(buf, 0, r);
            total += r;
            if (iterations++ % 80L != 0L) {
                continue;
            }
            progress.accept(total);
        }
        return total;
    }
}
