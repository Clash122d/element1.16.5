// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.listeners;

import lombok.Generated;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.BendingPlayer;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerAbilityWinterEntity;
import ru.elementcraft.elementwinterkeeper.abilities.WinterKeeperAbility;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;
import java.util.concurrent.ForkJoinPool;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerWinterKeeperCompleteEntity;
import ru.elementcraft.elementwinterkeeper.events.PlayerWinterKeeperCompleteEvent;
import ru.elementcraft.elementmetrics.managers.MetricsManager;
import ru.elementcraft.elementmetrics.common.repository.MetricsRepository;
import ru.elementcraft.elementmetrics.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.event.Listener;

public class ElementWinterKeeperListener implements Listener
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final MetricsRepository metricsRepository;
    private final MetricsManager metricsManager;
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerWinterKeeperCompleteEvent(final PlayerWinterKeeperCompleteEvent e) {
        final Player player = e.getPlayer();
        final int questId = e.getQuestId();
        final int questSubId = e.getQuestSubId();
        final PlayerWinterKeeperCompleteEntity playerWinterKeeperCompleteEntity = new PlayerWinterKeeperCompleteEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), questId, questSubId, System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerWinterKeeperCompleteEntity));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onAbilityStartEvent(final AbilityStartEvent e) {
        final BendingPlayer bendingPlayer = e.getBendingPlayer();
        if (bendingPlayer == null) {
            return;
        }
        final Player player = bendingPlayer.getPlayer();
        if (player == null) {
            return;
        }
        final Ability ability = e.getAbility();
        if (ability == null) {
            return;
        }
        if (bendingPlayer.getElements().isEmpty()) {
            return;
        }
        if (ability instanceof PassiveAbility) {
            return;
        }
        if (((Configuration)this.configurationProvider.get()).getStatistics().getIgnoredAbilities().contains(ability.getName())) {
            return;
        }
        if (!(ability instanceof WinterKeeperAbility)) {
            return;
        }
        final PlayerAbilityWinterEntity playerAbilityWinterEntity = new PlayerAbilityWinterEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), ability.getName(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerAbilityWinterEntity));
    }
    
    @Generated
    public ElementWinterKeeperListener(final ConfigurationProvider<Configuration> configurationProvider, final MetricsRepository metricsRepository, final MetricsManager metricsManager) {
        this.configurationProvider = configurationProvider;
        this.metricsRepository = metricsRepository;
        this.metricsManager = metricsManager;
    }
}
