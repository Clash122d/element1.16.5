// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.entity.Player;
import ru.cwcode.cwutils.player.PlayerUtils;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import java.lang.ref.WeakReference;
import ru.cwcode.tkach.customenchantments.config.Properties;
import org.bukkit.event.entity.PlayerDeathEvent;

public class ExperienceEaterPlayerKillHandler extends EventHandler<PlayerDeathEvent>
{
    private static Properties properties;
    WeakReference<PlayerDeathEvent> lastHandled;
    
    public ExperienceEaterPlayerKillHandler() {
        super(PlayerDeathEvent.class, EventPriority.HIGHEST);
        this.lastHandled = null;
        this.filterScope("player_death_event_killer_inventory");
    }
    
    @Override
    public void handleEvent(final PlayerDeathEvent event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        if (this.lastHandled != null && this.lastHandled.get() == event) {
            return;
        }
        this.lastHandled = new WeakReference<PlayerDeathEvent>(event);
        final Player killer = event.getEntity().getKiller();
        if (killer == null) {
            return;
        }
        final int playerExp = PlayerUtils.getPlayerExp(event.getEntity());
        PlayerUtils.changePlayerExp(killer, (int)(playerExp * ExperienceEaterPlayerKillHandler.properties.getExperienceEaterExperienceMultiplier()));
    }
}
