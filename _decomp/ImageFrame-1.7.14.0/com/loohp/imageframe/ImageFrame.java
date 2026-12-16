// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe;

import java.util.function.Supplier;
import com.loohp.imageframe.objectholders.IntRange;
import java.util.HashMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.loohp.imageframe.utils.ChatColorUtils;
import java.util.HashSet;
import com.loohp.imageframe.utils.ModernEventsUtils;
import com.loohp.imageframe.listeners.Events;
import com.loohp.imageframe.updater.Updater;
import org.bukkit.event.Listener;
import com.loohp.imageframe.debug.Debug;
import org.bukkit.command.CommandExecutor;
import java.io.IOException;
import com.loohp.imageframe.config.Config;
import java.io.File;
import com.twelvemonkeys.imageio.plugins.webp.WebPImageReaderSpi;
import javax.imageio.spi.IIORegistry;
import javax.imageio.ImageIO;
import com.loohp.imageframe.metrics.Charts;
import org.bukkit.ChatColor;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.loohp.imageframe.objectholders.ImageMap;
import java.util.Iterator;
import com.loohp.imageframe.objectholders.UnsetState;
import org.bukkit.entity.Player;
import java.net.MalformedURLException;
import com.loohp.imageframe.objectholders.RateLimitedPacketSendingManager;
import com.loohp.imageframe.objectholders.AnimatedFakeMapManager;
import com.loohp.imageframe.objectholders.CombinedMapItemHandler;
import com.loohp.imageframe.objectholders.MapMarkerEditManager;
import com.loohp.imageframe.objectholders.ItemFrameSelectionManager;
import com.loohp.imageframe.objectholders.IFPlayerManager;
import com.loohp.imageframe.objectholders.ImageMapManager;
import org.bukkit.command.CommandSender;
import java.util.Set;
import com.loohp.imageframe.objectholders.IntRangeList;
import java.net.URL;
import com.loohp.imageframe.objectholders.IFPlayerPreference;
import java.text.SimpleDateFormat;
import com.loohp.imageframe.objectholders.ImageMapAccessPermissionType;
import java.util.Map;
import java.util.List;
import com.loohp.imageframe.objectholders.Scheduler;
import com.loohp.imageframe.metrics.Metrics;
import com.loohp.imageframe.utils.MCVersion;
import org.bukkit.plugin.java.JavaPlugin;

public class ImageFrame extends JavaPlugin
{
    public static final int BSTATS_PLUGIN_ID = 16773;
    public static final String CONFIG_ID = "config";
    public static ImageFrame plugin;
    public static MCVersion version;
    public Metrics metrics;
    public static boolean viaHook;
    public static boolean viaDisableSmoothAnimationForLegacyPlayers;
    public static boolean updaterEnabled;
    public static Scheduler.ScheduledTask updaterTask;
    public static String messageReloaded;
    public static String messageImageMapAlreadyCreating;
    public static String messageImageMapProcessing;
    public static String messageImageMapProcessingActionBar;
    public static String messageImageMapCreated;
    public static String messageImageMapRefreshed;
    public static String messageImageMapDeleted;
    public static String messageImageMapRenamed;
    public static String messageImageMapTogglePaused;
    public static String messageImageMapPlaybackJumpTo;
    public static String messageImageMapPlayerPurge;
    public static String messageSetCreator;
    public static String messageUnableToLoadMap;
    public static String messageUnableToChangeImageType;
    public static String messageUnknownError;
    public static String messageImageOverMaxFileSize;
    public static String messageNotAnImageMap;
    public static List<String> messageURLImageMapInfo;
    public static String messageNoPermission;
    public static String messageNoConsole;
    public static String messageInvalidUsage;
    public static String messagePlayerNotFound;
    public static String messageNotEnoughSpace;
    public static String messageInvalidImageMap;
    public static String messageAccessUpdated;
    public static Map<ImageMapAccessPermissionType, String> messageAccessTypes;
    public static String messageAccessNoneType;
    public static String messageNotEnoughMaps;
    public static String messageURLRestricted;
    public static String messagePlayerCreationLimitReached;
    public static String messageOversize;
    public static String messageDuplicateMapName;
    public static String messageMapLookup;
    public static String messageItemFrameOccupied;
    public static String messageSelectionBegin;
    public static String messageSelectionClear;
    public static String messageSelectionCorner1;
    public static String messageSelectionCorner2;
    public static String messageSelectionInvalid;
    public static String messageSelectionOversize;
    public static String messageSelectionSuccess;
    public static String messageSelectionNoSelection;
    public static String messageSelectionIncorrectSize;
    public static String messageMarkersAddBegin;
    public static String messageMarkersAddConfirm;
    public static String messageMarkersRemove;
    public static String messageMarkersClear;
    public static String messageMarkersCancel;
    public static String messageMarkersDuplicateName;
    public static String messageMarkersNotAMarker;
    public static String messageMarkersNotRenderOnFrameWarning;
    public static String messageMarkersLimitReached;
    public static String messageInvalidOverlayMap;
    public static SimpleDateFormat dateFormat;
    public static String messagePreferencesUpdate;
    public static Map<IFPlayerPreference<?>, String> preferenceNames;
    public static Map<String, String> preferencesValues;
    public static String mapItemFormat;
    public static boolean requireEmptyMaps;
    public static int mapMaxSize;
    public static boolean restrictImageUrlEnabled;
    public static List<URL> restrictImageUrls;
    public static Map<String, Integer> playerCreationLimit;
    public static int mapMarkerLimit;
    public static long maxImageFileSize;
    public static int rateLimit;
    public static String combinedMapItemNameFormat;
    public static List<String> combinedMapItemLoreFormat;
    public static IntRangeList exemptMapIdsFromDeletion;
    public static boolean mapRenderersContextual;
    public static boolean handleAnimatedMapsOnMainThread;
    public static boolean sendAnimatedMapsOnMainThread;
    public static Set<CommandSender> processingMapCreation;
    public static ImageMapManager imageMapManager;
    public static IFPlayerManager ifPlayerManager;
    public static ItemFrameSelectionManager itemFrameSelectionManager;
    public static MapMarkerEditManager mapMarkerEditManager;
    public static CombinedMapItemHandler combinedMapItemHandler;
    public static AnimatedFakeMapManager animatedFakeMapManager;
    public static RateLimitedPacketSendingManager rateLimitedPacketSendingManager;
    
