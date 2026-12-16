// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io.file;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.util.Optional;
import java.nio.file.Path;

public final class ZipArchiveNioSupport implements ArchiveNioSupport
{
    private static final ZipArchiveNioSupport INSTANCE;
    
    public static ZipArchiveNioSupport getInstance() {
        return ZipArchiveNioSupport.INSTANCE;
    }
    
    private ZipArchiveNioSupport() {
    }
    
    @Override
    public Optional<ArchiveDir> tryOpenAsDir(final Path archive) throws IOException {
        if (!archive.getFileName().toString().endsWith(".zip")) {
            return Optional.empty();
        }
        final FileSystem zipFs = FileSystems.newFileSystem(archive, this.getClass().getClassLoader());
        final Path root = ArchiveNioSupports.skipRootSameName(zipFs.getPath("/", new String[0]), archive.getFileName().toString().replaceFirst("\\.zip$", ""));
        return (Optional<ArchiveDir>)Optional.of(new ArchiveDir() {
            @Override
            public Path getPath() {
                return root;
            }
            
            @Override
            public void close() throws IOException {
                zipFs.close();
            }
        });
    }
    
    static {
        INSTANCE = new ZipArchiveNioSupport();
    }
}
