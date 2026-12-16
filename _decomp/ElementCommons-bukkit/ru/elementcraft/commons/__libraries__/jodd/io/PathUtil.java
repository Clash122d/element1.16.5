// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.io;

import java.nio.file.FileVisitor;
import java.nio.file.FileVisitResult;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.SimpleFileVisitor;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.Writer;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import java.io.File;
import java.nio.file.Path;

public class PathUtil
{
    public static Path resolve(final Path base, String child) {
        if (StringUtil.startsWithChar(child, File.separatorChar)) {
            child = child.substring(1);
        }
        return base.resolve(child);
    }
    
    public static Path resolve(Path path, final String... childs) {
        for (final String child : childs) {
            path = resolve(path, child);
        }
        return path;
    }
    
    public static String readString(final Path path) throws IOException {
        try (final BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            final StringWriter writer = new StringWriter();
            IOUtil.copy((Reader)reader, (Writer)writer);
            return writer.toString();
        }
    }
    
    public static void deleteFileTree(final Path directory) throws IOException {
        Files.walkFileTree(directory, new SimpleFileVisitor<Path>() {
            @Override
            public FileVisitResult visitFile(final Path file, final BasicFileAttributes attrs) throws IOException {
                Files.delete(file);
                return FileVisitResult.CONTINUE;
            }
            
            @Override
            public FileVisitResult postVisitDirectory(final Path dir, final IOException exc) throws IOException {
                Files.delete(dir);
                return FileVisitResult.CONTINUE;
            }
        });
    }
}
