// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation.meta;

import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;

public final class FlatFileMetaMediator implements MetaMediator
{
    private final Path metaFolderPath;
    
    public FlatFileMetaMediator(final Path metaFolderPath) {
        this.metaFolderPath = metaFolderPath;
    }
    
    @Override
    public String readAttribute(final String name) throws IOException {
        final Path attributeFile = this.metaFolderPath.resolve(name);
        if (!Files.exists(attributeFile, new LinkOption[0]) || Files.isDirectory(attributeFile, new LinkOption[0])) {
            return null;
        }
        return new String(Files.readAllBytes(attributeFile));
    }
    
    @Override
    public void writeAttribute(final String name, final String value) throws IOException {
        final Path attributeFile = this.metaFolderPath.resolve(name);
        Files.deleteIfExists(attributeFile);
        Files.createFile(attributeFile, (FileAttribute<?>[])new FileAttribute[0]);
        Files.write(attributeFile, value.getBytes(), new OpenOption[0]);
    }
}
