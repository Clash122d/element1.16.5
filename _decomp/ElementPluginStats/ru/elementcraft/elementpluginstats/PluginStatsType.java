// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpluginstats;

import net.luckperms.api.LuckPermsProvider;
import ru.elementcraft.elementpluginstats.repository.entity.ElementWarpsStatisticsEntity;
import ru.elementcraft.warps.Main;
import ru.elementcraft.elementpluginstats.repository.entity.ElementAbilityCollectorStatisticsEntity;
import ru.elementcraft.elementabilitycollector.repository.entity.SlotsEntity;
import ru.elementcraft.elementabilitycollector.ElementAbilityCollector;
import ru.elementcraft.elementabilitycollector.repository.entity.CollectedSlotsEntity;
import ru.elementcraft.elementpluginstats.repository.entity.EssentialsStatisticsEntity;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.contentformatter.CellContentFormatter;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.column.ColumnDefinition;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.BorderFormatter;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.TableFormatter;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import ru.elementcraft.elementpluginstats.repository.entity.WorldGuardStatisticsEntity;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.World;
import org.bukkit.Bukkit;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import java.util.Iterator;
import java.util.Map;
import java.util.Collections;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.elementpluginstats.repository.entity.StatisticsEntity;
import java.util.List;
import net.luckperms.api.model.user.UserManager;
import net.luckperms.api.model.group.GroupManager;
import java.util.Optional;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.model.user.User;
import org.bukkit.ChatColor;
import java.util.UUID;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.entity.Player;
import ru.elementcraft.elementpluginstats.repository.StatisticsRepository;
import net.luckperms.api.LuckPerms;

