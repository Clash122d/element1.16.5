// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.checks;

import java.util.Iterator;
import org.bukkit.inventory.meta.ItemMeta;
import main.java.me.dniym.utils.NBTApiStuff;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.attribute.Attribute;
import java.util.HashSet;
import org.bukkit.inventory.ItemStack;
import main.java.me.dniym.enums.Msg;
import main.java.me.dniym.listeners.fListener;
import main.java.me.dniym.utils.NBTStuff;
import org.bukkit.Material;
import main.java.me.dniym.IllegalStack;
import main.java.me.dniym.enums.Protections;
import org.bukkit.entity.Player;
import org.bukkit.inventory.CraftingInventory;

public class BadAttributeCheck
{
    public static void CheckStorageInventory(final CraftingInventory inventory, final Player player) {
        if (Protections.RemoveCustomAttributes.isEnabled(inventory) && IllegalStack.hasStorage()) {
            if (Protections.AllowBypass.isEnabled() && player.hasPermission("illegalstack.enchantbypass")) {
                return;
            }
            for (final ItemStack itemStack : inventory.getStorageContents()) {
                if (itemStack != null && itemStack.getType() != Material.AIR && NBTStuff.hasBadCustomData(itemStack)) {
                    fListener.getLog().append2(Msg.GenericItemRemoval.getValue(itemStack, Protections.RemoveCustomAttributes, player, "Crafting Inventory"));
                    inventory.removeItem(new ItemStack[] { itemStack });
                }
            }
        }
    }
    
    public static boolean hasBadAttributes(final ItemStack is, final Object obj) {
        return Protections.RemoveCustomAttributes.isEnabled(obj) && is != null && is.getType() != Material.AIR && checkForBadCustomData(is, obj);
    }
    
    public static boolean checkForBadCustomData(final ItemStack itemStack, final Object obj) {
        final ItemMeta itemMeta = itemStack.getItemMeta();
        if (IllegalStack.isHasAttribAPI()) {
            if (itemMeta.hasAttributeModifiers()) {
                final StringBuilder attribs = new StringBuilder();
                final HashSet<Attribute> toRemove = new HashSet<Attribute>();
                for (final Attribute a : itemMeta.getAttributeModifiers().keySet()) {
                    for (final AttributeModifier st : itemMeta.getAttributeModifiers(a)) {
                        attribs.append(" ").append(st.getName()).append(" value: ").append(st.getAmount());
                    }
                    toRemove.add(a);
                }
                fListener.getLog().append(Msg.CustomAttribsRemoved3.getValue(itemStack, obj, attribs), Protections.RemoveCustomAttributes);
                for (final Attribute remove : toRemove) {
                    itemMeta.removeAttributeModifier(remove);
                }
                for (final ItemFlag iFlag : itemMeta.getItemFlags()) {
                    itemMeta.removeItemFlags(new ItemFlag[] { iFlag });
                }
                itemStack.setItemMeta(itemMeta);
                return true;
            }
        }
        else {
            if (IllegalStack.isNbtAPI()) {
                return NBTApiStuff.checkForBadCustomDataLegacy(itemStack, obj);
            }
            fListener.getLog().append(Msg.StaffNoNBTAPI.getValue(Protections.RemoveCustomAttributes.name()), Protections.RemoveCustomAttributes);
        }
        return false;
    }
}
