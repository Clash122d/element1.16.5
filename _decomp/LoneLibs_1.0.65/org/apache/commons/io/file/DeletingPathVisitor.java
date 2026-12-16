// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.io.file;

import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.Files;
import java.nio.file.FileVisitResult;
import java.io.IOException;
import java.util.Objects;
import java.nio.file.Path;
import java.util.Arrays;

public class DeletingPathVisitor extends CountingPathVisitor
{
    private final String[] skip;
    
    public static DeletingPathVisitor withBigIntegerCounters() {
        return new DeletingPathVisitor(Counters.bigIntegerPathCounters(), new String[0]);
    }
    
    public static DeletingPathVisitor withLongCounters() {
        return new DeletingPathVisitor(Counters.longPathCounters(), new String[0]);
    }
    
    public DeletingPathVisitor(final Counters.PathCounters pathCounter, final String... skip) {
        super(pathCounter);
        final String[] temp = (skip != null) ? skip.clone() : DeletingPathVisitor.EMPTY_STRING_ARRAY;
        Arrays.sort(temp);
        this.skip = temp;
    }
    
    private boolean accept(final Path path) {
        return Arrays.binarySearch(this.skip, Objects.toString(path.getFileName(), null)) < 0;
    }
    
    @Override
    public FileVisitResult postVisitDirectory(final Path dir, final IOException exc) throws IOException {
        if (PathUtils.isEmptyDirectory(dir)) {
            Files.deleteIfExists(dir);
        }
        return super.postVisitDirectory(dir, exc);
    }
    
    @Override
    public FileVisitResult preVisitDirectory(final Path dir, final BasicFileAttributes attrs) throws IOException {
        super.preVisitDirectory(dir, attrs);
        return this.accept(dir) ? FileVisitResult.CONTINUE : FileVisitResult.SKIP_SUBTREE;
    }
    
    @Override
    public FileVisitResult visitFile(final Path file, final BasicFileAttributes attrs) throws IOException {
        if (this.accept(file) && Files.exists(file, new LinkOption[0])) {
            Files.deleteIfExists(file);
        }
        this.updateFileCounters(file, attrs);
        return FileVisitResult.CONTINUE;
    }
}
