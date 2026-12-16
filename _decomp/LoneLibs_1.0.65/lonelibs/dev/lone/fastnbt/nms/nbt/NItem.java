// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import java.util.List;
import lonelibs.dev.lone.fastnbt.nms.Version;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.ApiStatus;
import org.bukkit.Bukkit;
import com.google.gson.JsonSyntaxException;
import org.bukkit.Material;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;

public class NItem extends NCompound
{
    private boolean isConvertedCopy;
    private ItemStack original;
    
    public NItem(@NotNull final ItemStack itemStack) {
        if (!NBT.isInstanceOfCraftItemStack(itemStack)) {
            this.handle = NBT.item.convertToCraft(itemStack);
            this.original = itemStack;
            this.isConvertedCopy = true;
        }
        else {
            this.handle = itemStack;
        }
        this.handler = NBT.item;
    }
    
    @Nullable
    public static NItem of(final ItemStack itemStack) {
        if (itemStack == null) {
            return null;
        }
        return new NItem(itemStack);
    }
    
    public ItemStack getItem() {
        return (ItemStack)this.handle;
    }
    
    public void setType(final Material type) {
        this.original.setType(type);
        this.refreshCopy();
    }
    
    public boolean isConvertedCopy() {
        return this.isConvertedCopy;
    }
    
    public void save() {
        if (this.isConvertedCopy) {
            this.original.setItemMeta(this.getItem().getItemMeta());
        }
    }
    
    public void refreshCopy() {
        if (this.isConvertedCopy) {
            this.handle = NBT.item.convertToCraft(this.original);
        }
    }
    
    public static boolean hasNBT(final ItemStack itemStack) {
        return NBT.item.hasNBT(itemStack);
    }
    
    public void merge(final ItemStack b) {
        this.merge(new NItem(b));
    }
    
    public void merge(final NItem b) {
        NBT.item.merge((ItemStack)this.handle, (ItemStack)b.handle);
    }
    
    public boolean merge(final String tag) throws JsonSyntaxException {
        if (!isValid(tag)) {
            return false;
        }
        this.merge(this.setNbtByString(tag));
        this.save();
        return true;
    }
    
    private ItemStack setNbtByString(final String nbtTag) {
        final ItemStack tmp = new ItemStack(this.getItem().getType());
        Bukkit.getUnsafe().modifyItemStack(tmp, nbtTag);
        return tmp;
    }
    
    public static boolean isValid(final String component) {
        return NBT.compound.isValid(component);
    }
    
    public static ItemStack asCraftMirror(final ItemStack itemStack) {
        return NBT.item.asCraftMirror(itemStack);
    }
    
    @Nullable
    public static ItemStack compoundToBukkitItem(final NCompound compound) {
        return NBT.item.compoundToItemStack(compound.getInternal());
    }
    
    @ApiStatus.Internal
    public static Object bukkitItemToNmsItem(final ItemStack itemStack) {
        return NBT.item.asNmsCopy(itemStack);
    }
    
    @ApiStatus.Internal
    public static ItemStack nmsCompoundToBukkitItem(final Object internalCompound) {
        return NBT.item.compoundToItemStack(internalCompound);
    }
    
    @ApiStatus.Internal
    public static Object bukkitItemToNmsCompound(final ItemStack itemStack) {
        return NBT.item.itemStackToCompound(itemStack);
    }
    
    @Nullable
    public static ItemStack compoundStrToBukkitItem(final String compoundString) {
        return NBT.item.compoundStrToBukkit(compoundString);
    }
    
    public static String bukkitItemToCompoundStr(final ItemStack bukkitItem) {
        return NBT.item.bukkitItemToCompoundStr(bukkitItem);
    }
    
    public Object getCustomName() {
        return NBT.dataComponents.getCustomName(this.getItem());
    }
    
    public String getCustomNameJson() {
        return NBT.dataComponents.getCustomNameJson(this.getItem());
    }
    
    public void setCustomName(final String compoundString) {
        if (Version.isNewerThan(Version.v1_20_4)) {
            NBT.dataComponents.setCustomName(this.getItem(), compoundString);
        }
        else {
            this.getOrAddCompound("display").setString("Name", compoundString);
        }
        this.save();
    }
    
    public Object getItemName() {
        return NBT.dataComponents.getItemName(this.getItem());
    }
    
    public void setItemName(final String compoundString) {
        NBT.dataComponents.setItemName(this.getItem(), compoundString);
    }
    
    @Nullable
    public List<Object> getLoreCopy() {
        return NBT.dataComponents.getLore(this.getItem());
    }
    
    public void setLore(@Nullable final List<?> lore) {
        NBT.dataComponents.setLore(this.getItem(), lore);
        this.save();
    }
}
