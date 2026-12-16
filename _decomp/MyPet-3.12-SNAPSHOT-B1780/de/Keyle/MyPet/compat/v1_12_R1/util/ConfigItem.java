// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.util;

import net.minecraft.server.v1_12_R1.NBTTagCompound;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.server.v1_12_R1.MojangsonParser;
import java.util.Random;
import net.minecraft.server.v1_12_R1.IBlockData;
import net.minecraft.server.v1_12_R1.Block;
import net.minecraft.server.v1_12_R1.Item;
import net.minecraft.server.v1_12_R1.MinecraftKey;
import de.Keyle.MyPet.api.util.inventory.material.MaterialHolder;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import de.Keyle.MyPet.compat.v1_12_R1.util.inventory.ItemStackComparator;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_12_R1")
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
        final net.minecraft.server.v1_12_R1.ItemStack compareItem = (net.minecraft.server.v1_12_R1.ItemStack)o;
        return this.compare((ItemStack)CraftItemStack.asCraftMirror(compareItem));
    }
    
    @Override
    public void load(final MaterialHolder material, final String data) {
        final MinecraftKey key = new MinecraftKey(material.getLegacyName().getName());
        Item item = (Item)Item.REGISTRY.get((Object)key);
        if (item == null) {
            final Block block = (Block)Block.REGISTRY.get((Object)key);
            item = block.getDropType((IBlockData)null, (Random)null, 1);
        }
        if (item == null) {
            return;
        }
        final net.minecraft.server.v1_12_R1.ItemStack is = new net.minecraft.server.v1_12_R1.ItemStack(item, 1, (int)material.getLegacyName().getData());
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
