// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra;

import lombok.Generated;
import org.bukkit.scheduler.BukkitScheduler;
import com.projectkorra.projectkorra.patch.placeholder.PlaceholderApiHook;
import com.projectkorra.projectkorra.patch.block.commands.CommandBlocker;
import java.util.Objects;
import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.wrappers.EnumWrappers;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.ProtocolLibrary;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.Metrics;
import com.projectkorra.projectkorra.ability.util.PassiveManager;
import org.bukkit.Statistic;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.ChatColor;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.chiblocking.Smokescreen;
import com.projectkorra.projectkorra.ability.FireAbility;
import com.projectkorra.projectkorra.firebending.util.FireDamageTimer;
import com.projectkorra.projectkorra.firebending.BlazeArc;
import com.projectkorra.projectkorra.earthbending.Shockwave;
import com.projectkorra.projectkorra.util.RevertChecker;
import com.projectkorra.projectkorra.earthbending.passive.DensityShift;
import com.projectkorra.projectkorra.earthbending.EarthTunnel;
import com.projectkorra.projectkorra.earthbending.Tremorsense;
import com.projectkorra.projectkorra.waterbending.multiabilities.WaterArms;
import com.projectkorra.projectkorra.waterbending.WaterSpoutWave;
import com.projectkorra.projectkorra.waterbending.Torrent;
import com.projectkorra.projectkorra.airbending.AirSuction;
import com.projectkorra.projectkorra.airbending.AirBlast;
import com.projectkorra.projectkorra.upgrade.UpgradeSQLService;
import com.projectkorra.projectkorra.config.sql.UpgradesSQLConfig;
import org.bukkit.event.Listener;
import com.projectkorra.projectkorra.storage.DBConnection;
import com.projectkorra.projectkorra.object.Preset;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.projectkorra.projectkorra.command.Commands;
import org.bukkit.Bukkit;
import net.milkbowl.vault.economy.Economy;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import com.projectkorra.projectkorra.configuration.modern.ConfigurationWrapper;
import com.projectkorra.projectkorra.config.skills.water.SnowballShootConfig;
import com.projectkorra.projectkorra.config.skills.water.FreezingWaveConfig;
import com.projectkorra.projectkorra.config.menu.ElementsMenuConfig;
import com.projectkorra.projectkorra.config.menu.SkillsMenuConfig;
import com.projectkorra.projectkorra.config.skills.SkillsGeneralConfig;
import ru.cwcode.tkach.config.base.ConfigPlatform;
import ru.cwcode.tkach.config.paper.PaperPluginConfigPlatform;
import ru.cwcode.tkach.refreshmenu.RefreshMenu;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import ru.cwcode.tkach.locale.paper.modern.MiniLocaleNew;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import com.sk89q.worldguard.protection.flags.registry.FlagConflictException;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.WorldGuard;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import java.util.HashMap;
import java.util.ArrayList;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.projectkorra.projectkorra.util.VaultEconomy;
import java.util.Map;
import org.bukkit.entity.Player;
import java.util.List;
import com.sk89q.worldguard.protection.flags.StringFlag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.projectkorra.projectkorra.util.Updater;
import com.projectkorra.projectkorra.configuration.modern.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfigManager;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import com.projectkorra.projectkorra.bauth.MessengersService;
import com.projectkorra.projectkorra.packet.PacketManager;
import com.projectkorra.projectkorra.upgrade.joinreward.JoinRewardUpgradeService;
import com.projectkorra.projectkorra.upgrade.skill.SkillUpgradeService;
import com.projectkorra.projectkorra.upgrade.gem.GemUpgradeService;
import com.projectkorra.projectkorra.upgrade.joinreward.JoinRewardUpgradeSqlService;
import com.projectkorra.projectkorra.upgrade.skill.SkillUpgradeSqlService;
import com.projectkorra.projectkorra.upgrade.gem.GemUpgradeSqlService;
import com.projectkorra.projectkorra.cooldown.CooldownService;
import com.projectkorra.projectkorra.secondhotbar.SecondHotbarService;
import com.projectkorra.projectkorra.secondhotbar.hud.SecondHotbarHudService;
import com.projectkorra.projectkorra.patch.vulkan.VulcanBypassManager;
import com.projectkorra.projectkorra.util.FlightHandler;
import com.projectkorra.projectkorra.util.DBCooldownManager;
import com.projectkorra.projectkorra.util.StatisticsManager;
import com.projectkorra.projectkorra.ability.util.CollisionInitializer;
import com.projectkorra.projectkorra.ability.util.CollisionManager;
import java.util.logging.Logger;
import org.bukkit.plugin.java.JavaPlugin;

