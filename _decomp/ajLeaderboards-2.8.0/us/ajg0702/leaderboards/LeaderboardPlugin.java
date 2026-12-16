// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards;

import us.ajg0702.leaderboards.libs.kyori.adventure.text.serializer.ComponentSerializer;
import us.ajg0702.leaderboards.libs.configurate.ScopedConfigurationNode;
import java.net.MalformedURLException;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.Component;
import java.time.DayOfWeek;
import java.util.Locale;
import me.clip.placeholderapi.PlaceholderAPI;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.Instant;
import org.bukkit.scheduler.BukkitScheduler;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.Iterator;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitWorker;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Executors;
import java.util.Arrays;
import org.bukkit.plugin.RegisteredServiceProvider;
import java.util.List;
import org.bukkit.event.Listener;
import us.ajg0702.leaderboards.displays.lpcontext.WithoutLPCtx;
import us.ajg0702.leaderboards.displays.lpcontext.WithLPCtx;
import us.ajg0702.leaderboards.placeholders.PlaceholderExpansion;
import us.ajg0702.leaderboards.libs.bstats.bukkit.Metrics;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import us.ajg0702.leaderboards.libs.configurate.serialize.SerializationException;
import us.ajg0702.leaderboards.libs.configurate.CommentedConfigurationNode;
import java.util.ArrayList;
import us.ajg0702.leaderboards.loaders.MessageLoader;
import us.ajg0702.leaderboards.libs.configurate.ConfigurateException;
import java.util.logging.Level;
import us.ajg0702.leaderboards.commands.base.platforms.bukkit.BukkitSender;
import us.ajg0702.leaderboards.commands.base.BaseCommand;
import us.ajg0702.leaderboards.commands.base.platforms.bukkit.BukkitCommand;
import us.ajg0702.leaderboards.commands.main.MainCommand;
import us.ajg0702.leaderboards.boards.StatEntry;
import java.nio.file.Path;
import java.security.NoSuchAlgorithmException;
import java.net.URISyntaxException;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import java.net.URL;
import us.ajg0702.leaderboards.libs.slimjar.logging.ProcessLogger;
import us.ajg0702.leaderboards.utils.SlimJarLogger;
import us.ajg0702.leaderboards.libs.slimjar.app.builder.ApplicationBuilder;
import java.nio.file.Paths;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import us.ajg0702.leaderboards.libs.kyori.adventure.platform.bukkit.BukkitAudiences;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.MiniMessage;
import us.ajg0702.leaderboards.boards.TimedType;
import java.util.HashMap;
import net.milkbowl.vault.chat.Chat;
import us.ajg0702.leaderboards.utils.OfflineUpdater;
import java.util.Map;
import us.ajg0702.leaderboards.formatting.PlaceholderFormatter;
import us.ajg0702.leaderboards.utils.Exporter;
import us.ajg0702.leaderboards.utils.ResetSaver;
import us.ajg0702.leaderboards.displays.lpcontext.LuckpermsContextLoader;
import us.ajg0702.leaderboards.displays.armorstands.ArmorStandManager;
import us.ajg0702.leaderboards.nms.legacy.HeadUtils;
import us.ajg0702.leaderboards.displays.heads.HeadManager;
import us.ajg0702.leaderboards.displays.signs.SignManager;
import us.ajg0702.leaderboards.boards.TopManager;
import us.ajg0702.leaderboards.libs.utils.common.Messages;
import us.ajg0702.leaderboards.cache.ExtraManager;
import us.ajg0702.leaderboards.cache.Cache;
import us.ajg0702.leaderboards.libs.utils.common.Config;
import org.bukkit.plugin.java.JavaPlugin;

public class LeaderboardPlugin extends JavaPlugin
{
    private Config config;
    private Cache cache;
    private ExtraManager extraManager;
    private Messages messages;
    private TopManager topManager;
    private SignManager signManager;
    private HeadManager headManager;
    private HeadUtils headUtils;
    private ArmorStandManager armorStandManager;
    private LuckpermsContextLoader contextLoader;
    private ResetSaver resetSaver;
    private final Exporter exporter;
    private final PlaceholderFormatter placeholderFormatter;
    private final Map<String, OfflineUpdater> offlineUpdaters;
    private boolean vault;
    private Chat vaultChat;
    private boolean shuttingDown;
    private boolean enabled;
    int updateTaskId;
    final HashMap<TimedType, Integer> resetIds;
    private static MiniMessage miniMessage;
    private static BukkitAudiences adventure;
    private long lastTimeAlert;
    private boolean doublePrevention;
    
