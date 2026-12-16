// 
// Decompiled by Procyon v0.6.0
// 

package de.erethon.headlib;

import dev.lone.LoneLibs.nbt.nbtapi.NBTListCompound;
import java.util.UUID;
import java.util.Iterator;
import dev.lone.LoneLibs.nbt.nbtapi.NBTCompoundList;
import dev.lone.LoneLibs.nbt.nbtapi.NBTCompound;
import dev.lone.LoneLibs.nbt.nbtapi.iface.ReadWriteNBT;
import dev.lone.LoneLibs.nbt.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

class Generic implements HeadLib.InternalsProvider
{
    @Override
    public ItemStack newPlayerHead(final int amount) {
        return new ItemStack(Material.PLAYER_HEAD, amount);
    }
    
    @Override
    public String getTextureValue(final ItemStack item) {
        final NBTItem nbt = new NBTItem(item);
        final NBTCompound skullOwner = nbt.getCompound("SkullOwner");
        if (skullOwner == null) {
            return null;
        }
        final NBTCompound properties = skullOwner.getCompound("Properties");
        if (properties == null) {
            return null;
        }
        final NBTCompoundList textures = properties.getCompoundList("textures");
        if (textures == null || textures.size() == 0) {
            return null;
        }
        for (final ReadWriteNBT base : textures) {
            if (base.hasTag("Value")) {
                return base.getString("Value");
            }
        }
        return null;
    }
    
    @Override
    public ItemStack setSkullOwner(final ItemStack item, final Object compound) {
        final NBTItem nbt = new NBTItem(item);
        nbt.getOrCreateCompound("SkullOwner").mergeCompound((NBTCompound)compound);
        return nbt.getItem();
    }
    
    @Override
    public Object createOwnerCompound(final String id, final String textureValue) {
        final NBTItem dummy = new NBTItem(new ItemStack(Material.PLAYER_HEAD), true);
        final NBTCompound skullOwner = dummy.getOrCreateCompound("SkullOwner");
        skullOwner.setUUID("Id", UUID.fromString(id));
        final NBTCompound properties = skullOwner.addCompound("Properties");
        final NBTCompoundList textures = properties.getCompoundList("textures");
        final NBTListCompound value = textures.addCompound();
        value.setString("Value", textureValue);
        textures.addCompound(value);
        return skullOwner;
    }
}
