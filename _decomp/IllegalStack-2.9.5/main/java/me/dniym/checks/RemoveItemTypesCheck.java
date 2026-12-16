// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.checks;

import org.bukkit.enchantments.Enchantment;
import main.java.me.dniym.enums.Msg;
import main.java.me.dniym.listeners.fListener;
import main.java.me.dniym.enums.Protections;
import org.bukkit.Material;
import org.bukkit.block.Container;
import main.java.me.dniym.IllegalStack;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class RemoveItemTypesCheck
{
    public static boolean CheckForIllegalTypes(final ItemStack itemStack, final Object obj) {
        if (itemStack != null && (obj instanceof Inventory || (IllegalStack.hasContainers() && obj instanceof Container)) && shouldRemove(itemStack, obj)) {
            if (obj instanceof Inventory) {
                ((Inventory)obj).remove(itemStack);
            }
            else {
                ((Container)obj).getInventory().remove(itemStack);
            }
        }
        return false;
    }
    
    public static boolean shouldRemove(final Material type) {
        return Protections.RemoveItemTypes.isWhitelisted(type);
    }
    
    public static boolean shouldRemove(final ItemStack itemStack, final Object obj) {
        if (!Protections.RemoveItemTypes.isWhitelisted(itemStack)) {
            return false;
        }
        if (obj != null && Protections.RemoveItemTypes.notifyOnly()) {
            fListener.getLog().notify(Protections.RemoveItemTypes, " Triggered by: a container with item: " + itemStack.getType().name());
            return false;
        }
        if (obj != null) {
            fListener.getLog().append2(Msg.ItemTypeRemoved.getValue(obj, itemStack, null));
        }
        return true;
    }
}
