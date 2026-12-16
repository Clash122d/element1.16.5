// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit;

import java.util.Map;
import java.util.logging.Level;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.File;
import com.sk89q.worldguard.util.logging.RecordMessagePrefixer;
import java.util.logging.Logger;
import com.sk89q.worldedit.bukkit.BukkitCommandSender;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.OfflinePlayer;
import com.sk89q.minecraft.util.commands.WrappedCommandException;
import com.sk89q.minecraft.util.commands.CommandUsageException;
import com.sk89q.minecraft.util.commands.MissingNestedCommandException;
import com.sk89q.minecraft.util.commands.CommandPermissionsException;
import org.bukkit.ChatColor;
import com.sk89q.minecraft.util.commands.CommandException;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import com.sk89q.worldguard.blacklist.Blacklist;
import com.sk89q.worldguard.protection.managers.storage.RegionDriver;
import com.sk89q.worldguard.protection.flags.Flags;
import java.util.function.BiFunction;
import java.util.HashMap;
import com.sk89q.worldguard.protection.managers.storage.sql.SQLDriver;
import com.sk89q.worldguard.protection.managers.storage.file.DirectoryYamlDriver;
import com.sk89q.worldguard.protection.managers.RegionManager;
import java.util.Iterator;
import com.sk89q.worldguard.bukkit.bstats.bukkit.Metrics;
import com.sk89q.worldguard.protection.flags.registry.SimpleFlagRegistry;
import org.bukkit.event.Event;
import com.sk89q.worldguard.bukkit.util.Events;
import com.sk89q.worldguard.bukkit.event.player.ProcessPlayerEvent;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.World;
import com.sk89q.worldguard.bukkit.listener.WorldGuardWorldListener;
import com.sk89q.worldguard.bukkit.listener.WorldGuardCommandBookListener;
import com.sk89q.worldguard.bukkit.listener.DebuggingListener;
import com.sk89q.worldguard.bukkit.listener.InvincibilityListener;
import com.sk89q.worldguard.bukkit.listener.BuildPermissionListener;
import com.sk89q.worldguard.bukkit.listener.PlayerModesListener;
import com.sk89q.worldguard.bukkit.listener.EventAbstractionListener;
import com.sk89q.worldguard.bukkit.listener.BlockedPotionsListener;
import com.sk89q.worldguard.bukkit.listener.WorldRulesListener;
import com.sk89q.worldguard.bukkit.listener.RegionFlagsListener;
import com.sk89q.worldguard.bukkit.listener.RegionProtectionListener;
import com.sk89q.worldguard.bukkit.listener.ChestProtectionListener;
import com.sk89q.worldguard.bukkit.listener.BlacklistListener;
import com.sk89q.worldguard.bukkit.listener.WorldGuardHangingListener;
import com.sk89q.worldguard.bukkit.listener.WorldGuardServerListener;
import com.sk89q.worldguard.bukkit.listener.WorldGuardVehicleListener;
import com.sk89q.worldguard.bukkit.listener.WorldGuardWeatherListener;
import com.sk89q.worldguard.bukkit.listener.WorldGuardEntityListener;
import com.sk89q.worldguard.bukkit.listener.WorldGuardBlockListener;
import com.sk89q.worldguard.bukkit.listener.WorldGuardPlayerListener;
import org.bukkit.event.Listener;
import com.sk89q.worldguard.commands.GeneralCommands;
import com.sk89q.worldguard.commands.ProtectionCommands;
import com.sk89q.worldguard.commands.ToggleCommands;
import com.sk89q.bukkit.util.CommandsManagerRegistration;
import java.util.List;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.bukkit.util.logging.ClassSourceValidator;
import com.sk89q.minecraft.util.commands.Injector;
import com.sk89q.minecraft.util.commands.SimpleInjector;
import com.sk89q.worldguard.bukkit.session.BukkitSessionManager;
import com.sk89q.worldguard.internal.platform.WorldGuardPlatform;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.plugin.Plugin;
import com.sk89q.wepif.PermissionsResolverManager;
import com.sk89q.worldguard.bukkit.listener.PlayerMoveListener;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.minecraft.util.commands.CommandsManager;
import org.bukkit.plugin.java.JavaPlugin;

public class WorldGuardPlugin extends JavaPlugin
{
    private static WorldGuardPlugin inst;
    private static BukkitWorldGuardPlatform platform;
    private final CommandsManager<Actor> commands;
    private PlayerMoveListener playerMoveListener;
    
