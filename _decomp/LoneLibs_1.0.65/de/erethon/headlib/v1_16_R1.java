// 
// Decompiled by Procyon v0.6.0
// 

package de.erethon.headlib;

import java.util.UUID;
import java.util.Iterator;
import net.minecraft.server.v1_16_R1.NBTTagList;
import net.minecraft.server.v1_16_R1.NBTTagCompound;
import net.minecraft.server.v1_16_R1.NBTBase;
import org.bukkit.craftbukkit.v1_16_R1.inventory.CraftItemStack;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

class v1_16_R1 implements HeadLib.InternalsProvider
{
    @Override
    public ItemStack newPlayerHead(final int amount) {
        return new ItemStack(Material.PLAYER_HEAD, amount);
    }
    
    @Override
    public String getTextureValue(final ItemStack item) {
        final net.minecraft.server.v1_16_R1.ItemStack nmsStack = CraftItemStack.asNMSCopy(item);
        final NBTTagCompound tag = nmsStack.getTag();
        if (tag == null) {
            return null;
        }
        final NBTTagCompound skullOwner = tag.getCompound("SkullOwner");
        if (skullOwner == null) {
            return null;
        }
        final NBTTagCompound properties = skullOwner.getCompound("Properties");
        if (properties == null) {
            return null;
        }
        final NBTTagList textures = properties.getList("textures", 10);
        if (textures == null) {
            return null;
        }
        for (final NBTBase base : textures) {
            if (base instanceof NBTTagCompound && ((NBTTagCompound)base).hasKeyOfType("Value", 8)) {
                return ((NBTTagCompound)base).getString("Value");
            }
        }
        return null;
    }
    
    @Override
    public ItemStack setSkullOwner(final ItemStack item, final Object compound) {
        final net.minecraft.server.v1_16_R1.ItemStack nmsStack = CraftItemStack.asNMSCopy(item);
        nmsStack.getOrCreateTag().set("SkullOwner", (NBTBase)compound);
        return CraftItemStack.asBukkitCopy(nmsStack);
    }
    
    @Override
    public NBTTagCompound createOwnerCompound(final String id, final String textureValue) {
        final NBTTagCompound skullOwner = new NBTTagCompound();
        skullOwner.a("Id", UUID.fromString(id));
        final NBTTagCompound properties = new NBTTagCompound();
        final NBTTagList textures = new NBTTagList();
        final NBTTagCompound value = new NBTTagCompound();
        value.setString("Value", textureValue);
        textures.add((Object)value);
        properties.set("textures", (NBTBase)textures);
        skullOwner.set("Properties", (NBTBase)properties);
        return skullOwner;
    }
}
