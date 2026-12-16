// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item.mirror;

import com.saicone.rtag.util.ChatComponent;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.tag.TagList;
import com.saicone.rtag.tag.TagCompound;
import com.saicone.rtag.item.ItemMirror;

public class IDisplayMirror implements ItemMirror
{
    private final boolean convertName;
    
    public IDisplayMirror() {
        this(true);
    }
    
    public IDisplayMirror(final boolean convertName) {
        this.convertName = convertName;
    }
    
    @Override
    public float getDeprecationVersion() {
        return 14.0f;
    }
    
    @Override
    public void upgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (this.convertName && to >= 13.0f && from < 13.0f && !this.processName(TagCompound.get(components, "display"), true)) {
            return;
        }
        if (to >= 14.0f && from < 14.0f) {
            this.processLore(TagCompound.get(components, "display"), true);
        }
    }
    
    @Override
    public void downgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (from >= 13.0f && to < 13.0f && !this.processName(TagCompound.get(components, "display"), false)) {
            return;
        }
        if (from >= 14.0f && to < 14.0f) {
            this.processLore(TagCompound.get(components, "display"), false);
        }
    }
    
    public void processLore(final Object display, final boolean toJson) {
        if (display == null) {
            return;
        }
        final Object displayLore = TagCompound.get(display, "Lore");
        if (displayLore != null) {
            for (int size = TagList.size(displayLore), i = 0; i < size; ++i) {
                final Object tag = this.processTag(TagList.get(displayLore, i), toJson);
                if (tag != null) {
                    TagList.set(displayLore, i, tag);
                }
            }
        }
    }
    
    public boolean processName(final Object display, final boolean toJson) {
        if (display == null) {
            return false;
        }
        final Object tag = this.processTag(TagCompound.get(display, "Name"), toJson);
        if (tag != null) {
            TagCompound.set(display, "Name", tag);
        }
        return true;
    }
    
    public Object processTag(final Object tag, final boolean toJson) {
        final Object tagValue = TagBase.getValue(tag);
        if (tagValue != null) {
            final String string = String.valueOf(tagValue);
            if (!string.isBlank()) {
                return TagBase.newTag(this.processString(string, toJson));
            }
        }
        return null;
    }
    
    public Object processString(final String string, final boolean toJson) {
        return toJson ? ChatComponent.toJsonOrNull(string) : ChatComponent.toString(string);
    }
}
