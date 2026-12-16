// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item.mirror;

import com.saicone.rtag.util.EnchantmentTag;
import java.util.HashMap;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.tag.TagList;
import com.saicone.rtag.tag.TagCompound;
import java.util.Map;
import com.saicone.rtag.item.ItemMirror;

public class IEnchantMirror implements ItemMirror
{
    public static final Map<Object, Object> fromString;
    public static final Map<Object, Object> fromShort;
    private final Map<Object, Object> map;
    private final String bookKey;
    private final String fromKey;
    private final String toKey;
    
    public IEnchantMirror(final float version) {
        if (version < 13.0f) {
            this.map = IEnchantMirror.fromString;
            this.bookKey = "StoredEnchantments";
            this.fromKey = "Enchantments";
            this.toKey = "ench";
        }
        else {
            this.map = IEnchantMirror.fromShort;
            this.bookKey = "StoredEnchantments";
            this.fromKey = "ench";
            this.toKey = "Enchantments";
        }
    }
    
    public IEnchantMirror(final Map<Object, Object> map, final String bookKey, final String fromKey, final String toKey) {
        this.map = map;
        this.bookKey = bookKey;
        this.fromKey = fromKey;
        this.toKey = toKey;
    }
    
    public Map<Object, Object> getMap() {
        return this.map;
    }
    
    @Override
    public float getDeprecationVersion() {
        return 13.0f;
    }
    
    @Override
    public void upgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (to >= 13.0f && from < 13.0f) {
            this.processEnchants(components, id.equalsIgnoreCase("minecraft:enchanted_book"));
        }
    }
    
    @Override
    public void downgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (from >= 13.0f && to < 13.0f) {
            this.processEnchants(components, id.equalsIgnoreCase("minecraft:enchanted_book"));
        }
    }
    
    public void processEnchants(final Object tag, final boolean book) {
        final Object enchants = TagCompound.get(tag, book ? this.bookKey : this.fromKey);
        if (enchants != null) {
            for (int size = TagList.size(enchants), i = 0; i < size; ++i) {
                final Object enchant = TagList.get(enchants, i);
                final Object value = TagBase.getValue(TagCompound.get(enchant, "id"));
                if (value != null) {
                    final Object id = this.map.get(value);
                    if (id != null) {
                        TagCompound.set(enchant, "id", id);
                    }
                }
            }
            if (!book) {
                TagCompound.set(tag, this.toKey, enchants);
                TagCompound.remove(tag, this.fromKey);
            }
        }
    }
    
    static {
        fromString = new HashMap<Object, Object>();
        fromShort = new HashMap<Object, Object>();
        try {
            final EnchantmentTag[] legacy_VALUES = EnchantmentTag.LEGACY_VALUES;
            for (int length = legacy_VALUES.length, i = 0; i < length; ++i) {
                final EnchantmentTag enchant = legacy_VALUES[i];
                final String name = "minecraft:" + enchant.name().toLowerCase();
                IEnchantMirror.fromShort.put(enchant.getId(), TagBase.newTag(name));
                IEnchantMirror.fromString.put(name, TagBase.newTag(enchant.getId()));
            }
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
    }
}
