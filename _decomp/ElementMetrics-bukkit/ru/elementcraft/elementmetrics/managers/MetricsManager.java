// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.managers;

import lombok.Generated;
import ru.elementcraft.clans.Main;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.CacheLoader;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Caffeine;
import java.net.InetSocketAddress;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPartySessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerTeleportedPvpEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPvpSessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerRegionHomeSessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerRegionPvpSessionEntity;
import ru.elementcraft.elementmetrics.common.DataChecker;
import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;
import java.util.concurrent.ForkJoinPool;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerRegionSpawnSessionEntity;
import ru.elementcraft.elementmetrics.common.EventType;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.clustering.Clusterable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import ru.elementcraft.elementmetrics.clusters.PlayerClusterData;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.clustering.Cluster;
import java.util.HashMap;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.distance.DistanceMeasure;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.clustering.DBSCANClusterer;
import ru.elementcraft.elementmetrics.clusters.PlayerDistanceMeasure;
import ru.elementcraft.elementmetrics.clusters.PlayerCluster;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent.ThreadFactoryBuilder;
import org.bukkit.plugin.Plugin;
import org.bukkit.Location;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.managers.RegionManager;
import org.bukkit.World;
import java.util.Iterator;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import java.time.Duration;
import org.bukkit.Statistic;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Set;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import java.util.function.Function;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import net.minelink.ctplus.CombatTagPlus;
import org.bukkit.scheduler.BukkitRunnable;
import ru.elementcraft.clans.model.entity.ClanData;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.LoadingCache;
import java.util.UUID;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import org.bukkit.scheduler.BukkitTask;
import me.realized.duels.api.Duels;
import ru.elementcraft.elementmetrics.common.repository.MetricsRepository;
import ru.elementcraft.elementmetrics.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementmetrics.ElementMetrics;

public class MetricsManager
{
    private final ElementMetrics elementMetrics;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final MetricsRepository metricsRepository;
    private final Duels duels;
    private BukkitTask bukkitTask;
    private ScheduledExecutorService scheduler;
    private final Map<UUID, PlayerStatisticsData> trackedPlayers;
    private final LoadingCache<UUID, ClanData> clanCache;
    
