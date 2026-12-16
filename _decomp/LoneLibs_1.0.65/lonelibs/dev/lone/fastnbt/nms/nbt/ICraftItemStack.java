// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.ItemStack;

public interface ICraftItemStack<ListTag, CompoundTag, CraftItemStack extends ItemStack> extends ICompoundTag<ItemStack, ListTag, CompoundTag>
{
    CraftItemStack convertToCraft(final ItemStack p0);
    
    boolean hasNBT(final ItemStack p0);
    
    void merge(final ItemStack p0, final ItemStack p1);
    
    default boolean hasItemMeta(final ItemStack itemStack) {
        return itemStack.hasItemMeta();
    }
    
    ItemStack asCraftMirror(final ItemStack p0);
    
    Object asNmsCopy(final ItemStack p0);
    
    @Nullable
    ItemStack compoundToItemStack(final CompoundTag p0);
    
    CompoundTag itemStackToCompound(final ItemStack p0);
    
    @Nullable
    ItemStack compoundStrToBukkit(final String p0);
    
    default String bukkitItemToCompoundStr(final ItemStack bukkitItem) {
        return this.toString(bukkitItem);
    }
    
    boolean isInstanceOfCraftItemStack(final ItemStack p0);
}
