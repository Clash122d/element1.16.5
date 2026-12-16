// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.checks;

import org.bukkit.inventory.Inventory;
import java.util.ListIterator;
import org.bukkit.plugin.Plugin;
import main.java.me.dniym.utils.Scheduler;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.block.BlockState;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import org.bukkit.block.ShulkerBox;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.Material;
import main.java.me.dniym.enums.Msg;
import main.java.me.dniym.listeners.fListener;
import main.java.me.dniym.actions.IllegalStackAction;
import main.java.me.dniym.enums.Protections;
import main.java.me.dniym.utils.NBTStuff;
import main.java.me.dniym.IllegalStack;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.Container;

public class CheckUtils
{
    public static boolean CheckEntireContainer(final Container container) {
        boolean added = false;
        for (final ItemStack itemStack : container.getInventory()) {
            if (itemStack != null && IllegalStack.hasShulkers() && itemStack.getType().name().contains("SHULKER_BOX")) {
                int tagSize = NBTStuff.isBadShulker(itemStack);
                if (tagSize > 0 && IllegalStackAction.isCompleted(Protections.DestroyInvalidShulkers, itemStack, container.getInventory())) {
                    fListener.getLog().append(Msg.StaffBadShulkerRemoved.getValue(container.getLocation(), tagSize), Protections.DestroyInvalidShulkers);
                    itemStack.setType(Material.AIR);
                    return true;
                }
                if (itemStack.getItemMeta() instanceof BlockStateMeta) {
                    final BlockStateMeta im = (BlockStateMeta)itemStack.getItemMeta();
                    boolean remove = false;
                    if (im.getBlockState() instanceof ShulkerBox) {
                        final BlockState shulk = im.getBlockState();
                        final ShulkerBox shulker = (ShulkerBox)shulk;
                        final Inventory inv = Bukkit.createInventory((InventoryHolder)null, shulker.getInventory().getSize(), "IScontainerCheck");
                        for (final ItemStack itemStack2 : shulker.getInventory().getContents()) {
                            if (itemStack2 != null) {
                                tagSize = NBTStuff.isBadShulker(itemStack2);
                                if (tagSize > 0 && IllegalStackAction.isCompleted(Protections.DestroyInvalidShulkers, itemStack2, shulker.getInventory())) {
                                    fListener.getLog().append(Msg.StaffBadShulkerRemoved.getValue(container.getLocation(), tagSize), Protections.DestroyInvalidShulkers);
                                    itemStack2.setType(Material.AIR);
                                    remove = true;
                                }
                                if (!remove) {
                                    remove = OverstackedItemCheck.CheckContainer(itemStack2, container);
                                }
                                if (!remove) {
                                    remove = IllegalEnchantCheck.isIllegallyEnchanted(itemStack2, container);
                                }
                                if (!remove) {
                                    remove = RemoveItemTypesCheck.shouldRemove(itemStack2, container);
                                }
                                if (remove) {
                                    inv.removeItem(new ItemStack[] { itemStack2 });
                                    added = true;
                                }
                            }
                        }
                        if (added) {
                            Scheduler.runTaskLater((Plugin)IllegalStack.getPlugin(), () -> {
                                shulker.getInventory().setContents(inv.getContents());
                                im.setBlockState((BlockState)shulker);
                                itemStack.setItemMeta((ItemMeta)im);
                                return;
                            }, 4L, shulker.getLocation());
                            return true;
                        }
                    }
                }
            }
            if (OverstackedItemCheck.CheckContainer(itemStack, container)) {
                return true;
            }
            if (IllegalEnchantCheck.isIllegallyEnchanted(itemStack, container)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean CheckEntireInventory(final Inventory inv) {
        for (int i = 0; i < inv.getContents().length; ++i) {
            final ItemStack is = inv.getContents()[i];
            if (is != null) {
                if (RemoveItemTypesCheck.shouldRemove(is, inv)) {
                    return true;
                }
                if (IllegalEnchantCheck.isIllegallyEnchanted(is, inv)) {
                    return true;
                }
                if (BadAttributeCheck.hasBadAttributes(is, inv)) {
                    return true;
                }
                if (OverstackedItemCheck.CheckContainer(is, inv)) {
                    return true;
                }
            }
        }
        if (!fListener.is18() && IllegalStack.hasStorage()) {
            for (final ItemStack is2 : inv.getStorageContents()) {
                if (OverstackedItemCheck.CheckContainer(is2, inv)) {
                    return true;
                }
            }
        }
        return false;
    }
}
