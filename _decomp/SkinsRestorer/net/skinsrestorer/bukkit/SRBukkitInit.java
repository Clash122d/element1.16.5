// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit;

import net.skinsrestorer.bukkit.command.SRHelpTopic;
import org.bukkit.help.HelpTopic;
import org.bukkit.command.Command;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.bukkit.hooks.SRPlaceholderAPIExpansion;
import net.skinsrestorer.api.SkinsRestorerProvider;
import net.skinsrestorer.bukkit.listener.ServerMessageListener;
import org.bukkit.plugin.messaging.PluginMessageListener;
import net.skinsrestorer.bukkit.listener.InventoryListener;
import org.bukkit.plugin.SimplePluginManager;
import java.util.Map;
import org.bukkit.permissions.PermissionDefault;
import java.util.HashMap;
import net.skinsrestorer.shared.subjects.permissions.PermissionGroup;
import org.bukkit.permissions.Permission;
import net.skinsrestorer.shared.utils.ComponentHelper;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.permissions.PermissionRegistry;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.BufferedReader;
import java.nio.file.Path;
import java.io.IOException;
import java.io.Reader;
import org.bukkit.configuration.file.YamlConfiguration;
import java.nio.file.Files;
import java.util.concurrent.TimeUnit;
import net.skinsrestorer.bukkit.command.SRBukkitCommand;
import net.skinsrestorer.bukkit.listener.AdminInfoListener;
import net.skinsrestorer.bukkit.listener.PlayerResourcePackStatusListener;
import net.skinsrestorer.bukkit.listener.PlayerJoinListener;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import net.skinsrestorer.shared.config.AdvancedConfig;
import net.skinsrestorer.bukkit.paper.PaperPlayerJoinEvent;
import net.skinsrestorer.shared.info.ClassInfo;
import net.skinsrestorer.bukkit.refresher.SpigotSkinRefresher;
import net.skinsrestorer.bukkit.refresher.MappingSpigotSkinRefresher;
import net.skinsrestorer.bukkit.refresher.ViaRefreshProvider;
import net.skinsrestorer.bukkit.refresher.ViaWorkaround;
import net.skinsrestorer.bukkit.refresher.PaperSkinRefresher;
import net.skinsrestorer.shared.log.SRLogLevel;
import net.skinsrestorer.bukkit.v1_7.BukkitLegacyPropertyApplier;
import net.skinsrestorer.bukkit.utils.BukkitPropertyApplier;
import net.skinsrestorer.shared.utils.ReflectionUtil;
import net.skinsrestorer.api.semver.SemanticVersion;
import net.skinsrestorer.bukkit.utils.BukkitReflection;
import net.skinsrestorer.shared.log.SRChatColor;
import java.util.Objects;
import org.bukkit.entity.Player;
import net.skinsrestorer.shared.api.SkinApplierAccess;
import net.skinsrestorer.bukkit.refresher.SkinRefresher;
import net.skinsrestorer.bukkit.utils.SkinApplyBukkitAdapter;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import net.skinsrestorer.bukkit.wrapper.WrapperBukkit;
import org.bukkit.Server;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shadow.injector.Injector;
import net.skinsrestorer.shared.plugin.SRPlugin;
import net.skinsrestorer.shared.plugin.SRServerPlatformInit;

public class SRBukkitInit implements SRServerPlatformInit
{
    private final SRPlugin plugin;
    private final SRBukkitAdapter adapter;
    private final Injector injector;
    private final SRLogger logger;
    private final Server server;
    private final WrapperBukkit wrapper;
    private final SkinsRestorerLocale locale;
    private final SettingsManager settingsManager;
    
    @Override
    public void initSkinApplier() {
        this.injector.register(SkinApplyBukkitAdapter.class, this.selectSkinApplyAdapter());
        this.injector.register(SkinRefresher.class, this.detectRefresh());
        final SRPlugin plugin = this.plugin;
        final SkinApplierAccess skinApplier = this.injector.getSingleton(SkinApplierBukkit.class);
        final Class<Player> playerClass = Player.class;
        final WrapperBukkit wrapper = this.wrapper;
        Objects.requireNonNull(wrapper);
        plugin.registerSkinApplier(skinApplier, playerClass, wrapper::player);
        this.logger.info(SRChatColor.GREEN + "Running on Minecraft " + SRChatColor.YELLOW + BukkitReflection.SERVER_VERSION + SRChatColor.GREEN + ".");
        if (!BukkitReflection.SERVER_VERSION.isNewerThan(new SemanticVersion(1, 7, 10))) {
            this.logger.warning(SRChatColor.YELLOW + "Although SkinsRestorer allows using this ancient version, we will not provide full support for it. This version of Minecraft does not allow using all of SkinsRestorers features due to client side restrictions. Please be aware things WILL BREAK and not work!");
        }
    }
    
