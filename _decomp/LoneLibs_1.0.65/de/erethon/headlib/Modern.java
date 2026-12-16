// 
// Decompiled by Procyon v0.6.0
// 

package de.erethon.headlib;

import dev.lone.LoneLibs.nbt.nbtapi.NBT;
import dev.lone.LoneLibs.nbt.nbtapi.iface.ReadWriteNBT;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

class Modern implements HeadLib.InternalsProvider
{
    @Override
    public ItemStack newPlayerHead(final int amount) {
        return new ItemStack(Material.PLAYER_HEAD, amount);
    }
    
    @Override
    public String getTextureValue(final ItemStack item) {
        return NBT.modifyComponents(item, nbt -> {
            final ReadWriteNBT profileNbt = nbt.getOrCreateCompound("minecraft:profile");
            final ReadWriteNBT propertiesNbt = profileNbt.getCompoundList("properties").get(0);
            return propertiesNbt.getString("value");
        });
    }
    
    @Override
    public ItemStack setSkullOwner(final ItemStack item, final Object itemB) {
        final String textureValue = NBT.modifyComponents((ItemStack)itemB, nbtB -> {
            final ReadWriteNBT profileB = nbtB.getOrCreateCompound("minecraft:profile");
            final ReadWriteNBT propertiesB = profileB.getCompoundList("properties").get(0);
            return propertiesB.getString("value");
        });
        NBT.modifyComponents(item, nbt -> {
            final ReadWriteNBT profileNbt = nbt.getOrCreateCompound("minecraft:profile");
            final ReadWriteNBT propertiesNbt = profileNbt.getCompoundList("properties").addCompound();
            propertiesNbt.setString("name", "textures");
            propertiesNbt.setString("value", textureValue);
            return;
        });
        return item;
    }
    
    @Override
    public Object createOwnerCompound(final String id, final String textureValue) {
        final ItemStack dummy = new ItemStack(Material.PLAYER_HEAD);
        NBT.modifyComponents(dummy, nbt -> {
            final ReadWriteNBT profileNbt = nbt.getOrCreateCompound("minecraft:profile");
            final ReadWriteNBT propertiesNbt = profileNbt.getCompoundList("properties").addCompound();
            propertiesNbt.setString("name", "textures");
            propertiesNbt.setString("value", textureValue);
            return;
        });
        return dummy;
    }
}
