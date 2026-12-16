// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.plugin;

import net.skinsrestorer.shared.subjects.SRCommandSender;
import net.skinsrestorer.shared.connections.ServiceCheckerService;
import net.skinsrestorer.shared.log.SRChatColor;
import net.skinsrestorer.shared.floodgate.FloodgateUtil;
import net.skinsrestorer.shared.utils.ReflectionUtil;
import net.skinsrestorer.shared.storage.CacheStorageImpl;
import net.skinsrestorer.api.storage.CacheStorage;
import net.skinsrestorer.shared.connections.MojangAPIImpl;
import net.skinsrestorer.api.connections.MojangAPI;
import net.skinsrestorer.shared.connections.MineSkinAPIImpl;
import net.skinsrestorer.api.connections.MineSkinAPI;
import net.skinsrestorer.shared.api.event.EventBusImpl;
import java.lang.reflect.Field;
import net.skinsrestorer.shadow.bstats.charts.SimplePie;
import net.skinsrestorer.shadow.bstats.charts.CustomChart;
import net.skinsrestorer.shadow.bstats.charts.SingleLineChart;
import net.skinsrestorer.shared.utils.MetricsCounter;
import net.skinsrestorer.shadow.bstats.MetricsBase;
import net.skinsrestorer.api.property.SkinApplier;
import net.skinsrestorer.shared.api.SharedSkinApplier;
import net.skinsrestorer.api.storage.SkinStorage;
import net.skinsrestorer.shared.storage.PlayerStorageImpl;
import net.skinsrestorer.api.storage.PlayerStorage;
import net.skinsrestorer.shared.api.PlatformWrapper;
import net.skinsrestorer.shared.api.SkinApplierAccess;
import net.skinsrestorer.api.SkinsRestorerProvider;
import net.skinsrestorer.shared.api.SharedSkinsRestorer;
import net.skinsrestorer.api.SkinsRestorer;
import net.skinsrestorer.shared.update.UpdateCheckInit;
import java.sql.SQLException;
import net.skinsrestorer.shared.exception.InitializeException;
import net.skinsrestorer.shared.storage.adapter.file.FileAdapter;
import net.skinsrestorer.shared.storage.adapter.StorageAdapter;
import net.skinsrestorer.shared.storage.adapter.AdapterReference;
import net.skinsrestorer.shared.storage.adapter.mysql.MySQLAdapter;
import net.skinsrestorer.shared.storage.adapter.mysql.MySQLProvider;
import net.skinsrestorer.shared.storage.SkinStorageImpl;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import net.skinsrestorer.shared.utils.SRHelpers;
import java.io.IOException;
import net.skinsrestorer.shared.subjects.messages.MessageLoader;
import net.skinsrestorer.shared.config.ConfigMigratorService;
import net.skinsrestorer.shadow.configme.migration.MigrationService;
import net.skinsrestorer.shadow.configme.SettingsHolder;
import net.skinsrestorer.shared.config.DevConfig;
import net.skinsrestorer.shared.config.AdvancedConfig;
import net.skinsrestorer.shared.config.APIConfig;
import net.skinsrestorer.shared.config.LoginConfig;
import net.skinsrestorer.shared.config.ServerConfig;
import net.skinsrestorer.shared.config.StorageConfig;
import net.skinsrestorer.shared.config.GUIConfig;
import net.skinsrestorer.shared.config.DatabaseConfig;
import net.skinsrestorer.shared.config.MessageConfig;
import net.skinsrestorer.shared.config.CommentsConfig;
import net.skinsrestorer.shadow.configme.SettingsManagerBuilder;
import java.util.UUID;
import java.util.Optional;
import net.skinsrestorer.shared.subjects.permissions.PermissionRegistry;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.messages.Message;
import net.skinsrestorer.shared.config.ProxyConfig;
import net.skinsrestorer.shared.subjects.SRProxyPlayer;
import net.skinsrestorer.shared.commands.ProxyGUICommand;
import net.skinsrestorer.shared.commands.ServerGUICommand;
import net.skinsrestorer.shared.commands.SkinCommand;
import net.skinsrestorer.shared.config.CommandConfig;
import net.skinsrestorer.shared.commands.SRCommand;
import java.util.concurrent.TimeUnit;
import java.util.Objects;
import net.skinsrestorer.shared.storage.CooldownStorage;
import net.skinsrestorer.shared.commands.library.CommandPlatform;
import net.skinsrestorer.shared.commands.library.CommandManager;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import java.util.ArrayList;
import java.util.List;
import net.skinsrestorer.shadow.injector.Injector;
import java.nio.file.Path;
import net.skinsrestorer.shared.log.SRLogger;

