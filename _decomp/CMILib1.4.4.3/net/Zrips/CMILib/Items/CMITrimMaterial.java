// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Items;

import org.bukkit.inventory.meta.trim.TrimMaterial;

public enum CMITrimMaterial
{
    AMETHYST, 
    COPPER, 
    DIAMOND, 
    EMERALD, 
    GOLD, 
    IRON, 
    LAPIS, 
    NETHERITE, 
    QUARTZ, 
    REDSTONE;
    
    public TrimMaterial get() {
        return getByName(this.toString());
    }
    
    public static TrimMaterial getByName(final String name) {
        final String upperCase = name.toUpperCase();
        switch (upperCase) {
            case "AMETHYST": {
                return TrimMaterial.AMETHYST;
            }
            case "COPPER": {
                return TrimMaterial.COPPER;
            }
            case "DIAMOND": {
                return TrimMaterial.DIAMOND;
            }
            case "EMERALD": {
                return TrimMaterial.EMERALD;
            }
            case "GOLD": {
                return TrimMaterial.GOLD;
            }
            case "IRON": {
                return TrimMaterial.IRON;
            }
            case "LAPIS": {
                return TrimMaterial.LAPIS;
            }
            case "NETHERITE": {
                return TrimMaterial.NETHERITE;
            }
            case "QUARTZ": {
                return TrimMaterial.QUARTZ;
            }
            case "REDSTONE": {
                return TrimMaterial.REDSTONE;
            }
            default: {
                return null;
            }
        }
    }
}
