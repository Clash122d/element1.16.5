// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item.mirror;

import java.util.Iterator;
import java.util.List;
import com.saicone.rtag.tag.TagList;
import com.saicone.rtag.tag.TagCompound;
import com.saicone.rtag.util.ServerInstance;
import com.saicone.rtag.item.ItemTagStream;
import com.saicone.rtag.item.ItemMirror;

public class IBundleMirror implements ItemMirror
{
    private final ItemTagStream stream;
    private final String key;
    
    public IBundleMirror(final ItemTagStream stream) {
        this(stream, ServerInstance.VERSION >= 20.04f);
    }
    
    public IBundleMirror(final ItemTagStream stream, final boolean component) {
        this.stream = stream;
        if (component) {
            this.key = "minecraft:bundle_contents";
        }
        else {
            this.key = "Items";
        }
    }
    
    @Override
    public float getMinVersion() {
        return 17.0f;
    }
    
    @Override
    public void upgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (this.matches(id, from)) {
            this.processTag(components, from, to);
        }
    }
    
    @Override
    public void downgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (this.matches(id, from)) {
            this.processTag(components, from, to);
        }
    }
    
    private boolean matches(final String id, final float from) {
        if (from >= 21.02f) {
            return id.endsWith("_bundle");
        }
        return id.equals("minecraft:bundle");
    }
    
    public void processTag(final Object tag, final float from, final float to) {
        final Object contents = TagCompound.get(tag, this.key);
        if (contents != null) {
            final List<Object> items = TagList.getValue(contents);
            for (final Object item : items) {
                this.stream.onLoad(item, from, to);
            }
        }
    }
}
