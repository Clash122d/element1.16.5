// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus;

import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import com.extendedclip.deluxemenus.cache.SimpleCache;
import java.util.function.Predicate;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.utils.Messages;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import org.bukkit.command.CommandSender;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import org.bukkit.entity.Player;
import com.extendedclip.deluxemenus.metrics.Metrics;
import java.util.Optional;
import com.extendedclip.deluxemenus.hooks.OraxenHook;
import com.extendedclip.deluxemenus.hooks.ItemsAdderHook;
import com.extendedclip.deluxemenus.hooks.HeadDatabaseHook;
import com.extendedclip.deluxemenus.hooks.TextureHeadHook;
import com.extendedclip.deluxemenus.hooks.BaseHeadHook;
import com.extendedclip.deluxemenus.hooks.NamedHeadHook;
import com.extendedclip.deluxemenus.menu.HeadType;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import java.util.HashMap;
import com.extendedclip.deluxemenus.menu.Menu;
import com.extendedclip.deluxemenus.placeholder.Expansion;
import com.extendedclip.deluxemenus.updatechecker.UpdateChecker;
import com.extendedclip.deluxemenus.commands.DeluxeMenusCommands;
import com.extendedclip.deluxemenus.listener.PlayerListener;
import com.extendedclip.deluxemenus.utils.VersionHelper;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.logging.Level;
import com.extendedclip.deluxemenus.nbt.NbtProvider;
import com.extendedclip.deluxemenus.libs.adventure.adventure.platform.bukkit.BukkitAudiences;
import com.extendedclip.deluxemenus.dupe.DupeFixer;
import com.extendedclip.deluxemenus.dupe.MenuItemMarker;
import com.extendedclip.deluxemenus.persistentmeta.PersistentMetaHandler;
import org.bukkit.inventory.ItemStack;
import com.extendedclip.deluxemenus.hooks.VaultHook;
import com.extendedclip.deluxemenus.hooks.ItemHook;
import com.extendedclip.deluxemenus.config.DeluxeMenusConfig;
import com.extendedclip.deluxemenus.utils.DebugLevel;
import org.bukkit.Material;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;

public class DeluxeMenus extends JavaPlugin
{
    public static final Map<String, Material> MATERIALS;
    private static DeluxeMenus instance;
    private static DebugLevel debugLevel;
    private DeluxeMenusConfig menuConfig;
    private Map<String, ItemHook> itemHooks;
    private VaultHook vaultHook;
    private boolean checkUpdates;
    private ItemStack head;
    private PersistentMetaHandler persistentMetaHandler;
    private MenuItemMarker menuItemMarker;
    private DupeFixer dupeFixer;
    private BukkitAudiences adventure;
    
    public void onLoad() {
        DeluxeMenus.instance = this;
        this.persistentMetaHandler = new PersistentMetaHandler();
        if (NbtProvider.isAvailable()) {
            debug(DebugLevel.HIGHEST, Level.INFO, "NMS hook has been setup successfully!");
            return;
        }
        debug(DebugLevel.HIGHEST, Level.WARNING, "Could not setup a NMS hook for your server version!");
    }
    
