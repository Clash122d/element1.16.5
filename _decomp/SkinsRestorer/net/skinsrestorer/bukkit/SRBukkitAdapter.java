// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit;

import org.bukkit.plugin.PluginManager;
import org.bukkit.command.Command;
import net.skinsrestorer.bukkit.paper.PaperTabCompleteEvent;
import net.skinsrestorer.shared.config.AdvancedConfig;
import net.skinsrestorer.bukkit.command.SRBukkitCommand;
import net.skinsrestorer.shared.utils.ReflectionUtil;
import org.bukkit.command.CommandMap;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.commands.library.SRRegisterPayload;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Objects;
import java.util.Collection;
import net.skinsrestorer.bukkit.utils.SkinApplyBukkitAdapter;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import net.skinsrestorer.shared.info.PluginInfo;
import java.util.List;
import net.skinsrestorer.shared.info.Platform;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import net.skinsrestorer.bukkit.listener.ForceAliveListener;
import java.util.concurrent.TimeUnit;
import net.skinsrestorer.bukkit.wrapper.WrapperBukkit;
import java.util.Optional;
import net.skinsrestorer.shared.subjects.SRForeign;
import net.skinsrestorer.bukkit.gui.SkinsGUI;
import net.skinsrestorer.shared.gui.GUIManager;
import org.bukkit.inventory.Inventory;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.Map;
import net.skinsrestorer.shared.listeners.event.ClickEventInfo;
import java.util.function.Consumer;
import net.skinsrestorer.shared.gui.SharedGUI;
import java.nio.file.Path;
import net.skinsrestorer.bukkit.paper.PaperUtil;
import org.bukkit.configuration.file.YamlConfiguration;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import net.skinsrestorer.shared.info.ClassInfo;
import net.skinsrestorer.bukkit.spigot.SpigotConfigUtil;
import java.nio.file.Paths;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import net.skinsrestorer.shared.subjects.SRPlayer;
import java.io.InputStream;
import net.skinsrestorer.shadow.bstats.bukkit.Metrics;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.bukkit.utils.BukkitSchedulerProvider;
import net.skinsrestorer.bukkit.folia.FoliaSchedulerProvider;
import net.skinsrestorer.shared.utils.ProviderSelector;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.bukkit.utils.SchedulerProvider;
import net.skinsrestorer.shadow.kyori.adventure.platform.bukkit.BukkitAudiences;
import org.bukkit.Server;
import net.skinsrestorer.shadow.injector.Injector;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import net.skinsrestorer.shared.plugin.SRServerAdapter;

public class SRBukkitAdapter implements SRServerAdapter<JavaPlugin, CommandSender>
{
    private final Injector injector;
    private final Server server;
    private final JavaPlugin pluginInstance;
    private final BukkitAudiences adventure;
    private final SchedulerProvider schedulerProvider;
    private final SRLogger logger;
    
    @Inject
    public SRBukkitAdapter(final Injector injector, final Server server, final JavaPlugin pluginInstance, final BukkitAudiences adventure) {
        this.injector = injector;
        this.server = server;
        this.pluginInstance = pluginInstance;
        this.adventure = adventure;
        this.logger = injector.getSingleton(SRLogger.class);
        injector.register(SchedulerProvider.class, this.schedulerProvider = ProviderSelector.selector().add(FoliaSchedulerProvider::isAvailable, () -> injector.getSingleton(FoliaSchedulerProvider.class)).addDefault(injector.getSingleton(BukkitSchedulerProvider.class)).get());
    }
    
    @Override
    public Object createMetricsInstance() {
        return new Metrics(this.pluginInstance, 1669);
    }
    
    @Override
    public boolean isPluginEnabled(final String pluginName) {
        return this.server.getPluginManager().getPlugin(pluginName) != null;
    }
    
    @Override
    public InputStream getResource(final String resource) {
        return this.getClass().getClassLoader().getResourceAsStream(resource);
    }
    
    @Override
    public void runAsync(final Runnable runnable) {
        this.schedulerProvider.runAsync(runnable);
    }
    
    @Override
    public void runSync(final Runnable runnable) {
        this.schedulerProvider.runSync(runnable);
    }
    
    @Override
    public void runSyncToPlayer(final SRPlayer player, final Runnable runnable) {
        this.runSyncToPlayer(player.getAs(Player.class), runnable);
    }
    
    public void runSyncToPlayer(final Player player, final Runnable runnable) {
        this.schedulerProvider.runSyncToEntity((Entity)player, runnable);
    }
    
    @Override
    public boolean determineProxy() {
        final Path spigotFile = Paths.get("spigot.yml", new String[0]);
        final Path paperFile = Paths.get("paper.yml", new String[0]);
        return SpigotConfigUtil.getSpigotConfig(this.server).map(config -> config.getBoolean("settings.bungeecord")).orElse(false) || (ClassInfo.get().isSpigot() && Files.exists(spigotFile, new LinkOption[0]) && YamlConfiguration.loadConfiguration(spigotFile.toFile()).getBoolean("settings.bungeecord")) || PaperUtil.getPaperConfig(this.server).map(config -> config.getBoolean("settings.velocity-support.enabled") || config.getBoolean("proxies.velocity.enabled")).orElse(false) || (ClassInfo.get().isPaper() && Files.exists(paperFile, new LinkOption[0]) && YamlConfiguration.loadConfiguration(paperFile.toFile()).getBoolean("settings.velocity-support.enabled"));
    }
    
