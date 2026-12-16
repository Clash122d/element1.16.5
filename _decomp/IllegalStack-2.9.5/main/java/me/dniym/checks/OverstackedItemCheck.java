// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.checks;

import main.java.me.dniym.enums.Protections;
import main.java.me.dniym.enums.Msg;
import main.java.me.dniym.listeners.fListener;
import org.bukkit.Material;
import main.java.me.dniym.IllegalStack;
import org.bukkit.entity.Player;
import org.bukkit.block.Container;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class OverstackedItemCheck
{
    public static boolean CheckForOverstackedItems(final ItemStack itemStack, final Object obj) {
        return itemStack != null && (obj instanceof Inventory || obj instanceof Container) && CheckContainer(itemStack, obj);
    }
    
    public static boolean CheckStorageInventory(final Inventory inv, final Player player) {
        if (!IllegalStack.hasStorage()) {
            return false;
        }
        for (final ItemStack is : inv.getStorageContents()) {
            if (is != null && is.getType() != Material.AIR && CheckContainer(is, inv, true)) {
                fListener.getLog().append2(Msg.GenericItemRemoval.getValue(is, Protections.RemoveOverstackedItems, player, "Crafting Inventory"));
            }
        }
        return false;
    }
    
    public static boolean CheckContainer(final ItemStack itemStack, final Object obj) {
        return CheckContainer(itemStack, obj, false);
    }
    
    public static boolean CheckContainer(final ItemStack is, final Object obj, final Boolean silent) {
        if (is == null) {
            return false;
        }
        if (is.getAmount() <= is.getMaxStackSize()) {
            return false;
        }
        if (!Protections.IllegalStackMode.isEnabled()) {
            if (Protections.FixOverstackedItemInstead.isEnabled()) {
                if (!silent) {
                    fListener.getLog().append(Msg.IllegalStackShorten.getValue(obj, is), Protections.RemoveOverstackedItems);
                }
                is.setAmount(is.getType().getMaxStackSize());
                return true;
            }
            if (!silent) {
                fListener.getLog().append(Msg.IllegalStackItemScan.getValue(obj, is), Protections.RemoveOverstackedItems);
            }
            if (obj instanceof Inventory) {
                ((Inventory)obj).remove(is);
            }
            else {
                ((Container)obj).getInventory().remove(is);
            }
            return true;
        }
        else {
            if (Protections.AllowStack.isWhitelisted(is.getType().name(), null)) {
                return false;
            }
            if (Protections.FixOverstackedItemInstead.isEnabled()) {
                if (!silent) {
                    fListener.getLog().append2(Msg.IllegalStackShorten.getValue(obj, is));
                }
                is.setAmount(is.getType().getMaxStackSize());
                return true;
            }
            if (!silent) {
                fListener.getLog().append2(Msg.IllegalStackItemScan.getValue(obj, is));
            }
            if (obj instanceof Inventory) {
                ((Inventory)obj).remove(is);
            }
            else {
                ((Container)obj).getInventory().remove(is);
            }
            return true;
        }
    }
}
