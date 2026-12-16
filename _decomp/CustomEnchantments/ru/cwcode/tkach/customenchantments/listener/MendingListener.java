// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.player.PlayerItemMendEvent;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class MendingListener implements Listener
{
    @EventHandler
    void onMending(final PlayerItemMendEvent event) {
        final int mendingLevel = event.getItem().getItemMeta().getEnchantLevel(Enchantment.MENDING);
        event.setRepairAmount(event.getRepairAmount() * mendingLevel);
    }
}