    @Override
    public void openServerGUI(final SRPlayer player, final int page) {
        this.openGUI(player, SharedGUI.ServerGUIActions.class, page, null);
    }
    
    @Override
    public void openProxyGUI(final SRPlayer player, final int page, final Map<String, String> skinList) {
        this.openGUI(player, SharedGUI.ProxyGUIActions.class, page, skinList);
    }
    
    private void openGUI(final SRPlayer player, final Class<? extends Consumer<ClickEventInfo>> consumer, final int page, @Nullable final Map<String, String> skinList) {
        final Inventory inventory = this.injector.getSingleton(SharedGUI.class).createGUI((GUIManager<Inventory>)this.injector.getSingleton((Class<GUIManager<T>>)SkinsGUI.class), this.injector.getSingleton(consumer), player, page, skinList);
        this.runSyncToPlayer(player, () -> player.getAs(Player.class).openInventory(inventory));
    }
    
    @Override
    public Optional<SRPlayer> getPlayer(final String name) {
        return Optional.ofNullable(this.server.getPlayer(name)).map(p -> this.injector.getSingleton(WrapperBukkit.class).player(p));
    }
    
    @Override
    public void runRepeatAsync(final Runnable runnable, final int delay, final int interval, final TimeUnit timeUnit) {
        this.schedulerProvider.runRepeatAsync(runnable, delay, interval, timeUnit);
    }
    
    @Override
    public void extendLifeTime(final JavaPlugin plugin, final Object object) {
        this.server.getPluginManager().registerEvents((Listener)new ForceAliveListener(object), (Plugin)plugin);
    }
    
    @Override
    public boolean supportsDefaultPermissions() {
        return true;
    }
    
    @Override
    public String getPlatformVersion() {
        return this.server.getVersion();
    }
    
    @Override
    public String getPlatformName() {
        return this.server.getName();
    }
    
    @Override
    public String getPlatformVendor() {
        return this.server.getBukkitVersion();
    }
    
    @Override
    public Platform getPlatform() {
        return Platform.BUKKIT;
    }
    
    @Override
    public List<PluginInfo> getPlugins() {
        return Arrays.stream(this.server.getPluginManager().getPlugins()).map(plugin -> new PluginInfo(plugin.isEnabled(), plugin.getName(), plugin.getDescription().getVersion(), plugin.getDescription().getMain(), plugin.getDescription().getAuthors().toArray(new String[0]))).collect((Collector<? super Object, ?, List<PluginInfo>>)Collectors.toList());
    }
    
    @Override
    public Optional<SkinProperty> getSkinProperty(final SRPlayer player) {
        return this.injector.getSingleton(SkinApplyBukkitAdapter.class).getSkinProperty(player.getAs(Player.class));
    }
    
    @Override
    public Collection<SRPlayer> getOnlinePlayers() {
        final WrapperBukkit wrapper = this.injector.getSingleton(WrapperBukkit.class);
        final Stream stream = this.server.getOnlinePlayers().stream();
        final WrapperBukkit obj = wrapper;
        Objects.requireNonNull(obj);
        return (Collection<SRPlayer>)stream.map(obj::player).collect(Collectors.toList());
    }
    
    @Override
    public SRCommandSender convertPlatformSender(final CommandSender sender) {
        return this.injector.getSingleton(WrapperBukkit.class).commandSender(sender);
    }
    
    @Override
    public Class<CommandSender> getPlatformSenderClass() {
        return CommandSender.class;
    }
    
    @Override
    public void registerCommand(final SRRegisterPayload<CommandSender> payload) {
        final SettingsManager settingsManager = this.injector.getSingleton(SettingsManager.class);
        final WrapperBukkit wrapper = this.injector.getSingleton(WrapperBukkit.class);
        try {
            final CommandMap commandMap = (CommandMap)ReflectionUtil.invokeObjectMethod(this.server, "getCommandMap", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
            final SRBukkitCommand command = new SRBukkitCommand(payload, (Plugin)this.pluginInstance, this.injector.getSingleton(WrapperBukkit.class));
            if (settingsManager.getProperty(AdvancedConfig.ENABLE_PAPER_ASYNC_TAB_LISTENER) && ReflectionUtil.classExists("com.destroystokyo.paper.event.server.AsyncTabCompleteEvent")) {
                final PluginManager pluginManager = this.server.getPluginManager();
                final WrapperBukkit obj = wrapper;
                Objects.requireNonNull(obj);
                pluginManager.registerEvents((Listener)new PaperTabCompleteEvent(payload, obj::commandSender), (Plugin)this.pluginInstance);
            }
            commandMap.register(payload.meta().rootName(), "skinsrestorer", (Command)command);
        }
        catch (final ReflectiveOperationException e) {
            this.logger.severe("Encountered a error while registering a command", e);
        }
    }
    
    @Override
    public void shutdownCleanup() {
        this.schedulerProvider.unregisterTasks();
    }
    
    public JavaPlugin getPluginInstance() {
        return this.pluginInstance;
    }
    
    public BukkitAudiences getAdventure() {
        return this.adventure;
    }
    
    public SchedulerProvider getSchedulerProvider() {
        return this.schedulerProvider;
    }
}
