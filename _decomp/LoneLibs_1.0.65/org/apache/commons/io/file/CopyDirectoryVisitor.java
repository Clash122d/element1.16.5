// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.io.file;

import java.io.IOException;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.FileVisitResult;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.Path;
import java.nio.file.CopyOption;

public class CopyDirectoryVisitor extends CountingPathVisitor
{
    private static final CopyOption[] EMPTY_COPY_OPTIONS;
    private final CopyOption[] copyOptions;
    private final Path sourceDirectory;
    private final Path targetDirectory;
    
    public CopyDirectoryVisitor(final Counters.PathCounters pathCounter, final Path sourceDirectory, final Path targetDirectory, final CopyOption... copyOptions) {
        super(pathCounter);
        this.sourceDirectory = sourceDirectory;
        this.targetDirectory = targetDirectory;
        this.copyOptions = ((copyOptions == null) ? CopyDirectoryVisitor.EMPTY_COPY_OPTIONS : copyOptions.clone());
    }
    
    @Override
    public FileVisitResult preVisitDirectory(final Path directory, final BasicFileAttributes attributes) throws IOException {
        final Path newTargetDir = this.targetDirectory.resolve(this.sourceDirectory.relativize(directory));
        if (Files.notExists(newTargetDir, new LinkOption[0])) {
            Files.createDirectory(newTargetDir, (FileAttribute<?>[])new FileAttribute[0]);
        }
        return super.preVisitDirectory(directory, attributes);
    }
    
    @Override
    public FileVisitResult visitFile(final Path sourceFile, final BasicFileAttributes attributes) throws IOException {
        final Path targetFile = this.targetDirectory.resolve(this.sourceDirectory.relativize(sourceFile));
        Files.copy(sourceFile, targetFile, this.copyOptions);
        return super.visitFile(targetFile, attributes);
    }
    
    static {
        EMPTY_COPY_OPTIONS = new CopyOption[0];
    }
}