public class SRPlugin
{
    private static final String USER_AGENT = "SkinsRestorer/%s (%s)";
    private static final boolean unitTest;
    private final SRPlatformAdapter<?, ?> adapter;
    private final SRLogger logger;
    private final Path dataFolder;
    private final Injector injector;
    private final List<Runnable> shutdownHooks;
    private boolean outdated;
    private boolean updaterInitialized;
    
    public SRPlugin(final Injector injector, final Path dataFolder) {
        this.shutdownHooks = new ArrayList<Runnable>();
        this.outdated = false;
        this.updaterInitialized = false;
        injector.register(SRPlugin.class, this);
        this.injector = injector;
        this.adapter = injector.getSingleton(SRPlatformAdapter.class);
        this.logger = injector.getSingleton(SRLogger.class);
        this.dataFolder = dataFolder;
    }
    
    public void initCommands() {
        final CommandManager<?> manager = new CommandManager<Object>(this.adapter, this.logger, this.injector.getSingleton(SkinsRestorerLocale.class), this.injector.getSingleton(SettingsManager.class));
        this.injector.register(CommandManager.class, manager);
        this.registerConditions(manager);
        final SRPlatformAdapter<?, ?> adapter = this.adapter;
        final CooldownStorage obj = this.injector.getSingleton(CooldownStorage.class);
        Objects.requireNonNull(obj);
        adapter.runRepeatAsync(obj::cleanup, 60, 60, TimeUnit.SECONDS);
        manager.registerCommand(this.injector.newInstance(SRCommand.class));
        final SettingsManager settings = this.injector.getSingleton(SettingsManager.class);
        if (!settings.getProperty(CommandConfig.DISABLE_SKIN_COMMAND)) {
            manager.registerCommand(this.injector.newInstance(SkinCommand.class));
        }
        if (!settings.getProperty(CommandConfig.DISABLE_GUI_COMMAND)) {
            if (this.injector.getIfAvailable(SRServerPlugin.class) != null) {
                manager.registerCommand(this.injector.newInstance(ServerGUICommand.class));
            }
            else {
                if (this.injector.getIfAvailable(SRProxyPlugin.class) == null) {
                    throw new IllegalStateException("Unknown platform");
                }
                manager.registerCommand(this.injector.newInstance(ProxyGUICommand.class));
            }
        }
    }
    
    private void registerConditions(final CommandManager<?> manager) {
        final SettingsManager settings = this.injector.getSingleton(SettingsManager.class);
        final CooldownStorage cooldownStorage = this.injector.getSingleton(CooldownStorage.class);
        manager.registerCondition("allowed-server", sender -> {
            if (sender instanceof SRProxyPlayer) {
                final SRProxyPlayer proxyPlayer = (SRProxyPlayer)sender;
                if (!settings.getProperty(ProxyConfig.NOT_ALLOWED_COMMAND_SERVERS_ENABLED)) {
                    return true;
                }
                else {
                    final Optional<String> optional = proxyPlayer.getCurrentServer();
                    if (optional.isPresent() ^ true) {
                        if (!settings.getProperty(ProxyConfig.NOT_ALLOWED_COMMAND_SERVERS_IF_NONE_BLOCK_COMMAND)) {
                            sender.sendMessage(Message.NOT_CONNECTED_TO_SERVER, new TagResolver[0]);
                            return false;
                        }
                        else {
                            return true;
                        }
                    }
                    else {
                        final String server = optional.get();
                        final boolean inList = settings.getProperty(ProxyConfig.NOT_ALLOWED_COMMAND_SERVERS).contains(server);
                        final boolean shouldBlock = settings.getProperty(ProxyConfig.NOT_ALLOWED_COMMAND_SERVERS_ALLOWLIST) != inList;
                        if (shouldBlock) {
                            sender.sendMessage(Message.COMMAND_SERVER_NOT_ALLOWED_MESSAGE, Placeholder.unparsed("server", server));
                            return false;
                        }
                        else {
                            return true;
                        }
                    }
                }
            }
            else {
                return true;
            }
        });
        manager.registerCondition("cooldown", sender -> {
            if (sender instanceof SRPlayer) {
                final SRPlayer player = (SRPlayer)sender;
                final UUID senderUUID = player.getUniqueId();
                if (!sender.hasPermission(PermissionRegistry.BYPASS_COOLDOWN) && cooldownStorage.hasCooldown(senderUUID)) {
                    sender.sendMessage(Message.SKIN_COOLDOWN, Placeholder.parsed("time", String.valueOf(cooldownStorage.getCooldownSeconds(senderUUID))));
                    return false;
                }
            }
            return true;
        });
    }
    
