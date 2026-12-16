// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.armorequip;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockDispenseArmorEvent;
import org.bukkit.event.Listener;

public class DispenserArmorListener implements Listener
{
    @EventHandler
    public void dispenseArmorEvent(final BlockDispenseArmorEvent event) {
        final ArmorType type = ArmorType.matchType(event.getItem());
        if (type != null && event.getTargetEntity() instanceof Player) {
            final Player p = (Player)event.getTargetEntity();
            final ArmorEquipEvent armorEquipEvent = new ArmorEquipEvent(p, ArmorEquipEvent.EquipMethod.DISPENSER, type, null, event.getItem());
            Bukkit.getServer().getPluginManager().callEvent((Event)armorEquipEvent);
            if (armorEquipEvent.isCancelled()) {
                event.setCancelled(true);
            }
        }
    }
}
