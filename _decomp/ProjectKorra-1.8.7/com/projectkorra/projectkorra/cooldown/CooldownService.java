// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.cooldown;

import com.projectkorra.projectkorra.event.AbilityCooldownModelEvent;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import ru.cwcode.cwutils.protocol.Packet;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.config.GeneralConfig;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.ProjectKorra;

public class CooldownService
{
    private final ProjectKorra projectKorra;
    
    public CooldownService(final ProjectKorra projectKorra) {
        this.projectKorra = projectKorra;
        Bukkit.getPluginManager().registerEvents((Listener)new CooldownListener(), (Plugin)projectKorra);
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)projectKorra, this::handleCooldowns);
    }
    
    private void handleCooldowns() {
        final boolean isEnabled = GeneralConfig.getInstance().isCooldownSystemIsEnabled();
        if (!isEnabled) {
            return;
        }
        for (final Player player : Bukkit.getOnlinePlayers()) {
            final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player);
            if (bendingPlayer == null) {
                continue;
            }
            for (int index = 0; index < 36; ++index) {
                final int slot = index;
                final ItemStack item = player.getInventory().getItem(slot);
                if (item != null) {
                    if (!item.getType().isAir()) {
                        GeneralMethods.getAbilityFromItem(item).ifPresent(ability -> {
                            final long cooldown = bendingPlayer.getCooldownInSeconds(ability);
                            if (cooldown < 0L) {
                                return;
                            }
                            else if (cooldown == 0L) {
                                Packet.setSlot(player, slot, item, -2);
                                return;
                            }
                            else {
                                final ItemStack updatedItem = item.clone();
                                final int customModelData = this.getCooldownCustomModelData(player, ability);
                                final int amount = (int)Math.min(cooldown, 120L);
                                final ItemMeta meta = updatedItem.getItemMeta();
                                meta.setCustomModelData(Integer.valueOf(customModelData));
                                updatedItem.setItemMeta(meta);
                                updatedItem.setAmount(amount);
                                Packet.setSlot(player, slot, updatedItem, -2);
                                return;
                            }
                        });
                    }
                }
            }
        }
        Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)this.projectKorra, this::handleCooldowns, 1L);
    }
    
    public int getCooldownCustomModelData(final Player player, final CoreAbility ability) {
        final AbilityCooldownModelEvent event = new AbilityCooldownModelEvent(player, ability);
        event.callEvent();
        return event.getModel();
    }
}