    public void onEnable() {
        if (!this.hookPlaceholderAPI()) {
            debug(DebugLevel.HIGHEST, Level.SEVERE, "Could not hook into PlaceholderAPI!", "DeluxeMenus will now disable!");
            Bukkit.getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        debug(DebugLevel.HIGHEST, Level.INFO, "Successfully hooked into PlaceholderAPI!");
        this.menuItemMarker = new MenuItemMarker(this);
        this.dupeFixer = new DupeFixer(this, this.menuItemMarker);
        this.adventure = BukkitAudiences.create((Plugin)this);
        if (!VersionHelper.IS_ITEM_LEGACY) {
            this.head = new ItemStack(Material.PLAYER_HEAD, 1);
        }
        else {
            this.head = new ItemStack(Material.valueOf("SKULL_ITEM"), 1, (short)3);
        }
        this.menuConfig = new DeluxeMenusConfig(this);
        if (this.menuConfig.loadDefConfig()) {
            debugLevel(this.menuConfig.debugLevel());
            this.checkUpdates = this.getConfig().getBoolean("check_updates");
            debug(DebugLevel.HIGHEST, Level.INFO, this.menuConfig.loadGUIMenus() + " GUI menus loaded!");
        }
        else {
            debug(DebugLevel.HIGHEST, Level.WARNING, "Failed to load from config.yml. Use /dm reload after fixing your errors.");
        }
        new PlayerListener(this);
        new DeluxeMenusCommands(this);
        Bukkit.getMessenger().registerOutgoingPluginChannel((Plugin)this, "BungeeCord");
        if (this.checkUpdates) {
            final UpdateChecker updateChecker = new UpdateChecker(this);
            if (updateChecker.updateAvailable()) {
                debug(DebugLevel.HIGHEST, Level.INFO, "An update for DeluxeMenus (DeluxeMenus v" + updateChecker.getLatestVersion(), "is available at https://www.spigotmc.org/resources/deluxemenus.11734/");
            }
            else {
                debug(DebugLevel.HIGHEST, Level.INFO, "You are running the latest version of DeluxeMenus!");
            }
        }
        this.setupItemHooks();
        if (Bukkit.getPluginManager().getPlugin("Vault") != null) {
            this.vaultHook = new VaultHook();
            if (this.vaultHook.hooked()) {
                debug(DebugLevel.HIGHEST, Level.INFO, "Successfully hooked into Vault!");
            }
        }
        this.startMetrics();
        new Expansion(this).register();
    }
    
    public void onDisable() {
        Bukkit.getMessenger().unregisterOutgoingPluginChannel((Plugin)this, "BungeeCord");
        Bukkit.getScheduler().cancelTasks((Plugin)this);
        if (this.adventure != null) {
            this.adventure.close();
            this.adventure = null;
        }
        Menu.unloadForShutdown();
        this.itemHooks.clear();
        DeluxeMenus.instance = null;
    }
    
    private void setupItemHooks() {
        this.itemHooks = new HashMap<String, ItemHook>();
        if (PlaceholderAPIPlugin.getServerVersion().isSpigot()) {
            this.itemHooks.put(HeadType.NAMED.getHookName(), new NamedHeadHook(this));
            this.itemHooks.put(HeadType.BASE64.getHookName(), new BaseHeadHook());
            this.itemHooks.put(HeadType.TEXTURE.getHookName(), new TextureHeadHook());
        }
        if (Bukkit.getPluginManager().isPluginEnabled("HeadDatabase")) {
            try {
                Class.forName("me.arcaniax.hdb.api.HeadDatabaseAPI");
                this.itemHooks.put(HeadType.HDB.getHookName(), new HeadDatabaseHook());
            }
            catch (final ClassNotFoundException ex) {}
        }
        if (Bukkit.getPluginManager().isPluginEnabled("ItemsAdder")) {
            this.itemHooks.put("itemsadder", new ItemsAdderHook());
        }
        if (Bukkit.getPluginManager().isPluginEnabled("Oraxen")) {
            this.itemHooks.put("oraxen", new OraxenHook());
        }
    }
    
    public Optional<ItemHook> getItemHook(final String id) {
        return Optional.ofNullable(this.itemHooks.get(id));
    }
    
    public ItemStack getHead() {
        return (this.head != null) ? this.head : new ItemStack(Material.DIRT, 1);
    }
    
    public static DeluxeMenus getInstance() {
        return DeluxeMenus.instance;
    }
    
    public static DebugLevel debugLevel() {
        return DeluxeMenus.debugLevel;
    }
    
    public static void debugLevel(final DebugLevel level) {
        DeluxeMenus.debugLevel = level;
    }
    
    public static DebugLevel printStacktraceLevel() {
        return DebugLevel.MEDIUM;
    }
    
    public static boolean shouldPrintStackTrace() {
        return debugLevel().getPriority() <= printStacktraceLevel().getPriority();
    }
    
    public static void printStacktrace(final String message, final Throwable throwable) {
        if (!shouldPrintStackTrace()) {
            return;
        }
        getInstance().getLogger().log(Level.SEVERE, message, throwable);
    }
    
    private void startMetrics() {
        final Metrics metrics = new Metrics(this, 445);
        metrics.addCustomChart(new Metrics.SingleLineChart("menus", Menu::getLoadedMenuSize));
    }
    
    public void connect(final Player p, final String server) {
        final ByteArrayDataOutput out = ByteStreams.newDataOutput();
        try {
            out.writeUTF("Connect");
            out.writeUTF(server);
        }
        catch (final Exception e) {
            debug(DebugLevel.HIGHEST, Level.SEVERE, "There was a problem attempting to send " + p.getName() + " to server " + server);
            printStacktrace("There was a problem attempting to send " + p.getName() + " to server " + server, (Throwable)e);
        }
        p.sendPluginMessage((Plugin)this, "BungeeCord", out.toByteArray());
    }
    
    public void sms(final CommandSender s, final Component msg) {
        this.adventure().sender(s).sendMessage(msg);
    }
    
    public void sms(final CommandSender s, final Messages msg) {
        this.adventure().sender(s).sendMessage(msg.message());
    }
    
    public static void debug(@NotNull final DebugLevel debugLevel, @NotNull final Level level, @NotNull final String... messages) {
        if (debugLevel().getPriority() > debugLevel.getPriority()) {
            return;
        }
        getInstance().getLogger().log(level, String.join(System.lineSeparator(), (CharSequence[])messages));
    }
    
    private boolean hookPlaceholderAPI() {
        return Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null;
    }
    
    public MenuItemMarker getMenuItemMarker() {
        return this.menuItemMarker;
    }
    
    public DeluxeMenusConfig getConfiguration() {
        return this.menuConfig;
    }
    
    public VaultHook getVault() {
        return this.vaultHook;
    }
    
    public PersistentMetaHandler getPersistentMetaHandler() {
        return this.persistentMetaHandler;
    }
    
    public BukkitAudiences adventure() {
        if (this.adventure == null) {
            throw new IllegalStateException("Tried to access Adventure when the plugin was disabled!");
        }
        return this.adventure;
    }
    
    public void clearCaches() {
        this.itemHooks.values().stream().filter(Objects::nonNull).filter(hook -> hook instanceof SimpleCache).map(hook -> (SimpleCache)hook).forEach(SimpleCache::clearCache);
    }
    
    static {
        MATERIALS = Arrays.stream(Material.values()).collect(Collectors.toUnmodifiableMap((Function<? super Material, ? extends String>)Enum::name, (Function<? super Material, ? extends Material>)Function.identity()));
        DeluxeMenus.debugLevel = DebugLevel.LOWEST;
    }
}
