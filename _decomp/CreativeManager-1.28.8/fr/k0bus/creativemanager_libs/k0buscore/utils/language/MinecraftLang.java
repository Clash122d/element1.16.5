// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.utils.language;

import org.bukkit.Statistic;
import org.bukkit.Effect;
import org.bukkit.entity.EntityType;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import net.md_5.bungee.api.chat.TranslatableComponent;

public class MinecraftLang
{
    public static String translate(final String translationKey) {
        return new TranslatableComponent(translationKey, new Object[0]).toPlainText();
    }
    
    public static String translate(final ItemStack arg) {
        return translate(MinecraftLangKey.getTranslationKey(arg));
    }
    
    public static String translate(final Material arg) {
        return translate(MinecraftLangKey.getTranslationKey(arg));
    }
    
    public static String translate(final Enchantment arg) {
        return translate(MinecraftLangKey.getTranslationKey(arg));
    }
    
    public static String translate(final EntityType arg) {
        return translate(MinecraftLangKey.getTranslationKey(arg));
    }
    
    public static String translate(final Effect arg) {
        return translate(MinecraftLangKey.getTranslationKey(arg));
    }
    
    public static String translate(final Statistic arg) {
        return translate(MinecraftLangKey.getTranslationKey(arg));
    }
}
