// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.util;

import net.minecraft.server.v1_16_R3.NBTTagCompound;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.server.v1_16_R3.MojangsonParser;
import net.minecraft.server.v1_16_R3.IMaterial;
import net.minecraft.server.v1_16_R3.Block;
import net.minecraft.server.v1_16_R3.IRegistry;
import net.minecraft.server.v1_16_R3.Item;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import de.Keyle.MyPet.api.util.inventory.material.MaterialHolder;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import de.Keyle.MyPet.compat.v1_16_R3.util.inventory.ItemStackComparator;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_16_R3")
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
        final net.minecraft.server.v1_16_R3.ItemStack compareItem = (net.minecraft.server.v1_16_R3.ItemStack)o;
        return this.compare((ItemStack)CraftItemStack.asCraftMirror(compareItem));
    }
    
    @Override
    public void load(final MaterialHolder material, final String data) {
        final MinecraftKey key = new MinecraftKey(material.getId());
        Item item = (Item)IRegistry.ITEM.get(key);
        if (item == null) {
            final Block block = (Block)IRegistry.BLOCK.get(key);
            item = block.getItem();
        }
        if (item == null) {
            return;
        }
        final net.minecraft.server.v1_16_R3.ItemStack is = new net.minecraft.server.v1_16_R3.ItemStack((IMaterial)item, 1);
        if (data != null) {
            NBTTagCompound tag = null;
            final String nbtString = data.trim();
            if (nbtString.startsWith("{") && nbtString.endsWith("}")) {
                try {
                    tag = MojangsonParser.parse(nbtString);
                }
                catch (final Exception e) {
                    MyPetApi.getLogger().warning("Error" + ChatColor.RESET + " in config: " + ChatColor.UNDERLINE + e.getLocalizedMessage() + ChatColor.RESET + " caused by:");
                    MyPetApi.getLogger().warning(item.getName() + " " + nbtString);
                }
                if (tag != null) {
                    is.setTag(tag);
                }
            }
        }
        this.item = (ItemStack)CraftItemStack.asCraftMirror(is);
    }
}