    public static boolean isURLAllowed(final String link) {
        if (!ImageFrame.restrictImageUrlEnabled) {
            return true;
        }
        try {
            final URL url = new URL(link);
            return ImageFrame.restrictImageUrls.stream().anyMatch(whitelisted -> url.getProtocol().equalsIgnoreCase(whitelisted.getProtocol()) && url.getHost().equalsIgnoreCase(whitelisted.getHost()) && url.getPath().toLowerCase().startsWith(whitelisted.getPath().toLowerCase()));
        }
        catch (final MalformedURLException e) {
            return false;
        }
    }
    
    public static <T extends UnsetState> T getPreferenceUnsetValue(final Player player, final IFPlayerPreference<T> preference) {
        final String prefix = "imageframe.preference.unsetdefault." + preference.name().toLowerCase() + ".";
        for (final Map.Entry<String, T> entry : preference.getSuggestedValues().entrySet()) {
            final T value = entry.getValue();
            if (!value.isUnset() && player.hasPermission(prefix + entry.getKey().toLowerCase())) {
                return value;
            }
        }
        return preference.getDefaultValue(ImageFrame.ifPlayerManager.getIFPlayer(player.getUniqueId()));
    }
    
    public static String getPreferenceTranslatedName(final IFPlayerPreference<?> preference) {
        return ImageFrame.preferenceNames.getOrDefault(preference, preference.name().toLowerCase());
    }
    
    public static String getPreferenceTranslatedValue(final Object value) {
        final String str = String.valueOf(value);
        return ImageFrame.preferencesValues.getOrDefault(str.toUpperCase(), str);
    }
    
    public static int getPlayerCreationLimit(final Player player) {
        if (player.hasPermission("imageframe.createlimit.unlimited")) {
            return -1;
        }
        int limit = Integer.MIN_VALUE;
        for (final Map.Entry<String, Integer> entry : ImageFrame.playerCreationLimit.entrySet()) {
            if (player.hasPermission("imageframe.createlimit." + entry.getKey())) {
                final int value = entry.getValue();
                if (value < 0) {
                    return -1;
                }
                if (value <= limit) {
                    continue;
                }
                limit = value;
            }
        }
        if (limit == Integer.MIN_VALUE) {
            return ImageFrame.playerCreationLimit.getOrDefault("default", -1);
        }
        return limit;
    }
    