    private SkinApplyBukkitAdapter selectSkinApplyAdapter() {
        if (ReflectionUtil.classExists("com.mojang.authlib.GameProfile")) {
            this.logger.debug("Using BukkitPropertyApplier");
            return this.injector.getSingleton(BukkitPropertyApplier.class);
        }
        this.logger.debug("Using BukkitLegacyPropertyApplier");
        return this.injector.getSingleton(BukkitLegacyPropertyApplier.class);
    }
    
    private SkinRefresher detectRefresh() {
        if (SRPlugin.isUnitTest()) {
            return SkinRefresher.NO_OP;
        }
        if (this.isPaper()) {
            final boolean viaVersionExists = this.adapter.isPluginEnabled("ViaVersion");
            final boolean protocolSupportExists = this.adapter.isPluginEnabled("ProtocolSupport");
            if (viaVersionExists || protocolSupportExists) {
                this.logger.debug(SRLogLevel.WARNING, "Unsupported plugin (ViaVersion or ProtocolSupport) detected, forcing SpigotSkinRefresher");
                return this.selectSpigotRefresher();
            }
            try {
                this.logger.debug("Using PaperSkinRefresher");
                return this.injector.getSingleton(PaperSkinRefresher.class);
            }
            catch (final Exception e) {
                this.logger.severe("PaperSkinRefresher failed! (Are you using hybrid software?) Only limited support can be provided. Falling back to SpigotSkinRefresher.", e);
            }
        }
        return this.selectSpigotRefresher();
    }
    
    private SkinRefresher selectSpigotRefresher() {
        if (this.adapter.isPluginEnabled("ViaBackwards") && ViaWorkaround.isProtocolNewer()) {
            this.logger.debug("Activating ViaBackwards workaround.");
            this.injector.register((Class<? super Object>)ViaRefreshProvider.class, (Object)ViaWorkaround::sendCustomPacketVia);
        }
        else {
            this.injector.register(ViaRefreshProvider.class, ViaRefreshProvider.NO_OP);
        }
        if (BukkitReflection.SERVER_VERSION.isNewerThan(new SemanticVersion(1, 17, 1))) {
            this.logger.debug("Using MappingSpigotSkinRefresher");
            return this.injector.getSingleton(MappingSpigotSkinRefresher.class);
        }
        this.logger.debug("Using SpigotSkinRefresher");
        return this.injector.getSingleton(SpigotSkinRefresher.class);
    }
    
    private boolean isPaper() {
        if (!ClassInfo.get().isPaper() || !BukkitReflection.SERVER_VERSION.isNewerThan(new SemanticVersion(1, 11, 2))) {
            return false;
        }
        if (this.hasPaperMethods()) {
            return true;
        }
        this.logger.debug(SRLogLevel.WARNING, "Paper detected, but the methods are missing. Disabling Paper Refresher.");
        return false;
    }
    
    private boolean hasPaperMethods() {
        try {
            BukkitReflection.getBukkitClass("entity.CraftPlayer").getDeclaredMethod("refreshPlayer", (Class<?>[])new Class[0]);
            return true;
        }
        catch (final ReflectiveOperationException e) {
            return false;
        }
    }
    
    @Override
    public void initLoginProfileListener() {
        if (PaperPlayerJoinEvent.isAvailable() && this.settingsManager.getProperty(AdvancedConfig.ENABLE_PAPER_JOIN_LISTENER)) {
            this.logger.info("Using paper join listener!");
            this.server.getPluginManager().registerEvents((Listener)this.injector.newInstance((Class<Listener>)PaperPlayerJoinEvent.class), (Plugin)this.adapter.getPluginInstance());
        }
        else {
            this.server.getPluginManager().registerEvents((Listener)this.injector.newInstance((Class<Listener>)PlayerJoinListener.class), (Plugin)this.adapter.getPluginInstance());
            if (ReflectionUtil.classExists("org.bukkit.event.player.PlayerResourcePackStatusEvent")) {
                this.server.getPluginManager().registerEvents((Listener)this.injector.newInstance((Class<Listener>)PlayerResourcePackStatusListener.class), (Plugin)this.adapter.getPluginInstance());
            }
        }
    }
    
    @Override
    public void initAdminInfoListener() {
        this.server.getPluginManager().registerEvents((Listener)this.injector.getSingleton((Class<Listener>)AdminInfoListener.class), (Plugin)this.adapter.getPluginInstance());
    }
    
    @Override
    public void prePlatformInit() {
        this.server.getHelpMap().registerHelpTopicFactory((Class)SRBukkitCommand.class, command -> new SRHelpTopic((SRBukkitCommand)command, this.wrapper, this.locale));
        this.plugin.getShutdownHooks().add(() -> this.adapter.getAdventure().close());
    }
    
    @Override
    public void checkPluginSupport() {
        this.checkViaVersion();
        this.checkMundoSK();
    }
    
    private void checkViaVersion() {
        if (!this.adapter.isPluginEnabled("ViaVersion")) {
            return;
        }
        if (ReflectionUtil.classExists("com.viaversion.viaversion.api.Via")) {
            return;
        }
        this.adapter.runRepeatAsync(() -> this.logger.severe("Outdated ViaVersion found! Please update to at least ViaVersion 4.0.0 for SkinsRestorer to work again!"), 2, 60, TimeUnit.SECONDS);
    }
    
