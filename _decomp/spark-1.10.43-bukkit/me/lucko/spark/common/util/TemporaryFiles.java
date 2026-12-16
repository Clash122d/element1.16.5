// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.util;

import java.nio.file.attribute.PosixFilePermissions;
import java.util.EnumSet;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.FileSystems;
import java.nio.file.OpenOption;
import java.nio.charset.StandardCharsets;
import com.google.common.collect.ImmutableList;
import java.nio.file.LinkOption;
import java.util.Iterator;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;

public final class TemporaryFiles
{
    public static final FileAttribute<?>[] OWNER_ONLY_FILE_PERMISSIONS;
    private final Path tmpDirectory;
    private final Set<Path> files;
    
    public TemporaryFiles(final Path tmpDirectory) {
        this.files = Collections.synchronizedSet(new HashSet<Path>());
        this.tmpDirectory = tmpDirectory;
    }
    
    public Path create(final String prefix, final String suffix) throws IOException {
        Path file;
        if (this.ensureDirectoryIsReady()) {
            final String name = prefix + Long.toHexString(System.nanoTime()) + suffix;
            file = Files.createFile(this.tmpDirectory.resolve(name), TemporaryFiles.OWNER_ONLY_FILE_PERMISSIONS);
        }
        else {
            file = Files.createTempFile(prefix, suffix, (FileAttribute<?>[])new FileAttribute[0]);
        }
        return this.register(file);
    }
    
    public Path register(final Path path) {
        path.toFile().deleteOnExit();
        this.files.add(path);
        return path;
    }
    
    public void deleteTemporaryFiles() {
        synchronized (this.files) {
            final Iterator<Path> iterator = this.files.iterator();
            while (iterator.hasNext()) {
                final Path path = iterator.next();
                try {
                    Files.deleteIfExists(path);
                }
                catch (final IOException ex) {}
                iterator.remove();
            }
        }
    }
    
    private boolean ensureDirectoryIsReady() {
        if (Boolean.parseBoolean(System.getProperty("spark.useOsTmpDir", "false"))) {
            return false;
        }
        if (Files.isDirectory(this.tmpDirectory, new LinkOption[0])) {
            return true;
        }
        try {
            Files.createDirectories(this.tmpDirectory, (FileAttribute<?>[])new FileAttribute[0]);
            Files.write(this.tmpDirectory.resolve("about.txt"), (Iterable<? extends CharSequence>)ImmutableList.of((Object)"# What is this directory?", (Object)"", (Object)"* In order to perform certain functions, spark sometimes needs to write temporary data to the disk. ", (Object)"* Previously, a temporary directory provided by the operating system was used for this purpose. ", (Object)"* However, this proved to be unreliable in some circumstances, so spark now stores temporary data here instead!", (Object)"", (Object)"spark will automatically cleanup the contents of this directory. ", (Object)"(but if for some reason it doesn't, if the server is stopped, you can freely delete any files ending in .tmp)", (Object)"", (Object)"tl;dr: spark uses this folder to store some temporary data."), StandardCharsets.UTF_8, new OpenOption[0]);
            return true;
        }
        catch (final IOException e) {
            return false;
        }
    }
    
    static {
        final boolean isPosix = FileSystems.getDefault().supportedFileAttributeViews().contains("posix");
        if (isPosix) {
            OWNER_ONLY_FILE_PERMISSIONS = new FileAttribute[] { PosixFilePermissions.asFileAttribute(EnumSet.of(PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE)) };
        }
        else {
            OWNER_ONLY_FILE_PERMISSIONS = new FileAttribute[0];
        }
    }
}