    public void load() {
        if (this.bukkitTask == null) {
            this.bukkitTask = new BukkitRunnable() {
                public void run() {
                    final CombatTagPlus combatTagPlus = CombatTagPlus.getInstance();
                    final WorldGuardPlugin worldGuardPlugin = WorldGuardPlugin.inst();
                    final RegionContainer regionContainer = WorldGuard.getInstance().getPlatform().getRegionContainer();
                    for (final Player player : Bukkit.getOnlinePlayers()) {
                        final PlayerStatisticsData playerStatisticsData = MetricsManager.this.trackedPlayers.computeIfAbsent(player.getUniqueId(), MetricsManager.this.createTrackedPlayerFunction());
                        final World world = player.getWorld();
                        final RegionManager regionManager = regionContainer.get(BukkitAdapter.adapt(world));
                        if (regionManager != null) {
                            final LocalPlayer localPlayer = worldGuardPlugin.wrapPlayer(player);
                            final Set<String> spawnRegions = ((Configuration)MetricsManager.this.configurationProvider.get()).getStatistics().getSpawnZones().get(world.getName());
                            final Set<String> pvpRegions = ((Configuration)MetricsManager.this.configurationProvider.get()).getStatistics().getPvpZones().get(world.getName());
                            boolean isOnSpawn = false;
                            boolean isOnPvpZone = false;
                            boolean isOnHome = false;
                            final Location location = player.getLocation();
                            for (final ProtectedRegion protectedRegion : regionManager.getApplicableRegions(BlockVector3.at(location.getBlockX(), location.getBlockY(), location.getBlockZ()))) {
                                if (spawnRegions != null && spawnRegions.contains(protectedRegion.getId())) {
                                    isOnSpawn = true;
                                }
                                if (pvpRegions != null && pvpRegions.contains(protectedRegion.getId())) {
                                    isOnPvpZone = true;
                                }
                                if (protectedRegion.isMember(localPlayer) && protectedRegion.isOwner(localPlayer)) {
                                    isOnHome = true;
                                }
                            }
                            if (!isOnPvpZone) {
                                isOnPvpZone = MetricsManager.this.isInOtherPvp(player);
                            }
                            final int playTime = player.getStatistic(Statistic.PLAY_ONE_MINUTE) * 60 * 1000;
                            if (playTime < Duration.ofSeconds(10L).toMillis()) {
                                isOnSpawn = false;
                            }
                            playerStatisticsData.regionSpawnChecker().check(isOnSpawn, player);
                            playerStatisticsData.regionPvpChecker().check(isOnPvpZone, player);
                            playerStatisticsData.regionHomeChecker().check(isOnHome, player);
                        }
                        playerStatisticsData.pvpChecker().check(combatTagPlus.getTagManager().isTagged(player.getUniqueId()), player);
                    }
                }
            }.runTaskTimer((Plugin)this.elementMetrics, 100L, 100L);
        }
        if (this.scheduler == null) {
            (this.scheduler = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryBuilder().setNameFormat("ElementMetrics-scheduler-%d").build())).scheduleWithFixedDelay(() -> {
                try {
                    final ArrayList<PlayerCluster> playerClusters = new ArrayList<PlayerCluster>();
                    Bukkit.getOnlinePlayers().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Player player = iterator.next();
                        final ClanData clanData = (ClanData)this.clanCache.get((Object)player.getUniqueId());
                        final ProtectedRegion protectedRegion = getRegionMemberHere(player);
                        playerClusters.add(new PlayerCluster(player, clanData, protectedRegion));
                    }
                    final double radius = ((Configuration)this.configurationProvider.get()).getStatistics().getMaxPartyRadius();
                    final DBSCANClusterer dbscanClusterer = new DBSCANClusterer(radius * radius, 0, (DistanceMeasure)PlayerDistanceMeasure.INSTANCE);
                    final List clusters = dbscanClusterer.cluster((Collection)playerClusters);
                    final HashMap<Player, Cluster<PlayerCluster>> detectedGroups = new HashMap<Player, Cluster<PlayerCluster>>();
                    clusters.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final Cluster cluster = iterator2.next();
                        cluster.getPoints().iterator();
                        final Iterator iterator3;
                        while (iterator3.hasNext()) {
                            final PlayerCluster playerCluster = iterator3.next();
                            detectedGroups.put(playerCluster.player(), (Cluster<PlayerCluster>)cluster);
                        }
                    }
                    detectedGroups.entrySet().iterator();
                    final Iterator iterator4;
                    while (iterator4.hasNext()) {
                        final Map.Entry<Player, Cluster<PlayerCluster>> entry = iterator4.next();
                        final boolean detected = entry.getValue().getPoints().size() > 1;
                        final Player player2 = entry.getKey();
                        final PlayerStatisticsData playerStatisticsData = this.trackedPlayers.computeIfAbsent(player2.getUniqueId(), this.createTrackedPlayerFunction());
                        playerStatisticsData.partyChecker().check(detected, new PlayerClusterData(entry.getValue(), player2));
                    }
                }
                catch (final Exception e) {
                    this.elementMetrics.getLogger().log(Level.SEVERE, "Failed to handle party", e);
                }
            }, 5L, 5L, TimeUnit.SECONDS);
        }
    }
    
    public void unload() {
        if (this.bukkitTask != null) {
            this.bukkitTask.cancel();
            this.bukkitTask = null;
        }
        if (this.scheduler != null) {
            this.scheduler.shutdownNow();
            this.scheduler = null;
        }
    }
    
    public void unTrackPlayer(final Player player) {
        final PlayerStatisticsData playerStatisticsData = this.trackedPlayers.get(player.getUniqueId());
        if (playerStatisticsData == null) {
            return;
        }
        playerStatisticsData.regionSpawnChecker().check(false, player);
        playerStatisticsData.regionPvpChecker().check(false, player);
        playerStatisticsData.regionHomeChecker().check(false, player);
        playerStatisticsData.pvpChecker().check(false, player);
        final Cluster<PlayerCluster> cluster = (Cluster<PlayerCluster>)new Cluster();
        cluster.addPoint((Clusterable)new PlayerCluster(player, null, null));
        playerStatisticsData.partyChecker().check(false, new PlayerClusterData(cluster, player));
    }
    
    public boolean isInPvpZone(final Player player) {
        final Location location = player.getLocation();
        final Set<String> pvpRegions = ((Configuration)this.configurationProvider.get()).getStatistics().getPvpZones().get(location.getWorld().getName());
        if (pvpRegions != null) {
            final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(location.getWorld()));
            if (regionManager != null) {
                for (final ProtectedRegion protectedRegion : regionManager.getApplicableRegions(BlockVector3.at(location.getX(), location.getY(), location.getZ()))) {
                    if (pvpRegions.contains(protectedRegion.getId())) {
                        return true;
                    }
                }
            }
        }
        return this.isInOtherPvp(player);
    }
    
    private boolean isInOtherPvp(final Player player) {
        return this.duels.getArenaManager().isInMatch(player);
    }
    
    private Function<UUID, PlayerStatisticsData> createTrackedPlayerFunction() {
        return (Function<UUID, PlayerStatisticsData>)(uuid -> {
            new PlayerStatisticsData(new DataChecker<Player>(player -> {
                final PlayerRegionSpawnSessionEntity regionSpawnSessionEntity = new PlayerRegionSpawnSessionEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.ADDED, System.currentTimeMillis());
                ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(regionSpawnSessionEntity));
                return;
            }, player -> {
                final PlayerRegionSpawnSessionEntity regionSpawnSessionEntity2 = new PlayerRegionSpawnSessionEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.REMOVED, System.currentTimeMillis());
                ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(regionSpawnSessionEntity));
                return;
            }, false, 0L), new DataChecker<Player>(player -> {
                final PlayerRegionPvpSessionEntity playerRegionPvpSessionEntity = new PlayerRegionPvpSessionEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.ADDED, System.currentTimeMillis());
                ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerRegionPvpSessionEntity));
                return;
            }, player -> {
                final PlayerRegionPvpSessionEntity playerRegionPvpSessionEntity2 = new PlayerRegionPvpSessionEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.REMOVED, System.currentTimeMillis());
                ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerRegionPvpSessionEntity));
                return;
            }, false, 0L), new DataChecker<Player>(player -> {
                final PlayerRegionHomeSessionEntity playerRegionHomeSessionEntity = new PlayerRegionHomeSessionEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.ADDED, System.currentTimeMillis());
                ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerRegionHomeSessionEntity));
                return;
            }, player -> {
                final PlayerRegionHomeSessionEntity playerRegionHomeSessionEntity2 = new PlayerRegionHomeSessionEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.REMOVED, System.currentTimeMillis());
                ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerRegionHomeSessionEntity));
                return;
            }, false, 0L), new DataChecker<Player>(player -> {
                final PlayerPvpSessionEntity playerPvpSessionEntity = new PlayerPvpSessionEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.ADDED, System.currentTimeMillis());
                ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerPvpSessionEntity));
                final int playTime = player.getStatistic(Statistic.PLAY_ONE_MINUTE) * 60 * 1000;
                if (playTime > Duration.ofMinutes(20L).toMillis()) {
                    final PlayerTeleportedPvpEntity playerTeleportedPvpEntity = new PlayerTeleportedPvpEntity(player.getName(), player.getUniqueId(), System.currentTimeMillis());
                    ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerTeleportedPvpEntity));
                }
                return;
            }, player -> {
                final PlayerPvpSessionEntity playerPvpSessionEntity2 = new PlayerPvpSessionEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.REMOVED, System.currentTimeMillis());
                ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerPvpSessionEntity));
                return;
            }, false, 0L), new DataChecker<PlayerClusterData>(playerClusterData -> {
                final Player player2 = playerClusterData.player();
                final long count = playerClusterData.cluster().getPoints().size();
                final PlayerPartySessionEntity playerPartySessionEntity = new PlayerPartySessionEntity(player2.getUniqueId(), player2.getName(), count, player2.getWorld().getName(), this.findDomainName(player2), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.ADDED, System.currentTimeMillis());
                ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerPartySessionEntity));
                return;
            }, playerClusterData -> {
                final Player player3 = playerClusterData.player();
                final long count2 = playerClusterData.cluster().getPoints().size();
                final PlayerPartySessionEntity playerPartySessionEntity2 = new PlayerPartySessionEntity(player3.getUniqueId(), player3.getName(), count2, player3.getWorld().getName(), this.findDomainName(player3), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.REMOVED, System.currentTimeMillis());
                ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerPartySessionEntity));
                return;
            }, false, 0L));
            return;
        });
    }
    
    private static ProtectedRegion getRegionMemberHere(final Player player) {
        final Location location = player.getLocation();
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(location.getWorld()));
        if (regionManager == null) {
            return null;
        }
        final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
        for (final ProtectedRegion protectedRegion : regionManager.getApplicableRegions(BlockVector3.at(location.getBlockX(), location.getBlockY(), location.getBlockZ()))) {
            if (protectedRegion.getId().equals("__global__")) {
                continue;
            }
            if (protectedRegion.isMember(localPlayer) || protectedRegion.isOwner(localPlayer)) {
                return protectedRegion;
            }
        }
        return null;
    }
    
    public String findDomainName(final Player player) {
        final InetSocketAddress inetSocketAddress = player.getVirtualHost();
        if (inetSocketAddress == null) {
            return "none";
        }
        final String hostString = inetSocketAddress.getHostString();
        if (hostString == null) {
            return "none";
        }
        return hostString;
    }
    
    @Generated
    public MetricsManager(final ElementMetrics elementMetrics, final ConfigurationProvider<Configuration> configurationProvider, final MetricsRepository metricsRepository, final Duels duels) {
        this.bukkitTask = null;
        this.scheduler = null;
        this.trackedPlayers = new HashMap<UUID, PlayerStatisticsData>();
        this.clanCache = (LoadingCache<UUID, ClanData>)Caffeine.newBuilder().expireAfterWrite(Duration.ofMinutes(5L)).build((CacheLoader)new CacheLoader<UUID, ClanData>() {
            public ClanData load(final UUID uuid) {
                return Main.api.getPlayerData(uuid).getClan();
            }
        });
        this.elementMetrics = elementMetrics;
        this.configurationProvider = configurationProvider;
        this.metricsRepository = metricsRepository;
        this.duels = duels;
    }
    
    @Generated
    public LoadingCache<UUID, ClanData> getClanCache() {
        return this.clanCache;
    }
    
    record PlayerStatisticsData(DataChecker<Player> regionSpawnChecker, DataChecker<Player> regionPvpChecker, DataChecker<Player> regionHomeChecker, DataChecker<Player> pvpChecker, DataChecker<PlayerClusterData> partyChecker) {}
}
