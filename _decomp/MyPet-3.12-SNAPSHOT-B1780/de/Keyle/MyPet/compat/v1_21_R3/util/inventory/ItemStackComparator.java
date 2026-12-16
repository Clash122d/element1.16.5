// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.util.inventory;

import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.craftbukkit.v1_21_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_21_R3")
public class ItemStackComparator
{
    public static boolean compareItem(final ItemStack i1, final ItemStack i2) {
        return i1 != null && i2 != null && compareItemType(i1, i2) && compareTagData(i1, i2);
    }
    
    public static boolean compareItemType(final ItemStack i1, final ItemStack i2) {
        return i1 != null && i2 != null && i1.getType() == i2.getType();
    }
    
    public static boolean compareTagData(ItemStack i1, final ItemStack i2) {
        if (i1 == null || i2 == null) {
            return false;
        }
        if (!i1.hasItemMeta() || !i2.hasItemMeta()) {
            return i1.hasItemMeta() == i2.hasItemMeta();
        }
        NBTTagCompound tag1 = ItemStackNBTConverter.itemStackToVanillaCompound(CraftItemStack.asNMSCopy(i1));
        final NBTTagCompound tag2 = ItemStackNBTConverter.itemStackToVanillaCompound(CraftItemStack.asNMSCopy(i2));
        if (tag1 == null) {
            return false;
        }
        if (tag1.equals((Object)tag2)) {
            return true;
        }
        i1 = CraftItemStack.asBukkitCopy(CraftItemStack.asNMSCopy(i1));
        tag1 = ItemStackNBTConverter.itemStackToVanillaCompound(CraftItemStack.asNMSCopy(i1));
        return tag1.equals((Object)tag2);
    }
}
