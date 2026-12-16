// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import java.util.List;
import org.bukkit.inventory.ItemStack;

public interface IDataComponents
{
    default Object getCustomName(final ItemStack bukkitItemStack) {
        throw new RuntimeException("Not available in this server implementation");
    }
    
    String getCustomNameJson(final ItemStack p0);
    
    default Object getItemName(final ItemStack bukkitItemStack) {
        throw new RuntimeException("Not available in this server implementation");
    }
    
    @Nullable
    List<Object> getLore(final ItemStack p0);
    
    void setLore(final ItemStack p0, @Nullable final List<?> p1);
    
    default boolean copyAttributeModifiers(final ItemStack bukkitItemStackSource, final ItemStack bukkitItemStackDestination) {
        throw new RuntimeException("Not available in this server implementation");
    }
    
    default boolean copyLore(final ItemStack bukkitItemStackSource, final ItemStack bukkitItemStackDestination) {
        throw new RuntimeException("Not available in this server implementation");
    }
    
    default void appendLoreJson(final ItemStack bukkitItem, final List<String> endLinesJson) {
        throw new RuntimeException("Not available in this server implementation");
    }
    
    default void setCustomName(final ItemStack bukkitItem, final String json) {
        throw new RuntimeException("Not available in this server implementation");
    }
    
    default void setItemName(final ItemStack bukkitItem, final String json) {
        throw new RuntimeException("Not available in this server implementation");
    }
    
    Object getOrAddCustomDataComponent(final ItemStack p0);
}