    private void checkMundoSK() {
        if (!this.adapter.isPluginEnabled("MundoSK")) {
            return;
        }
        final Path pluginsFolder = this.plugin.getDataFolder().getParent();
        if (pluginsFolder == null) {
            return;
        }
        try (final BufferedReader reader = Files.newBufferedReader(pluginsFolder.resolve("MundoSK").resolve("config.yml"))) {
            final FileConfiguration config = (FileConfiguration)YamlConfiguration.loadConfiguration((Reader)reader);
            if (config.getBoolean("enable_custom_skin_and_tablist")) {
                this.logger.warning(SRChatColor.DARK_RED + "----------------------------------------------");
                this.logger.warning(SRChatColor.DARK_RED + "             [CRITICAL WARNING]");
                this.logger.warning(SRChatColor.RED + "We have detected MundoSK on your server with " + SRChatColor.YELLOW + "'enable_custom_skin_and_tablist: " + SRChatColor.DARK_RED + SRChatColor.UNDERLINE + "true" + SRChatColor.YELLOW + "' " + SRChatColor.RED + ".");
                this.logger.warning(SRChatColor.RED + "That setting is located in §e/plugins/MundoSK/config.yml");
                this.logger.warning(SRChatColor.RED + "You have to disable ('false') it to get SkinsRestorer to work!");
                this.logger.warning(SRChatColor.DARK_RED + "----------------------------------------------");
            }
        }
        catch (final IOException e) {
            this.logger.warning("Could not read MundoSK config.yml to check for 'enable_custom_skin_and_tablist'!", e);
        }
    }
    
    @Override
    public void initPermissions() {
        for (final PermissionRegistry permission : PermissionRegistry.values()) {
            final String permissionString = permission.getPermission().getPermissionString();
            final String description = ComponentHelper.convertJsonToLegacy(this.locale.getMessageRequired(this.locale.getDefaultForeign(), permission.getDescription(), new TagResolver[0]));
            this.addPermission(new Permission(permissionString, description));
        }
        for (final PermissionGroup group : PermissionGroup.values()) {
            final String description2 = ComponentHelper.convertJsonToLegacy(this.locale.getMessageRequired(this.locale.getDefaultForeign(), group.getDescription(), new TagResolver[0]));
            final Map<String, Boolean> children = new HashMap<String, Boolean>();
            this.mergePermissions(group, children);
            final PermissionDefault permissionDefault = (group == PermissionGroup.PLAYER) ? PermissionDefault.TRUE : PermissionDefault.OP;
            this.addPermission(new Permission(group.getBasePermission().getPermissionString(), description2, permissionDefault, (Map)children));
            this.addPermission(new Permission(group.getWildcard().getPermissionString(), description2, permissionDefault, (Map)children));
        }
    }
    
    private void addPermission(final Permission permission) {
        final SimplePluginManager pluginManager = (SimplePluginManager)this.server.getPluginManager();
        if (pluginManager.getPermission(permission.getName()) != null) {
            return;
        }
        pluginManager.addPermission(permission);
    }
    
    private void mergePermissions(final PermissionGroup group, final Map<String, Boolean> data) {
        for (final PermissionRegistry permission : group.getPermissions()) {
            data.put(permission.getPermission().getPermissionString(), true);
        }
        for (final PermissionGroup childGroup : group.getParents()) {
            this.mergePermissions(childGroup, data);
        }
    }
    
    @Override
    public void initGUIListener() {
        this.server.getPluginManager().registerEvents((Listener)this.injector.getSingleton((Class<Listener>)InventoryListener.class), (Plugin)this.adapter.getPluginInstance());
    }
    
    @Override
    public void initMessageChannel() {
        this.server.getMessenger().registerOutgoingPluginChannel((Plugin)this.adapter.getPluginInstance(), "sr:messagechannel");
        this.server.getMessenger().registerIncomingPluginChannel((Plugin)this.adapter.getPluginInstance(), "sr:messagechannel", (PluginMessageListener)this.injector.getSingleton((Class<PluginMessageListener>)ServerMessageListener.class));
    }
    
    @Override
    public void postAPIInitHook() {
        if (this.adapter.isPluginEnabled("PlaceholderAPI")) {
            new SRPlaceholderAPIExpansion(SkinsRestorerProvider.get(), this.logger, this.adapter.getPluginInstance().getDescription(), this.injector).register();
            this.logger.info("PlaceholderAPI expansion registered!");
        }
    }
    
    @Inject
    public SRBukkitInit(final SRPlugin plugin, final SRBukkitAdapter adapter, final Injector injector, final SRLogger logger, final Server server, final WrapperBukkit wrapper, final SkinsRestorerLocale locale, final SettingsManager settingsManager) {
        this.plugin = plugin;
        this.adapter = adapter;
        this.injector = injector;
        this.logger = logger;
        this.server = server;
        this.wrapper = wrapper;
        this.locale = locale;
        this.settingsManager = settingsManager;
    }
}
