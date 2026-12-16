// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.iface;

import org.bukkit.inventory.meta.ItemMeta;
import java.util.function.BiConsumer;

public interface ReadWriteItemNBT extends ReadWriteNBT, ReadableItemNBT
{
    boolean hasCustomNbtData();
    
    void clearCustomNBT();
    
    void modifyMeta(final BiConsumer<ReadableNBT, ItemMeta> p0);
    
     <T extends ItemMeta> void modifyMeta(final Class<T> p0, final BiConsumer<ReadableNBT, T> p1);
}
