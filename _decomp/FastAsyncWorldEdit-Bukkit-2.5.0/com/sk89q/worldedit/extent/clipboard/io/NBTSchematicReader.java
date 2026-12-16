// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io;

import javax.annotation.Nullable;
import java.io.IOException;
import com.sk89q.jnbt.Tag;
import java.util.Map;

public abstract class NBTSchematicReader implements ClipboardReader
{
    protected static <T extends Tag> T requireTag(final Map<String, Tag> items, final String key, final Class<T> expected) throws IOException {
        if (!items.containsKey(key)) {
            throw new IOException("Schematic file is missing a \"" + key + "\" tag of type " + expected.getName());
        }
        final Tag tag = items.get(key);
        if (!expected.isInstance(tag)) {
            throw new IOException(key + " tag is not of tag type " + expected.getName() + ", got " + tag.getClass().getName() + " instead");
        }
        return expected.cast(tag);
    }
    
    @Nullable
    protected static <T extends Tag> T getTag(final Map<String, Tag> items, final String key, final Class<T> expected) {
        if (!items.containsKey(key)) {
            return null;
        }
        final Tag test = items.get(key);
        if (!expected.isInstance(test)) {
            return null;
        }
        return expected.cast(test);
    }
}
