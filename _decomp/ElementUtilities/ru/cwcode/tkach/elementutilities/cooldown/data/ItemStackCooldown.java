// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.cooldown.data;

import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Material;
import ru.cwcode.tkach.config.annotation.Fancy;
import org.bukkit.inventory.ItemStack;

public class ItemStackCooldown extends Cooldown
{
    @Fancy
    ItemStack item;
    boolean addCooldownToMaterial;
    
    public ItemStackCooldown() {
        this.item = new ItemStack(Material.BARRIER);
        this.addCooldownToMaterial = false;
    }
    
    @Override
    public boolean isSimilar(final ItemStack item) {
        return this.item.isSimilar(item);
    }
    
    @Override
    public boolean isAddingCooldownToMaterial() {
        return this.addCooldownToMaterial;
    }
    
    @Nullable
    @Override
    public Material getMaterial() {
        return this.item.getType();
    }
    
    @Generated
    public boolean isAddCooldownToMaterial() {
        return this.addCooldownToMaterial;
    }
}
