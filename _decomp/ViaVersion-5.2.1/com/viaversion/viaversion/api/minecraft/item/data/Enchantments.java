// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntOpenHashMap;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap;

record Enchantments(Int2IntMap enchantments, boolean showInTooltip) {
    public static final Type<Enchantments> TYPE;
    
    public Enchantments(final boolean showInTooltip) {
        this(new Int2IntOpenHashMap(), showInTooltip);
    }
    
    public int size() {
        return this.enchantments.size();
    }
    
    public void add(final int id, final int level) {
        this.enchantments.put(id, level);
    }
    
    public void remove(final int id) {
        this.enchantments.remove(id);
    }
    
    public void clear() {
        this.enchantments.clear();
    }
    
    public int getLevel(final int id) {
        return this.enchantments.getOrDefault(id, -1);
    }
    
    static {
        TYPE = new Type<Enchantments>() {
            @Override
            public Enchantments read(final ByteBuf buffer) {
                final Int2IntMap enchantments = new Int2IntOpenHashMap();
                for (int size = Types.VAR_INT.readPrimitive(buffer), i = 0; i < size; ++i) {
                    final int id = Types.VAR_INT.readPrimitive(buffer);
                    final int level = Types.VAR_INT.readPrimitive(buffer);
                    enchantments.put(id, level);
                }
                return new Enchantments(enchantments, buffer.readBoolean());
            }
            
            @Override
            public void write(final ByteBuf buffer, final Enchantments value) {
                Types.VAR_INT.writePrimitive(buffer, value.enchantments.size());
                for (final Int2IntMap.Entry entry : value.enchantments.int2IntEntrySet()) {
                    Types.VAR_INT.writePrimitive(buffer, entry.getIntKey());
                    Types.VAR_INT.writePrimitive(buffer, entry.getIntValue());
                }
                buffer.writeBoolean(value.showInTooltip());
            }
        };
    }
}