public class ProjectKorra extends JavaPlugin
{
    public static ProjectKorra plugin;
    public static Logger log;
    public static CollisionManager collisionManager;
    public static CollisionInitializer collisionInitializer;
    public static StatisticsManager statistics;
    public static DBCooldownManager cooldowns;
    public static FlightHandler flightHandler;
    public static long time_step;
    public static VulcanBypassManager vulcanBypassManager;
    private static SecondHotbarHudService secondHotbarHudService;
    private static SecondHotbarService secondHotbarService;
    private static CooldownService cooldownService;
    private static GemUpgradeSqlService gemUpgradeSqlService;
    private static SkillUpgradeSqlService skillUpgradeSqlService;
    private static JoinRewardUpgradeSqlService joinRewardUpgradeSqlService;
    private static GemUpgradeService gemUpgradeService;
    private static SkillUpgradeService skillUpgradeService;
    private static JoinRewardUpgradeService joinRewardUpgradeService;
    private static PacketManager packetManager;
    private static MessengersService messengersService;
    private static MenuManager menuManager;
    private static YmlConfigManager ymlConfigManager;
    private ConfigurationProvider<Configuration> configurationProvider;
    public Updater updater;
    private BendingManager bManager;
    private StateFlag dangerousFlag;
    private StringFlag blockedMagic;
    private final List<Player> logBuff;
    private final Map<Player, Integer> sneakBuffer;
    private VaultEconomy vaultEconomy;
    private WorldGuardPlugin worldGuardPlugin;
    
    public ProjectKorra() {
        this.logBuff = new ArrayList<Player>();
        this.sneakBuffer = new HashMap<Player, Integer>();
    }
    
    public static void setCollisionManager(final CollisionManager collisionManager) {
        ProjectKorra.collisionManager = collisionManager;
    }
    
    public static void setCollisionInitializer(final CollisionInitializer collisionInitializer) {
        ProjectKorra.collisionInitializer = collisionInitializer;
    }
    
    public static boolean isStatisticsEnabled() {
        return ConfigManager.getConfig().getBoolean("Properties.Statistics");
    }
    
    public void onLoad() {
        this.worldGuardPlugin = (WorldGuardPlugin)WorldGuardPlugin.getPlugin((Class)WorldGuardPlugin.class);
        final FlagRegistry registry = WorldGuard.getInstance().getFlagRegistry();
        try {
            registry.register((Flag)(this.dangerousFlag = new StateFlag("dangerous-magic", true)));
        }
        catch (final FlagConflictException ex) {}
        try {
            registry.register((Flag)(this.blockedMagic = new StringFlag("blocked-magic", "")));
        }
        catch (final FlagConflictException ex2) {}
    }
    
