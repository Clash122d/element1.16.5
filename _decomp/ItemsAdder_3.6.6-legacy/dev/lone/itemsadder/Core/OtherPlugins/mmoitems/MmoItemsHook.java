// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.mmoitems;

import org.bukkit.Color;
import lonelibs.net.kyori.adventure.text.Component;
import ia.m.ru;
import ia.m.G;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import ia.m.rm;
import net.Indyuce.mmoitems.MMOItems;
import ia.m.eL;
import dev.lone.itemsadder.Main;
import org.bukkit.inventory.ItemStack;

public class MmoItemsHook
{
    public static void injectMmoItem(final ItemStack itemStack) {
        if (!Main.Ai) {
            return;
        }
        if (!eL.isCustomItem(itemStack)) {
            return;
        }
        final String typeName = MMOItems.getTypeName(itemStack);
        if (typeName == null) {
            return;
        }
        final String id = MMOItems.getID(itemStack);
        if (id == null) {
            return;
        }
        final String upperCase = typeName.toUpperCase();
        final String upperCase2 = id.toUpperCase();
        final Component am = rm.am(itemStack);
        try {
            final int a = rm.A(itemStack);
            Color color = null;
            if (itemStack.getItemMeta() instanceof LeatherArmorMeta) {
                color = ((LeatherArmorMeta)itemStack.getItemMeta()).getColor();
            }
            rm.h(itemStack, MMOItems.plugin.getItem(MMOItems.plugin.getTypes().get(upperCase), upperCase2));
            rm.n(itemStack, a);
            if (color != null) {
                final LeatherArmorMeta itemMeta = (LeatherArmorMeta)itemStack.getItemMeta();
                itemMeta.setColor(color);
                itemStack.setItemMeta((ItemMeta)itemMeta);
            }
        }
        catch (final Exception ex) {
            try {
                final eL c = G.k().c(itemStack);
                ru.dU("Error loading MMOItems integration for item " + c.getNamespacedID() + ". Please check if the MMOItem of type '" + upperCase + "' and id '" + upperCase2 + "' exists in MMOItems plugin. File: " + c.gQ().oV());
            }
            catch (final Exception ex2) {
                ex2.printStackTrace();
            }
        }
        rm.a(itemStack, am);
        eL.C(itemStack);
    }
    
    public static void injectMmoItem(final eL el, String upperCase, String upperCase2, final boolean b) {
        if (Main.Ai && upperCase != null && upperCase2 != null) {
            final String displayName = el.getDisplayName();
            upperCase = upperCase.toUpperCase();
            upperCase2 = upperCase2.toUpperCase();
            try {
                el.p(MMOItems.plugin.getItem(MMOItems.plugin.getTypes().get(upperCase), upperCase2));
                if (!b) {
                    el.ba(displayName);
                }
            }
            catch (final NullPointerException ex) {
                ru.dU("Error loading MMOItems integration for item " + el.getNamespacedID() + ". Please check if the MMOItem of type '" + upperCase + "' and id '" + upperCase2 + "' exists in MMOItems plugin. File: " + el.gQ().oV());
            }
            catch (final Throwable t) {
                ru.dU("Error loading MMOItems integration for item " + el.getNamespacedID() + ". Please check if MMOItem is up to date and running. File: " + el.gQ().oV());
            }
        }
    }
}
