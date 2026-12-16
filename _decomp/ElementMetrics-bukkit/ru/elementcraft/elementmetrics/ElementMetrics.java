// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics;

import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitPlayerArgument;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import ru.elementcraft.elementmetrics.commands.argument.MetricTypeArgument;
import net.kyori.adventure.text.Component;
import ru.elementcraft.elementmetrics.commands.ElementMetricsCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import ru.elementcraft.elementmetrics.listeners.FTUEEventListener;
import ru.elementcraft.elementmetrics.listeners.PlayerListener;
import ru.elementcraft.elementmetrics.common.repository.entity.FTUEEventEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerTrainingStageCompleteEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerSkillUpgradeEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerConnectedLobbyEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerConnectedBungeeEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerTeleportedPvpEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerLeavedSpawnAbilitiesEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerCreatedToolEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerClanStatisticsEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotVaultEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotQuestEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotElementVaultEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotElementEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerGetEnderChestSlotQuestEntity;
import ru.elementcraft.elementmetrics.repository.entity.PlayerTaskEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerWorldMoveEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerGetAbilityChristmasEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerAbilityChristmasEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerAbilityWinterEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerWinterKeeperCompleteEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPrivilegeEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPPMoneyEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerVaultMoneyEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerCraftEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerChooseCommandEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerChooseElementEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerAbilityBindEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerKitEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerSetHomeEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDeathEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerAbilityEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDomainEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerQuestCompleteEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDonateEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerUniqueDonateEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerUniqueAddressEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDailyTaskRewardEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDailyTaskCompleteEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEntity;
import ru.elementcraft.elementmetrics.repository.entity.PlayerItemSellEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerKillEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPartySessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerRegionHomeSessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerRegionPvpSessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPvpSessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerRegionSpawnSessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDuelSessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import ru.elementcraft.elementmetrics.common.metrics.Metric;
import java.util.List;
import ru.elementcraft.elementmetrics.sort.SortMethod;
import ru.elementcraft.elementmetrics.common.PlayTimeFilter;
import org.apache.poi.ss.usermodel.Sheet;
import org.bukkit.event.Listener;
import ru.elementcraft.elementmetrics.listeners.ElementWinterKeeperListener;
import ru.elementcraft.elementmetrics.hooks.WinterKeeperHookImpl;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementmetrics.config.ConfigurationWrapper;
import me.realized.duels.api.Duels;
import ru.elementcraft.elementmetrics.managers.MetricsManager;
import ru.elementcraft.elementmetrics.hooks.WinterKeeperHook;
import ru.elementcraft.elementmetrics.common.repository.MetricsRepository;
import ru.elementcraft.elementmetrics.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementMetrics extends JavaPlugin
{
    private static ElementMetrics instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private MetricsRepository metricsRepository;
    private WinterKeeperHook winterKeeperHook;
    private MetricsManager metricsManager;
    private Duels duels;
    
    public void onEnable() {
        ElementMetrics.instance = this;
        this.duels = (Duels)this.getServer().getPluginManager().getPlugin("Duels");
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        if (this.getServer().getPluginManager().getPlugin("ElementWinterKeeper") != null) {
            this.winterKeeperHook = new WinterKeeperHookImpl();
            this.getServer().getPluginManager().registerEvents((Listener)new ElementWinterKeeperListener(this.configurationProvider, this.metricsRepository, this.metricsManager), (Plugin)this);
        }
        else {
            this.winterKeeperHook = new WinterKeeperHook() {
                @Override
                public List<? extends Metric> processSpellsWinter(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
                    return List.of();
                }
                
                @Override
                public List<? extends Metric> processQuestsWinterKeeper(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
                    return List.of();
                }
            };
        }
        (this.metricsRepository = new MetricsRepository(((Configuration)this.configurationProvider.get()).getMariadb(), (Class<?>[])new Class[] { PlayerPlaySessionEntity.class, PlayerDuelSessionEntity.class, PlayerRegionSpawnSessionEntity.class, PlayerPvpSessionEntity.class, PlayerRegionPvpSessionEntity.class, PlayerRegionHomeSessionEntity.class, PlayerPartySessionEntity.class, PlayerKillEntity.class, PlayerItemSellEntity.class, PlayerPurchaseEntity.class, PlayerDailyTaskCompleteEntity.class, PlayerDailyTaskRewardEntity.class, PlayerUniqueAddressEntity.class, PlayerUniqueDonateEntity.class, PlayerDonateEntity.class, PlayerQuestCompleteEntity.class, PlayerDomainEntity.class, PlayerAbilityEntity.class, PlayerDeathEntity.class, PlayerSetHomeEntity.class, PlayerKitEntity.class, PlayerAbilityBindEntity.class, PlayerChooseElementEntity.class, PlayerChooseCommandEntity.class, PlayerCraftEntity.class, PlayerVaultMoneyEntity.class, PlayerPPMoneyEntity.class, PlayerPrivilegeEntity.class, PlayerWinterKeeperCompleteEntity.class, PlayerAbilityWinterEntity.class, PlayerAbilityChristmasEntity.class, PlayerGetAbilityChristmasEntity.class, PlayerWorldMoveEntity.class, PlayerTaskEntity.class, PlayerGetEnderChestSlotQuestEntity.class, PlayerPurchaseEnderChestSlotElementEntity.class, PlayerPurchaseEnderChestSlotElementVaultEntity.class, PlayerPurchaseEnderChestSlotQuestEntity.class, PlayerPurchaseEnderChestSlotVaultEntity.class, PlayerClanStatisticsEntity.class, PlayerCreatedToolEntity.class, PlayerLeavedSpawnAbilitiesEntity.class, PlayerTeleportedPvpEntity.class, PlayerConnectedBungeeEntity.class, PlayerConnectedLobbyEntity.class, PlayerSkillUpgradeEntity.class, PlayerTrainingStageCompleteEntity.class, FTUEEventEntity.class })).setup();
        (this.metricsManager = new MetricsManager(this, this.configurationProvider, this.metricsRepository, this.duels)).load();
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.configurationProvider, this.metricsRepository, this.metricsManager, this.duels), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new FTUEEventListener(this.configurationProvider, this.metricsRepository), (Plugin)this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementMetricsCommand(this, this.metricsRepository, this.configurationProvider) }).argument((Class)MetricType.class, (OneArgument)new MetricTypeArgument(Component.text("Incorrect argument type!"))).argument((Class)Player.class, (OneArgument)new BukkitPlayerArgument(this.getServer(), (Object)"Player not found.")).resultHandler((Class)ComponentLike.class, (sender, invocation, value) -> sender.sendMessage(value)).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        if (this.metricsRepository != null) {
            this.metricsRepository.destroy();
        }
        if (this.metricsManager != null) {
            this.metricsManager.unload();
        }
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public MetricsRepository getMetricsRepository() {
        return this.metricsRepository;
    }
    
    @Generated
    public WinterKeeperHook getWinterKeeperHook() {
        return this.winterKeeperHook;
    }
    
    @Generated
    public MetricsManager getMetricsManager() {
        return this.metricsManager;
    }
    
    @Generated
    public Duels getDuels() {
        return this.duels;
    }
    
    @Generated
    public static ElementMetrics getInstance() {
        return ElementMetrics.instance;
    }
}