    public void onEnable() {
        ProjectKorra.plugin = this;
        this.getServer().getMessenger().registerOutgoingPluginChannel((Plugin)this, "BungeeCord");
        ProjectKorra.log = this.getLogger();
        MiniLocale.setInstance((MiniLocale)new MiniLocaleNew());
        ProjectKorra.menuManager = RefreshMenu.getManager((JavaPlugin)this);
        ProjectKorra.ymlConfigManager = new YmlConfigManager((ConfigPlatform)new PaperPluginConfigPlatform((JavaPlugin)ProjectKorra.plugin));
        SkillsGeneralConfig.getInstance();
        SkillsMenuConfig.getInstance();
        ElementsMenuConfig.getInstance();
        FreezingWaveConfig.getInstance();
        SnowballShootConfig.getInstance();
        (this.configurationProvider = ConfigurationWrapper.create((Plugin)this)).reload();
        for (final CanBendResultType canBendResultType : CanBendResultType.values()) {
            canBendResultType.setReason(LegacyComponentSerializer.legacySection().serialize(((Configuration)this.configurationProvider.get()).getCanBend().getTypes().get(canBendResultType).asComponent()));
        }
        final Economy economy = (Economy)Bukkit.getServicesManager().getRegistration((Class)Economy.class).getProvider();
        this.vaultEconomy = new VaultEconomy(economy);
        new ConfigManager();
        new GeneralMethods(this);
        new Commands(this);
        new MultiAbilityManager();
        new ComboManager();
        ProjectKorra.collisionManager = new CollisionManager();
        ProjectKorra.collisionInitializer = new CollisionInitializer(ProjectKorra.collisionManager);
        CoreAbility.registerAbilities();
        ProjectKorra.collisionInitializer.initializeDefaultCollisions();
        ProjectKorra.collisionManager.startCollisionDetection();
        Preset.loadExternalPresets();
        DBConnection.init();
        ProjectKorra.statistics = new StatisticsManager();
        ProjectKorra.cooldowns = new DBCooldownManager();
        ProjectKorra.flightHandler = new FlightHandler();
        this.getServer().getPluginManager().registerEvents((Listener)new PKListener(this), (Plugin)this);
        ProjectKorra.secondHotbarService = new SecondHotbarService(this);
        ProjectKorra.secondHotbarHudService = new SecondHotbarHudService(this);
        ProjectKorra.cooldownService = new CooldownService(this);
        final UpgradeSQLService upgradeSQLService = new UpgradeSQLService(UpgradesSQLConfig.getInstance());
        ProjectKorra.gemUpgradeSqlService = new GemUpgradeSqlService(upgradeSQLService);
        ProjectKorra.skillUpgradeSqlService = new SkillUpgradeSqlService(upgradeSQLService);
        ProjectKorra.joinRewardUpgradeSqlService = new JoinRewardUpgradeSqlService(upgradeSQLService);
        ProjectKorra.gemUpgradeService = new GemUpgradeService(this);
        ProjectKorra.skillUpgradeService = new SkillUpgradeService(this);
        ProjectKorra.joinRewardUpgradeService = new JoinRewardUpgradeService(this);
        ProjectKorra.packetManager = new PacketManager();
        ProjectKorra.messengersService = new MessengersService(this);
        (this.bManager = new BendingManager()).setDaemon(true);
        this.bManager.start();
        Bukkit.getScheduler().runTaskTimer((Plugin)this, () -> {
            AirBlast.progressOrigins();
            AirSuction.progressOrigins();
            return;
        }, 1L, 1L);
        Bukkit.getScheduler().runTaskTimer((Plugin)this, () -> {
            Torrent.progressAllCleanup();
            WaterSpoutWave.progressAllCleanup();
            return;
        }, 20L, 20L);
        Bukkit.getScheduler().runTaskTimer((Plugin)this, WaterArms::progressAllCleanup, 1L, 1L);
        Bukkit.getScheduler().runTaskTimer((Plugin)this, () -> {
            Tremorsense.manage(Bukkit.getServer());
            EarthTunnel.revertAirBlocks();
            DensityShift.revertSands();
            RevertChecker.revertEarthBlocks();
            Shockwave.progressAll();
            return;
        }, 20L, 20L);
        Bukkit.getScheduler().runTaskTimer((Plugin)this, () -> {
            BlazeArc.handleDissipation();
            FireDamageTimer.handleFlames();
            BlazeArc.dissipateAll();
            FireAbility.removeFire();
            return;
        }, 20L, 20L);
        Bukkit.getScheduler().runTaskTimer((Plugin)this, () -> {
            Bukkit.getOnlinePlayers().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Player player2 = iterator2.next();
                Smokescreen.removeFromHashMap((Entity)player2);
            }
            return;
        }, 20L, 20L);
        Bukkit.getScheduler().runTaskTimer((Plugin)this, () -> {
            BendingPlayer.getAllBendingPlayers().iterator();
            final Iterator iterator3;
            while (iterator3.hasNext()) {
                final BendingPlayer bPlayer = iterator3.next();
                bPlayer.updateCurrentCanBendCache();
            }
            return;
        }, 20L, 20L);
        Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)this, (Runnable)new RevertChecker(this), 20L, 200L);
        if (ConfigManager.languageConfig.get().getBoolean("Chat.Branding.AutoAnnouncer.Enabled")) {
            this.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this, () -> {
                ChatColor color;
                try {
                    color = ChatColor.valueOf(ConfigManager.languageConfig.get().getString("Chat.Branding.Color").toUpperCase());
                }
                catch (final Exception e) {
                    color = ChatColor.GOLD;
                }
                final String topBorder = ConfigManager.languageConfig.get().getString("Chat.Branding.Borders.TopBorder");
                final String bottomBorder = ConfigManager.languageConfig.get().getString("Chat.Branding.Borders.BottomBorder");
                if (!topBorder.isEmpty()) {
                    Bukkit.broadcastMessage(ChatColor.translateAlternateColorCodes('&', topBorder));
                }
                Bukkit.broadcastMessage(String.valueOf(color) + "This server is running ProjectKorra version " + ProjectKorra.plugin.getDescription().getVersion() + " for bending! Find out more at http://www.projectkorra.com!");
                if (!bottomBorder.isEmpty()) {
                    Bukkit.broadcastMessage(ChatColor.translateAlternateColorCodes('&', bottomBorder));
                }
                return;
            }, (long)(ConfigManager.languageConfig.get().getDouble("Chat.Branding.AutoAnnouncer.Interval") * 60.0 * 20.0), (long)(ConfigManager.languageConfig.get().getDouble("Chat.Branding.AutoAnnouncer.Interval") * 60.0 * 20.0));
        }
        Bukkit.getScheduler().runTaskTimer((Plugin)this, TempBlockManager::handleAutoRegen, 20L, 20L);
        for (final Player player : Bukkit.getOnlinePlayers()) {
            PKListener.getJumpStatistics().put(player, player.getStatistic(Statistic.JUMP));
            GeneralMethods.createBendingPlayer(player, player.getName());
            GeneralMethods.removeUnusableAbilities(player.getName());
            ProjectKorra.statistics.load(player.getUniqueId());
            Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.plugin, () -> {
                PassiveManager.registerPassives(player);
                GeneralMethods.removeUnusableAbilities(player.getName());
                return;
            }, 5L);
        }
        final Metrics metrics = new Metrics(this);
        metrics.addCustomChart(new Metrics.AdvancedPie("Elements") {
            @Override
            public HashMap<String, Integer> getValues(final HashMap<String, Integer> valueMap) {
                for (final Element element : Element.getMainElements()) {
                    valueMap.put(element.getName(), this.getPlayersWithElement(element));
                }
                return valueMap;
            }
            
            private int getPlayersWithElement(final Element element) {
                int counter = 0;
                for (final Player player : Bukkit.getOnlinePlayers()) {
                    final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
                    if (bPlayer != null && bPlayer.hasElement(element)) {
                        ++counter;
                    }
                }
                return counter;
            }
        });
        final double cacheTime = ConfigManager.getConfig().getDouble("Properties.RegionProtection.CacheBlockTime");
        GeneralMethods.deserializeFile();
        GeneralMethods.startCacheCleaner(cacheTime);
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new PacketAdapter(this, ListenerPriority.LOWEST, new PacketType[] { PacketType.Play.Client.ENTITY_ACTION }) {
            public void onPacketReceiving(final PacketEvent event) {
                if (event.getPacketType() == PacketType.Play.Client.ENTITY_ACTION) {
                    for (int i = 0; i < event.getPacket().getPlayerActions().size(); ++i) {
                        if (event.getPacket().getPlayerActions().read(i) == EnumWrappers.PlayerAction.START_SNEAKING || event.getPacket().getPlayerActions().read(i) == EnumWrappers.PlayerAction.STOP_SNEAKING) {
                            final Player player = event.getPlayer();
                            final Integer value = ProjectKorra.this.sneakBuffer.get(player);
                            if (value != null) {
                                ProjectKorra.this.sneakBuffer.replace(player, value + 1);
                                if (value > 5) {
                                    event.setCancelled(true);
                                    if (!ProjectKorra.this.logBuff.contains(player)) {
                                        ProjectKorra.this.getLogger().info("Player " + player.getName() + " use cheat shift!");
                                    }
                                    ProjectKorra.this.logBuff.add(player);
                                }
                            }
                            else {
                                ProjectKorra.this.sneakBuffer.put(player, 1);
                            }
                        }
                    }
                }
            }
        });
        final BukkitScheduler scheduler = Bukkit.getScheduler();
        final Map<Player, Integer> sneakBuffer = this.sneakBuffer;
        Objects.requireNonNull(sneakBuffer);
        scheduler.runTaskTimerAsynchronously((Plugin)this, sneakBuffer::clear, 5L, 5L);
        final BukkitScheduler scheduler2 = Bukkit.getScheduler();
        final List<Player> logBuff = this.logBuff;
        Objects.requireNonNull(logBuff);
        scheduler2.runTaskTimerAsynchronously((Plugin)this, logBuff::clear, 200L, 200L);
        (ProjectKorra.vulcanBypassManager = new VulcanBypassManager((Plugin)this)).setup();
        this.getServer().getPluginManager().registerEvents((Listener)new CommandBlocker(), (Plugin)this);
        new PlaceholderApiHook().register();
    }
    
    public void onDisable() {
        this.bManager.interrupt();
        GeneralMethods.stopBending();
        for (final Player player : this.getServer().getOnlinePlayers()) {
            if (isStatisticsEnabled()) {
                ProjectKorra.statistics.save(player.getUniqueId(), false);
            }
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (bPlayer != null) {
                ProjectKorra.cooldowns.saveCooldowns(bPlayer.getUUID(), bPlayer.getCooldowns(), false);
            }
        }
        DBConnection.sql.unload();
    }
    
    @Generated
    public Updater getUpdater() {
        return this.updater;
    }
    
    @Generated
    public BendingManager getBManager() {
        return this.bManager;
    }
    
    @Generated
    public StateFlag getDangerousFlag() {
        return this.dangerousFlag;
    }
    
    @Generated
    public StringFlag getBlockedMagic() {
        return this.blockedMagic;
    }
    
    @Generated
    public List<Player> getLogBuff() {
        return this.logBuff;
    }
    
    @Generated
    public Map<Player, Integer> getSneakBuffer() {
        return this.sneakBuffer;
    }
    
    @Generated
    public VaultEconomy getVaultEconomy() {
        return this.vaultEconomy;
    }
    
    @Generated
    public WorldGuardPlugin getWorldGuardPlugin() {
        return this.worldGuardPlugin;
    }
    
    @Generated
    public static ProjectKorra getPlugin() {
        return ProjectKorra.plugin;
    }
    
    @Generated
    public static Logger getLog() {
        return ProjectKorra.log;
    }
    
    @Generated
    public static CollisionManager getCollisionManager() {
        return ProjectKorra.collisionManager;
    }
    
    @Generated
    public static CollisionInitializer getCollisionInitializer() {
        return ProjectKorra.collisionInitializer;
    }
    
    @Generated
    public static StatisticsManager getStatistics() {
        return ProjectKorra.statistics;
    }
    
    @Generated
    public static DBCooldownManager getCooldowns() {
        return ProjectKorra.cooldowns;
    }
    
    @Generated
    public static FlightHandler getFlightHandler() {
        return ProjectKorra.flightHandler;
    }
    
    @Generated
    public static long getTime_step() {
        return ProjectKorra.time_step;
    }
    
    @Generated
    public static VulcanBypassManager getVulcanBypassManager() {
        return ProjectKorra.vulcanBypassManager;
    }
    
    @Generated
    public static SecondHotbarHudService getSecondHotbarHudService() {
        return ProjectKorra.secondHotbarHudService;
    }
    
    @Generated
    public static SecondHotbarService getSecondHotbarService() {
        return ProjectKorra.secondHotbarService;
    }
    
    @Generated
    public static CooldownService getCooldownService() {
        return ProjectKorra.cooldownService;
    }
    
    @Generated
    public static GemUpgradeSqlService getGemUpgradeSqlService() {
        return ProjectKorra.gemUpgradeSqlService;
    }
    
    @Generated
    public static SkillUpgradeSqlService getSkillUpgradeSqlService() {
        return ProjectKorra.skillUpgradeSqlService;
    }
    
    @Generated
    public static JoinRewardUpgradeSqlService getJoinRewardUpgradeSqlService() {
        return ProjectKorra.joinRewardUpgradeSqlService;
    }
    
    @Generated
    public static GemUpgradeService getGemUpgradeService() {
        return ProjectKorra.gemUpgradeService;
    }
    
    @Generated
    public static SkillUpgradeService getSkillUpgradeService() {
        return ProjectKorra.skillUpgradeService;
    }
    
    @Generated
    public static JoinRewardUpgradeService getJoinRewardUpgradeService() {
        return ProjectKorra.joinRewardUpgradeService;
    }
    
    @Generated
    public static PacketManager getPacketManager() {
        return ProjectKorra.packetManager;
    }
    
    @Generated
    public static MessengersService getMessengersService() {
        return ProjectKorra.messengersService;
    }
    
    @Generated
    public static MenuManager getMenuManager() {
        return ProjectKorra.menuManager;
    }
    
    @Generated
    public static YmlConfigManager getYmlConfigManager() {
        return ProjectKorra.ymlConfigManager;
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    static {
        ProjectKorra.time_step = 1L;
    }
}