    public LeaderboardPlugin() {
        this.exporter = new Exporter(this);
        this.placeholderFormatter = new PlaceholderFormatter(this);
        this.offlineUpdaters = new ConcurrentHashMap<String, OfflineUpdater>();
        this.shuttingDown = false;
        this.enabled = false;
        this.updateTaskId = -1;
        this.resetIds = new HashMap<TimedType, Integer>();
        this.lastTimeAlert = 0L;
        this.doublePrevention = false;
    }
    
    public void onLoad() {
        try {
            final Path downloadPath = Paths.get(this.getDataFolder().getPath() + File.separator + "libs", new String[0]);
            ApplicationBuilder.appending("ajLeaderboards").logger(new SlimJarLogger(this)).downloadDirectoryPath(downloadPath).mirrorSelector((a, b) -> a).internalRepositories(Collections.singleton(new Repository(new URL("https://repo1.maven.org/maven2/")))).build();
        }
        catch (final IOException | ReflectiveOperationException | URISyntaxException | NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }
    
    public void onEnable() {
        if (this.isShuttingDown()) {
            throw new IllegalStateException("Reload was used! ajLeaderboards does not support this!");
        }
        StatEntry.setPlugin(this);
        final BukkitCommand bukkitMainCommand = new BukkitCommand(new MainCommand(this));
        bukkitMainCommand.register(this);
        BukkitSender.setAdventure(this.getAdventure());
        try {
            this.config = new Config(this.getDataFolder(), this.getLogger());
        }
        catch (final ConfigurateException e) {
            this.getLogger().log(Level.WARNING, "An error occurred while loading your config:", e);
        }
        Debug.setLogger(this.getLogger());
        Debug.setDebug(this.config.getBoolean("debug"));
        Debug.setParticles(this.config.getBoolean("particles"));
        this.setWeeklyResetDay();
        this.messages = MessageLoader.loadMessages(this);
        final CommentedConfigurationNode msgs = this.messages.getRootNode();
        if (msgs.hasChild(this.getSignPath("1"))) {
            final List<String> linesList = new ArrayList<String>();
            for (int i = 1; i <= 4; ++i) {
                linesList.add(msgs.node((Iterable<?>)this.getSignPath(i)).getString());
            }
            try {
                ((ScopedConfigurationNode<ScopedConfigurationNode>)msgs.node((Iterable<?>)this.getSignPath("default"))).setList(String.class, linesList);
                for (int i = 1; i <= 4; ++i) {
                    msgs.node((Iterable<?>)this.getSignPath(i)).set((Object)null);
                }
                this.messages.save();
            }
            catch (final SerializationException e2) {
                this.getLogger().log(Level.SEVERE, "Unable to move sign messages: ", e2);
            }
        }
        TimeUtils.setStrings(this.messages);
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this, () -> {
            if (Bukkit.getPluginManager().isPluginEnabled("Vault")) {
                final RegisteredServiceProvider<Chat> rsp = (RegisteredServiceProvider<Chat>)this.getServer().getServicesManager().getRegistration((Class)Chat.class);
                if (rsp == null) {
                    this.vault = false;
                    this.getLogger().warning("Vault prefix hook failed! Make sure you have a plugin that implements chat (e.g. Luckperms)");
                }
                else {
                    this.vaultChat = (Chat)rsp.getProvider();
                    this.vault = true;
                }
            }
            return;
        });
        this.performEnable();
        final Metrics metrics = new Metrics((Plugin)this, 9338);
        metrics.addCustomChart(new Metrics.SimplePie("storage_method", () -> this.getCache().getMethod().getName()));
        final PlaceholderExpansion placeholders = new PlaceholderExpansion(this);
        if (placeholders.register()) {
            this.getLogger().info("PAPI placeholders successfully registered!");
        }
        else {
            this.getLogger().warning("Failed to register ajlb PAPI placeholders!");
        }
        (this.contextLoader = (Bukkit.getPluginManager().isPluginEnabled("LuckPerms") ? new WithLPCtx(this) : new WithoutLPCtx(this))).checkReload();
        Bukkit.getPluginManager().registerEvents((Listener)new Listeners(this), (Plugin)this);
        this.getLogger().info("ajLeaderboards v" + this.getDescription().getVersion() + " by ajgeiss0702 enabled!");
    }
    