    public void loadConfig() {
        SettingsManager settings = this.injector.getIfAvailable(SettingsManager.class);
        if (settings == null) {
            settings = SettingsManagerBuilder.withYamlFile(this.dataFolder.resolve("config.yml")).configurationData(CommentsConfig.class, MessageConfig.class, DatabaseConfig.class, CommandConfig.class, GUIConfig.class, StorageConfig.class, ProxyConfig.class, ServerConfig.class, LoginConfig.class, APIConfig.class, AdvancedConfig.class, DevConfig.class).migrationService(this.injector.getSingleton(ConfigMigratorService.class)).create();
            this.injector.register(SettingsManager.class, settings);
        }
        else {
            settings.reload();
        }
        this.logger.setDebug(settings.getProperty(DevConfig.DEBUG) || SRPlugin.unitTest);
        this.revertSettings(settings);
    }
    
    private void revertSettings(final SettingsManager settings) {
        if (settings.getProperty(StorageConfig.DEFAULT_SKINS_ENABLED) && settings.getProperty(StorageConfig.DEFAULT_SKINS).isEmpty()) {
            this.logger.warning("[Config] No DefaultSkins configured! Disabling DefaultSkins.");
            settings.setProperty(StorageConfig.DEFAULT_SKINS_ENABLED, false);
        }
        if (settings.getProperty(CommandConfig.DISABLED_SKINS_ENABLED) && settings.getProperty(CommandConfig.DISABLED_SKINS).isEmpty()) {
            this.logger.warning("[Config] No DisabledSkins configured! Disabling DisabledSkins.");
            settings.setProperty(CommandConfig.DISABLED_SKINS_ENABLED, false);
        }
        if (settings.getProperty(CommandConfig.RESTRICT_SKIN_URLS_ENABLED) && settings.getProperty(CommandConfig.RESTRICT_SKIN_URLS_LIST).isEmpty()) {
            this.logger.warning("[Config] No RestrictSkinUrls configured! Disabling RestrictSkinUrls.");
            settings.setProperty(CommandConfig.RESTRICT_SKIN_URLS_ENABLED, false);
        }
        if (settings.getProperty(CommandConfig.FORCE_DEFAULT_PERMISSIONS)) {
            if (this.adapter.supportsDefaultPermissions()) {
                this.logger.debug("Disabling enforcing default permissions");
                settings.setProperty(CommandConfig.FORCE_DEFAULT_PERMISSIONS, false);
            }
            else {
                this.logger.info("Enforcing default permissions plugin-side due to platform limitations.");
            }
        }
        if (!settings.getProperty(GUIConfig.CUSTOM_GUI_ENABLED)) {
            settings.setProperty(GUIConfig.CUSTOM_GUI_ONLY, false);
        }
        if (!settings.getProperty(ServerConfig.DISMOUNT_PLAYER_ON_UPDATE)) {
            settings.setProperty(ServerConfig.REMOUNT_PLAYER_ON_UPDATE, false);
        }
    }
    
    public void loadLocales() throws IOException {
        this.injector.getSingleton(MessageLoader.class).loadMessages();
    }
    
    public void moveOldFiles() {
        try {
            SRHelpers.renameFile(this.dataFolder, "Archive", "archive");
        }
        catch (final IOException e) {
            this.logger.warning("Failed to rename Archive folder to lowercase.", e);
        }
        this.moveToArchive(this.dataFolder.resolve("messages.yml"));
        this.moveToArchive(this.dataFolder.resolve("command-messages.properties"));
        this.moveToArchive(this.dataFolder.resolve("command.properties"));
        this.moveToArchive(this.dataFolder.resolve("languages"));
    }
    
    public void moveToArchive(final Path path) {
        if (!Files.exists(path, new LinkOption[0])) {
            return;
        }
        this.logger.info("Moving old file " + path.getFileName() + " to archive folder.");
        final Path archive = this.dataFolder.resolve("archive");
        final Path target = archive.resolve((Object)path.getFileName().toString() + "_" + SRHelpers.getEpochSecond());
        try {
            Files.createDirectories(archive, (FileAttribute<?>[])new FileAttribute[0]);
            Files.move(path, target, StandardCopyOption.REPLACE_EXISTING);
        }
        catch (final IOException e) {
            this.logger.warning("Failed to move old file " + path.getFileName() + " to archive folder.", e);
        }
    }
    
