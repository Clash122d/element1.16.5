// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.listeners;

import ru.elementcraft.elementquests.QuestProgress;
import ru.elementcraft.elementquests.config.quests.QuestConfig;
import lombok.Generated;
import org.bukkit.entity.Entity;
import ru.elementcraft.elementquests.config.quests.KillQuestConfig;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import ru.elementcraft.elementquests.CachedPlayerQuests;
import org.bukkit.entity.Player;
import ru.elementcraft.elementquests.config.quests.BlockBreakQuestConfig;
import ru.elementcraft.elementquests.config.QuestConfiguration;
import org.bukkit.event.block.BlockBreakEvent;
import ru.elementcraft.elementquests.managers.QuestsManager;
import ru.elementcraft.elementquests.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final QuestsManager questsManager;
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onPlayerBlockBreakEvent(final BlockBreakEvent e) {
        final Player player = e.getPlayer();
        final CachedPlayerQuests cachedPlayerQuests = this.questsManager.getCachedPlayerQuests(player.getUniqueId());
        for (final QuestConfiguration questConfiguration : ((Configuration)this.configurationProvider.get()).getQuests().getNpcs().values()) {
            cachedPlayerQuests.applyQuestData((questConfig, questProgress) -> {
                if (questConfig instanceof final BlockBreakQuestConfig blockBreakQuestConfig) {
                    blockBreakQuestConfig.increment(questProgress, e.getBlock().getType());
                }
            }, questConfiguration);
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onEntityDamageByEntityEvent(final EntityDamageByEntityEvent e) {
        LivingEntity victim = null;
        final Entity entity = e.getEntity();
        if (entity instanceof final LivingEntity livingEntity2) {
            final LivingEntity livingEntity = victim = livingEntity2;
        }
        if (victim == null) {
            return;
        }
        if (victim.isDead()) {
            return;
        }
        if (victim.hasMetadata("NPC")) {
            return;
        }
        Player damager = null;
        if (e.getDamager() instanceof final Player player3) {
            damager = player3;
        }
        else {
            final Entity damager2 = e.getDamager();
            if (damager2 instanceof final AreaEffectCloud afc) {
                if (afc.getSource() instanceof final Player player) {
                    damager = player;
                }
            }
            else {
                final Entity damager3 = e.getDamager();
                if (damager3 instanceof final Projectile proj) {
                    if (proj.getShooter() instanceof final Player player2) {
                        damager = player2;
                    }
                }
            }
        }
        if (damager == null) {
            return;
        }
        if (!damager.isOnline()) {
            return;
        }
        if (damager.hasMetadata("NPC")) {
            return;
        }
        if (damager.isDead()) {
            return;
        }
        if (victim == damager) {
            return;
        }
        if (e.getFinalDamage() <= 0.0) {
            return;
        }
        if (e.getFinalDamage() < victim.getHealth()) {
            return;
        }
        final CachedPlayerQuests cachedPlayerQuests = this.questsManager.getCachedPlayerQuests(damager.getUniqueId());
        final LivingEntity fVictim = victim;
        for (final QuestConfiguration questConfiguration : ((Configuration)this.configurationProvider.get()).getQuests().getNpcs().values()) {
            cachedPlayerQuests.applyQuestData((questConfig, questProgress) -> {
                if (questConfig instanceof final KillQuestConfig killQuestConfig) {
                    killQuestConfig.increment(questProgress, fVictim);
                }
            }, questConfiguration);
        }
    }
    
    @Generated
    public PlayerListener(final ConfigurationProvider<Configuration> configurationProvider, final QuestsManager questsManager) {
        this.configurationProvider = configurationProvider;
        this.questsManager = questsManager;
    }
}
