// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.jnbt;

import java.io.InputStream;
import com.sk89q.jnbt.NBTInputStream;
import java.io.IOException;
import net.jpountz.lz4.LZ4BlockInputStream;
import java.util.Map;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import com.sk89q.jnbt.CompoundTag;

public abstract class CompressedCompoundTag<T> extends CompoundTag
{
    private T in;
    
    public CompressedCompoundTag(final T in) {
        super(new HashMap<String, Tag>());
        this.in = in;
    }
    
    @Override
    public Map<String, Tag> getValue() {
        if (this.in != null) {
            this.decompress();
        }
        return super.getValue();
    }
    
    public abstract LZ4BlockInputStream adapt(final T src) throws IOException;
    
    public T getSource() {
        return this.in;
    }
    
    private void decompress() {
        try (final NBTInputStream nbtIn = new NBTInputStream(this.adapt(this.in))) {
            this.in = null;
            final CompoundTag tag = (CompoundTag)nbtIn.readTag();
            final Map<String, Tag> value = tag.getValue();
            final Map<String, Tag> raw = super.getValue();
            raw.putAll(value);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
}
