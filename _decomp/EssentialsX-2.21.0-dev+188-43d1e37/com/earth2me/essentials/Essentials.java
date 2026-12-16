// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import com.earth2me.essentials.libs.kyori.adventure.text.serializer.ComponentSerializer;
import org.bukkit.event.world.WorldLoadEvent;
import org.bukkit.event.Event;
import com.earth2me.essentials.api.IWarps;
import com.earth2me.essentials.userstorage.IUserMap;
import com.earth2me.essentials.items.LegacyItemDb;
import com.earth2me.essentials.items.FlatItemDb;
import net.essentialsx.api.v2.services.BalanceTop;
import org.bukkit.scheduler.BukkitTask;
import java.util.Collection;
import com.earth2me.essentials.textreader.IText;
import com.earth2me.essentials.textreader.KeywordReplacer;
import com.earth2me.essentials.textreader.SimpleTextInput;
import java.util.function.Predicate;
import org.bukkit.World;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import com.earth2me.essentials.commands.PlayerNotFoundException;
import com.earth2me.essentials.utils.FormatUtil;
import java.util.Locale;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import net.ess3.api.IJails;
import org.bukkit.scheduler.BukkitScheduler;
import net.ess3.api.TranslatableException;
import org.bukkit.inventory.InventoryView;
import net.ess3.provider.InventoryViewProvider;
import org.bukkit.block.Block;
import com.earth2me.essentials.commands.NotEnoughArgumentsException;
import java.util.MissingResourceException;
import com.earth2me.essentials.commands.QuietAbortException;
import com.earth2me.essentials.commands.NoChargeException;
import com.earth2me.essentials.commands.EssentialsCommand;
import org.bukkit.command.BlockCommandSender;
import net.ess3.provider.PlayerLocaleProvider;
import org.bukkit.command.TabCompleter;
import java.util.Collections;
import org.bukkit.command.PluginIdentifiableCommand;
import net.ess3.provider.KnownCommandsProvider;
import org.bukkit.entity.Player;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.Command;
import java.util.Iterator;
import net.ess3.provider.ServerStateProvider;
import com.earth2me.essentials.signs.SignEntityListener;
import com.earth2me.essentials.signs.SignPlayerListener;
import com.earth2me.essentials.signs.SignBlockListener;
import org.bukkit.event.Listener;
import org.bukkit.event.HandlerList;
import com.earth2me.essentials.libs.kyori.adventure.text.Component;
import org.bukkit.plugin.PluginManager;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import com.earth2me.essentials.perm.PermissionsDefaults;
import net.ess3.provider.providers.PaperRecipeBookListener;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;
import com.earth2me.essentials.paperlib.PaperLib;
import net.ess3.provider.providers.PaperTickCountProvider;
import net.ess3.provider.providers.PaperBiomeKeyProvider;
import net.ess3.provider.providers.BaseInventoryViewProvider;
import net.ess3.provider.providers.LegacyInventoryViewProvider;
import net.ess3.provider.providers.LegacyDamageEventProvider;
import net.ess3.provider.providers.ModernDamageEventProvider;
import net.ess3.provider.providers.LegacyPlayerLocaleProvider;
import net.ess3.provider.providers.ModernPlayerLocaleProvider;
import net.ess3.provider.providers.ModernSignDataProvider;
import net.ess3.provider.providers.ModernDataWorldInfoProvider;
import net.ess3.nms.refl.providers.ReflDataWorldInfoProvider;
import net.ess3.provider.providers.FixedHeightWorldInfoProvider;
import net.ess3.provider.providers.ModernItemUnbreakableProvider;
import net.ess3.provider.providers.LegacyItemUnbreakableProvider;
import net.ess3.nms.refl.providers.ReflOnlineModeProvider;
import net.ess3.provider.providers.ModernPersistentDataProvider;
import net.ess3.nms.refl.providers.ReflPersistentDataProvider;
import net.ess3.provider.providers.ModernSyncCommandsProvider;
import net.ess3.nms.refl.providers.ReflSyncCommandsProvider;
import net.ess3.provider.providers.PaperMaterialTagProvider;
import net.ess3.provider.providers.BukkitMaterialTagProvider;
import net.ess3.nms.refl.providers.ReflFormattedCommandAliasProvider;
import net.ess3.provider.providers.PaperKnownCommandsProvider;
import net.ess3.nms.refl.providers.ReflKnownCommandsProvider;
import net.ess3.provider.providers.PaperSerializationProvider;
import net.ess3.provider.providers.PaperContainerProvider;
import net.ess3.provider.providers.PaperServerStateProvider;
import net.ess3.nms.refl.providers.ReflServerStateProvider;
import net.ess3.provider.providers.BaseBannerDataProvider;
import net.ess3.provider.providers.LegacyBannerDataProvider;
import net.ess3.provider.providers.ModernPotionMetaProvider;
import net.ess3.provider.providers.LegacyPotionMetaProvider;
import net.ess3.provider.providers.PrehistoricPotionMetaProvider;
import net.ess3.provider.providers.FlatSpawnEggProvider;
import net.ess3.nms.refl.providers.ReflSpawnEggProvider;
import net.ess3.provider.providers.LegacySpawnEggProvider;
import net.ess3.provider.providers.BukkitSpawnerBlockProvider;
import net.ess3.nms.refl.providers.ReflSpawnerBlockProvider;
import net.ess3.provider.Provider;
import net.ess3.provider.providers.BlockMetaSpawnerItemProvider;
import com.earth2me.essentials.economy.EconomyLayers;
import net.ess3.api.IItemDb;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.plugin.ServicePriority;
import com.earth2me.essentials.economy.vault.VaultEconomyProvider;
import org.bukkit.plugin.InvalidDescriptionException;
import java.util.ArrayList;
import com.earth2me.essentials.api.Economy;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.logging.Level;
import java.io.IOException;
import org.bukkit.plugin.Plugin;
import net.ess3.provider.providers.BaseLoggerProvider;
import org.bukkit.Server;
import java.io.File;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.java.JavaPluginLoader;
import java.util.HashMap;
import java.util.LinkedHashSet;
import com.earth2me.essentials.libs.kyori.adventure.platform.bukkit.BukkitAudiences;
import com.earth2me.essentials.updatecheck.UpdateChecker;
import net.ess3.provider.ProviderListener;
import com.earth2me.essentials.metrics.MetricsWrapper;
import net.essentialsx.api.v2.services.mail.MailService;
import com.earth2me.essentials.userstorage.ModernUserMap;
import com.earth2me.essentials.perm.PermissionsHandler;
import com.earth2me.essentials.items.CustomItemResolver;
import com.earth2me.essentials.items.AbstractItemDb;
import java.util.List;
import net.ess3.api.ISettings;
import com.earth2me.essentials.commands.IEssentialsCommand;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import net.ess3.api.IEssentials;
import org.bukkit.plugin.java.JavaPlugin;

