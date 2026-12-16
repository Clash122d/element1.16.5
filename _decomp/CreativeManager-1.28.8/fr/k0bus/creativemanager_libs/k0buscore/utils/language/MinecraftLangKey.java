// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.utils.language;

import org.bukkit.Statistic;
import org.bukkit.Effect;
import org.bukkit.entity.EntityType;
import org.bukkit.enchantments.Enchantment;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Material;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.ItemStack;

public class MinecraftLangKey
{
    @NotNull
    public static String getTranslationKey(final ItemStack itemStack) {
        final ItemMeta itemMeta = itemStack.getItemMeta();
        final Material m = itemStack.getType();
        if (itemMeta != null && itemMeta.hasDisplayName()) {
            return itemMeta.getDisplayName();
        }
        if (!(itemMeta instanceof PotionMeta)) {
            return getTranslationKey(m);
        }
        final PotionMeta potionMeta = (PotionMeta)itemMeta;
        if (!potionMeta.hasCustomEffects()) {
            return getTranslationKey(m);
        }
        return getTranslationKey(m, potionMeta.getCustomEffects().get(0));
    }
    
    @NotNull
    public static String getTranslationKey(final Material m) {
        String type = "item";
        if (m.isBlock()) {
            type = "block";
        }
        return type + ".minecraft." + m.name().toLowerCase();
    }
    
    @NotNull
    public static String getTranslationKey(final Enchantment e) {
        return "enchantment.minecraft." + e.getName().toLowerCase();
    }
    
    @NotNull
    public static String getTranslationKey(final EntityType e) {
        return "entity.minecraft." + e.name().toLowerCase();
    }
    
    @NotNull
    public static String getTranslationKey(final Effect e) {
        return "effect.minecraft." + e.name().toLowerCase();
    }
    
    @NotNull
    public static String getTranslationKey(final Statistic s) {
        return "stat.minecraft." + s.name().toLowerCase();
    }
    
    @NotNull
    private static String getTranslationKey(final Material m, final PotionEffect potionEffect) {
        return "item.minecraft." + m.name().toLowerCase() + ".effect." + potionEffect.getType().getName().toLowerCase();
    }
}
