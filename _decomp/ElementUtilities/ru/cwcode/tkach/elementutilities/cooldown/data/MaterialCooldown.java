// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.cooldown.data;

import org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;

public class MaterialCooldown extends Cooldown
{
    Material material;
    
    public MaterialCooldown() {
        this.material = Material.GOLDEN_APPLE;
    }
    
    @Override
    public boolean isSimilar(final ItemStack item) {
        return this.material == item.getType();
    }
    
    @Override
    public boolean isAddingCooldownToMaterial() {
        return true;
    }
    
    @Nullable
    @Override
    public Material getMaterial() {
        return this.material;
    }
}