public class Essentials extends JavaPlugin implements IEssentials
{
    private static final Logger BUKKIT_LOGGER;
    private static Logger LOGGER;
    public static boolean TESTING;
    private final transient TNTExplodeListener tntListener;
    private final transient Set<String> vanishedPlayers;
    private final transient Map<String, IEssentialsCommand> commandMap;
    private final transient ProviderFactory providerFactory;
    private transient ISettings settings;
    private transient Jails jails;
    private transient Warps warps;
    private transient Worth worth;
    private transient List<IConf> confList;
    private transient Backup backup;
    private transient AbstractItemDb itemDb;
    private transient CustomItemResolver customItemResolver;
    private transient PermissionsHandler permissionsHandler;
    private transient AlternativeCommandsHandler alternativeCommandsHandler;
    @Deprecated
    private transient UserMap legacyUserMap;
    private transient ModernUserMap userMap;
    private transient BalanceTopImpl balanceTop;
    private transient ExecuteTimer execTimer;
    private transient MailService mail;
    private transient I18n i18n;
    private transient MetricsWrapper metrics;
    private transient EssentialsTimer timer;
    private transient ProviderListener recipeBookEventProvider;
    private transient Kits kits;
    private transient RandomTeleport randomTeleport;
    private transient UpdateChecker updateChecker;
    private transient BukkitAudiences bukkitAudience;
    
    public Essentials() {
        this.tntListener = new TNTExplodeListener();
        this.vanishedPlayers = new LinkedHashSet<String>();
        this.commandMap = new HashMap<String, IEssentialsCommand>();
        this.providerFactory = new ProviderFactory(this);
    }
    
    protected Essentials(final JavaPluginLoader loader, final PluginDescriptionFile description, final File dataFolder, final File file) {
        super(loader, description, dataFolder, file);
        this.tntListener = new TNTExplodeListener();
        this.vanishedPlayers = new LinkedHashSet<String>();
        this.commandMap = new HashMap<String, IEssentialsCommand>();
        this.providerFactory = new ProviderFactory(this);
    }
    
    public Essentials(final Server server) {
        super(new JavaPluginLoader(server), new PluginDescriptionFile("Essentials", "", "com.earth2me.essentials.Essentials"), (File)null, (File)null);
        this.tntListener = new TNTExplodeListener();
        this.vanishedPlayers = new LinkedHashSet<String>();
        this.commandMap = new HashMap<String, IEssentialsCommand>();
        this.providerFactory = new ProviderFactory(this);
    }
    
    public ISettings getSettings() {
        return this.settings;
    }
    
