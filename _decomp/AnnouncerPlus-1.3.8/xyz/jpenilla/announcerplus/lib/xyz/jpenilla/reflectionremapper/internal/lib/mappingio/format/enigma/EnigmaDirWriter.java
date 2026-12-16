// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.enigma;

import java.util.Set;
import org.jetbrains.annotations.Nullable;
import java.io.BufferedReader;
import java.util.List;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import java.nio.file.FileVisitor;
import java.nio.file.DirectoryNotEmptyException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.MappingFormat;
import java.nio.file.FileVisitResult;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Path;

public final class EnigmaDirWriter extends EnigmaWriterBase
{
    private final Path dir;
    private final boolean deleteExistingFiles;
    
    public EnigmaDirWriter(final Path dir, final boolean deleteExistingFiles) throws IOException {
        super(null);
        this.dir = dir.toAbsolutePath().normalize();
        this.deleteExistingFiles = deleteExistingFiles;
    }
    
    @Override
    public boolean visitHeader() throws IOException {
        if (this.deleteExistingFiles && Files.exists(this.dir, new LinkOption[0])) {
            Files.walkFileTree(this.dir, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(final Path file, final BasicFileAttributes attrs) throws IOException {
                    if (file.getFileName().toString().endsWith("." + MappingFormat.ENIGMA_FILE.fileExt)) {
                        Files.delete(file);
                    }
                    return FileVisitResult.CONTINUE;
                }
                
                @Override
                public FileVisitResult postVisitDirectory(final Path file, final IOException exc) throws IOException {
                    try {
                        if (!EnigmaDirWriter.this.dir.equals(file)) {
                            Files.delete(file);
                        }
                    }
                    catch (final DirectoryNotEmptyException ex) {}
                    return FileVisitResult.CONTINUE;
                }
            });
        }
        return super.visitHeader();
    }
    
    @Override
    public void close() throws IOException {
        if (this.writer != null) {
            this.writer.close();
            this.writer = null;
            this.currentClass = null;
        }
    }
    
    @Override
    public boolean visitElementContent(final MappedElementKind targetKind) throws IOException {
        if (targetKind == MappedElementKind.CLASS) {
            String name = (this.dstName != null) ? this.dstName : this.srcClassName;
            if (this.currentClass == null || !name.startsWith(this.currentClass) || (name.length() > this.currentClass.length() && name.charAt(this.currentClass.length()) != '$')) {
                final int pos = EnigmaWriterBase.getNextOuterEnd(name, 0);
                if (pos >= 0) {
                    name = name.substring(0, pos);
                }
                final Path file = this.dir.resolve(name + "." + MappingFormat.ENIGMA_FILE.fileExt).normalize();
                if (!file.startsWith(this.dir)) {
                    throw new RuntimeException("invalid name: " + name);
                }
                if (this.writer != null) {
                    this.writer.close();
                }
                this.currentClass = name;
                if (Files.exists(file, new LinkOption[0])) {
                    final List<String> writtenClassParts = new ArrayList<String>();
                    try (final BufferedReader reader = Files.newBufferedReader(file)) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            int offset;
                            for (offset = 0; offset < line.length() && line.charAt(offset) == '\t'; ++offset) {}
                            if (line.startsWith("CLASS ", offset)) {
                                final int start = offset + 6;
                                int end = line.indexOf(32, start);
                                if (end < 0) {
                                    end = line.length();
                                }
                                final String part = line.substring(start, end);
                                while (writtenClassParts.size() > offset) {
                                    writtenClassParts.remove(writtenClassParts.size() - 1);
                                }
                                writtenClassParts.add(part);
                            }
                        }
                    }
                    this.lastWrittenClass = String.join("$", writtenClassParts);
                }
                else {
                    this.lastWrittenClass = "";
                    Files.createDirectories(file.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
                }
                this.writer = Files.newBufferedWriter(file, StandardOpenOption.WRITE, StandardOpenOption.APPEND, StandardOpenOption.CREATE);
            }
            this.writeMismatchedOrMissingClasses();
        }
        else if (targetKind == MappedElementKind.FIELD || targetKind == MappedElementKind.METHOD) {
            this.writer.write(32);
            this.writer.write(this.desc);
            this.writer.write(10);
        }
        else {
            this.writer.write(10);
        }
        return true;
    }
}