    public WorldGuardPlugin() {
        WorldGuardPlugin.inst = this;
        this.commands = new CommandsManager<Actor>() {
            public boolean hasPermission(final Actor player, final String perm) {
                return player.hasPermission(perm);
            }
        };
    }
    
    public static WorldGuardPlugin inst() {
        return WorldGuardPlugin.inst;
    }
    
    public void onEnable() {
        this.configureLogger();
        this.getDataFolder().mkdirs();
        PermissionsResolverManager.initialize((Plugin)this);
        WorldGuard.getInstance().setPlatform(WorldGuardPlugin.platform = new BukkitWorldGuardPlatform());
        WorldGuard.getInstance().setup();
        final BukkitSessionManager sessionManager = (BukkitSessionManager)WorldGuardPlugin.platform.getSessionManager();
        this.commands.setInjector((Injector)new SimpleInjector(new Object[] { WorldGuard.getInstance() }));
        final ClassSourceValidator verifier = new ClassSourceValidator((Plugin)this);
        verifier.reportMismatches((List<Class<?>>)ImmutableList.of((Object)ProtectedRegion.class, (Object)ProtectedCuboidRegion.class, (Object)Flag.class));
        final CommandsManagerRegistration reg = new CommandsManagerRegistration((Plugin)this, (CommandsManager)this.commands);
        reg.register((Class)ToggleCommands.class);
        reg.register((Class)ProtectionCommands.class);
        this.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this, () -> {
            if (!WorldGuardPlugin.platform.getGlobalStateManager().hasCommandBookGodMode()) {
                reg.register((Class)GeneralCommands.class);
            }
            return;
        }, 0L);
        this.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this, (Runnable)sessionManager, 20L, 20L);
        this.getServer().getPluginManager().registerEvents((Listener)sessionManager, (Plugin)this);
        new WorldGuardPlayerListener(this).registerEvents();
        new WorldGuardBlockListener(this).registerEvents();
        new WorldGuardEntityListener(this).registerEvents();
        new WorldGuardWeatherListener(this).registerEvents();
        new WorldGuardVehicleListener(this).registerEvents();
        new WorldGuardServerListener(this).registerEvents();
        new WorldGuardHangingListener(this).registerEvents();
        (this.playerMoveListener = new PlayerMoveListener(this)).registerEvents();
        new BlacklistListener(this).registerEvents();
        new ChestProtectionListener(this).registerEvents();
        new RegionProtectionListener(this).registerEvents();
        new RegionFlagsListener(this).registerEvents();
        new WorldRulesListener(this).registerEvents();
        new BlockedPotionsListener(this).registerEvents();
        new EventAbstractionListener(this).registerEvents();
        new PlayerModesListener(this).registerEvents();
        new BuildPermissionListener(this).registerEvents();
        new InvincibilityListener(this).registerEvents();
        if ("true".equalsIgnoreCase(System.getProperty("worldguard.debug.listener"))) {
            new DebuggingListener(this, WorldGuard.logger).registerEvents();
        }
        WorldGuardPlugin.platform.getGlobalStateManager().updateCommandBookGodMode();
        if (this.getServer().getPluginManager().isPluginEnabled("CommandBook")) {
            this.getServer().getPluginManager().registerEvents((Listener)new WorldGuardCommandBookListener(this), (Plugin)this);
        }
        final WorldGuardWorldListener worldListener = new WorldGuardWorldListener(this);
        for (final World world : this.getServer().getWorlds()) {
            worldListener.initWorld(world);
        }
        worldListener.registerEvents();
        Bukkit.getScheduler().runTask((Plugin)this, () -> {
            Bukkit.getServer().getOnlinePlayers().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Player player = iterator2.next();
                final ProcessPlayerEvent event = new ProcessPlayerEvent(player);
                Events.fire(event);
            }
            return;
        });
        ((SimpleFlagRegistry)WorldGuard.getInstance().getFlagRegistry()).setInitialized(true);
        final Metrics metrics = new Metrics((Plugin)this, 3283);
        if (metrics.isEnabled() && WorldGuardPlugin.platform.getGlobalStateManager().extraStats) {
            this.setupCustomCharts(metrics);
        }
    }
    
    private void setupCustomCharts(final Metrics metrics) {
        metrics.addCustomChart(new Metrics.SingleLineChart("region_count", () -> WorldGuardPlugin.platform.getRegionContainer().getLoaded().stream().mapToInt(RegionManager::size).sum()));
        metrics.addCustomChart(new Metrics.SimplePie("region_driver", () -> {
            final RegionDriver driver = WorldGuardPlugin.platform.getGlobalStateManager().selectedRegionStoreDriver;
            return (driver instanceof DirectoryYamlDriver) ? "yaml" : ((driver instanceof SQLDriver) ? "sql" : "unknown");
        }));
        metrics.addCustomChart(new Metrics.DrilldownPie("blacklist", () -> {
            int empty = 0;
            final HashMap<String, Integer> blacklistMap = new HashMap<String, Integer>();
            final HashMap<String, Integer> whitelistMap = new HashMap<String, Integer>();
            WorldGuardPlugin.platform.getGlobalStateManager().getWorldConfigs().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final BukkitWorldConfiguration worldConfig = iterator.next();
                final Blacklist blacklist = worldConfig.getBlacklist();
                if (blacklist != null && !blacklist.isEmpty()) {
                    final HashMap<String, Integer> target = blacklist.isWhitelist() ? whitelistMap : blacklistMap;
                    final int floor = (blacklist.getItemCount() - 1) / 10 * 10;
                    String string;
                    if (floor >= 100) {
                        string = "101+";
                    }
                    else {
                        string = floor + 1 + " - " + (floor + 10);
                    }
                    final String range = string;
                    target.merge(range, 1, Integer::sum);
                }
                else {
                    ++empty;
                }
            }
            final HashMap<String, HashMap<String, Integer>> blacklistCounts = new HashMap<String, HashMap<String, Integer>>();
            final HashMap<String, Integer> emptyMap = new HashMap<String, Integer>();
            emptyMap.put("empty", empty);
            blacklistCounts.put("empty", emptyMap);
            blacklistCounts.put("blacklist", blacklistMap);
            blacklistCounts.put("whitelist", whitelistMap);
            return blacklistCounts;
        }));
        metrics.addCustomChart(new Metrics.SimplePie("chest_protection", () -> "" + WorldGuardPlugin.platform.getGlobalStateManager().getWorldConfigs().stream().anyMatch(cfg -> cfg.signChestProtection)));
        metrics.addCustomChart(new Metrics.SimplePie("build_permissions", () -> "" + WorldGuardPlugin.platform.getGlobalStateManager().getWorldConfigs().stream().anyMatch(cfg -> cfg.buildPermissions)));
        metrics.addCustomChart(new Metrics.SimplePie("custom_flags", () -> "" + (WorldGuard.getInstance().getFlagRegistry().size() > Flags.INBUILT_FLAGS.size())));
        metrics.addCustomChart(new Metrics.SimplePie("custom_handlers", () -> "" + WorldGuard.getInstance().getPlatform().getSessionManager().customHandlersRegistered()));
    }
    
    public void onDisable() {
        WorldGuard.getInstance().disable();
        this.getServer().getScheduler().cancelTasks((Plugin)this);
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        try {
            final Actor actor = this.wrapCommandSender(sender);
            try {
                this.commands.execute(cmd.getName(), args, (Object)actor, new Object[] { actor });
            }
            catch (final Throwable t) {
                Throwable next = t;
                do {
                    try {
                        WorldGuard.getInstance().getExceptionConverter().convert(next);
                    }
                    catch (final org.enginehub.piston.exception.CommandException pce) {
                        if (pce.getCause() instanceof CommandException) {
                            throw (CommandException)pce.getCause();
                        }
                    }
                    next = next.getCause();
                } while (next != null);
                throw t;
            }
        }
        catch (final CommandPermissionsException e) {
            sender.sendMessage(ChatColor.RED + "\u0423 \u0432\u0430\u0441 \u043d\u0435\u0442 \u043d\u0430 \u044d\u0442\u043e \u0440\u0430\u0437\u0440\u0435\u0448\u0435\u043d\u0438\u044f.");
        }
        catch (final MissingNestedCommandException e2) {
            sender.sendMessage(ChatColor.RED + e2.getUsage());
        }
        catch (final CommandUsageException e3) {
            sender.sendMessage(ChatColor.RED + e3.getMessage());
            sender.sendMessage(ChatColor.RED + e3.getUsage());
        }
        catch (final WrappedCommandException e4) {
            sender.sendMessage(ChatColor.RED + e4.getCause().getMessage());
        }
        catch (final CommandException e5) {
            sender.sendMessage(ChatColor.RED + e5.getMessage());
        }
        return true;
    }
    
    public boolean inGroup(final OfflinePlayer player, final String group) {
        try {
            return PermissionsResolverManager.getInstance().inGroup(player, group);
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return false;
        }
    }
    
    public String[] getGroups(final OfflinePlayer player) {
        try {
            return PermissionsResolverManager.getInstance().getGroups(player);
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return new String[0];
        }
    }
    
    public boolean hasPermission(final CommandSender sender, final String perm) {
        if (sender.isOp()) {
            if (!(sender instanceof Player)) {
                return true;
            }
            if (WorldGuardPlugin.platform.getGlobalStateManager().get(BukkitAdapter.adapt(((Player)sender).getWorld())).opPermissions) {
                return true;
            }
        }
        if (sender instanceof Player) {
            final Player player = (Player)sender;
            return PermissionsResolverManager.getInstance().hasPermission(player.getWorld().getName(), (OfflinePlayer)player, perm);
        }
        return false;
    }
    
    public void checkPermission(final CommandSender sender, final String perm) throws CommandPermissionsException {
        if (!this.hasPermission(sender, perm)) {
            throw new CommandPermissionsException();
        }
    }
    
    public WorldEditPlugin getWorldEdit() throws CommandException {
        final Plugin worldEdit = this.getServer().getPluginManager().getPlugin("WorldEdit");
        if (worldEdit == null) {
            throw new CommandException("WorldEdit does not appear to be installed.");
        }
        if (!worldEdit.isEnabled()) {
            throw new CommandException("WorldEdit does not appear to be enabled.");
        }
        if (worldEdit instanceof WorldEditPlugin) {
            return (WorldEditPlugin)worldEdit;
        }
        throw new CommandException("WorldEdit detection failed (report error).");
    }
    
    public LocalPlayer wrapPlayer(final Player player) {
        return new BukkitPlayer(this, player);
    }
    
    public LocalPlayer wrapPlayer(final Player player, final boolean silenced) {
        return new BukkitPlayer(this, player, silenced);
    }
    
    public Actor wrapCommandSender(final CommandSender sender) {
        if (sender instanceof Player) {
            return (Actor)this.wrapPlayer((Player)sender);
        }
        try {
            return (Actor)new BukkitCommandSender(this.getWorldEdit(), sender);
        }
        catch (final CommandException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public CommandSender unwrapActor(final Actor sender) {
        if (sender instanceof BukkitPlayer) {
            return (CommandSender)((BukkitPlayer)sender).getPlayer();
        }
        if (sender instanceof BukkitCommandSender) {
            return (CommandSender)Bukkit.getConsoleSender();
        }
        throw new IllegalArgumentException("Unknown actor type. Please report");
    }
    
    public LocalPlayer wrapOfflinePlayer(final OfflinePlayer player) {
        return new BukkitOfflinePlayer(this, player);
    }
    
    public ProtectionQuery createProtectionQuery() {
        return new ProtectionQuery();
    }
    
    private void configureLogger() {
        RecordMessagePrefixer.register(Logger.getLogger("com.sk89q.worldguard"), "[WorldGuard] ");
    }
    
    public void createDefaultConfiguration(final File actual, final String defaultName) {
        final File parent = actual.getParentFile();
        if (!parent.exists()) {
            parent.mkdirs();
        }
        if (actual.exists()) {
            return;
        }
        try (final InputStream stream = this.getResource("defaults/" + defaultName)) {
            if (stream == null) {
                throw new FileNotFoundException();
            }
            this.copyDefaultConfig(stream, actual, defaultName);
        }
        catch (final IOException e) {
            this.getLogger().severe("Unable to read default configuration: " + defaultName);
        }
    }
    
    private void copyDefaultConfig(final InputStream input, final File actual, final String name) {
        try (final FileOutputStream output = new FileOutputStream(actual)) {
            final byte[] buf = new byte[8192];
            int length;
            while ((length = input.read(buf)) > 0) {
                output.write(buf, 0, length);
            }
            this.getLogger().info("Default configuration file written: " + name);
        }
        catch (final IOException e) {
            this.getLogger().log(Level.WARNING, "Failed to write default config file", e);
        }
    }
    
    public PlayerMoveListener getPlayerMoveListener() {
        return this.playerMoveListener;
    }
}
