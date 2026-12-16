// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.enchants;

import ia.m.eL;
import net.advancedplugins.ae.api.AEAPI;
import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.inventory.ItemStack;

public class AeWrapper
{
    public static String applyEnchant(final ItemStack itemStack, final String s, final int n) {
        try {
            final NItem nItem = new NItem(itemStack);
            nItem.merge(AEAPI.applyEnchant(s, n, itemStack));
            nItem.save();
        }
        catch (final Exception ex) {
            return ex.getMessage();
        }
        return null;
    }
    
    public static String applyEnchant(final eL el, final String s, final int n) {
        try {
            el.gE().merge(AEAPI.applyEnchant(s, n, (ItemStack)el));
            el.gP();
        }
        catch (final Exception ex) {
            return ex.getMessage();
        }
        return null;
    }
    
    public static boolean isCustomEnchant(final String s) {
        return AEAPI.isAnEnchantment(s);
    }
}