    public void loadStorage() throws InitializeException {
        final SkinStorageImpl skinStorage = this.injector.getSingleton(SkinStorageImpl.class);
        final SettingsManager settings = this.injector.getSingleton(SettingsManager.class);
        try {
            if (settings.getProperty(DatabaseConfig.MYSQL_ENABLED)) {
                final MySQLProvider mySQLProvider = this.injector.getSingleton(MySQLProvider.class);
                mySQLProvider.initPool();
                final MySQLAdapter adapter = this.injector.getSingleton(MySQLAdapter.class);
                adapter.init();
                this.logger.info("Connected to MySQL!");
                this.injector.getSingleton(AdapterReference.class).setAdapter(adapter);
            }
            else {
                this.injector.getSingleton(AdapterReference.class).setAdapter(this.injector.getSingleton(FileAdapter.class));
            }
            final SRPlatformAdapter<?, ?> adapter2 = this.adapter;
            final SkinStorageImpl obj = skinStorage;
            Objects.requireNonNull(obj);
            adapter2.runAsync(obj::preloadDefaultSkins);
        }
        catch (final SQLException e) {
            this.logger.severe("§cCan't connect to MySQL! Disabling SkinsRestorer.", e);
            throw new InitializeException(e);
        }
    }
    
    public void initUpdateCheck(final UpdateCheckInit.InitCause cause) {
        if (this.updaterInitialized) {
            return;
        }
        this.updaterInitialized = true;
        this.injector.getSingleton(UpdateCheckInit.class).run(cause);
    }
    
    public void setOutdated() {
        this.outdated = true;
    }
    
    public void registerAPI() {
        final SkinsRestorer api = this.injector.getSingleton(SharedSkinsRestorer.class);
        SkinsRestorerProvider.setApi(api);
        this.injector.register(SkinsRestorer.class, api);
    }
    
    public <P> void registerSkinApplier(final SkinApplierAccess<P> skinApplier, final Class<P> playerClass, final PlatformWrapper<P> platformWrapper) {
        final SharedSkinApplier<P> sharedSkinApplier = new SharedSkinApplier<P>(playerClass, skinApplier, platformWrapper, this.injector.getSingleton(PlayerStorageImpl.class), this.injector.getSingleton(SkinStorageImpl.class));
        this.injector.register(SharedSkinApplier.class, sharedSkinApplier);
        this.injector.register(SkinApplier.class, sharedSkinApplier);
    }
    
    public void registerMetrics(final Object metricsParent) {
        MetricsBase metrics;
        try {
            final Field field = metricsParent.getClass().getDeclaredField("metricsBase");
            field.setAccessible(true);
            metrics = (MetricsBase)field.get(metricsParent);
        }
        catch (final ReflectiveOperationException e) {
            this.logger.warning("Failed to register metrics", e);
            return;
        }
        final MetricsCounter metricsCounter = this.injector.getSingleton(MetricsCounter.class);
        metrics.addCustomChart(new SingleLineChart("mineskin_calls", () -> metricsCounter.collect(MetricsCounter.Service.MINE_SKIN)));
        metrics.addCustomChart(new SingleLineChart("minetools_calls", () -> metricsCounter.collect(MetricsCounter.Service.MINE_TOOLS)));
        metrics.addCustomChart(new SingleLineChart("mojang_calls", () -> metricsCounter.collect(MetricsCounter.Service.MOJANG)));
        metrics.addCustomChart(new SingleLineChart("eclipse_uuid", () -> metricsCounter.collect(MetricsCounter.Service.ECLIPSE_UUID)));
        metrics.addCustomChart(new SingleLineChart("eclipse_profile", () -> metricsCounter.collect(MetricsCounter.Service.ECLIPSE_PROFILE)));
        final MetricsBase metricsBase = metrics;
        final String chartId = "uses_mysql";
        final MetricsCounter obj = metricsCounter;
        Objects.requireNonNull(obj);
        metricsBase.addCustomChart(new SimplePie(chartId, obj::usesMySQL));
        final MetricsBase metricsBase2 = metrics;
        final String chartId2 = "proxy_mode";
        final MetricsCounter obj2 = metricsCounter;
        Objects.requireNonNull(obj2);
        metricsBase2.addCustomChart(new SimplePie(chartId2, obj2::isProxyMode));
    }
    