public enum PluginStatsType permits PluginStatsType$1, PluginStatsType$2, PluginStatsType$3, PluginStatsType$4
{
    WORLDGUARD {
        @Override
        public void saveStatistics(final StatisticsRepository statisticsRepository, final Player player) {
            final WorldGuardPlugin worldGuardPlugin = WorldGuardPlugin.inst();
            final RegionContainer regionContainer = WorldGuard.getInstance().getPlatform().getRegionContainer();
            final LocalPlayer localPlayer = worldGuardPlugin.wrapPlayer(player);
            int regionsCount = 0;
            int regionsVolume = 0;
            for (final World world : Bukkit.getWorlds()) {
                final RegionManager regionManager = regionContainer.get(BukkitAdapter.adapt(world));
                if (regionManager == null) {
                    continue;
                }
                for (final ProtectedRegion protectedRegion : regionManager.getRegions().values()) {
                    if (protectedRegion.getOwners().contains(localPlayer)) {
                        ++regionsCount;
                        regionsVolume += PluginStatsType.calculateRegionVolume(protectedRegion.getMinimumPoint(), protectedRegion.getMaximumPoint());
                    }
                }
            }
            statisticsRepository.save(new WorldGuardStatisticsEntity(player.getUniqueId(), regionsCount, regionsVolume, System.currentTimeMillis()));
        }
        
        @Override
        public String getReadyStatistics(final StatisticsRepository statisticsRepository, final long startTime, final long endTime) {
            final List<WorldGuardStatisticsEntity> worldGuardStatisticsEntityList = statisticsRepository.lookupStatistics(WorldGuardStatisticsEntity.class, startTime, endTime);
            final List<WorldGuardStatisticsEntity> entries = PluginStatsType.sortEntities(worldGuardStatisticsEntityList);
            final TableFormatter<WorldGuardStatisticsEntity> formatter = (TableFormatter<WorldGuardStatisticsEntity>)new TableFormatter.Builder().withHeading("\u0421\u0442\u0430\u0442\u0438\u0441\u0442\u0438\u043a\u0430 WorldGuard").withBorderFormatter(new BorderFormatter.Builder(BorderFormatter.DefaultFormatters.UNICODE_LINEDRAW).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041f\u0440\u0438\u0432\u0438\u043b\u0435\u0433\u0438\u044f")).withDataExtractor(worldGuardStatisticsEntity -> PluginStatsType.getLuckPermsGroupName(worldGuardStatisticsEntity.getUuid())).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041d\u0438\u043a")).withDataExtractor(worldGuardStatisticsEntity -> PluginStatsType.getLuckPermsPlayerName(worldGuardStatisticsEntity.getUuid())).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u043f\u0440\u0438\u0432\u0430\u0442\u043e\u0432")).withDataExtractor((Function)WorldGuardStatisticsEntity::getRegionsCount).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u0420\u0430\u0437\u043c\u0435\u0440 \u043f\u0440\u0438\u0432\u0430\u0442\u043e\u0432")).withDataExtractor((Function)WorldGuardStatisticsEntity::getRegionsVolume).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).build();
            return formatter.apply((List)entries);
        }
    }, 
    ESSENTIALS {
        @Override
        public void saveStatistics(final StatisticsRepository statisticsRepository, final Player player) {
            final com.earth2me.essentials.User user = ElementPluginStats.getInstance().getEssentials().getUser(player);
            if (user == null) {
                return;
            }
            final int homeCount = user.getHomes().size();
            statisticsRepository.save(new EssentialsStatisticsEntity(player.getUniqueId(), homeCount, System.currentTimeMillis()));
        }
        
        @Override
        public String getReadyStatistics(final StatisticsRepository statisticsRepository, final long startTime, final long endTime) {
            final List<EssentialsStatisticsEntity> essentialsStatisticsEntityList = statisticsRepository.lookupStatistics(EssentialsStatisticsEntity.class, startTime, endTime);
            final List<EssentialsStatisticsEntity> entries = PluginStatsType.sortEntities(essentialsStatisticsEntityList);
            final TableFormatter<EssentialsStatisticsEntity> formatter = (TableFormatter<EssentialsStatisticsEntity>)new TableFormatter.Builder().withHeading("\u0421\u0442\u0430\u0442\u0438\u0441\u0442\u0438\u043a\u0430 Essentials").withBorderFormatter(new BorderFormatter.Builder(BorderFormatter.DefaultFormatters.UNICODE_LINEDRAW).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041f\u0440\u0438\u0432\u0438\u043b\u0435\u0433\u0438\u044f")).withDataExtractor(worldGuardStatisticsEntity -> PluginStatsType.getLuckPermsGroupName(worldGuardStatisticsEntity.getUuid())).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041d\u0438\u043a")).withDataExtractor(worldGuardStatisticsEntity -> PluginStatsType.getLuckPermsPlayerName(worldGuardStatisticsEntity.getUuid())).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0434\u043e\u043c\u043e\u0432")).withDataExtractor((Function)EssentialsStatisticsEntity::getHomeCount).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).build();
            return formatter.apply((List)entries);
        }
    }, 
    ELEMENTABILITYCOLLECTOR {
        @Override
        public void saveStatistics(final StatisticsRepository statisticsRepository, final Player player) {
            final CollectedSlotsEntity collectedSlotsEntity = (CollectedSlotsEntity)ElementAbilityCollector.getInstance().getCollectorRepository().getCachedCollectedSlotsEntityByUUID(player.getUniqueId()).getData();
            if (collectedSlotsEntity == null) {
                return;
            }
            int collected = 0;
            for (final SlotsEntity slotsEntity : collectedSlotsEntity.getSlots().values()) {
                for (final String slot : slotsEntity.getSlots()) {
                    if (slot != null) {
                        ++collected;
                    }
                }
            }
            statisticsRepository.save(new ElementAbilityCollectorStatisticsEntity(player.getUniqueId(), collected, System.currentTimeMillis()));
        }
        
        @Override
        public String getReadyStatistics(final StatisticsRepository statisticsRepository, final long startTime, final long endTime) {
            final List<ElementAbilityCollectorStatisticsEntity> elementAbilityCollectorStatisticsEntities = statisticsRepository.lookupStatistics(ElementAbilityCollectorStatisticsEntity.class, startTime, endTime);
            final List<ElementAbilityCollectorStatisticsEntity> entries = PluginStatsType.sortEntities(elementAbilityCollectorStatisticsEntities);
            final TableFormatter<ElementAbilityCollectorStatisticsEntity> formatter = (TableFormatter<ElementAbilityCollectorStatisticsEntity>)new TableFormatter.Builder().withHeading("\u0421\u0442\u0430\u0442\u0438\u0441\u0442\u0438\u043a\u0430 ElementAbilityCollector").withBorderFormatter(new BorderFormatter.Builder(BorderFormatter.DefaultFormatters.UNICODE_LINEDRAW).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041f\u0440\u0438\u0432\u0438\u043b\u0435\u0433\u0438\u044f")).withDataExtractor(worldGuardStatisticsEntity -> PluginStatsType.getLuckPermsGroupName(worldGuardStatisticsEntity.getUuid())).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041d\u0438\u043a")).withDataExtractor(worldGuardStatisticsEntity -> PluginStatsType.getLuckPermsPlayerName(worldGuardStatisticsEntity.getUuid())).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0435\u0439")).withDataExtractor((Function)ElementAbilityCollectorStatisticsEntity::getCollectedCount).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).build();
            return formatter.apply((List)entries);
        }
    }, 
    ELEMENTWARPS {
        @Override
        public void saveStatistics(final StatisticsRepository statisticsRepository, final Player player) {
            final long warpsCount = Main.api.getWarpsCount(player.getUniqueId());
            statisticsRepository.save(new ElementWarpsStatisticsEntity(player.getUniqueId(), warpsCount, System.currentTimeMillis()));
        }
        
        @Override
        public String getReadyStatistics(final StatisticsRepository statisticsRepository, final long startTime, final long endTime) {
            final List<ElementWarpsStatisticsEntity> elementAbilityCollectorStatisticsEntities = statisticsRepository.lookupStatistics(ElementWarpsStatisticsEntity.class, startTime, endTime);
            final List<ElementWarpsStatisticsEntity> entries = PluginStatsType.sortEntities(elementAbilityCollectorStatisticsEntities);
            final TableFormatter<ElementWarpsStatisticsEntity> formatter = (TableFormatter<ElementWarpsStatisticsEntity>)new TableFormatter.Builder().withHeading("\u0421\u0442\u0430\u0442\u0438\u0441\u0442\u0438\u043a\u0430 ElementWarps").withBorderFormatter(new BorderFormatter.Builder(BorderFormatter.DefaultFormatters.UNICODE_LINEDRAW).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041f\u0440\u0438\u0432\u0438\u043b\u0435\u0433\u0438\u044f")).withDataExtractor(worldGuardStatisticsEntity -> PluginStatsType.getLuckPermsGroupName(worldGuardStatisticsEntity.getUuid())).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041d\u0438\u043a")).withDataExtractor(worldGuardStatisticsEntity -> PluginStatsType.getLuckPermsPlayerName(worldGuardStatisticsEntity.getUuid())).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).withColumn(((ColumnDefinition.StatelessBuilder)((ColumnDefinition.StatelessBuilder)new ColumnDefinition.StatelessBuilder().withTitle("\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u043b\u0438\u0447\u043d\u044b\u0445 \u0432\u0430\u0440\u043f\u043e\u0432")).withDataExtractor((Function)ElementWarpsStatisticsEntity::getWarpsCount).withCellContentFormatter(new CellContentFormatter.Builder().withMinWidth(40).build())).build()).build();
            return formatter.apply((List)entries);
        }
    };
    
    private static final LuckPerms LUCK_PERMS_PROVIDER;
    
    public abstract void saveStatistics(final StatisticsRepository statisticsRepository, final Player player);
    
    public abstract String getReadyStatistics(final StatisticsRepository statisticsRepository, final long startTime, final long endTime);
    
    private static int calculateRegionVolume(final BlockVector3 min, final BlockVector3 max) {
        final int a = Math.abs(max.getBlockX() - min.getBlockX());
        final int b = Math.abs(max.getBlockY() - min.getBlockY());
        final int c = Math.abs(max.getBlockZ() - min.getBlockZ());
        return a * b * c;
    }
    
    private static String getLuckPermsGroupName(final UUID uuid) {
        final User user = getLuckpermsUser(uuid);
        if (user == null) {
            return "default";
        }
        String prefix = "";
        final Group group = getLuckpermsGroup(user.getPrimaryGroup());
        if (group != null) {
            prefix = group.getCachedData().getMetaData().getPrefix();
        }
        return ChatColor.stripColor((prefix != null) ? prefix : "default");
    }
    
    private static Group getLuckpermsGroup(final String groupName) {
        try {
            final GroupManager groupManager = PluginStatsType.LUCK_PERMS_PROVIDER.getGroupManager();
            final Group group = groupManager.getGroup(groupName);
            if (group != null) {
                return group;
            }
            final Optional<Group> optionalGroup = groupManager.loadGroup(groupName).get();
            return optionalGroup.orElse(null);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    private static User getLuckpermsUser(final UUID uuid) {
        try {
            final UserManager userManager = PluginStatsType.LUCK_PERMS_PROVIDER.getUserManager();
            final User user = userManager.getUser(uuid);
            if (user != null) {
                return user;
            }
            return userManager.loadUser(uuid).get();
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    private static String getLuckPermsPlayerName(final UUID uuid) {
        final User user = getLuckpermsUser(uuid);
        if (user == null) {
            return uuid.toString();
        }
        final String playerName = user.getUsername();
        if (playerName == null) {
            return uuid.toString();
        }
        return playerName;
    }
    
    private static <T extends StatisticsEntity> List<T> sortEntities(final List<T> entities) {
        final Map<UUID, List<T>> sortedByName = new HashMap<UUID, List<T>>();
        for (final T essentialsStatisticsEntity : entities) {
            final List<T> byNameEntities = sortedByName.computeIfAbsent(essentialsStatisticsEntity.getUuid(), string -> new ArrayList());
            byNameEntities.add(essentialsStatisticsEntity);
        }
        final List<T> entries = new ArrayList<T>();
        for (final List<T> names : sortedByName.values()) {
            Collections.sort(names);
            entries.add(names.get(0));
        }
        return entries;
    }
    
    static {
        LUCK_PERMS_PROVIDER = LuckPermsProvider.get();
    }
}
