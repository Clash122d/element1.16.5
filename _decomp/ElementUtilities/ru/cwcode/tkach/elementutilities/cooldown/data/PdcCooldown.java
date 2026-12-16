// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.cooldown.data;

import lombok.Generated;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.NamespacedKey;

public class PdcCooldown extends Cooldown
{
    String pdcKey;
    String pdcValue;
    boolean addCooldownToMaterial;
    transient NamespacedKey namespacedKey;
    
    public PdcCooldown() {
        this.pdcKey = "namespace:key";
        this.pdcValue = "value";
        this.addCooldownToMaterial = false;
    }
    
    public NamespacedKey getNamespacedKey() {
        if (this.namespacedKey != null) {
            return this.namespacedKey;
        }
        return this.namespacedKey = NamespacedKey.fromString(this.pdcKey);
    }
    
    @Override
    public boolean isSimilar(final ItemStack item) {
        final ItemMeta meta = item.getItemMeta();
        return meta != null && meta.getPersistentDataContainer().has(this.getNamespacedKey(), PersistentDataType.STRING) && ((String)meta.getPersistentDataContainer().get(this.getNamespacedKey(), PersistentDataType.STRING)).equals(this.pdcValue);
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