    private Iterable<String> getSignPath(final int i) {
        return this.getSignPath("" + i);
    }
    
    private Iterable<String> getSignPath(final String end) {
        return Arrays.asList("signs", "top", end);
    }
    
    public void onDisable() {
        this.shuttingDown = true;
        this.performDisable();
        this.getLogger().info("ajLeaderboards v" + this.getDescription().getVersion() + " disabled.");
    }
    
    public void performEnable() {
        if (this.enabled) {
            return;
        }
        this.signManager = new SignManager(this);
        this.headManager = new HeadManager(this);
        this.headUtils = new HeadUtils(this.getLogger());
        this.armorStandManager = new ArmorStandManager(this);
        this.resetSaver = new ResetSaver(this);
        this.cache = new Cache(this);
        final List<String> initialBoards = this.cache.getBoards();
        this.getLogger().info("Loaded " + initialBoards.size() + " boards");
        this.extraManager = new ExtraManager(this);
        this.topManager = new TopManager(this, initialBoards);
        this.reloadInterval();
        Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)this, this::scheduleResets, 0L, 18000L);
        Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)this, () -> this.offlineUpdaters.forEach((b, u) -> u.progressLog()), 100L, 600L);
        this.enabled = true;
    }
    
    public void performDisable() {
        if (!this.enabled) {
            return;
        }
        if (this.getContextLoader() != null) {
            this.getContextLoader().checkReload(false);
        }
        Bukkit.getScheduler().cancelTasks((Plugin)this);
        if (this.getTopManager() != null) {
            this.getTopManager().shutdown();
        }
        if (this.getCache() != null) {
            final ExecutorService executorService = Executors.newSingleThreadExecutor();
            executorService.execute(() -> {
                this.getLogger().info("Shutting down cache method..");
                this.getCache().getMethod().shutdown();
                this.getLogger().info("Cache method shut down");
                return;
            });
            executorService.shutdown();
            try {
                if (!executorService.awaitTermination(15L, TimeUnit.SECONDS)) {
                    executorService.shutdownNow();
                    this.getLogger().warning("Cache took too long to shut down. Skipping it.");
                }
            }
            catch (final InterruptedException ex) {}
        }
        this.getLogger().info("Killing remaining workers");
        this.killWorkers(1000);
        Debug.info("1st kill pass done, retrying for remaining");
        this.killWorkers(5000);
        this.getLogger().info("Remaining workers killed");
        Bukkit.getScheduler().getActiveWorkers().forEach(bukkitWorker -> {
            Debug.info("Active worker: " + bukkitWorker.getOwner().getDescription().getName() + " " + bukkitWorker.getTaskId());
            bukkitWorker.getThread().getStackTrace();
            final StackTraceElement[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final StackTraceElement stackTraceElement = array[i];
                Debug.info(" - " + stackTraceElement);
            }
            return;
        });
        this.enabled = false;
    }
    
    private void killWorkers(final int waitForDeath) {
        final List<BukkitWorker> workers = new ArrayList<BukkitWorker>(Bukkit.getScheduler().getActiveWorkers());
        final List<Integer> killedWorkers = new ArrayList<Integer>();
        workers.forEach(bukkitWorker -> {
            if (!(!bukkitWorker.getOwner().equals(this))) {
                final int id = bukkitWorker.getTaskId();
                if (!killedWorkers.contains(id)) {
                    Debug.info("Got worker " + id);
                    try {
                        bukkitWorker.getThread().interrupt();
                        Debug.info("Interupted");
                        bukkitWorker.getThread().join(waitForDeath);
                        Debug.info("Death");
                    }
                    catch (final SecurityException e) {
                        Debug.info("denied: " + e.getMessage());
                    }
                    catch (final InterruptedException ignored) {
                        Debug.info("threw interupted exception on " + id);
                    }
                    killedWorkers.add(id);
                }
            }
        });
    }
    
    public Config getAConfig() {
        return this.config;
    }
    
    public Cache getCache() {
        return this.cache;
    }
    
    public ExtraManager getExtraManager() {
        return this.extraManager;
    }
    
    public TopManager getTopManager() {
        return this.topManager;
    }
    
    public Messages getMessages() {
        return this.messages;
    }
    
    public boolean hasVault() {
        return this.vault;
    }
    
    public SignManager getSignManager() {
        return this.signManager;
    }
    
    public HeadUtils getHeadUtils() {
        return this.headUtils;
    }
    
    public ArmorStandManager getArmorStandManager() {
        return this.armorStandManager;
    }
    
    public HeadManager getHeadManager() {
        return this.headManager;
    }
    
    public Chat getVaultChat() {
        return this.vaultChat;
    }
    
    public LuckpermsContextLoader getContextLoader() {
        return this.contextLoader;
    }
    
    public Exporter getExporter() {
        return this.exporter;
    }
    
    public PlaceholderFormatter getPlaceholderFormatter() {
        return this.placeholderFormatter;
    }
    
    public Map<String, OfflineUpdater> getOfflineUpdaters() {
        return this.offlineUpdaters;
    }
    
    public ResetSaver getResetSaver() {
        return this.resetSaver;
    }
    
    public void reloadInterval() {
        if (this.updateTaskId != -1) {
            try {
                Bukkit.getScheduler().cancelTask(this.updateTaskId);
            }
            catch (final IllegalArgumentException ex) {}
            this.updateTaskId = -1;
        }
        this.updateTaskId = Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)this, () -> {
            if (!this.config.getBoolean("update-stats")) {
                return;
            }
            else if (this.getTopManager().getFetchingAverage() > 100) {
                this.getLogger().warning("Database is overloaded! Skipping update of players.");
                return;
            }
            else {
                Bukkit.getOnlinePlayers().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Player p = iterator.next();
                    if (!this.isShuttingDown()) {
                        this.getTopManager().submit(() -> this.getCache().updatePlayerStats((OfflinePlayer)p));
                    }
                }
                return;
            }
        }, 200L, (long)this.config.getInt("stat-refresh")).getTaskId();
        Debug.info("Update task id is " + this.updateTaskId);
    }
    
    public void scheduleResets() {
        final Collection<Integer> values = this.resetIds.values();
        final BukkitScheduler scheduler = Bukkit.getScheduler();
        Objects.requireNonNull(scheduler);
        values.forEach(scheduler::cancelTask);
        this.resetIds.clear();
        for (final TimedType type : TimedType.values()) {
            try {
                this.scheduleReset(type);
            }
            catch (final ExecutionException | InterruptedException e) {
                if (this.isShuttingDown()) {
                    return;
                }
                this.getLogger().log(Level.WARNING, "Scheduling reset interupted:", e);
            }
        }
    }
    
    public void scheduleReset(final TimedType type) throws ExecutionException, InterruptedException {
        if (type.equals(TimedType.ALLTIME)) {
            return;
        }
        final long now = Instant.now().getEpochSecond();
        final long nextReset = type.getNextReset().toEpochSecond(TimeUtils.getDefaultZoneOffset());
        final List<String> resetNow = new ArrayList<String>();
        for (String board : this.getTopManager().getBoards()) {
            final long lastReset = this.topManager.getLastReset(board, type);
            final LocalDateTime lastResetDate = LocalDateTime.ofEpochSecond(lastReset, 0, ZoneOffset.UTC);
            final long estLastReset = type.getEstimatedLastReset().toEpochSecond(TimeUtils.getDefaultZoneOffset());
            final long lastResetConverted = lastResetDate.toEpochSecond(TimeUtils.getDefaultZoneOffset());
            if (lastResetConverted < estLastReset) {
                Debug.info("lastRest for " + type + " " + board + " is before estimatedLastReset! " + lastReset + " < " + estLastReset);
                resetNow.add(board);
            }
        }
        if (resetNow.size() > 0) {
            Bukkit.getScheduler().runTaskAsynchronously((Plugin)this, () -> {
                try {
                    resetNow.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final String board2 = iterator2.next();
                        this.cache.reset(board2, type);
                    }
                }
                catch (final ExecutionException | InterruptedException e) {
                    if (!this.isShuttingDown()) {
                        this.getLogger().log(Level.WARNING, "Unable to reset " + type + ": (interupted/exception)", (Throwable)e);
                    }
                }
                return;
            });
        }
        if (this.isShuttingDown()) {
            return;
        }
        long secsTilNextReset = nextReset - now;
        Debug.info("Initial secsTilNextReset for " + type.lowerName() + ": " + secsTilNextReset);
        if (secsTilNextReset < 0L) {
            secsTilNextReset = 0L;
        }
        Debug.info(TimeUtils.formatTimeSeconds(secsTilNextReset) + " until the reset for " + type.lowerName() + " (next formatted: " + type.getNextReset().atOffset(ZoneOffset.UTC).format(DateTimeFormatter.RFC_1123_DATE_TIME) + " next: " + nextReset);
        if (this.isShuttingDown()) {
            return;
        }
        final int taskId = Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)this, () -> {
            try {
                this.getTopManager().getBoards().iterator();
                final Iterator iterator3;
                while (iterator3.hasNext()) {
                    final String board3 = iterator3.next();
                    this.cache.reset(board3, type);
                }
            }
            catch (final ExecutionException | InterruptedException e2) {
                if (!this.isShuttingDown()) {
                    this.getLogger().log(Level.WARNING, "Unable to reset " + type + ": (interupted/exception)", (Throwable)e2);
                }
            }
            return;
        }, secsTilNextReset * 20L).getTaskId();
        this.resetIds.put(type, taskId);
    }
    
    public boolean validatePlaceholder(final String placeholder, final CommandSender sayOutput) {
        if (Bukkit.getOnlinePlayers().size() == 0) {
            this.getLogger().warning("Unable to validate placeholder because no players are online. Skipping validation.");
            return true;
        }
        final Player vp = Bukkit.getOnlinePlayers().iterator().next();
        final String out = PlaceholderAPI.setPlaceholders(vp, "%" + Cache.alternatePlaceholders(placeholder)).replaceAll(",", "");
        try {
            this.getPlaceholderFormatter().toDouble(out, placeholder);
        }
        catch (final NumberFormatException e) {
            Debug.info(e.getMessage());
            if (sayOutput != null) {
                sayOutput.sendMessage(message("&7Returned: " + out.replaceAll("§", "&")));
            }
            return false;
        }
        return true;
    }
    
    public static MiniMessage getMiniMessage() {
        if (LeaderboardPlugin.miniMessage == null) {
            LeaderboardPlugin.miniMessage = MiniMessage.miniMessage();
        }
        return LeaderboardPlugin.miniMessage;
    }
    
    public BukkitAudiences getAdventure() {
        if (LeaderboardPlugin.adventure == null) {
            LeaderboardPlugin.adventure = BukkitAudiences.create((Plugin)this);
        }
        return LeaderboardPlugin.adventure;
    }
    
    public void setWeeklyResetDay() {
        final String rawDay = this.config.getString("reset-weekly-on");
        DayOfWeek day;
        try {
            day = DayOfWeek.valueOf(rawDay.toUpperCase(Locale.ROOT));
        }
        catch (final IllegalArgumentException e) {
            this.getLogger().warning("Invalid day '" + rawDay + "' for reset-weekly-on in the config! Defaulting to sunday.");
            day = DayOfWeek.SUNDAY;
        }
        TimedType.setWeeklyResetDay(day);
    }
    
    public static Component message(final String miniMessage) {
        return ((ComponentSerializer<I, Component, String>)getMiniMessage()).deserialize(Messages.color(miniMessage));
    }
    
    public boolean isShuttingDown() {
        return this.shuttingDown;
    }
    
    public void timePlaceholderUsed() {
        if (this.doublePrevention) {
            return;
        }
        this.doublePrevention = true;
        final long timeAlertCooldown = 1800000L;
        if (this.lastTimeAlert == 0L) {
            this.lastTimeAlert = System.currentTimeMillis() - (timeAlertCooldown - 30000L);
        }
        if (System.currentTimeMillis() - this.lastTimeAlert > timeAlertCooldown) {
            this.lastTimeAlert = System.currentTimeMillis();
            for (final Player player : Bukkit.getOnlinePlayers()) {
                if (!player.hasPermission("ajleaderboards.use")) {
                    continue;
                }
                this.getAdventure().player(player).sendMessage(message("""
                                                                       &6[&eajLeaderboards&6] &cYou are using a deprecated placeholder! &7The time placeholder is no longer necessary, and will be removed in the future.
                                                                       &fTo replace it&7, replace all time placeholders with value placeholders. They will automatically format the time.
                                                                       
                                                                       &eFor more information, &6<click:open_url:'https://wiki.ajg0702.us/ajleaderboards/time-deprecation'><underlined>click here</click>
                                                                       """));
            }
        }
        this.doublePrevention = false;
    }
}
