// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu.util;

import org.bukkit.enchantments.Enchantment;

public class EnchantmentBuilder
{
    private int level;
    private Enchantment enchantment;
    
    public EnchantmentBuilder(final int level, final Enchantment enchantment) {
        this.level = level;
        this.enchantment = enchantment;
    }
    
    public int getLevel() {
        return this.level;
    }
    
    public void setLevel(final int level) {
        this.level = level;
    }
    
    public Enchantment getEnchantment() {
        return this.enchantment;
    }
    
    public void setEnchantment(final Enchantment enchantment) {
        this.enchantment = enchantment;
    }
}
