// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.data;

import lombok.Generated;
import ru.cwcode.tkach.config.repository.RepositoryEntry;

public class EnchantmentMergeLimit implements RepositoryEntry<String>
{
    String enchantment;
    int maxLevel;
    
    public String getKey() {
        return this.enchantment;
    }
    
    @Generated
    public String getEnchantment() {
        return this.enchantment;
    }
    
    @Generated
    public int getMaxLevel() {
        return this.maxLevel;
    }
    
    @Generated
    public EnchantmentMergeLimit() {
        this.maxLevel = 1;
    }
    
    @Generated
    public EnchantmentMergeLimit(final String enchantment, final int maxLevel) {
        this.maxLevel = 1;
        this.enchantment = enchantment;
        this.maxLevel = maxLevel;
    }
}
