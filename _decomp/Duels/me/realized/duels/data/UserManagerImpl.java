// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.data;

import lombok.Generated;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.command.CommandSender;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Event;
import me.realized.duels.api.event.user.UserCreateEvent;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Comparator;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.function.Function;
import me.realized.duels.util.DateUtil;
import org.jetbrains.annotations.Nullable;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import java.util.Collection;
import java.util.List;
import java.util.Iterator;
import java.io.Reader;
import me.realized.duels.api.user.User;
import java.io.IOException;
import me.realized.duels.util.Log;
import me.realized.duels.util.json.JsonUtil;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import me.realized.duels.util.UUIDUtil;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.concurrent.ConcurrentHashMap;
import me.realized.duels.config.modern.rating.RatingConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import me.realized.duels.repository.DuelsRepository;
import me.realized.duels.api.kit.Kit;
import java.util.UUID;
import java.util.Map;
import java.io.File;
import me.realized.duels.config.Lang;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.api.user.UserManager;
import org.bukkit.event.Listener;
import me.realized.duels.util.Loadable;

public class UserManagerImpl implements Loadable, Listener, UserManager
{
    private static final String ADMIN_UPDATE_MESSAGE = "&9[Duels] &bDuels &fv%s &7is now available for download! Download at: &c%s";
    private final DuelsPlugin plugin;
    private final Config config;
    private final Lang lang;
    private final File folder;
    private final Map<UUID, UserData> users;
    private final Map<String, UUID> names;
    private final Map<Kit, TopEntry> topRatings;
    private final DuelsRepository duelsRepository;
    private final ConfigurationProvider<RatingConfiguration> configurationProvider;
    private volatile int defaultRating;
    private volatile int matchesToDisplay;
    private volatile boolean loaded;
    private volatile TopEntry wins;
    private volatile TopEntry losses;
    private volatile TopEntry noKit;
    private int topTask;
    