    public void setupForTesting(final Server server) throws IOException, InvalidDescriptionException {
        Essentials.TESTING = true;
        Essentials.LOGGER = (Logger)new BaseLoggerProvider((Plugin)this, Essentials.BUKKIT_LOGGER);
        final File dataFolder = File.createTempFile("essentialstest", "");
        if (!dataFolder.delete()) {
            throw new IOException();
        }
        if (!dataFolder.mkdir()) {
            throw new IOException();
        }
        (this.i18n = new I18n(this)).onEnable();
        this.i18n.updateLocale("en");
        Console.setInstance(this);
        Essentials.LOGGER.log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("usingTempFolderForTesting", new Object[0])));
        Essentials.LOGGER.log(Level.INFO, dataFolder.toString());
        this.settings = new Settings(this);
        this.mail = new MailServiceImpl(this);
        this.userMap = new ModernUserMap(this);
        this.balanceTop = new BalanceTopImpl(this);
        this.permissionsHandler = new PermissionsHandler(this, false);
        Economy.setEss(this);
        this.confList = new ArrayList<IConf>();
        this.jails = new Jails(this);
        this.registerListeners(server.getPluginManager());
        this.kits = new Kits(this);
        this.bukkitAudience = BukkitAudiences.create((Plugin)this);
    }
    
    public void onLoad() {
        try {
            Class.forName("net.milkbowl.vault.economy.Economy");
            this.getServer().getServicesManager().register((Class)net.milkbowl.vault.economy.Economy.class, (Object)new VaultEconomyProvider(this), (Plugin)this, ServicePriority.Normal);
        }
        catch (final ClassNotFoundException ex) {}
    }
    
    public void onEnable() {
        try {
            if (Essentials.BUKKIT_LOGGER != super.getLogger()) {
                Essentials.BUKKIT_LOGGER.setParent(super.getLogger());
            }
            Essentials.LOGGER = (Logger)EssentialsLogger.getLoggerProvider((Plugin)this);
            EssentialsLogger.updatePluginLogger((Plugin)this);
            (this.execTimer = new ExecuteTimer()).start();
            final EssentialsUpgrade upgrade = new EssentialsUpgrade(this);
            upgrade.upgradeLang();
            this.execTimer.mark("AdventureUpgrade");
            (this.i18n = new I18n(this)).onEnable();
            this.execTimer.mark("I18n1");
            Console.setInstance(this);
            switch (VersionUtil.getServerSupportStatus()) {
                case NMS_CLEANROOM: {
                    this.getLogger().severe(AdventureUtil.miniToLegacy(I18n.tlLiteral("serverUnsupportedCleanroom", new Object[0])));
                    break;
                }
                case DANGEROUS_FORK: {
                    this.getLogger().severe(AdventureUtil.miniToLegacy(I18n.tlLiteral("serverUnsupportedDangerous", new Object[0])));
                    break;
                }
                case STUPID_PLUGIN: {
                    this.getLogger().severe(AdventureUtil.miniToLegacy(I18n.tlLiteral("serverUnsupportedDumbPlugins", new Object[0])));
                    break;
                }
                case UNSTABLE: {
                    this.getLogger().severe(AdventureUtil.miniToLegacy(I18n.tlLiteral("serverUnsupportedMods", new Object[0])));
                    break;
                }
                case OUTDATED: {
                    this.getLogger().severe(AdventureUtil.miniToLegacy(I18n.tlLiteral("serverUnsupported", new Object[0])));
                    break;
                }
                case LIMITED: {
                    this.getLogger().info(AdventureUtil.miniToLegacy(I18n.tlLiteral("serverUnsupportedLimitedApi", new Object[0])));
                    break;
                }
            }
            if (VersionUtil.getSupportStatusClass() != null) {
                this.getLogger().info(AdventureUtil.miniToLegacy(I18n.tlLiteral("serverUnsupportedClass", VersionUtil.getSupportStatusClass())));
            }
            final PluginManager pm = this.getServer().getPluginManager();
            for (final Plugin plugin : pm.getPlugins()) {
                if (plugin.getDescription().getName().startsWith("Essentials") && !plugin.getDescription().getVersion().equals(this.getDescription().getVersion()) && !plugin.getDescription().getName().equals("EssentialsAntiCheat")) {
                    this.getLogger().warning(AdventureUtil.miniToLegacy(I18n.tlLiteral("versionMismatch", plugin.getDescription().getName())));
                }
            }
            upgrade.beforeSettings();
            this.execTimer.mark("Upgrade");
            this.confList = new ArrayList<IConf>();
            this.settings = new Settings(this);
            this.confList.add(this.settings);
            this.execTimer.mark("Settings");
            upgrade.preModules();
            this.execTimer.mark("Upgrade2");
            this.mail = new MailServiceImpl(this);
            this.execTimer.mark("Init(Mail)");
            this.userMap = new ModernUserMap(this);
            this.legacyUserMap = new UserMap(this.userMap);
            this.execTimer.mark("Init(Usermap)");
            this.balanceTop = new BalanceTopImpl(this);
            this.execTimer.mark("Init(BalanceTop)");
            this.kits = new Kits(this);
            this.confList.add(this.kits);
            upgrade.convertKits();
            this.execTimer.mark("Kits");
            this.randomTeleport = new RandomTeleport(this);
            this.confList.add(this.randomTeleport);
            this.execTimer.mark("Init(RandomTeleport)");
            upgrade.afterSettings();
            this.execTimer.mark("Upgrade3");
            this.warps = new Warps(this.getDataFolder());
            this.confList.add(this.warps);
            this.execTimer.mark("Init(Warp)");
            this.worth = new Worth(this.getDataFolder());
            this.confList.add(this.worth);
            this.execTimer.mark("Init(Worth)");
            this.itemDb = this.getItemDbFromConfig();
            this.confList.add(this.itemDb);
            this.execTimer.mark("Init(ItemDB)");
            this.customItemResolver = new CustomItemResolver(this);
            try {
                this.itemDb.registerResolver((Plugin)this, "custom_items", this.customItemResolver);
                this.confList.add(this.customItemResolver);
            }
            catch (final Exception e) {
                e.printStackTrace();
                this.customItemResolver = null;
            }
            this.execTimer.mark("Init(CustomItemResolver)");
            this.jails = new Jails(this);
            this.confList.add(this.jails);
            this.execTimer.mark("Init(Jails)");
            EconomyLayers.onEnable(this);
            this.execTimer.mark("Init(EconomyLayers)");
            this.providerFactory.registerProvider(BlockMetaSpawnerItemProvider.class);
            this.providerFactory.registerProvider(ReflSpawnerBlockProvider.class, BukkitSpawnerBlockProvider.class);
            this.providerFactory.registerProvider(LegacySpawnEggProvider.class, ReflSpawnEggProvider.class, FlatSpawnEggProvider.class);
            this.providerFactory.registerProvider(PrehistoricPotionMetaProvider.class, LegacyPotionMetaProvider.class, ModernPotionMetaProvider.class);
            this.providerFactory.registerProvider(LegacyBannerDataProvider.class, BaseBannerDataProvider.class);
            this.providerFactory.registerProvider(ReflServerStateProvider.class, PaperServerStateProvider.class);
            this.providerFactory.registerProvider(PaperContainerProvider.class);
            this.providerFactory.registerProvider(PaperSerializationProvider.class);
            this.providerFactory.registerProvider(ReflKnownCommandsProvider.class, PaperKnownCommandsProvider.class);
            this.providerFactory.registerProvider(ReflFormattedCommandAliasProvider.class);
            this.providerFactory.registerProvider(BukkitMaterialTagProvider.class, PaperMaterialTagProvider.class);
            this.providerFactory.registerProvider(ReflSyncCommandsProvider.class, ModernSyncCommandsProvider.class);
            this.providerFactory.registerProvider(ReflPersistentDataProvider.class, ModernPersistentDataProvider.class);
            this.providerFactory.registerProvider(ReflOnlineModeProvider.class);
            this.providerFactory.registerProvider(LegacyItemUnbreakableProvider.class, ModernItemUnbreakableProvider.class);
            this.providerFactory.registerProvider(FixedHeightWorldInfoProvider.class, ReflDataWorldInfoProvider.class, ModernDataWorldInfoProvider.class);
            this.providerFactory.registerProvider(ModernSignDataProvider.class);
            this.providerFactory.registerProvider(ModernPlayerLocaleProvider.class, LegacyPlayerLocaleProvider.class);
            this.providerFactory.registerProvider(ModernDamageEventProvider.class, LegacyDamageEventProvider.class);
            this.providerFactory.registerProvider(LegacyInventoryViewProvider.class, BaseInventoryViewProvider.class);
            this.providerFactory.registerProvider(PaperBiomeKeyProvider.class);
            this.providerFactory.registerProvider(PaperTickCountProvider.class);
            this.providerFactory.finalizeRegistration();
            if (PaperLib.isPaper()) {
                try {
                    Class.forName("com.destroystokyo.paper.event.player.PlayerRecipeBookClickEvent");
                    this.recipeBookEventProvider = new PaperRecipeBookListener(event -> {
                        if (this.getUser(((PlayerEvent)event).getPlayer()).isRecipeSee()) {
                            ((Cancellable)event).setCancelled(true);
                        }
                        return;
                    });
                    if (this.getSettings().isDebug()) {
                        Essentials.LOGGER.log(Level.INFO, "Registered Paper Recipe Book Event Listener");
                    }
                }
                catch (final ClassNotFoundException ex3) {}
            }
            this.execTimer.mark("Init(Providers)");
            this.reload();
            ((Settings)this.settings)._lateLoadItemSpawnBlacklist();
            this.backup = new Backup(this);
            this.permissionsHandler = new PermissionsHandler(this, this.settings.useBukkitPermissions());
            this.alternativeCommandsHandler = new AlternativeCommandsHandler(this);
            this.scheduleSyncRepeatingTask(this.timer = new EssentialsTimer(this), 1000L, 50L);
            Economy.setEss(this);
            this.execTimer.mark("RegHandler");
            PermissionsDefaults.registerAllBackDefaults();
            PermissionsDefaults.registerAllHatDefaults();
            this.updateChecker = new UpdateChecker(this);
            this.runTaskAsynchronously(() -> {
                this.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("versionFetching", new Object[0])));
                this.updateChecker.getVersionMessages(false, true, new CommandSource(this, (CommandSender)Bukkit.getConsoleSender()));
                final Component[] array;
                int j = 0;
                for (int length2 = array.length; j < length2; ++j) {
                    final Component component = array[j];
                    this.getLogger().log(this.getSettings().isUpdateCheckEnabled() ? Level.WARNING : Level.INFO, AdventureUtil.adventureToLegacy(component));
                }
                return;
            });
            this.metrics = new MetricsWrapper(this, 858, true);
            this.execTimer.mark("Init(External)");
            final String timeroutput = this.execTimer.end();
            if (this.getSettings().isDebug()) {
                Essentials.LOGGER.log(Level.INFO, "Essentials load " + timeroutput);
            }
        }
        catch (final NumberFormatException ex) {
            this.handleCrash(ex);
        }
        catch (final Error ex2) {
            this.handleCrash(ex2);
            throw ex2;
        }
        this.getBackup().setPendingShutdown(false);
    }
    
    public static Logger getWrappedLogger() {
        if (Essentials.LOGGER != null) {
            return Essentials.LOGGER;
        }
        return Essentials.BUKKIT_LOGGER;
    }
    
    public void saveConfig() {
    }
    
    private void registerListeners(final PluginManager pm) {
        HandlerList.unregisterAll((Plugin)this);
        if (this.getSettings().isDebug()) {
            Essentials.LOGGER.log(Level.INFO, "Registering Listeners");
        }
        final EssentialsPluginListener pluginListener = new EssentialsPluginListener(this);
        pm.registerEvents((Listener)pluginListener, (Plugin)this);
        this.confList.add(pluginListener);
        final EssentialsPlayerListener playerListener = new EssentialsPlayerListener(this);
        playerListener.registerEvents();
        final EssentialsBlockListener blockListener = new EssentialsBlockListener(this);
        pm.registerEvents((Listener)blockListener, (Plugin)this);
        final SignBlockListener signBlockListener = new SignBlockListener(this);
        pm.registerEvents((Listener)signBlockListener, (Plugin)this);
        final SignPlayerListener signPlayerListener = new SignPlayerListener(this);
        pm.registerEvents((Listener)signPlayerListener, (Plugin)this);
        final SignEntityListener signEntityListener = new SignEntityListener(this);
        pm.registerEvents((Listener)signEntityListener, (Plugin)this);
        final EssentialsEntityListener entityListener = new EssentialsEntityListener(this);
        pm.registerEvents((Listener)entityListener, (Plugin)this);
        final EssentialsWorldListener worldListener = new EssentialsWorldListener(this);
        pm.registerEvents((Listener)worldListener, (Plugin)this);
        final EssentialsServerListener serverListener = new EssentialsServerListener(this);
        pm.registerEvents((Listener)serverListener, (Plugin)this);
        pm.registerEvents((Listener)this.tntListener, (Plugin)this);
        if (this.recipeBookEventProvider != null) {
            pm.registerEvents((Listener)this.recipeBookEventProvider, (Plugin)this);
        }
        this.jails.resetListener();
    }
    
    public ProviderFactory getProviders() {
        return this.providerFactory;
    }
    
    public void onDisable() {
        final boolean stopping = this.provider(ServerStateProvider.class).isStopping();
        if (!stopping) {
            Essentials.LOGGER.log(Level.SEVERE, AdventureUtil.miniToLegacy(I18n.tlLiteral("serverReloading", new Object[0])));
        }
        this.getBackup().setPendingShutdown(true);
        for (final User user : this.getOnlineUsers()) {
            if (user.isVanished()) {
                user.setVanished(false);
                user.sendTl("unvanishedReload", new Object[0]);
            }
            if (stopping) {
                user.setLogoutLocation();
                if (!user.isHidden()) {
                    user.setLastLogout(System.currentTimeMillis());
                }
                user.cleanup();
            }
            else {
                user.stopTransaction();
            }
        }
        this.cleanupOpenInventories();
        if (this.getBackup().getTaskLock() != null && !this.getBackup().getTaskLock().isDone()) {
            Essentials.LOGGER.log(Level.SEVERE, AdventureUtil.miniToLegacy(I18n.tlLiteral("backupInProgress", new Object[0])));
            this.getBackup().getTaskLock().join();
        }
        if (this.i18n != null) {
            this.i18n.onDisable();
        }
        if (this.backup != null) {
            this.backup.stopTask();
        }
        this.getPermissionsHandler().unregisterContexts();
        Economy.setEss(null);
        Trade.closeLog();
        this.getUsers().shutdown();
        HandlerList.unregisterAll((Plugin)this);
    }
    
    public void reload() {
        Trade.closeLog();
        if (this.bukkitAudience != null) {
            this.bukkitAudience.close();
            this.bukkitAudience = null;
        }
        for (final IConf iConf : this.confList) {
            iConf.reloadConfig();
            this.execTimer.mark("Reload(" + iConf.getClass().getSimpleName() + ")");
        }
        this.i18n.updateLocale(this.settings.getLocale());
        for (final String commandName : this.getDescription().getCommands().keySet()) {
            final Command command = (Command)this.getCommand(commandName);
            if (command != null) {
                command.setDescription(AdventureUtil.miniToLegacy(I18n.tlLiteral(commandName + "CommandDescription", new Object[0])));
                command.setUsage(AdventureUtil.miniToLegacy(I18n.tlLiteral(commandName + "CommandUsage", new Object[0])));
            }
        }
        final PluginManager pm = this.getServer().getPluginManager();
        this.registerListeners(pm);
        AdventureUtil.setEss(this);
        this.bukkitAudience = BukkitAudiences.create((Plugin)this);
    }
    
    private IEssentialsCommand loadCommand(final String path, final String name, final IEssentialsModule module, final ClassLoader classLoader) throws Exception {
        if (this.commandMap.containsKey(name)) {
            return this.commandMap.get(name);
        }
        final IEssentialsCommand cmd = (IEssentialsCommand)classLoader.loadClass(path + name).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        cmd.setEssentials(this);
        cmd.setEssentialsModule(module);
        this.commandMap.put(name, cmd);
        return cmd;
    }
    
    public Map<String, IEssentialsCommand> getCommandMap() {
        return this.commandMap;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String commandLabel, final String[] args) {
        return this.onTabCompleteEssentials(sender, command, commandLabel, args, Essentials.class.getClassLoader(), "com.earth2me.essentials.commands.Command", "essentials.", null);
    }
    
    public List<String> onTabCompleteEssentials(final CommandSender cSender, final Command command, final String commandLabel, final String[] args, final ClassLoader classLoader, final String commandPath, final String permissionPrefix, final IEssentialsModule module) {
        if (!this.getSettings().isCommandOverridden(command.getName()) && (!commandLabel.startsWith("e") || commandLabel.equalsIgnoreCase(command.getName()))) {
            final Command pc = this.alternativeCommandsHandler.getAlternative(commandLabel);
            if (pc instanceof PluginCommand) {
                try {
                    final TabCompleter completer = ((PluginCommand)pc).getTabCompleter();
                    if (completer != null) {
                        return completer.onTabComplete(cSender, command, commandLabel, args);
                    }
                }
                catch (final Exception ex) {
                    Essentials.LOGGER.log(Level.SEVERE, ex.getMessage(), ex);
                }
            }
        }
        try {
            User user = null;
            if (cSender instanceof Player) {
                user = this.getUser((Player)cSender);
            }
            final CommandSource sender = new CommandSource(this, cSender);
            if (this.getSettings().isCommandDisabled(commandLabel)) {
                final Command newCmd = this.provider(KnownCommandsProvider.class).getKnownCommands().get(commandLabel);
                if (newCmd != null && (!(newCmd instanceof PluginIdentifiableCommand) || ((PluginIdentifiableCommand)newCmd).getPlugin() != this)) {
                    return newCmd.tabComplete(cSender, commandLabel, args);
                }
                return Collections.emptyList();
            }
            else {
                IEssentialsCommand cmd;
                try {
                    cmd = this.loadCommand(commandPath, command.getName(), module, classLoader);
                }
                catch (final Exception ex2) {
                    sender.sendTl("commandNotLoaded", commandLabel);
                    Essentials.LOGGER.log(Level.SEVERE, AdventureUtil.miniToLegacy(I18n.tlLiteral("commandNotLoaded", commandLabel)), ex2);
                    return Collections.emptyList();
                }
                if (user != null && !user.isAuthorized(cmd, permissionPrefix)) {
                    return Collections.emptyList();
                }
                if (user != null && user.isJailed() && !user.isAuthorized(cmd, "essentials.jail.allow.")) {
                    return Collections.emptyList();
                }
                try {
                    if (user == null) {
                        return cmd.tabComplete(this.getServer(), sender, commandLabel, command, args);
                    }
                    return cmd.tabComplete(this.getServer(), user, commandLabel, command, args);
                }
                catch (final Exception ex2) {
                    this.showError(sender, ex2, commandLabel);
                    Essentials.LOGGER.log(Level.SEVERE, AdventureUtil.miniToLegacy(I18n.tlLiteral("commandFailed", commandLabel)), ex2);
                    return Collections.emptyList();
                }
            }
        }
        catch (final Throwable ex3) {
            Essentials.LOGGER.log(Level.SEVERE, AdventureUtil.miniToLegacy(I18n.tlLiteral("commandFailed", commandLabel)), ex3);
            return Collections.emptyList();
        }
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String commandLabel, final String[] args) {
        this.metrics.markCommand(command.getName(), true);
        return this.onCommandEssentials(sender, command, commandLabel, args, Essentials.class.getClassLoader(), "com.earth2me.essentials.commands.Command", "essentials.", null);
    }
    
    public boolean onCommandEssentials(final CommandSender cSender, final Command command, final String commandLabel, final String[] args, final ClassLoader classLoader, final String commandPath, final String permissionPrefix, final IEssentialsModule module) {
        if (!this.getSettings().isCommandOverridden(command.getName()) && (!commandLabel.startsWith("e") || commandLabel.equalsIgnoreCase(command.getName()))) {
            if (this.getSettings().isDebug()) {
                Essentials.LOGGER.log(Level.INFO, "Searching for alternative to: " + commandLabel);
            }
            final Command pc = this.alternativeCommandsHandler.getAlternative(commandLabel);
            if (pc != null) {
                this.alternativeCommandsHandler.executed(commandLabel, pc);
                try {
                    pc.execute(cSender, commandLabel, args);
                }
                catch (final Exception ex) {
                    Essentials.LOGGER.log(Level.SEVERE, ex.getMessage(), ex);
                    if (cSender instanceof Player) {
                        final PlayerLocaleProvider localeProvider = this.provider(PlayerLocaleProvider.class);
                        this.getBukkitAudience().sender(cSender).sendMessage(((ComponentSerializer<I, Component, String>)AdventureUtil.miniMessage()).deserialize(I18n.tlLocale(I18n.getLocale(localeProvider.getLocale((Player)cSender)), "internalError", new Object[0])));
                    }
                    else {
                        cSender.sendMessage(I18n.tlLiteral("internalError", new Object[0]));
                    }
                }
                return true;
            }
        }
        try {
            User user = null;
            Block bSenderBlock = null;
            if (cSender instanceof Player) {
                user = this.getUser((Player)cSender);
            }
            else if (cSender instanceof BlockCommandSender) {
                final BlockCommandSender bsender = (BlockCommandSender)cSender;
                bSenderBlock = bsender.getBlock();
            }
            if (bSenderBlock != null) {
                if (this.getSettings().logCommandBlockCommands()) {
                    Essentials.LOGGER.log(Level.INFO, "CommandBlock at " + bSenderBlock.getX() + "," + bSenderBlock.getY() + "," + bSenderBlock.getZ() + " issued server command: /" + commandLabel + " " + EssentialsCommand.getFinalArg(args, 0));
                }
            }
            else if (user == null) {
                Essentials.LOGGER.log(Level.INFO, cSender.getName() + " issued server command: /" + commandLabel + " " + EssentialsCommand.getFinalArg(args, 0));
            }
            final CommandSource sender = new CommandSource(this, cSender);
            if (user != null && !this.getSettings().isCommandDisabled("mail") && !command.getName().equals("mail") && user.isAuthorized("essentials.mail")) {
                user.notifyOfMail();
            }
            if (commandLabel.equalsIgnoreCase("essversion")) {
                sender.sendMessage("This server is running Essentials " + this.getDescription().getVersion());
                return true;
            }
            if (this.getSettings().isCommandDisabled(commandLabel)) {
                final Command newCmd = this.provider(KnownCommandsProvider.class).getKnownCommands().get(commandLabel);
                if (newCmd != null && (!(newCmd instanceof PluginIdentifiableCommand) || !this.isEssentialsPlugin(((PluginIdentifiableCommand)newCmd).getPlugin()))) {
                    return newCmd.execute(cSender, commandLabel, args);
                }
                sender.sendTl("commandDisabled", commandLabel);
                return true;
            }
            else {
                IEssentialsCommand cmd;
                try {
                    cmd = this.loadCommand(commandPath, command.getName(), module, classLoader);
                }
                catch (final Exception ex2) {
                    sender.sendTl("commandNotLoaded", commandLabel);
                    Essentials.LOGGER.log(Level.SEVERE, AdventureUtil.miniToLegacy(I18n.tlLiteral("commandNotLoaded", commandLabel)), ex2);
                    return true;
                }
                if (user != null && !user.isAuthorized(cmd, permissionPrefix)) {
                    Essentials.LOGGER.log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("deniedAccessCommand", user.getName())));
                    user.sendTl("noAccessCommand", new Object[0]);
                    return true;
                }
                if (user != null && user.isJailed() && !user.isAuthorized(cmd, "essentials.jail.allow.")) {
                    if (user.getJailTimeout() > 0L) {
                        user.sendTl("playerJailedFor", user.getName(), user.getFormattedJailTime());
                    }
                    else {
                        user.sendTl("jailMessage", new Object[0]);
                    }
                    return true;
                }
                try {
                    if (user == null) {
                        cmd.run(this.getServer(), sender, commandLabel, command, args);
                    }
                    else {
                        cmd.run(this.getServer(), user, commandLabel, command, args);
                    }
                    return true;
                }
                catch (final NoChargeException | QuietAbortException ex2) {
                    return true;
                }
                catch (final NotEnoughArgumentsException ex3) {
                    if (this.getSettings().isVerboseCommandUsages() && !cmd.getUsageStrings().isEmpty()) {
                        sender.sendTl("commandHelpLine1", commandLabel);
                        String description = command.getDescription();
                        try {
                            description = sender.tl(command.getName() + "CommandDescription", new Object[0]);
                        }
                        catch (final MissingResourceException ex5) {}
                        sender.sendTl("commandHelpLine2", description);
                        sender.sendTl("commandHelpLine3", new Object[0]);
                        for (final Map.Entry<String, String> usage : cmd.getUsageStrings().entrySet()) {
                            sender.sendTl("commandHelpLineUsage", AdventureUtil.parsed(usage.getKey().replace("<command>", commandLabel)), AdventureUtil.parsed(usage.getValue()));
                        }
                    }
                    else {
                        sender.sendMessage(command.getDescription());
                        sender.sendMessage(command.getUsage().replace("<command>", commandLabel));
                    }
                    if (!ex3.getMessage().isEmpty()) {
                        sender.sendComponent(((ComponentSerializer<I, Component, String>)AdventureUtil.miniMessage()).deserialize(ex3.getMessage()));
                    }
                    if (ex3.getCause() != null && this.settings.isDebug()) {
                        ex3.getCause().printStackTrace();
                    }
                    return true;
                }
                catch (final Exception ex2) {
                    this.showError(sender, ex2, commandLabel);
                    if (this.settings.isDebug()) {
                        ex2.printStackTrace();
                    }
                    return true;
                }
            }
        }
        catch (final Throwable ex4) {
            Essentials.LOGGER.log(Level.SEVERE, AdventureUtil.miniToLegacy(I18n.tlLiteral("commandFailed", commandLabel)), ex4);
            return true;
        }
    }
    
    private boolean isEssentialsPlugin(final Plugin plugin) {
        return plugin.getDescription().getMain().contains("com.earth2me.essentials") || plugin.getDescription().getMain().contains("net.essentialsx");
    }
    
    public void cleanupOpenInventories() {
        final InventoryViewProvider provider = this.provider(InventoryViewProvider.class);
        for (final User user : this.getOnlineUsers()) {
            if (user.isRecipeSee()) {
                final InventoryView view = user.getBase().getOpenInventory();
                provider.getTopInventory(view).clear();
                provider.close(view);
                user.setRecipeSee(false);
            }
            if (user.isInvSee() || user.isEnderSee()) {
                provider.close(user.getBase().getOpenInventory());
                user.setInvSee(false);
                user.setEnderSee(false);
            }
        }
    }
    
    public void showError(final CommandSource sender, final Throwable exception, final String commandLabel) {
        if (exception instanceof TranslatableException) {
            final String tlMessage = sender.tl(((TranslatableException)exception).getTlKey(), ((TranslatableException)exception).getArgs());
            sender.sendTl("errorWithMessage", AdventureUtil.parsed(tlMessage));
        }
        else {
            sender.sendTl("errorWithMessage", exception.getMessage());
        }
        if (this.getSettings().isDebug()) {
            Essentials.LOGGER.log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("errorCallingCommand", commandLabel)), exception);
        }
    }
    
    public BukkitScheduler getScheduler() {
        return this.getServer().getScheduler();
    }
    
    public IJails getJails() {
        return this.jails;
    }
    
    public Warps getWarps() {
        return this.warps;
    }
    
    public Worth getWorth() {
        return this.worth;
    }
    
    public Backup getBackup() {
        return this.backup;
    }
    
    public Kits getKits() {
        return this.kits;
    }
    
    public RandomTeleport getRandomTeleport() {
        return this.randomTeleport;
    }
    
    public UpdateChecker getUpdateChecker() {
        return this.updateChecker;
    }
    
    @Deprecated
    public User getUser(final Object base) {
        if (base instanceof Player) {
            return this.getUser((Player)base);
        }
        if (base instanceof OfflinePlayer) {
            return this.getUser(((OfflinePlayer)base).getUniqueId());
        }
        if (base instanceof UUID) {
            return this.getUser((UUID)base);
        }
        if (base instanceof String) {
            return this.getOfflineUser((String)base);
        }
        return null;
    }
    
    public User getUser(final String base) {
        return this.getOfflineUser(base);
    }
    
    public User getUser(final UUID base) {
        return this.userMap.getUser(base);
    }
    
    public User getOfflineUser(final String name) {
        return this.userMap.getUser(name);
    }
    
    public User matchUser(final Server server, final User sourceUser, final String searchTerm, final Boolean getHidden, final boolean getOffline) throws PlayerNotFoundException {
        Player exPlayer;
        try {
            exPlayer = server.getPlayer(UUID.fromString(searchTerm));
        }
        catch (final IllegalArgumentException ex) {
            if (getOffline) {
                exPlayer = server.getPlayerExact(searchTerm);
            }
            else {
                exPlayer = server.getPlayer(searchTerm);
            }
        }
        User user;
        if (exPlayer != null) {
            user = this.getUser(exPlayer);
        }
        else {
            user = this.getUser(searchTerm);
        }
        if (user == null) {
            final List<Player> matches = server.matchPlayer(searchTerm);
            if (matches.isEmpty()) {
                final String matchText = searchTerm.toLowerCase(Locale.ENGLISH);
                for (final User userMatch : this.getOnlineUsers()) {
                    if (getHidden || this.canInteractWith(sourceUser, userMatch)) {
                        final String displayName = FormatUtil.stripFormat(userMatch.getDisplayName()).toLowerCase(Locale.ENGLISH);
                        if (displayName.contains(matchText)) {
                            return userMatch;
                        }
                        continue;
                    }
                }
            }
            else {
                for (final Player player : matches) {
                    final User userMatch = this.getUser(player);
                    if (userMatch.getDisplayName().startsWith(searchTerm) && (getHidden || this.canInteractWith(sourceUser, userMatch))) {
                        return userMatch;
                    }
                }
                final User userMatch2 = this.getUser(matches.get(0));
                if (getHidden || this.canInteractWith(sourceUser, userMatch2)) {
                    return userMatch2;
                }
            }
            throw new PlayerNotFoundException();
        }
        if (!getOffline && !user.getBase().isOnline()) {
            throw new PlayerNotFoundException();
        }
        if (getHidden || this.canInteractWith(sourceUser, user)) {
            return user;
        }
        if (getOffline && user.getName().equalsIgnoreCase(searchTerm)) {
            return user;
        }
        throw new PlayerNotFoundException();
    }
    
    public boolean canInteractWith(final CommandSource interactor, final User interactee) {
        if (interactor == null) {
            return !interactee.isHidden();
        }
        return !interactor.isPlayer() || this.canInteractWith(this.getUser(interactor.getPlayer()), interactee);
    }
    
    public boolean canInteractWith(final User interactor, final User interactee) {
        if (interactor == null) {
            return !interactee.isHidden();
        }
        return interactor.equals(interactee) || !interactee.isHiddenFrom(interactor.getBase());
    }
    
    public User getUser(final Player base) {
        if (base == null) {
            return null;
        }
        if (this.userMap == null) {
            Essentials.LOGGER.log(Level.WARNING, "Essentials userMap not initialized");
            return null;
        }
        final User user = this.userMap.getUser(base);
        if (base.getClass() != UUIDPlayer.class || user.getBase() == null) {
            user.update(base);
        }
        return user;
    }
    
    private void handleCrash(final Throwable exception) {
        final PluginManager pm = this.getServer().getPluginManager();
        getWrappedLogger().log(Level.SEVERE, exception.toString(), exception);
        pm.registerEvents((Listener)new Listener() {
            @EventHandler(priority = EventPriority.LOW)
            public void onPlayerJoin(final PlayerJoinEvent event) {
                event.getPlayer().sendMessage("Essentials failed to load, read the log file.");
            }
        }, (Plugin)this);
        for (final Player player : this.getOnlinePlayers()) {
            player.sendMessage("Essentials failed to load, read the log file.");
        }
        this.setEnabled(false);
    }
    
    public World getWorld(final String name) {
        if (name.matches("[0-9]+")) {
            final int worldId = Integer.parseInt(name);
            if (worldId < this.getServer().getWorlds().size()) {
                return this.getServer().getWorlds().get(worldId);
            }
        }
        return this.getServer().getWorld(name);
    }
    
    public void addReloadListener(final IConf listener) {
        this.confList.add(listener);
    }
    
    public int broadcastMessage(final String message) {
        return this.broadcastMessage(null, null, message, true, null);
    }
    
    public int broadcastMessage(final IUser sender, final String message) {
        return this.broadcastMessage(sender, null, message, false, null);
    }
    
    public int broadcastMessage(final IUser sender, final String message, final Predicate<IUser> shouldExclude) {
        return this.broadcastMessage(sender, null, message, false, shouldExclude);
    }
    
    public int broadcastMessage(final String permission, final String message) {
        return this.broadcastMessage(null, permission, message, false, null);
    }
    
    private int broadcastMessage(final IUser sender, final String permission, final String message, final boolean keywords, final Predicate<IUser> shouldExclude) {
        if (sender != null && sender.isHidden()) {
            return 0;
        }
        IText broadcast = new SimpleTextInput(message);
        final Collection<Player> players = this.getOnlinePlayers();
        for (final Player player : players) {
            final User user = this.getUser(player);
            if ((permission == null && (sender == null || !user.isIgnoredPlayer(sender))) || (permission != null && user.isAuthorized(permission))) {
                if (shouldExclude != null && shouldExclude.test(user)) {
                    continue;
                }
                if (keywords) {
                    broadcast = new KeywordReplacer(broadcast, new CommandSource(this, (CommandSender)player), this, false);
                }
                for (final String messageText : broadcast.getLines()) {
                    user.sendMessage(messageText);
                }
            }
        }
        return players.size();
    }
    
    public void broadcastTl(final String tlKey, final Object... args) {
        this.broadcastTl(null, null, false, tlKey, args);
    }
    
    public void broadcastTl(final IUser sender, final String tlKey, final Object... args) {
        this.broadcastTl(sender, null, false, tlKey, args);
    }
    
    public void broadcastTl(final IUser sender, final String permission, final String tlKey, final Object... args) {
        this.broadcastTl(sender, u -> !u.isAuthorized(permission), false, tlKey, args);
    }
    
    public void broadcastTl(final IUser sender, final Predicate<IUser> shouldExclude, final String tlKey, final Object... args) {
        this.broadcastTl(sender, shouldExclude, false, tlKey, args);
    }
    
    public void broadcastTl(final IUser sender, final Predicate<IUser> shouldExclude, final boolean parseKeywords, final String tlKey, final Object... args) {
        if (sender != null && sender.isHidden()) {
            return;
        }
        for (final User user : this.getOnlineUsers()) {
            if (sender != null && user.isIgnoredPlayer(sender)) {
                continue;
            }
            if (shouldExclude != null && shouldExclude.test(user)) {
                continue;
            }
            Object[] processedArgs;
            if (parseKeywords) {
                processedArgs = I18n.mutateArgs(args, s -> {
                    new KeywordReplacer(new SimpleTextInput(s.toString()), new CommandSource(this, (CommandSender)user.getBase()), this, false);
                    final KeywordReplacer keywordReplacer;
                    return (String)keywordReplacer.getLines().get(0);
                });
            }
            else {
                processedArgs = args;
            }
            user.sendTl(tlKey, processedArgs);
        }
    }
    
    public BukkitTask runTaskAsynchronously(final Runnable run) {
        return this.getScheduler().runTaskAsynchronously((Plugin)this, run);
    }
    
    public BukkitTask runTaskLaterAsynchronously(final Runnable run, final long delay) {
        return this.getScheduler().runTaskLaterAsynchronously((Plugin)this, run, delay);
    }
    
    public BukkitTask runTaskTimerAsynchronously(final Runnable run, final long delay, final long period) {
        return this.getScheduler().runTaskTimerAsynchronously((Plugin)this, run, delay, period);
    }
    
    public int scheduleSyncDelayedTask(final Runnable run) {
        return this.getScheduler().scheduleSyncDelayedTask((Plugin)this, run);
    }
    
    public int scheduleSyncDelayedTask(final Runnable run, final long delay) {
        return this.getScheduler().scheduleSyncDelayedTask((Plugin)this, run, delay);
    }
    
    public int scheduleSyncRepeatingTask(final Runnable run, final long delay, final long period) {
        return this.getScheduler().scheduleSyncRepeatingTask((Plugin)this, run, delay, period);
    }
    
    public PermissionsHandler getPermissionsHandler() {
        return this.permissionsHandler;
    }
    
    public AlternativeCommandsHandler getAlternativeCommandsHandler() {
        return this.alternativeCommandsHandler;
    }
    
    public IItemDb getItemDb() {
        return this.itemDb;
    }
    
    @Deprecated
    public UserMap getUserMap() {
        return this.legacyUserMap;
    }
    
    public ModernUserMap getUsers() {
        return this.userMap;
    }
    
    public BalanceTop getBalanceTop() {
        return this.balanceTop;
    }
    
    public I18n getI18n() {
        return this.i18n;
    }
    
    public EssentialsTimer getTimer() {
        return this.timer;
    }
    
    public MailService getMail() {
        return this.mail;
    }
    
    public List<String> getVanishedPlayers() {
        return Collections.unmodifiableList((List<? extends String>)new ArrayList<String>(this.vanishedPlayers));
    }
    
    public Collection<String> getVanishedPlayersNew() {
        return this.vanishedPlayers;
    }
    
    public Collection<Player> getOnlinePlayers() {
        return this.getServer().getOnlinePlayers();
    }
    
    public Iterable<User> getOnlineUsers() {
        final List<User> onlineUsers = new ArrayList<User>();
        for (final Player player : this.getOnlinePlayers()) {
            onlineUsers.add(this.getUser(player));
        }
        return onlineUsers;
    }
    
    public CustomItemResolver getCustomItemResolver() {
        return this.customItemResolver;
    }
    
    public PluginCommand getPluginCommand(final String cmd) {
        return this.getCommand(cmd);
    }
    
    public BukkitAudiences getBukkitAudience() {
        return this.bukkitAudience;
    }
    
    private AbstractItemDb getItemDbFromConfig() {
        final String setting = this.settings.getItemDbType();
        if (setting.equalsIgnoreCase("json")) {
            return new FlatItemDb(this);
        }
        if (setting.equalsIgnoreCase("csv")) {
            return new LegacyItemDb(this);
        }
        final VersionUtil.BukkitVersion version = VersionUtil.getServerBukkitVersion();
        if (version.isHigherThanOrEqualTo(VersionUtil.v1_13_0_R01)) {
            return new FlatItemDb(this);
        }
        return new LegacyItemDb(this);
    }
    
    static {
        BUKKIT_LOGGER = Logger.getLogger("Essentials");
        Essentials.LOGGER = null;
        Essentials.TESTING = false;
        EconomyLayers.init();
    }
    
    private static class EssentialsWorldListener implements Listener, Runnable
    {
        private final transient IEssentials ess;
        
        EssentialsWorldListener(final IEssentials ess) {
            this.ess = ess;
        }
        
        @EventHandler(priority = EventPriority.LOW)
        public void onWorldLoad(final WorldLoadEvent event) {
            PermissionsDefaults.registerBackDefaultFor(event.getWorld());
        }
        
        public void run() {
            this.ess.reload();
        }
    }
}
