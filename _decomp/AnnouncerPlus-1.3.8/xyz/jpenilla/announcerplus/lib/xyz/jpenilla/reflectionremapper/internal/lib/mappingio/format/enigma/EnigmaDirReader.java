// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.enigma;

import java.util.Set;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree.MappingTree;
import java.nio.file.FileVisitor;
import java.io.Reader;
import java.nio.file.Files;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.MappingFormat;
import java.nio.file.FileVisitResult;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.SimpleFileVisitor;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.adapter.ForwardingMappingVisitor;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree.MemoryMappingTree;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.nio.file.Path;

public final class EnigmaDirReader
{
    private EnigmaDirReader() {
    }
    
    public static void read(final Path dir, final MappingVisitor visitor) throws IOException {
        read(dir, "source", "target", visitor);
    }
    
    public static void read(final Path dir, final String sourceNs, final String targetNs, MappingVisitor visitor) throws IOException {
        final Set<MappingFlag> flags = visitor.getFlags();
        MappingVisitor parentVisitor = null;
        if (flags.contains(MappingFlag.NEEDS_ELEMENT_UNIQUENESS) || flags.contains(MappingFlag.NEEDS_MULTIPLE_PASSES)) {
            parentVisitor = visitor;
            visitor = new MemoryMappingTree();
        }
        if (visitor.visitHeader()) {
            visitor.visitNamespaces(sourceNs, Collections.singletonList(targetNs));
        }
        final MappingVisitor delegatingVisitor = new ForwardingMappingVisitor(visitor) {
            private boolean visitedContent;
            private boolean visitContent;
            
            @Override
            public boolean visitHeader() throws IOException {
                return false;
            }
            
            @Override
            public boolean visitContent() throws IOException {
                if (!this.visitedContent) {
                    this.visitedContent = true;
                    this.visitContent = super.visitContent();
                }
                return this.visitContent;
            }
            
            @Override
            public boolean visitEnd() throws IOException {
                return true;
            }
        };
        Files.walkFileTree(dir, new SimpleFileVisitor<Path>() {
            @Override
            public FileVisitResult visitFile(final Path file, final BasicFileAttributes attrs) throws IOException {
                if (file.getFileName().toString().endsWith("." + MappingFormat.ENIGMA_FILE.fileExt)) {
                    EnigmaFileReader.read(Files.newBufferedReader(file), sourceNs, targetNs, delegatingVisitor);
                }
                return FileVisitResult.CONTINUE;
            }
        });
        if (visitor.visitEnd() && parentVisitor == null) {
            return;
        }
        if (parentVisitor == null) {
            throw new IllegalStateException("repeated visitation requested without NEEDS_MULTIPLE_PASSES");
        }
        if (parentVisitor != null) {
            ((MappingTree)visitor).accept(parentVisitor);
        }
    }
}