    public void startup(final Class<? extends SRPlatformInit> initClass) throws Exception {
        final SRServerPlugin serverPlugin = this.injector.getIfAvailable(SRServerPlugin.class);
        final SRProxyPlugin proxyPlugin = this.injector.getIfAvailable(SRProxyPlugin.class);
        this.loadConfig();
        if (!SRPlugin.unitTest) {
            this.registerMetrics(this.adapter.createMetricsInstance());
        }
        this.injector.getSingleton(EventBusImpl.class);
        if (serverPlugin != null) {
            serverPlugin.checkProxyMode();
        }
        this.moveOldFiles();
        this.loadLocales();
        this.injector.register((Class<? super Object>)MineSkinAPI.class, (Object)this.injector.getSingleton((Class<T>)MineSkinAPIImpl.class));
        this.injector.register((Class<? super Object>)MojangAPI.class, (Object)this.injector.getSingleton((Class<T>)MojangAPIImpl.class));
        this.injector.register((Class<? super Object>)CacheStorage.class, (Object)this.injector.getSingleton((Class<T>)CacheStorageImpl.class));
        this.injector.register((Class<? super Object>)SkinStorage.class, (Object)this.injector.getSingleton((Class<T>)SkinStorageImpl.class));
        this.injector.register((Class<? super Object>)PlayerStorage.class, (Object)this.injector.getSingleton((Class<T>)PlayerStorageImpl.class));
        final SRPlatformInit platformInit = this.injector.newInstance(initClass);
        platformInit.initSkinApplier();
        platformInit.checkPluginSupport();
        platformInit.prePlatformInit();
        if (serverPlugin != null) {
            serverPlugin.startupPlatform((SRServerPlatformInit)platformInit);
        }
        else {
            if (proxyPlugin == null) {
                throw new IllegalStateException("No platform class available!");
            }
            proxyPlugin.startupPlatform((SRProxyPlatformInit)platformInit);
        }
        if (ReflectionUtil.classExists("org.geysermc.floodgate.api.FloodgateApi")) {
            FloodgateUtil.registerListener(this.injector);
        }
        this.runJavaCheck();
        this.initUpdateCheck(UpdateCheckInit.InitCause.STARTUP);
        if (serverPlugin == null || !serverPlugin.isProxyMode()) {
            this.adapter.runAsync(this::runServiceCheck);
        }
    }
    
    private void runJavaCheck() {
        try {
            final int version = SRHelpers.getJavaVersion();
            if (version >= 17) {
                return;
            }
            this.logger.warning(SRChatColor.YELLOW + "Your Java version \"" + version + "\" is not supported! SkinsRestorer now uses Java 17 primarily.");
            this.logger.warning(SRChatColor.YELLOW + "The plugin was \"downgraded\" to Java 1.8 (Java 8) to ensure compatibility with your server, but it may cause issues.");
            this.logger.warning(SRChatColor.YELLOW + "The plugin still works, but it may have Java version related issues.");
            this.logger.warning(SRChatColor.YELLOW + "Please update your server Java version to 17 or higher to get the best performance, security and to avoid issues with SkinsRestorer.");
        }
        catch (final Exception e) {
            this.logger.warning("Failed to parse Java version.", e);
        }
    }
    
    private void runServiceCheck() {
        final ServiceCheckerService.ServiceCheckResponse response = this.injector.getSingleton(ServiceCheckerService.class).checkServices();
        if (response.minOneServiceUnavailable()) {
            this.logger.info("§c[§4Critical§c] ------------------[§2SkinsRestorer §cis §c§l§nOFFLINE§r§c] -------------------------");
            this.logger.info("§c[§4Critical§c] §cPlugin currently can't fetch new skins due to blocked connection!");
            this.logger.info("§c[§4Critical§c] §cSee https://skinsrestorer.net/firewall for steps to resolve your issue!");
            this.logger.info("§c[§4Critical§c] ----------------------------------------------------------------------");
        }
    }
    
    public String getUserAgent() {
        return String.format("SkinsRestorer/%s (%s)", "15.0.13", this.adapter.getPlatform());
    }
    
    public void shutdown() {
        this.adapter.shutdownCleanup();
        this.shutdownHooks.forEach(Runnable::run);
    }
    
    public static boolean isUnitTest() {
        return SRPlugin.unitTest;
    }
    
    public Path getDataFolder() {
        return this.dataFolder;
    }
    
    public List<Runnable> getShutdownHooks() {
        return this.shutdownHooks;
    }
    
    public boolean isOutdated() {
        return this.outdated;
    }
    
    public boolean isUpdaterInitialized() {
        return this.updaterInitialized;
    }
    
    static {
        unitTest = (System.getProperty("sr.unit.test") != null);
    }
}
