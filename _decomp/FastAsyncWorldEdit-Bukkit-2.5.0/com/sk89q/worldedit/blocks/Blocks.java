// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.blocks;

import com.google.common.collect.Maps;
import com.sk89q.worldedit.registry.state.Property;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Map;
import java.util.Iterator;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import java.util.Collection;

public final class Blocks
{
    private Blocks() {
    }
    
    public static <B extends BlockStateHolder<B>> boolean containsFuzzy(final Collection<? extends BlockStateHolder<?>> collection, final B o) {
        for (final BlockStateHolder<?> b : collection) {
            if (b.equalsFuzzy(o)) {
                return true;
            }
        }
        return false;
    }
    
    public static Map<Property<Object>, Object> resolveProperties(final Map<String, String> states, final BlockType type) {
        final Map<String, ? extends Property<?>> existing = type.getPropertyMap();
        final Map<Property<Object>, Object> newMap = Maps.newHashMap();
        states.forEach((key, value) -> {
            final Property<Object> prop = existing.get(key);
            if (prop == null) {
                return;
            }
            else {
                Object val = null;
                try {
                    val = prop.getValueFor(value);
                }
                catch (final IllegalArgumentException ex) {}
                if (val == null) {
                    return;
                }
                else {
                    newMap.put(prop, val);
                    return;
                }
            }
        });
        return newMap;
    }
}
