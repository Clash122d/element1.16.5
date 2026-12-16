// 
// Decompiled by Procyon v0.6.0
// 

package ru.cyanoriss.leetrecipes;

import java.util.Base64;
import org.bukkit.inventory.ItemStack;

public class Items
{
    public static String itemStackToString(final ItemStack item) {
        return Base64.getEncoder().encodeToString(item.serializeAsBytes());
    }
    
    public static ItemStack stringToItemStack(final String data) {
        final byte[] byteArray = Base64.getDecoder().decode(data);
        return ItemStack.deserializeBytes(byteArray);
    }
}
