// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.listeners;

import lombok.Generated;
import me.realized.duels.api.event.match.MatchEndEvent;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.BendingPlayer;
import ru.elementcraft.elementtasks.model.TaskType;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import ru.elementcraft.elementtasks.repository.entity.TasksEntity;
import org.bukkit.entity.Player;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.event.player.PlayerJoinEvent;
import ru.elementcraft.elementtasks.managers.TasksManager;
import ru.elementcraft.elementtasks.repository.TasksRepository;
import ru.elementcraft.elementtasks.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final TasksRepository tasksRepository;
    private final TasksManager tasksManager;
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerJoinEvent(final PlayerJoinEvent e) {
        final Player player = e.getPlayer();
        this.tasksManager.addPlayer(player);
        final TasksEntity tasksEntity = this.tasksRepository.getCachedTaskEntity(player.getUniqueId());
        if (tasksEntity != null) {
            return;
        }
        ForkJoinPool.commonPool().execute(() -> {
            final TasksEntity newTaskEntity = this.tasksRepository.getByUUID(player.getUniqueId());
            this.tasksRepository.save(newTaskEntity);
        });
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerQuitEvent(final PlayerQuitEvent e) {
        final Player player = e.getPlayer();
        this.tasksManager.removePlayer(player);
        final TasksEntity tasksEntity = this.tasksRepository.getCachedTaskEntity(player.getUniqueId());
        if (tasksEntity == null) {
            return;
        }
        ForkJoinPool.commonPool().execute(() -> this.tasksRepository.save(tasksEntity));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerTeleportEvent(final PlayerTeleportEvent e) {
        final Player player = e.getPlayer();
        this.tasksManager.resetPlayerDistance(player);
    }
    
    @EventHandler(ignoreCancelled = true)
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
        if (ability instanceof PassiveAbility) {
            return;
        }
        if (((Configuration)this.configurationProvider.get()).getIgnoredAbilities().contains(ability.getName())) {
            return;
        }
        this.tasksManager.increaseTaskProgress(TaskType.MAGIC_USE, 1, player);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onMatchEndEvent(final MatchEndEvent e) {
        final Player player = e.getWinnerPlayer();
        if (player == null) {
            return;
        }
        this.tasksManager.increaseTaskProgress(TaskType.DUELS_WIN, 1, player);
    }
    
    @Generated
    public PlayerListener(final ConfigurationProvider<Configuration> configurationProvider, final TasksRepository tasksRepository, final TasksManager tasksManager) {
        this.configurationProvider = configurationProvider;
        this.tasksRepository = tasksRepository;
        this.tasksManager = tasksManager;
    }
}
