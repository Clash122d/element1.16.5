// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.util;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.level.IMaterial;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.resources.MinecraftKey;
import de.Keyle.MyPet.api.util.inventory.material.MaterialHolder;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.compat.v1_21_R2.util.inventory.ItemStackNBTConverter;
import net.minecraft.nbt.MojangsonParser;
import org.bukkit.craftbukkit.v1_21_R2.inventory.CraftItemStack;
import de.Keyle.MyPet.compat.v1_21_R2.util.inventory.ItemStackComparator;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_21_R2")
public class ConfigItem extends de.Keyle.MyPet.api.util.ConfigItem
{
    public ConfigItem(final ItemStack item, final DurabilityMode durabilityMode) {
        super(item, durabilityMode);
    }
    
    public ConfigItem(final String data) {
        super(data);
    }
    
    @Override
    public boolean compare(final ItemStack compareItem) {
        return super.compare(compareItem) && ItemStackComparator.compareTagData(this.item, compareItem);
    }
    
    @Override
    public boolean compare(final Object o) {
        final net.minecraft.world.item.ItemStack compareItem = (net.minecraft.world.item.ItemStack)o;
        return this.compare((ItemStack)CraftItemStack.asCraftMirror(compareItem));
    }
    
    @Override
    public void load(final String data) {
        try {
            final net.minecraft.world.item.ItemStack stack = ItemStackNBTConverter.vanillaCompoundToItemStack(MojangsonParser.a(data));
            this.item = (ItemStack)CraftItemStack.asCraftMirror(stack);
        }
        catch (final Exception e) {
            MyPetApi.getLogger().warning("Error" + String.valueOf(ChatColor.RESET) + " in config: " + String.valueOf(ChatColor.UNDERLINE) + e.getLocalizedMessage() + String.valueOf(ChatColor.RESET) + " caused by:");
            MyPetApi.getLogger().warning(data);
        }
    }
    
    @Override
    public void load(final MaterialHolder material, final String data) {
        final MinecraftKey key = MinecraftKey.c(material.getId());
        Item item = (Item)BuiltInRegistries.g.c(key).get().a();
        if (item == null) {
            final Block block = (Block)BuiltInRegistries.e.c(key).get().a();
            item = block.j();
        }
        if (item == null) {
            return;
        }
        final net.minecraft.world.item.ItemStack is = new net.minecraft.world.item.ItemStack((IMaterial)item, 1);
        net.minecraft.world.item.ItemStack finishedItem = null;
        final String isTagString = ItemStackNBTConverter.itemStackToVanillaCompound(is).toString();
        if (data != null) {
            NBTTagCompound tag = null;
            final String nbtString = data.trim();
            if (nbtString.startsWith("{") && nbtString.endsWith("}")) {
                try {
                    String mergedString = isTagString.substring(0, isTagString.length() - 1) + ",tag:" + nbtString;
                    mergedString = mergedString.replace("count", "Count");
                    tag = MojangsonParser.a(mergedString);
                }
                catch (final Exception e) {
                    MyPetApi.getLogger().warning("Error" + String.valueOf(ChatColor.RESET) + " in config: " + String.valueOf(ChatColor.UNDERLINE) + e.getLocalizedMessage() + String.valueOf(ChatColor.RESET) + " caused by:");
                    MyPetApi.getLogger().warning(item.l() + " " + nbtString);
                }
                if (tag != null) {
                    final NBTTagCompound convertedTag = ItemStackNBTConverter.convertOldVanillaCompound(tag);
                    finishedItem = ItemStackNBTConverter.vanillaCompoundToItemStack(convertedTag);
                }
            }
        }
        this.item = (ItemStack)CraftItemStack.asCraftMirror((finishedItem != null) ? finishedItem : is);
    }
}
