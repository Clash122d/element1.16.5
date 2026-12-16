// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation.meta;

import java.io.IOException;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;

public final class FlatFileMetaMediatorFactory implements MetaMediatorFactory
{
    @Override
    public MetaMediator create(final Path path) {
        final Path metaPath = path.getParent().resolve(path.getFileName().toString() + ".slimjar_meta");
        if (!Files.exists(metaPath, new LinkOption[0])) {
            try {
                Files.createDirectories(metaPath, (FileAttribute<?>[])new FileAttribute[0]);
            }
            catch (final IOException exception) {
                exception.printStackTrace();
            }
        }
        return new FlatFileMetaMediator(metaPath);
    }
}
