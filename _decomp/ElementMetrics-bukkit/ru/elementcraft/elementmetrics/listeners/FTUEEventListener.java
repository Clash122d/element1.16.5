// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.listeners;

import ru.elementcraft.elementmetrics.common.metrics.ftue.FTUEEvents;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import net.essentialsx.api.v2.events.HomeModifyEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import com.projectkorra.projectkorra.event.AbilityBookOpenEvent;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.World;
import com.projectkorra.projectkorra.config.GeneralConfig;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import ru.cwcode.soul_krt.elementcraft.elementtraining.event.TrainingLevelCloseEvent;
import ru.cwcode.soul_krt.elementcraft.elementtraining.ElementTrainingAPI;
import ru.cwcode.soul_krt.elementcraft.elementtraining.event.TrainingLevelNextEvent;
import ru.cwcode.soul_krt.elementcraft.elementtraining.event.TrainingLevelCompleteEvent;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import ru.cwcode.soul_krt.elementcraft.elementtraining.event.TrainingLevelStartEvent;
import org.bukkit.event.player.PlayerResourcePackStatusEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import java.util.Iterator;
import java.util.UUID;
import ru.elementcraft.elementmetrics.common.metrics.ftue.FTUEEventManager;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementmetrics.ElementMetrics;
import org.bukkit.Bukkit;
import java.util.HashMap;
import ru.elementcraft.elementmetrics.common.repository.MetricsRepository;
import ru.elementcraft.elementmetrics.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import java.util.Map;
import java.util.Set;
import org.bukkit.event.Listener;

public class FTUEEventListener implements Listener
{
    private static final Set<Integer> STATISTIC_MINUTES;
    private static final Set<Integer> STATISTIC_BLOCKS;
    private final Map<String, Integer> playedMinutes;
    private final Map<String, Integer> walkedBlocks;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final MetricsRepository metricsRepository;
    
    public FTUEEventListener(final ConfigurationProvider<Configuration> configurationProvider, final MetricsRepository metricsRepository) {
        this.playedMinutes = new HashMap<String, Integer>();
        this.walkedBlocks = new HashMap<String, Integer>();
        this.configurationProvider = configurationProvider;
        this.metricsRepository = metricsRepository;
        Bukkit.getScheduler().runTaskTimer((Plugin)ElementMetrics.getInstance(), this::everyMinute, 1200L, 1200L);
    }
    
