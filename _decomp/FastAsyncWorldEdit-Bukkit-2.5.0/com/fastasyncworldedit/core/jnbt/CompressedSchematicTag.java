// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.jnbt;

import java.io.InputStream;
import com.fastasyncworldedit.core.internal.io.FastByteArraysInputStream;
import java.io.IOException;
import com.fastasyncworldedit.core.extent.clipboard.io.FastSchematicWriter;
import com.sk89q.jnbt.NBTOutputStream;
import java.io.OutputStream;
import net.jpountz.lz4.LZ4BlockOutputStream;
import com.fastasyncworldedit.core.internal.io.FastByteArrayOutputStream;
import net.jpountz.lz4.LZ4BlockInputStream;
import com.sk89q.worldedit.extent.clipboard.Clipboard;

public class CompressedSchematicTag extends CompressedCompoundTag<Clipboard>
{
    public CompressedSchematicTag(final Clipboard holder) {
        super(holder);
    }
    
    @Override
    public LZ4BlockInputStream adapt(final Clipboard src) throws IOException {
        final FastByteArrayOutputStream blocksOut = new FastByteArrayOutputStream();
        try (final LZ4BlockOutputStream lz4out = new LZ4BlockOutputStream(blocksOut)) {
            final NBTOutputStream nbtOut = new NBTOutputStream(lz4out);
            new FastSchematicWriter(nbtOut).write(this.getSource());
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        final FastByteArraysInputStream in = new FastByteArraysInputStream(blocksOut.toByteArrays());
        return new LZ4BlockInputStream(in);
    }
}
