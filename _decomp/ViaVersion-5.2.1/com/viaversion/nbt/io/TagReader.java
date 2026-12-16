// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.io;

import java.util.zip.GZIPInputStream;
import com.viaversion.viaversion.libs.fastutil.io.FastBufferedInputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.io.DataInputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.DataInput;
import org.jetbrains.annotations.Nullable;
import com.viaversion.nbt.limiter.TagLimiter;
import com.viaversion.nbt.tag.Tag;

public final class TagReader<T extends Tag>
{
    private final Class<T> expectedTagType;
    private TagLimiter tagLimiter;
    private boolean named;
    
    TagReader(@Nullable final Class<T> expectedTagType) {
        this.tagLimiter = TagLimiter.noop();
        this.expectedTagType = expectedTagType;
    }
    
    public TagReader<T> tagLimiter(final TagLimiter tagLimiter) {
        this.tagLimiter = tagLimiter;
        return this;
    }
    
    public TagReader<T> named() {
        this.named = true;
        return this;
    }
    
    public T read(final DataInput in) throws IOException {
        this.tagLimiter.reset();
        return NBTIO.readTag(in, this.tagLimiter, this.named, this.expectedTagType);
    }
    
    public T read(final InputStream in) throws IOException {
        final DataInput dataInput = new DataInputStream(in);
        return this.read(dataInput);
    }
    
    public T read(final Path path, final boolean compressed) throws IOException {
        InputStream in = new FastBufferedInputStream(Files.newInputStream(path, new OpenOption[0]));
        try {
            if (compressed) {
                in = new GZIPInputStream(in);
            }
            return this.read(in);
        }
        finally {
            in.close();
        }
    }
}