    public static boolean hasImageMapPermission(final ImageMap imageMap, final CommandSender sender, final ImageMapAccessPermissionType permissionType) {
        return permissionType == null || sender.hasPermission("imageframe.adminbypass") || (sender instanceof Player && imageMap.hasPermission(((Player)sender).getUniqueId(), permissionType));
    }
    
    public static boolean isPluginEnabled(final String name) {
        return isPluginEnabled(name, true);
    }
    
    public static boolean isPluginEnabled(final String name, final boolean checkRunning) {
        final Plugin plugin = Bukkit.getPluginManager().getPlugin(name);
        return plugin != null && (!checkRunning || plugin.isEnabled());
    }
    
    public void onEnable() {
        ImageFrame.plugin = this;
        ImageFrame.version = MCVersion.resolve();
        if (!ImageFrame.version.isSupported()) {
            this.getServer().getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] This version of minecraft is unsupported! (" + ImageFrame.version.toString() + ")");
        }
        Charts.setup(this.metrics = new Metrics(this, 16773));
        this.getDataFolder().mkdirs();
        if (!ImageIO.getImageReadersByFormatName("webp").hasNext()) {
            IIORegistry.getDefaultInstance().registerServiceProvider(new WebPImageReaderSpi());
        }
        try {
            Config.loadConfig("config", new File(this.getDataFolder(), "config.yml"), this.getClass().getClassLoader().getResourceAsStream("config.yml"), this.getClass().getClassLoader().getResourceAsStream("config.yml"), true);
        }
        catch (final IOException e) {
            e.printStackTrace();
            this.getServer().getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        this.reloadConfig();
        this.getCommand("imageframe").setExecutor((CommandExecutor)new Commands());
        if (isPluginEnabled("ViaVersion")) {
            this.getServer().getConsoleSender().sendMessage(ChatColor.AQUA + "[ImageFrame] ImageFrame has hooked into ViaVersion!");
            ImageFrame.viaHook = true;
        }
        this.getServer().getPluginManager().registerEvents((Listener)new Debug(), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new Updater(), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new Events(), (Plugin)this);
        if (ModernEventsUtils.modernEventsExists()) {
            this.getServer().getPluginManager().registerEvents((Listener)new Events.ModernEvents(), (Plugin)this);
        }
        ImageFrame.processingMapCreation = new HashSet<CommandSender>();
        ImageFrame.imageMapManager = new ImageMapManager(new File(this.getDataFolder(), "data"));
        ImageFrame.ifPlayerManager = new IFPlayerManager(new File(this.getDataFolder(), "players"));
        ImageFrame.itemFrameSelectionManager = new ItemFrameSelectionManager();
        ImageFrame.mapMarkerEditManager = new MapMarkerEditManager();
        ImageFrame.combinedMapItemHandler = new CombinedMapItemHandler();
        ImageFrame.animatedFakeMapManager = new AnimatedFakeMapManager();
        ImageFrame.rateLimitedPacketSendingManager = new RateLimitedPacketSendingManager();
        Scheduler.runTaskAsynchronously((Plugin)this, () -> ImageFrame.imageMapManager.loadMaps());
        this.getServer().getConsoleSender().sendMessage(ChatColor.GREEN + "[ImageFrame] ImageFrame has been Enabled!");
    }
    
