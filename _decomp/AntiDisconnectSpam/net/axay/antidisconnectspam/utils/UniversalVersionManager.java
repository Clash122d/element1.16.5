// 
// Decompiled by Procyon v0.6.0
// 

package net.axay.antidisconnectspam.utils;

import org.bukkit.Sound;
import org.bukkit.Material;
import org.bukkit.DyeColor;
import org.bukkit.inventory.ItemStack;

public class UniversalVersionManager
{
    public static void applyWoolColor(final ItemStack item, final DyeColor color) {
        try {
            item.setType(Material.valueOf(color.name() + "_WOOL"));
        }
        catch (final Exception ignored) {
            item.setDurability((short)color.getWoolData());
        }
    }
    
    public static Material getWoolMaterial() {
        Material woolMaterial;
        try {
            woolMaterial = Material.WOOL;
        }
        catch (final NoSuchFieldError ignored) {
            woolMaterial = Material.valueOf("LEGACY_WOOL");
        }
        return woolMaterial;
    }
    
    public static Sound getBasicNoteblockSound() {
        Sound noteblockSound;
        try {
            noteblockSound = Sound.NOTE_PIANO;
        }
        catch (final NoSuchFieldError ignored) {
            noteblockSound = Sound.valueOf("BLOCK_NOTE_BLOCK_IRON_XYLOPHONE");
        }
        return noteblockSound;
    }
}
