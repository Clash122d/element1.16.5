// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io.file;

import java.util.Set;
import java.nio.file.attribute.PosixFilePermissions;
import com.google.common.collect.ImmutableSet;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.FileSystems;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.nio.file.LinkOption;
import java.io.IOException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.nio.file.Files;
import java.util.stream.Stream;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;

public class SafeFiles
{
    private static final FileAttribute<?>[] OWNER_ONLY_FILE_ATTRS;
    private static final FileAttribute<?>[] OWNER_ONLY_DIR_ATTRS;
    
    public static Stream<Path> noLeakFileList(final Path dir) throws IOException {
        try (final Stream<Path> stream = Files.list(dir)) {
            final Stream<Object> stream2 = stream.collect((Collector<? super Path, ?, List<? super Path>>)Collectors.toList()).stream();
            return (Stream<Path>)stream2;
        }
    }
    
    public static String canonicalFileName(final Path path) {
        return dropSlash(path.getFileName().toString());
    }
    
    private static String dropSlash(final String name) {
        if (name.isEmpty() || name.codePointBefore(name.length()) != 47) {
            return name;
        }
        return name.substring(0, name.length() - 1);
    }
    
    public static void tryHardToDeleteDir(final Path directory) throws IOException {
        if (Files.isDirectory(directory, new LinkOption[0])) {
            try (final Stream<Path> files = Files.list(directory)) {
                for (final Path next : files) {
                    if (Files.isDirectory(next, new LinkOption[0])) {
                        tryHardToDeleteDir(next);
                    }
                    else {
                        tryHardToDelete(next);
                    }
                }
            }
            tryHardToDelete(directory);
            return;
        }
        if (!Files.exists(directory, new LinkOption[0])) {
            return;
        }
        throw new IOException(directory + " is not a directory");
    }
    
    public static void tryHardToDelete(final Path path) throws IOException {
        final IOException suppressed = tryDelete(path);
        if (suppressed == null) {
            return;
        }
        System.gc();
        try {
            Thread.sleep(10L);
        }
        catch (final InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
        final IOException suppressed2 = tryDelete(path);
        if (suppressed2 == null) {
            return;
        }
        final IOException ex2 = new IOException("Failed to delete " + path, (Throwable)suppressed2);
        ex2.addSuppressed(suppressed);
        throw ex2;
    }
    
    @Nullable
    private static IOException tryDelete(final Path path) {
        try {
            Files.deleteIfExists(path);
            if (Files.exists(path, new LinkOption[0])) {
                return new IOException(path + " still exists after deleting");
            }
            return null;
        }
        catch (final IOException e) {
            return e;
        }
    }
    
    public static FileAttribute<?>[] getOwnerOnlyFileAttributes(final AttributeTarget attributeTarget) {
        switch (attributeTarget) {
            case FILE: {
                return SafeFiles.OWNER_ONLY_FILE_ATTRS;
            }
            case DIRECTORY: {
                return SafeFiles.OWNER_ONLY_DIR_ATTRS;
            }
            default: {
                throw new IllegalStateException("Unknown attribute target " + attributeTarget);
            }
        }
    }
    
    private SafeFiles() {
    }
    
    static {
        if (FileSystems.getDefault().supportedFileAttributeViews().contains("posix")) {
            OWNER_ONLY_FILE_ATTRS = new FileAttribute[] { PosixFilePermissions.asFileAttribute((Set<PosixFilePermission>)ImmutableSet.of((Object)PosixFilePermission.OWNER_READ, (Object)PosixFilePermission.OWNER_WRITE)) };
            OWNER_ONLY_DIR_ATTRS = new FileAttribute[] { PosixFilePermissions.asFileAttribute((Set<PosixFilePermission>)ImmutableSet.of((Object)PosixFilePermission.OWNER_READ, (Object)PosixFilePermission.OWNER_WRITE, (Object)PosixFilePermission.OWNER_EXECUTE)) };
        }
        else {
            OWNER_ONLY_FILE_ATTRS = new FileAttribute[0];
            OWNER_ONLY_DIR_ATTRS = new FileAttribute[0];
        }
    }
}
