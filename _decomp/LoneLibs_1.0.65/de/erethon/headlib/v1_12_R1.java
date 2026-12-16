// 
// Decompiled by Procyon v0.6.0
// 

package de.erethon.headlib;

import net.minecraft.server.v1_12_R1.NBTBase;
import net.minecraft.server.v1_12_R1.NBTTagList;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

class v1_12_R1 implements HeadLib.InternalsProvider
{
    @Override
    public ItemStack newPlayerHead(final int amount) {
        return new ItemStack(Material.SKULL_ITEM, amount, (short)3);
    }
    
    @Override
    public String getTextureValue(final ItemStack item) {
        final net.minecraft.server.v1_12_R1.ItemStack nmsStack = CraftItemStack.asNMSCopy(item);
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
        for (int i = 0; i < textures.size(); ++i) {
            final NBTBase base = (NBTBase)textures.get(i);
            if (base instanceof NBTTagCompound && ((NBTTagCompound)base).hasKeyOfType("Value", 8)) {
                return ((NBTTagCompound)base).getString("Value");
            }
        }
        return null;
    }
    
    @Override
    public ItemStack setSkullOwner(final ItemStack item, final Object compound) {
        final net.minecraft.server.v1_12_R1.ItemStack nmsStack = CraftItemStack.asNMSCopy(item);
        NBTTagCompound tag = nmsStack.getTag();
        if (tag == null) {
            tag = new NBTTagCompound();
        }
        tag.set("SkullOwner", (NBTBase)compound);
        nmsStack.setTag(tag);
        return CraftItemStack.asBukkitCopy(nmsStack);
    }
    
    @Override
    public NBTTagCompound createOwnerCompound(final String id, final String textureValue) {
        final NBTTagCompound skullOwner = new NBTTagCompound();
        skullOwner.setString("Id", id);
        final NBTTagCompound properties = new NBTTagCompound();
        final NBTTagList textures = new NBTTagList();
        final NBTTagCompound value = new NBTTagCompound();
        value.setString("Value", textureValue);
        textures.add((NBTBase)value);
        properties.set("textures", (NBTBase)textures);
        skullOwner.set("Properties", (NBTBase)properties);
        return skullOwner;
    }
}
