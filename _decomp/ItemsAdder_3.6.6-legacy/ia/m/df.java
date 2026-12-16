// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dF extends ei
{
    public final int sc;
    
    public dF(final int sc) {
        this.sc = sc;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            return ep.gu();
        }
        if (MinecraftVersion.getVersion().getVersionId() < MinecraftVersion.MC1_16_R1.getVersionId() || !rm.aH(itemStack)) {
            ItemStack clone = null;
            if (itemStack.getAmount() > 1) {
                clone = itemStack.clone();
                rm.av(clone);
                itemStack.setAmount(1);
            }
            if (eL.x(itemStack) - this.sc <= 0) {
                rm.av(itemStack);
                return ep.gv();
            }
            eL.b(itemStack, this.sc);
            if (clone != null) {
                rm.d(player, clone);
            }
            eL.y(itemStack);
        }
        else {
            ItemStack clone2 = null;
            ItemStack itemStack2 = null;
            if (itemStack.isSimilar(player.getInventory().getItemInMainHand())) {
                itemStack2 = player.getInventory().getItemInMainHand();
            }
            else if (itemStack.isSimilar(player.getInventory().getItemInOffHand())) {
                itemStack2 = player.getInventory().getItemInOffHand();
            }
            final ItemStack clone3 = itemStack2.clone();
            if (clone3.getAmount() > 1) {
                clone2 = clone3.clone();
                rm.av(clone2);
                clone3.setAmount(1);
            }
            if (eL.x(clone3) - this.sc <= 0) {
                rm.av(clone3);
                return ep.gv();
            }
            eL.b(clone3, this.sc);
            if (clone2 != null && clone2.getAmount() > 0) {
                rA.b(() -> rm.d(player2, itemStack3), 2L);
            }
            eL.y(clone3);
            rA.b(() -> {
                if (b) {
                    player3.getInventory().setItemInOffHand(itemStack4);
                }
                else {
                    player3.getInventory().setItemInMainHand(itemStack4);
                }
                return;
            }, 1L);
        }
        return ep.gv();
    }
    
    @Override
    public ep b(final PlayerItemConsumeEvent playerItemConsumeEvent, final eL el, final ItemStack itemStack) {
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            return ep.gu();
        }
        EquipmentSlot equipmentSlot = null;
        final PlayerInventory inventory = playerItemConsumeEvent.getPlayer().getInventory();
        if (eL.c(itemStack, inventory.getItemInMainHand())) {
            equipmentSlot = EquipmentSlot.HAND;
        }
        else if (eL.c(itemStack, inventory.getItemInOffHand())) {
            equipmentSlot = EquipmentSlot.OFF_HAND;
        }
        if (equipmentSlot == null) {
            return ep.gu();
        }
        if (eL.x(itemStack) - this.sc > 0) {
            eL.b(itemStack, this.sc);
            playerItemConsumeEvent.setCancelled(true);
        }
        else {
            eL.v(itemStack);
            if (rm.av(itemStack) > 0) {
                playerItemConsumeEvent.setCancelled(true);
            }
        }
        eL.y(itemStack);
        playerItemConsumeEvent.getPlayer().getInventory().setItem(equipmentSlot, itemStack);
        return ep.gv();
    }
}
