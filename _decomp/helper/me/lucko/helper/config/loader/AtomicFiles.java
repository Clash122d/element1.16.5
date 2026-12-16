// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.loader;

import java.nio.file.attribute.FileAttribute;
import java.io.FilterWriter;
import java.util.concurrent.ThreadLocalRandom;
import java.io.Writer;
import java.nio.file.OpenOption;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.nio.file.LinkOption;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Objects;
import java.io.BufferedWriter;
import java.util.concurrent.Callable;
import java.nio.charset.Charset;
import java.nio.file.Path;

public final class AtomicFiles
{
    private AtomicFiles() {
    }
    
    public static Callable<BufferedWriter> createAtomicWriterFactory(final Path path, final Charset charset) {
        Objects.requireNonNull(path, "path");
        return () -> createAtomicBufferedWriter(path, charset);
    }
    
    public static BufferedWriter createAtomicBufferedWriter(Path path, final Charset charset) throws IOException {
        path = path.toAbsolutePath();
        try {
            while (Files.isSymbolicLink(path)) {
                path = Files.readSymbolicLink(path);
            }
        }
        catch (final UnsupportedOperationException | IOException ex) {}
        final Path writePath = getTemporaryPath(path.getParent(), path.getFileName().toString());
        if (Files.exists(path, new LinkOption[0])) {
            Files.copy(path, writePath, StandardCopyOption.COPY_ATTRIBUTES, StandardCopyOption.REPLACE_EXISTING);
        }
        final BufferedWriter output = Files.newBufferedWriter(writePath, charset, new OpenOption[0]);
        return new BufferedWriter(new AtomicFileWriter(writePath, path, output));
    }
    
    private static Path getTemporaryPath(final Path parent, final String key) {
        final String fileName = System.nanoTime() + ThreadLocalRandom.current().nextInt() + Objects.requireNonNull(key, "key").replaceAll("\\\\|/|:", "-") + ".tmp";
        return parent.resolve(fileName);
    }
    
    private static class AtomicFileWriter extends FilterWriter
    {
        private final Path targetPath;
        private final Path writePath;
        
        protected AtomicFileWriter(final Path writePath, final Path targetPath, final Writer wrapping) {
            super(wrapping);
            this.writePath = writePath;
            this.targetPath = targetPath;
        }
        
        @Override
        public void close() throws IOException {
            super.close();
            Files.createDirectories(this.targetPath.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
            Files.move(this.writePath, this.targetPath, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
