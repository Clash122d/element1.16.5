// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.io.file;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Objects;
import java.nio.file.Path;
import java.util.Arrays;

public class CleaningPathVisitor extends CountingPathVisitor
{
    private final String[] skip;
    
    public static CountingPathVisitor withBigIntegerCounters() {
        return new CleaningPathVisitor(Counters.bigIntegerPathCounters(), new String[0]);
    }
    
    public static CountingPathVisitor withLongCounters() {
        return new CleaningPathVisitor(Counters.longPathCounters(), new String[0]);
    }
    
    public CleaningPathVisitor(final Counters.PathCounters pathCounter, final String... skip) {
        super(pathCounter);
        final String[] temp = (skip != null) ? skip.clone() : CleaningPathVisitor.EMPTY_STRING_ARRAY;
        Arrays.sort(temp);
        this.skip = temp;
    }
    
    private boolean accept(final Path path) {
        return Arrays.binarySearch(this.skip, Objects.toString(path.getFileName(), null)) < 0;
    }
    
    @Override
    public FileVisitResult preVisitDirectory(final Path dir, final BasicFileAttributes attributes) throws IOException {
        super.preVisitDirectory(dir, attributes);
        return this.accept(dir) ? FileVisitResult.CONTINUE : FileVisitResult.SKIP_SUBTREE;
    }
    
    @Override
    public FileVisitResult visitFile(final Path file, final BasicFileAttributes attributes) throws IOException {
        if (this.accept(file) && Files.exists(file, new LinkOption[0])) {
            Files.deleteIfExists(file);
        }
        this.updateFileCounters(file, attributes);
        return FileVisitResult.CONTINUE;
    }
}
