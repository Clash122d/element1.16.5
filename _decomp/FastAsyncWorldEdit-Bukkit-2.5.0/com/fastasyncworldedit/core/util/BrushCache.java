// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import com.google.gson.GsonBuilder;
import java.util.Map;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import com.sk89q.jnbt.StringTag;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.blocks.BaseItem;
import com.google.gson.Gson;
import com.sk89q.worldedit.command.tool.BrushTool;
import java.util.WeakHashMap;

public final class BrushCache
{
    private static final WeakHashMap<Object, BrushTool> brushCache;
    private static final Gson gson;
    private static final ThreadLocal<Boolean> RECURSION;
    
    private static CompoundTag getNBT(final BaseItem item) {
        return item.hasNbtData() ? item.getNbtData() : null;
    }
    
    private static Object getKey(final BaseItem item) {
        return item.getNativeItem();
    }
    
    public static BrushTool getTool(final Player player, final LocalSession session, final BaseItem item) {
        if (!item.hasNbtData()) {
            return null;
        }
        final Object key = getKey(item);
        if (key == null) {
            return null;
        }
        final BrushTool cached = BrushCache.brushCache.get(key);
        if (cached != null) {
            return cached;
        }
        final CompoundTag nbt = item.getNbtData();
        if (nbt == null) {
            return null;
        }
        final StringTag json = nbt.getValue().get("weBrushJson");
        return null;
    }
    
    public static BrushTool getCachedTool(final BaseItem item) {
        final Object key = getKey(item);
        if (key != null) {
            return BrushCache.brushCache.get(key);
        }
        return null;
    }
    
    public static BrushTool setTool(final BaseItem item, final BrushTool tool) {
        if (item.getNativeItem() == null) {
            return null;
        }
        CompoundTag nbt = item.getNbtData();
        Map<String, Tag> map;
        if (nbt == null) {
            if (tool == null) {
                item.setNbtData(null);
                return tool;
            }
            nbt = new CompoundTag(map = new HashMap<String, Tag>());
        }
        else {
            map = nbt.getValue();
        }
        BrushCache.brushCache.remove(getKey(item));
        final CompoundTag display = map.get("display");
        return tool;
    }
    
    static {
        brushCache = new WeakHashMap<Object, BrushTool>();
        gson = new GsonBuilder().setPrettyPrinting().create();
        RECURSION = new ThreadLocal<Boolean>();
    }
}
