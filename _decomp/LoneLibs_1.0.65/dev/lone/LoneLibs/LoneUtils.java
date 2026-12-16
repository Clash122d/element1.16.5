// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs;

import org.bukkit.Material;
import lonelibs.org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.ItemStack;

public class LoneUtils
{
    public static boolean isNumeric(final String str) {
        if (str == null) {
            return false;
        }
        for (int length = str.length(), i = 0; i < length; ++i) {
            if (!Character.isDigit(str.charAt(i)) && str.charAt(i) != '.') {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isAir(@Nullable final ItemStack item) {
        return item == null || item.getType() == Material.AIR;
    }
    
    public static int count(final ItemStack[] contents) {
        int count = 0;
        for (final ItemStack content : contents) {
            if (!isAir(content)) {
                ++count;
            }
        }
        return count;
    }
}
