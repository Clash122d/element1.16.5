// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R2.util;

import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.nbt.MojangsonParser;
import net.minecraft.world.level.IMaterial;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.resources.MinecraftKey;
import de.Keyle.MyPet.api.util.inventory.material.MaterialHolder;
import org.bukkit.craftbukkit.v1_19_R2.inventory.CraftItemStack;
import de.Keyle.MyPet.compat.v1_19_R2.util.inventory.ItemStackComparator;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_19_R2")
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
    public void load(final MaterialHolder material, final String data) {
        final MinecraftKey key = new MinecraftKey(material.getId());
        Item item = (Item)BuiltInRegistries.i.a(key);
        if (item == null) {
            final Block block = (Block)BuiltInRegistries.f.a(key);
            item = block.l();
        }
        if (item == null) {
            return;
        }
        final net.minecraft.world.item.ItemStack is = new net.minecraft.world.item.ItemStack((IMaterial)item, 1);
        if (data != null) {
            NBTTagCompound tag = null;
            final String nbtString = data.trim();
            if (nbtString.startsWith("{") && nbtString.endsWith("}")) {
                try {
                    tag = MojangsonParser.a(nbtString);
                }
                catch (final Exception e) {
                    MyPetApi.getLogger().warning("Error" + String.valueOf(ChatColor.RESET) + " in config: " + String.valueOf(ChatColor.UNDERLINE) + e.getLocalizedMessage() + String.valueOf(ChatColor.RESET) + " caused by:");
                    MyPetApi.getLogger().warning(item.a() + " " + nbtString);
                }
                if (tag != null) {
                    is.c(tag);
                }
            }
        }
        this.item = (ItemStack)CraftItemStack.asCraftMirror(is);
    }
}
