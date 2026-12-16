// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.managers;

import lombok.Generated;
import java.util.HashMap;
import ru.elementcraft.elementtasks.repository.entity.TasksEntity;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.java.JavaComponentReplacer;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import ru.elementcraft.elementtasks.events.TaskCompleteEvent;
import ru.elementcraft.elementtasks.config.TaskConfiguration;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import java.util.Iterator;
import ru.elementcraft.elementtasks.model.TaskType;
import org.bukkit.Location;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import ru.elementcraft.elementtasks.model.PlayerDistance;
import java.util.UUID;
import java.util.Map;
import ru.elementcraft.elementtasks.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementtasks.repository.TasksRepository;
import ru.elementcraft.elementtasks.ElementTasks;

public class TasksManager
{
    private final ElementTasks elementTasks;
    private final TasksRepository tasksRepository;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final Map<UUID, PlayerDistance> players;
    private BukkitTask distanceTask;
    private BukkitTask playTask;
    
    public void load() {
        if (this.distanceTask == null) {
            this.distanceTask = new BukkitRunnable() {
                public void run() {
                    for (final PlayerDistance playerDistance : TasksManager.this.players.values()) {
                        final Player player = playerDistance.getPlayer();
                        if (player.isFlying()) {
                            playerDistance.setPrevLocation(null);
                        }
                        else {
                            final Location currentLocation = player.getLocation();
                            Location prevLocation = playerDistance.getPrevLocation();
                            if (prevLocation == null) {
                                prevLocation = currentLocation;
                            }
                            if (prevLocation.getWorld() != currentLocation.getWorld()) {
                                playerDistance.setPrevLocation(null);
                            }
                            else {
                                final int distance = (int)prevLocation.distance(currentLocation);
                                if (distance > 0) {
                                    TasksManager.this.increaseTaskProgress(TaskType.DISTANCE, distance, player);
                                }
                                playerDistance.setPrevLocation(currentLocation);
                            }
                        }
                    }
                }
            }.runTaskTimer((Plugin)this.elementTasks, 5L, 5L);
        }
        if (this.playTask == null) {
            this.playTask = new BukkitRunnable() {
                public void run() {
                    for (final PlayerDistance playerDistance : TasksManager.this.players.values()) {
                        TasksManager.this.increaseTaskProgress(TaskType.PLAY_TIME, 1, playerDistance.getPlayer());
                    }
                }
            }.runTaskTimer((Plugin)this.elementTasks, 20L, 20L);
        }
    }
    
    public void unload() {
        if (this.distanceTask != null) {
            this.distanceTask.cancel();
            this.distanceTask = null;
        }
        if (this.playTask != null) {
            this.playTask.cancel();
            this.playTask = null;
        }
    }
    
    public void addPlayer(final Player player) {
        this.players.put(player.getUniqueId(), new PlayerDistance(player.getUniqueId(), player));
    }
    
    public void removePlayer(final Player player) {
        this.players.remove(player.getUniqueId());
    }
    
    public void resetPlayerDistance(final Player player) {
        final PlayerDistance playerDistance = this.players.get(player.getUniqueId());
        if (playerDistance == null) {
            return;
        }
        playerDistance.setPrevLocation(null);
    }
    
    public void increaseTaskProgress(final TaskType taskType, final int value, final Player player) {
        final TasksEntity tasksEntity = this.tasksRepository.getCachedTaskEntity(player.getUniqueId());
        if (tasksEntity == null) {
            return;
        }
        final TaskConfiguration taskConfiguration = ((Configuration)this.configurationProvider.get()).getTasks().getTasks().get(taskType);
        if (taskConfiguration == null) {
            return;
        }
        if (tasksEntity.isCompleted(taskType, taskConfiguration)) {
            return;
        }
        tasksEntity.addTaskProgress(taskType, value);
        if (tasksEntity.isCompleted(taskType, taskConfiguration)) {
            final TaskCompleteEvent taskCompleteEvent = new TaskCompleteEvent(player, taskType, false);
            Bukkit.getPluginManager().callEvent((Event)taskCompleteEvent);
            if (taskCompleteEvent.isCancelled()) {
                return;
            }
            player.sendMessage(new JavaComponentReplacer(((Configuration)this.configurationProvider.get()).getMessages().getTaskComplete()).replace("{TASK}", (ComponentLike)taskConfiguration.getDisplayName()).get());
        }
    }
    
    @Generated
    public TasksManager(final ElementTasks elementTasks, final TasksRepository tasksRepository, final ConfigurationProvider<Configuration> configurationProvider) {
        this.players = new HashMap<UUID, PlayerDistance>();
        this.distanceTask = null;
        this.playTask = null;
        this.elementTasks = elementTasks;
        this.tasksRepository = tasksRepository;
        this.configurationProvider = configurationProvider;
    }
}