    private void everyMinute() {
        Bukkit.getOnlinePlayers().forEach(player -> {
            final String playerName = player.getName();
            final UUID uuid = player.getUniqueId();
            final int playedMinutes = this.playedMinutes.getOrDefault(playerName, 0) + 1;
            this.playedMinutes.put(playerName, playedMinutes);
            FTUEEventListener.STATISTIC_MINUTES.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final int minutes = iterator.next();
                if (playedMinutes >= minutes) {
                    final String eventName = "PLAY_%s_MIN".formatted(minutes);
                    FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
                }
            }
        });
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void onPlayerJoinEvent(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        FTUEEventManager.load(this.metricsRepository, playerName, uuid).thenAccept(events -> {
            int playedMinutes = 0;
            FTUEEventListener.STATISTIC_MINUTES.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final int minutes = iterator.next();
                if (playedMinutes >= minutes) {
                    continue;
                }
                else if (!events.isPassed("PLAY_%s_MIN".formatted(minutes))) {
                    continue;
                }
                else {
                    playedMinutes = minutes;
                }
            }
            this.playedMinutes.put(playerName, playedMinutes);
            int walkedBlocks = 0;
            FTUEEventListener.STATISTIC_BLOCKS.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final int blocks = iterator2.next();
                if (walkedBlocks >= blocks) {
                    continue;
                }
                else if (!events.isPassed("RUN_%s_BLOCKS_IN_GAME".formatted(blocks))) {
                    continue;
                }
                else {
                    walkedBlocks = blocks;
                }
            }
            this.walkedBlocks.put(playerName, walkedBlocks);
        });
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void onPlayerQuitEvent(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        final String playerName = player.getName();
        FTUEEventManager.remove(playerName);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onPlayerResourcePackStatus(final PlayerResourcePackStatusEvent event) {
        final PlayerResourcePackStatusEvent.Status status = event.getStatus();
        final String eventName = switch (status) {
            case ACCEPTED -> "RESOURCEPACK_ACCEPTED";
            case SUCCESSFULLY_LOADED -> "RESOURCEPACK_LOADED";
            default -> "";
        };
        if (eventName.isEmpty()) {
            return;
        }
        final Player player = event.getPlayer();
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler
    void onTrainingLevelStart(final TrainingLevelStartEvent event) {
        final Player player = event.getPlayer();
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final LevelRunner levelRunner = event.getLevelRunner();
        final int levelNumber = levelRunner.getLevel().getLevelNumber();
        final String eventName = "TRAINING_STARTED_LEVEL%s".formatted(levelNumber);
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler
    void onTrainingLevelComplete(final TrainingLevelCompleteEvent event) {
        final Player player = event.getPlayer();
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final LevelRunner levelRunner = event.getLevelRunner();
        final int levelNumber = levelRunner.getLevel().getLevelNumber();
        final String eventName = "TRAINING_COMPLETE_LEVEL%s".formatted(levelNumber);
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler
    void onTrainingLevelNext(final TrainingLevelNextEvent event) {
        final Player player = event.getPlayer();
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final int levelNumber = ElementTrainingAPI.getLevelDataService().getMaxPassedLevelCached(player);
        final String eventName = "TRAINING_NEXT_LEVEL%s".formatted(levelNumber);
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler
    void onTrainingLevelClose(final TrainingLevelCloseEvent event) {
        final Player player = event.getPlayer();
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final int levelNumber = ElementTrainingAPI.getLevelDataService().getMaxPassedLevelCached(player);
        final String eventName = "TRAINING_CLOSE_LEVEL%s".formatted(levelNumber);
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler
    void onPlayerChangedWorld(final PlayerChangedWorldEvent event) {
        final Player player = event.getPlayer();
        final World world = player.getWorld();
        if (!GeneralConfig.getInstance().isGameWorld(world)) {
            return;
        }
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final String eventName = "START_GAME";
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onPlayerMove(final PlayerMoveEvent event) {
        final Player player = event.getPlayer();
        final World world = player.getWorld();
        if (!GeneralConfig.getInstance().isGameWorld(world)) {
            return;
        }
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final Location from = event.getFrom();
        final Location to = event.getTo();
        final boolean isMoved = Math.abs(from.getBlockY() - to.getBlockY()) == 0 && (Math.abs(from.getBlockX() - to.getBlockX()) == 1 || Math.abs(from.getBlockZ() - to.getBlockZ()) == 1);
        if (!isMoved) {
            return;
        }
        final int walkedBlocks = this.walkedBlocks.getOrDefault(playerName, 0) + 1;
        this.walkedBlocks.put(playerName, walkedBlocks);
        for (final int blocks : FTUEEventListener.STATISTIC_BLOCKS) {
            if (walkedBlocks >= blocks) {
                final String eventName = "RUN_%s_BLOCKS_IN_GAME".formatted(blocks);
                FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onOpenAbilityBookAfterTraining(final AbilityBookOpenEvent event) {
        final Player player = event.getPlayer();
        final World world = player.getWorld();
        if (ElementTrainingAPI.getLevelArenaService().hasWorldSession(world)) {
            return;
        }
        if (ElementTrainingAPI.getLevelDataService().getMaxPassedLevelCached(player) < 1) {
            return;
        }
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final String eventName = "OPEN_ABILITY_BOOK_AFTER_TRAINING";
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onUseAbilityAfterTraining(final AbilityStartEvent event) {
        final BendingPlayer bendingPlayer = event.getBendingPlayer();
        if (bendingPlayer == null) {
            return;
        }
        final Player player = bendingPlayer.getPlayer();
        if (player == null) {
            return;
        }
        final Ability ability = event.getAbility();
        if (ability == null) {
            return;
        }
        if (ability instanceof PassiveAbility) {
            return;
        }
        final boolean isIgnoredAbility = ((Configuration)this.configurationProvider.get()).getStatistics().getIgnoredAbilities().contains(ability.getName());
        if (isIgnoredAbility) {
            return;
        }
        final World world = player.getWorld();
        if (ElementTrainingAPI.getLevelArenaService().hasWorldSession(world)) {
            return;
        }
        if (ElementTrainingAPI.getLevelDataService().getMaxPassedLevelCached(player) < 1) {
            return;
        }
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final String eventName = "USE_ABILITY_AFTER_TRAINING";
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onBlockPlaceAfterTraining(final BlockPlaceEvent event) {
        final Player player = event.getPlayer();
        final World world = player.getWorld();
        if (ElementTrainingAPI.getLevelArenaService().hasWorldSession(world)) {
            return;
        }
        if (ElementTrainingAPI.getLevelDataService().getMaxPassedLevelCached(player) < 1) {
            return;
        }
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final String eventName = "PLACE_BLOCK_AFTER_TRAINING";
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onBlockBreakAfterTraining(final BlockBreakEvent event) {
        final Player player = event.getPlayer();
        final World world = player.getWorld();
        if (ElementTrainingAPI.getLevelArenaService().hasWorldSession(world)) {
            return;
        }
        if (ElementTrainingAPI.getLevelDataService().getMaxPassedLevelCached(player) < 1) {
            return;
        }
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final String eventName = "BREAK_BLOCK_AFTER_TRAINING";
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onCraftItemAfterTraining(final CraftItemEvent event) {
        final HumanEntity whoClicked = event.getWhoClicked();
        if (!(whoClicked instanceof Player)) {
            return;
        }
        final Player player = (Player)whoClicked;
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final World world = player.getWorld();
        if (ElementTrainingAPI.getLevelArenaService().hasWorldSession(world)) {
            return;
        }
        if (ElementTrainingAPI.getLevelDataService().getMaxPassedLevelCached(player) < 1) {
            return;
        }
        final String eventName = "CRAFT_AFTER_TRAINING";
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onEntityDeathByPlayerAfterTraining(final EntityDeathEvent event) {
        final LivingEntity entity = event.getEntity();
        final Player player = entity.getKiller();
        if (player == null) {
            return;
        }
        final World world = player.getWorld();
        if (ElementTrainingAPI.getLevelArenaService().hasWorldSession(world)) {
            return;
        }
        if (ElementTrainingAPI.getLevelDataService().getMaxPassedLevelCached(player) < 1) {
            return;
        }
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final String eventName = "KILL_MOB_AFTER_TRAINING";
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onPlayerDeathByPlayerAfterTraining(final PlayerDeathEvent event) {
        final Player deathPlayer = event.getEntity();
        final Player player = deathPlayer.getKiller();
        if (player == null) {
            return;
        }
        final World world = player.getWorld();
        if (ElementTrainingAPI.getLevelArenaService().hasWorldSession(world)) {
            return;
        }
        if (ElementTrainingAPI.getLevelDataService().getMaxPassedLevelCached(player) < 1) {
            return;
        }
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final String eventName = "KILL_PLAYER_AFTER_TRAINING";
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onPlayerDeathAfterTraining(final PlayerDeathEvent event) {
        final Player player = event.getEntity();
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final World world = player.getWorld();
        if (ElementTrainingAPI.getLevelArenaService().hasWorldSession(world)) {
            return;
        }
        if (ElementTrainingAPI.getLevelDataService().getMaxPassedLevelCached(player) < 1) {
            return;
        }
        final String eventName = "DEATH_AFTER_TRAINING";
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void onCreateHomeAfterTraining(final HomeModifyEvent event) {
        if (event.getCause() != HomeModifyEvent.HomeModifyCause.CREATE) {
            return;
        }
        final Player player = event.getUser().getBase();
        final World world = player.getWorld();
        if (ElementTrainingAPI.getLevelArenaService().hasWorldSession(world)) {
            return;
        }
        if (ElementTrainingAPI.getLevelDataService().getMaxPassedLevelCached(player) < 1) {
            return;
        }
        final String playerName = player.getName();
        final UUID uuid = player.getUniqueId();
        final String eventName = "CREATE_HOME_AFTER_TRAINING";
        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onCreateRegionAfterTraining(final PlayerCommandPreprocessEvent event) {
        final String msg = event.getMessage();
        final boolean isCreateRegionCommand = msg.toLowerCase().startsWith("/rg define") || msg.toLowerCase().startsWith("/rg claim");
        if (!isCreateRegionCommand) {
            return;
        }
        final String[] args = msg.split(" ");
        if (args.length >= 3) {
            final String regionName = args[2];
            final Player player = event.getPlayer();
            final World world = player.getWorld();
            if (ElementTrainingAPI.getLevelArenaService().hasWorldSession(world)) {
                return;
            }
            if (ElementTrainingAPI.getLevelDataService().getMaxPassedLevelCached(player) < 1) {
                return;
            }
            Bukkit.getScheduler().runTaskLater((Plugin)ElementMetrics.getInstance(), () -> {
                final RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
                final RegionManager manager = container.get(BukkitAdapter.adapt(world));
                if (manager != null) {
                    final ProtectedRegion region = manager.getRegion(regionName);
                    if (region != null) {
                        final String playerName = player.getName();
                        final UUID uuid = player.getUniqueId();
                        final String eventName = "CREATE_REGION_AFTER_TRAINING";
                        FTUEEventManager.get(playerName, uuid).passEvent(this.metricsRepository, eventName);
                    }
                }
            }, 1L);
        }
    }
    
    static {
        STATISTIC_MINUTES = Set.of(5, 10, 15, 20, 25);
        STATISTIC_BLOCKS = Set.of(50, 100, 300);
    }
}
