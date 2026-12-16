// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.data;

import ru.cwcode.tkach.customenchantments.enchantments.CustomEnchantment;

record LeveledEnchantment(CustomEnchantment enchantment, int level) {
    public LeveledEnchantment withLevel(final int newLevel) {
        return new LeveledEnchantment(this.enchantment, newLevel);
    }
}