    public void onDisable() {
        if (ImageFrame.mapMarkerEditManager != null) {
            ImageFrame.mapMarkerEditManager.close();
        }
        if (ImageFrame.itemFrameSelectionManager != null) {
            ImageFrame.itemFrameSelectionManager.close();
        }
        if (ImageFrame.imageMapManager != null) {
            ImageFrame.imageMapManager.close();
        }
        if (ImageFrame.combinedMapItemHandler != null) {
            ImageFrame.combinedMapItemHandler.close();
        }
        this.getServer().getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] ImageFrame has been Disabled!");
    }
    
    public void reloadConfig() {
        final Config config = Config.getConfig("config");
        config.reload();
        ImageFrame.viaDisableSmoothAnimationForLegacyPlayers = config.getConfiguration().getBoolean("Hooks.ViaVersion.DisableSmoothAnimationForLegacyPlayers");
        ImageFrame.messageReloaded = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Reloaded"));
        ImageFrame.messageImageMapAlreadyCreating = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.ImageMapAlreadyCreating"));
        ImageFrame.messageImageMapProcessing = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.ImageMapProcessing"));
        ImageFrame.messageImageMapProcessingActionBar = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.ImageMapProcessingActionBar"));
        ImageFrame.messageImageMapCreated = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.ImageMapCreated"));
        ImageFrame.messageImageMapRefreshed = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.ImageMapRefreshed"));
        ImageFrame.messageImageMapDeleted = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.ImageMapDeleted"));
        ImageFrame.messageImageMapRenamed = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.ImageMapRenamed"));
        ImageFrame.messageImageMapTogglePaused = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.ImageMapTogglePaused"));
        ImageFrame.messageImageMapPlaybackJumpTo = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.ImageMapPlaybackJumpTo"));
        ImageFrame.messageImageMapPlayerPurge = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.ImageMapPlayerPurge"));
        ImageFrame.messageSetCreator = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.SetCreator"));
        ImageFrame.messageUnableToLoadMap = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.UnableToLoadMap"));
        ImageFrame.messageUnableToChangeImageType = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.UnableToChangeImageType"));
        ImageFrame.messageUnknownError = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.UnknownError"));
        ImageFrame.messageImageOverMaxFileSize = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.ImageOverMaxFileSize"));
        ImageFrame.messageNotAnImageMap = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.NotAnImageMap"));
        ImageFrame.messageURLImageMapInfo = config.getConfiguration().getStringList("Messages.URLImageMapInfo").stream().map(each -> ChatColorUtils.translateAlternateColorCodes('&', each)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        ImageFrame.messageNoPermission = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.NoPermission"));
        ImageFrame.messageNoConsole = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.NoConsole"));
        ImageFrame.messageInvalidUsage = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.InvalidUsage"));
        ImageFrame.messagePlayerNotFound = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.PlayerNotFound"));
        ImageFrame.messageNotEnoughSpace = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.NotEnoughSpace"));
        ImageFrame.messageInvalidImageMap = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.InvalidImageMap"));
        ImageFrame.messageAccessUpdated = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.AccessPermission.Updated"));
        ImageFrame.messageAccessTypes = new HashMap<ImageMapAccessPermissionType, String>();
        for (final ImageMapAccessPermissionType type : ImageMapAccessPermissionType.values().values()) {
            ImageFrame.messageAccessTypes.put(type, ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.AccessPermission.Types." + type.name())));
        }
        ImageFrame.messageAccessNoneType = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.AccessPermission.Types.NONE"));
        ImageFrame.messageNotEnoughMaps = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.NotEnoughMaps"));
        ImageFrame.messageURLRestricted = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.URLRestricted"));
        ImageFrame.messagePlayerCreationLimitReached = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.PlayerCreationLimitReached"));
        ImageFrame.messageOversize = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Oversize"));
        ImageFrame.messageDuplicateMapName = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.DuplicateMapName"));
        ImageFrame.messageMapLookup = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.MapLookup"));
        ImageFrame.messageItemFrameOccupied = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.ItemFrameOccupied"));
        ImageFrame.messageSelectionBegin = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Selection.Begin"));
        ImageFrame.messageSelectionClear = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Selection.Clear"));
        ImageFrame.messageSelectionCorner1 = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Selection.Corner1"));
        ImageFrame.messageSelectionCorner2 = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Selection.Corner2"));
        ImageFrame.messageSelectionInvalid = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Selection.Invalid"));
        ImageFrame.messageSelectionOversize = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Selection.Oversize"));
        ImageFrame.messageSelectionSuccess = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Selection.Success"));
        ImageFrame.messageSelectionNoSelection = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Selection.NoSelection"));
        ImageFrame.messageSelectionIncorrectSize = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Selection.IncorrectSize"));
        ImageFrame.messageMarkersAddBegin = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Markers.AddBegin"));
        ImageFrame.messageMarkersAddConfirm = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Markers.AddConfirm"));
        ImageFrame.messageMarkersRemove = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Markers.Remove"));
        ImageFrame.messageMarkersClear = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Markers.Clear"));
        ImageFrame.messageMarkersCancel = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Markers.Cancel"));
        ImageFrame.messageMarkersDuplicateName = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Markers.DuplicateName"));
        ImageFrame.messageMarkersNotAMarker = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Markers.NotAMarker"));
        ImageFrame.messageMarkersNotRenderOnFrameWarning = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Markers.NotRenderOnFrameWarning"));
        ImageFrame.messageMarkersLimitReached = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Markers.LimitReached"));
        ImageFrame.messageInvalidOverlayMap = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.InvalidOverlayMap"));
        ImageFrame.dateFormat = new SimpleDateFormat(config.getConfiguration().getString("Messages.DateFormat"));
        ImageFrame.messagePreferencesUpdate = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Preferences.UpdateMessage"));
        ImageFrame.preferenceNames = new HashMap<IFPlayerPreference<?>, String>();
        for (final IFPlayerPreference<?> preference : IFPlayerPreference.values()) {
            if (config.getConfiguration().contains("Messages.Preferences.Keys." + preference.name())) {
                ImageFrame.preferenceNames.put(preference, ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Preferences.Keys." + preference.name())));
            }
        }
        ImageFrame.preferencesValues = new HashMap<String, String>();
        for (final String key : config.getConfiguration().getConfigurationSection("Messages.Preferences.Values").getKeys(false)) {
            ImageFrame.preferencesValues.put(key, ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Messages.Preferences.Values." + key)));
        }
        ImageFrame.mapItemFormat = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Settings.MapItemFormat"));
        ImageFrame.requireEmptyMaps = config.getConfiguration().getBoolean("Settings.RequireEmptyMaps");
        ImageFrame.mapMaxSize = config.getConfiguration().getInt("Settings.MaxSize");
        ImageFrame.restrictImageUrlEnabled = config.getConfiguration().getBoolean("Settings.RestrictImageUrl.Enabled");
        ImageFrame.restrictImageUrls = config.getConfiguration().getStringList("Settings.RestrictImageUrl.Whitelist").stream().map(s -> {
            try {
                return new URL(s);
            }
            catch (final MalformedURLException e) {
                e.printStackTrace();
                return null;
            }
        }).filter(u -> u != null).collect((Collector<? super Object, ?, List<URL>>)Collectors.toList());
        ImageFrame.playerCreationLimit = new HashMap<String, Integer>();
        for (final String group : config.getConfiguration().getConfigurationSection("Settings.PlayerCreationLimit").getKeys(false)) {
            ImageFrame.playerCreationLimit.put(group, config.getConfiguration().getInt("Settings.PlayerCreationLimit." + group));
        }
        ImageFrame.mapMarkerLimit = config.getConfiguration().getInt("Settings.MapMarkerLimit");
        ImageFrame.maxImageFileSize = config.getConfiguration().getLong("Settings.MaxImageFileSize");
        ImageFrame.combinedMapItemNameFormat = ChatColorUtils.translateAlternateColorCodes('&', config.getConfiguration().getString("Settings.CombinedMapItem.Name"));
        ImageFrame.combinedMapItemLoreFormat = config.getConfiguration().getStringList("Settings.CombinedMapItem.Lore").stream().map(each -> ChatColorUtils.translateAlternateColorCodes('&', each)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        ImageFrame.exemptMapIdsFromDeletion = config.getConfiguration().getList("Settings.ExemptMapIdsFromDeletion").stream().map(v -> {
            try {
                if (v instanceof Number) {
                    return IntRange.of(((Number)v).intValue());
                }
                else {
                    return IntRange.of(v.toString());
                }
            }
            catch (final Throwable e2) {
                e2.printStackTrace();
                return null;
            }
        }).filter(v -> v != null).collect((Collector<? super Object, ?, IntRangeList>)Collectors.toCollection((Supplier<R>)IntRangeList::new));
        ImageFrame.rateLimit = config.getConfiguration().getInt("Settings.MapPacketSendingRateLimit");
        ImageFrame.mapRenderersContextual = config.getConfiguration().getBoolean("Settings.MapRenderersContextual");
        ImageFrame.handleAnimatedMapsOnMainThread = config.getConfiguration().getBoolean("Settings.HandleAnimatedMapsOnMainThread");
        ImageFrame.sendAnimatedMapsOnMainThread = config.getConfiguration().getBoolean("Settings.SendAnimatedMapsOnMainThread");
        if (ImageFrame.updaterTask != null) {
            ImageFrame.updaterTask.cancel();
        }
        ImageFrame.updaterEnabled = config.getConfiguration().getBoolean("Updater");
        if (ImageFrame.updaterEnabled) {
            Bukkit.getPluginManager().registerEvents((Listener)new Updater(), (Plugin)this);
        }
    }
    
    static {
        ImageFrame.viaHook = false;
        ImageFrame.viaDisableSmoothAnimationForLegacyPlayers = false;
        ImageFrame.updaterTask = null;
    }
}
