// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.extendedwand;

import org.bukkit.ChatColor;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;
import wgextender.utils.WEUtils;
import org.bukkit.Material;

public class WEWand
{
    protected static final String WAND_NAME;
    protected static Material cachedWandMaterial;
    
    protected static Material getWandMaterial() {
        final String weWandMaterialName = WEUtils.getWorldEditPlugin().getLocalConfiguration().wandItem.toUpperCase();
        if (WEWand.cachedWandMaterial == null || !WEWand.cachedWandMaterial.toString().equals(weWandMaterialName)) {
            WEWand.cachedWandMaterial = Material.getMaterial(weWandMaterialName.split(":")[1]);
        }
        return WEWand.cachedWandMaterial;
    }
    
    public static ItemStack getWand() {
        final ItemStack itemstack = new ItemStack(getWandMaterial());
        final ItemMeta meta = Bukkit.getItemFactory().getItemMeta(itemstack.getType());
        meta.setDisplayName(WEWand.WAND_NAME);
        itemstack.setItemMeta(meta);
        return itemstack;
    }
    
    public static boolean isWand(final ItemStack itemstack) {
        if (itemstack == null) {
            return false;
        }
        if (itemstack.getType() != getWandMaterial()) {
            return false;
        }
        if (!itemstack.hasItemMeta()) {
            return false;
        }
        final ItemMeta itemMeta = itemstack.getItemMeta();
        return itemMeta != null && WEWand.WAND_NAME.equals(itemMeta.getDisplayName());
    }
    
    static {
        WAND_NAME = String.valueOf(ChatColor.LIGHT_PURPLE) + "Selection wand";
    }
}
