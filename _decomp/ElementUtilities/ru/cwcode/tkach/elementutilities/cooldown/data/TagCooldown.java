// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.cooldown.data;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import lombok.Generated;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.inventory.ItemStack;
import org.bukkit.NamespacedKey;

public class TagCooldown extends Cooldown
{
    String tagKey;
    String tagValue;
    boolean addCooldownToMaterial;
    transient NamespacedKey namespacedKey;
    
    public TagCooldown() {
        this.tagKey = "somekey";
        this.tagValue = "somevalue";
        this.addCooldownToMaterial = false;
    }
    
    @Override
    public boolean isSimilar(final ItemStack item) {
        return item != null && (boolean)NBT.get(item, nbt -> nbt.hasTag(this.tagKey) && nbt.getString(this.tagKey).equals(this.tagValue));
    }
    
    @Override
    public boolean isAddingCooldownToMaterial() {
        return this.addCooldownToMaterial;
    }
    
    @Generated
    public boolean isAddCooldownToMaterial() {
        return this.addCooldownToMaterial;
    }
}
