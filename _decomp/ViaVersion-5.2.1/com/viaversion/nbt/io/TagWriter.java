// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.io;

import java.util.zip.GZIPOutputStream;
import com.viaversion.viaversion.libs.fastutil.io.FastBufferedOutputStream;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.io.IOException;
import com.viaversion.nbt.tag.Tag;
import java.io.DataOutput;

public final class TagWriter
{
    private boolean named;
    
    public TagWriter named() {
        this.named = true;
        return this;
    }
    
    public void write(final DataOutput out, final Tag tag) throws IOException {
        NBTIO.writeTag(out, tag, this.named);
    }
    
    public void write(final OutputStream out, final Tag tag) throws IOException {
        NBTIO.writeTag(new DataOutputStream(out), tag, this.named);
    }
    
    public void write(final Path path, final Tag tag, final boolean compressed) throws IOException {
        if (!Files.exists(path, new LinkOption[0])) {
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
            }
            Files.createFile(path, (FileAttribute<?>[])new FileAttribute[0]);
        }
        OutputStream out = new FastBufferedOutputStream(Files.newOutputStream(path, new OpenOption[0]));
        try {
            if (compressed) {
                out = new GZIPOutputStream(out);
            }
            this.write(out, tag);
        }
        finally {
            out.close();
        }
    }
}