    public UserManagerImpl(final DuelsPlugin plugin) {
        this.users = new ConcurrentHashMap<UUID, UserData>();
        this.names = new ConcurrentHashMap<String, UUID>();
        this.topRatings = new ConcurrentHashMap<Kit, TopEntry>();
        this.plugin = plugin;
        this.config = plugin.getConfiguration();
        this.lang = plugin.getLang();
        this.folder = new File(plugin.getDataFolder(), "users");
        this.duelsRepository = plugin.getDuelsRepository();
        this.configurationProvider = plugin.getRatingConfigurationProvider();
        if (!this.folder.exists()) {
            this.folder.mkdir();
        }
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    @Override
    public void handleLoad() {
        this.defaultRating = this.config.getDefaultRating();
        this.matchesToDisplay = this.config.getMatchesToDisplay();
        if (this.matchesToDisplay < 0) {
            this.matchesToDisplay = 0;
        }
        this.plugin.doAsync(() -> {
            final File[] files = this.folder.listFiles();
            if (files != null && files.length > 0) {
                final File[] array;
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final File file = array[i];
                    final String fileName = file.getName();
                    if (!(!fileName.endsWith(".json"))) {
                        final String name = fileName.substring(0, fileName.length() - 5);
                        final UUID uuid = UUIDUtil.parseUUID(name);
                        if (uuid != null) {
                            if (!this.users.containsKey(uuid)) {
                                try {
                                    new InputStreamReader(new FileInputStream(file));
                                    final InputStreamReader inputStreamReader;
                                    final Reader reader = inputStreamReader;
                                    try {
                                        final UserData user = (UserData)JsonUtil.getObjectMapper().readValue(reader, (Class)UserData.class);
                                        if (user == null) {
                                            Log.warn((Loadable)this, "Could not load userdata from file: " + fileName);
                                            reader.close();
                                        }
                                        else {
                                            user.folder = this.folder;
                                            user.defaultRating = this.defaultRating;
                                            user.matchesToDisplay = this.matchesToDisplay;
                                            user.duelsRepository = this.duelsRepository;
                                            user.configurationProvider = this.configurationProvider;
                                            user.refreshMatches();
                                            this.names.putIfAbsent(user.getName().toLowerCase(), uuid);
                                            this.users.putIfAbsent(uuid, user);
                                            reader.close();
                                        }
                                    }
                                    catch (final Throwable t) {
                                        try {
                                            reader.close();
                                        }
                                        catch (final Throwable exception) {
                                            t.addSuppressed(exception);
                                        }
                                        throw t;
                                    }
                                }
                                catch (final IOException ex) {
                                    Log.error((Loadable)this, "Could not load userdata from file: " + fileName, (Throwable)ex);
                                }
                            }
                        }
                    }
                }
            }
            this.loaded = true;
            return;
        });
        this.topTask = this.plugin.doSyncRepeat(() -> {
            final List<Kit> kits = this.plugin.getKitManager().getKits();
            this.plugin.doAsync(() -> {
                if (!(!this.loaded)) {
                    this.get(this.config.getTopUpdateInterval(), this.wins, User::getWins, this.config.getTopWinsType(), this.config.getTopWinsIdentifier());
                    final TopEntry topEntry;
                    final TopEntry top;
                    if ((top = topEntry) != null) {
                        this.wins = top;
                    }
                    this.get(this.config.getTopUpdateInterval(), this.losses, User::getLosses, this.config.getTopLossesType(), this.config.getTopLossesIdentifier());
                    final TopEntry topEntry2;
                    final TopEntry top2;
                    if ((top2 = topEntry2) != null) {
                        this.losses = top2;
                    }
                    this.get(this.config.getTopUpdateInterval(), this.noKit, User::getRating, this.config.getTopNoKitType(), this.config.getTopNoKitIdentifier());
                    final TopEntry topEntry3;
                    final TopEntry top3;
                    if ((top3 = topEntry3) != null) {
                        this.noKit = top3;
                    }
                    Kit kit = null;
                    this.topRatings.keySet().removeIf(kit -> !kits.contains(kit));
                    kits.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        kit = iterator.next();
                        final TopEntry entry = this.topRatings.get(kit);
                        this.get(this.config.getTopUpdateInterval(), entry, User::getRating, this.config.getTopKitType().replace("%kit%", kit.getName()), this.config.getTopKitIdentifier());
                        final TopEntry topEntry4;
                        final TopEntry top4;
                        if ((top4 = topEntry4) != null) {
                            this.topRatings.put(kit, top4);
                        }
                    }
                }
            });
        }, 100L, 20L).getTaskId();
    }
    
    @Override
    public void handleUnload() {
        this.plugin.cancelTask(this.topTask);
        this.loaded = false;
        this.saveUsers(Bukkit.getOnlinePlayers());
        this.users.clear();
        this.names.clear();
        this.topRatings.clear();
    }
    
    @Nullable
    public UserData get(@NotNull final String name) {
        Objects.requireNonNull(name, "name");
        final UUID uuid = this.names.get(name.toLowerCase());
        return (uuid != null) ? this.get(uuid) : null;
    }
    
    @Nullable
    public UserData get(@NotNull final UUID uuid) {
        Objects.requireNonNull(uuid, "uuid");
        return this.users.get(uuid);
    }
    
    @Nullable
    public UserData get(@NotNull final Player player) {
        Objects.requireNonNull(player, "player");
        return this.get(player.getUniqueId());
    }
    
    @Nullable
    public TopEntry getTopWins() {
        return this.wins;
    }
    
    @Nullable
    public TopEntry getTopLosses() {
        return this.losses;
    }
    
    @Nullable
    public TopEntry getTopRatings() {
        return this.noKit;
    }
    
    @Nullable
    public TopEntry getTopRatings(@NotNull final Kit kit) {
        Objects.requireNonNull(kit, "kit");
        return this.topRatings.get(kit);
    }
    
    public String getNextUpdate(final long creation) {
        return DateUtil.format((creation + this.config.getTopUpdateInterval() - System.currentTimeMillis()) / 1000L);
    }
    
    private TopEntry get(final long interval, final TopEntry previous, final Function<User, Integer> function, final String type, final String identifier) {
        if (previous == null || System.currentTimeMillis() - previous.getCreation() >= interval) {
            return new TopEntry(type, identifier, this.subList(this.sorted(function)));
        }
        return null;
    }
    
    private List<TopData> subList(final List<TopData> list) {
        return Collections.unmodifiableList((List<? extends TopData>)Lists.newArrayList((Iterable)((list.size() > 10) ? list.subList(0, 10) : list)));
    }
    
    private List<TopData> sorted(final Function<User, Integer> function) {
        return this.users.values().stream().map(data -> new TopData(data.getUuid(), data.getName(), function.apply(data))).sorted(Comparator.reverseOrder()).collect((Collector<? super Object, ?, List<TopData>>)Collectors.toList());
    }
    
    private UserData tryLoad(final Player player) {
        final File file = new File(this.folder, String.valueOf(player.getUniqueId()) + ".json");
        if (!file.exists()) {
            final UserData user = new UserData(this.folder, this.defaultRating, this.matchesToDisplay, this.duelsRepository, this.configurationProvider, player);
            this.plugin.doSync(() -> Bukkit.getPluginManager().callEvent((Event)new UserCreateEvent(user)));
            return user;
        }
        try (final Reader reader = new InputStreamReader(new FileInputStream(file))) {
            final UserData user2 = (UserData)JsonUtil.getObjectMapper().readValue(reader, (Class)UserData.class);
            if (user2 == null) {
                final UserData userData = null;
                reader.close();
                return userData;
            }
            user2.folder = this.folder;
            user2.defaultRating = this.defaultRating;
            user2.matchesToDisplay = this.matchesToDisplay;
            user2.duelsRepository = this.duelsRepository;
            user2.configurationProvider = this.configurationProvider;
            user2.refreshMatches();
            if (!player.getName().equals(user2.getName())) {
                user2.setName(player.getName());
            }
            return user2;
        }
        catch (final IOException ex) {
            Log.error((Loadable)this, "An error occured while loading userdata of " + player.getName(), (Throwable)ex);
            return null;
        }
    }
    
    private void saveUsers(final Collection<? extends Player> players) {
        for (final Player player : players) {
            final UserData user = this.users.remove(player.getUniqueId());
            if (user != null) {
                user.trySave();
            }
        }
    }
    
    @EventHandler
    public void on(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        final UserData user = this.users.get(player.getUniqueId());
        if (user != null) {
            if (!player.getName().equals(user.getName())) {
                user.setName(player.getName());
                this.names.put(player.getName().toLowerCase(), player.getUniqueId());
            }
            return;
        }
        this.plugin.doAsync(() -> {
            final UserData data = this.tryLoad(player);
            if (data == null) {
                this.lang.sendMessage((CommandSender)player, "ERROR.data.load-failure", new Object[0]);
            }
            else {
                this.names.put(player.getName().toLowerCase(), player.getUniqueId());
                this.users.put(player.getUniqueId(), data);
            }
        });
    }
    
    @EventHandler
    public void on(final PlayerQuitEvent event) {
        final UUID uuid = event.getPlayer().getUniqueId();
        final UserData user = this.users.remove(uuid);
        if (user != null) {
            this.plugin.doAsync(() -> {
                user.trySave();
                this.users.put(uuid, user);
            });
        }
    }
    
    @Generated
    public boolean isLoaded() {
        return this.loaded;
    }
    
    @Generated
    public TopEntry getWins() {
        return this.wins;
    }
    
    @Generated
    public TopEntry getLosses() {
        return this.losses;
    }
    
    @Generated
    public TopEntry getNoKit() {
        return this.noKit;
    }
}
