// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import com.google.common.collect.Sets;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import org.enginehub.piston.Command;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.fastasyncworldedit.bukkit.util.MinecraftVersion;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.Collection;
import java.util.EnumMap;
import com.sk89q.worldedit.extension.platform.Preference;
import com.sk89q.worldedit.extension.platform.Capability;
import java.util.Map;
import com.sk89q.worldedit.LocalConfiguration;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.bukkit.util.CommandInfo;
import com.sk89q.worldedit.util.formatting.WorldEditText;
import com.sk89q.worldedit.WorldEdit;
import java.util.stream.Stream;
import java.util.function.Function;
import com.sk89q.worldedit.command.util.PermissionCondition;
import org.enginehub.piston.CommandManager;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.Player;
import java.util.Iterator;
import java.util.ArrayList;
import com.sk89q.worldedit.world.World;
import java.util.List;
import org.bukkit.entity.EntityType;
import com.sk89q.worldedit.world.DataFixer;
import org.bukkit.Bukkit;
import com.sk89q.worldedit.world.registry.Registries;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldedit.util.SideEffect;
import java.util.Set;
import com.fastasyncworldedit.core.extent.processor.lighting.RelighterFactory;
import com.sk89q.worldedit.extension.platform.Watchdog;
import com.sk89q.worldedit.util.lifecycle.Lifecycled;
import com.sk89q.bukkit.util.CommandRegistration;
import org.bukkit.Server;
import org.apache.logging.log4j.Logger;
import com.sk89q.worldedit.extension.platform.MultiUserPlatform;
import com.sk89q.worldedit.extension.platform.AbstractPlatform;

public class BukkitServerInterface extends AbstractPlatform implements MultiUserPlatform
{
    private static final Logger LOGGER;
    public final Server server;
    public final WorldEditPlugin plugin;
    private final CommandRegistration dynamicCommands;
    private final Lifecycled<Watchdog> watchdog;
    private RelighterFactory relighterFactory;
    private boolean hookingEvents;
    private static final Set<SideEffect> SUPPORTED_SIDE_EFFECTS;
    
    public BukkitServerInterface(final WorldEditPlugin plugin, final Server server) {
        this.plugin = plugin;
        this.server = server;
        this.dynamicCommands = new CommandRegistration((Plugin)plugin);
        this.watchdog = (Lifecycled<Watchdog>)plugin.getLifecycledBukkitImplAdapter().filter(BukkitImplAdapter::supportsWatchdog).map(BukkitWatchdog::new);
    }
    
    CommandRegistration getDynamicCommands() {
        return this.dynamicCommands;
    }
    
    boolean isHookingEvents() {
        return this.hookingEvents;
    }
    
    @Override
    public Registries getRegistries() {
        return BukkitRegistries.getInstance();
    }
    
    @Override
    public int getDataVersion() {
        if (this.plugin.getLifecycledBukkitImplAdapter().isValid()) {
            return Bukkit.getUnsafe().getDataVersion();
        }
        return -1;
    }
    
    @Override
    public DataFixer getDataFixer() {
        if (this.plugin.getBukkitImplAdapter() != null) {
            return this.plugin.getBukkitImplAdapter().getDataFixer();
        }
        return null;
    }
    
    @Override
    public boolean isValidMobType(final String type) {
        if (!type.startsWith("minecraft:")) {
            return false;
        }
        final EntityType entityType = EntityType.fromName(type.substring(10));
        return entityType != null && entityType.isAlive();
    }
    
    @Override
    public void reload() {
        this.plugin.loadConfiguration();
    }
    
    @Override
    public int schedule(final long delay, final long period, final Runnable task) {
        return Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, task, delay, period);
    }
    
    @Override
    public Watchdog getWatchdog() {
        return this.watchdog.value().orElse(null);
    }
    
    @Override
    public List<World> getWorlds() {
        final List<org.bukkit.World> worlds = this.server.getWorlds();
        final List<World> ret = new ArrayList<World>(worlds.size());
        for (final org.bukkit.World world : worlds) {
            ret.add(BukkitAdapter.adapt(world));
        }
        return ret;
    }
    
    @Nullable
    @Override
    public Player matchPlayer(final Player player) {
        if (player instanceof BukkitPlayer) {
            return player;
        }
        final org.bukkit.entity.Player bukkitPlayer = this.server.getPlayerExact(player.getName());
        return (bukkitPlayer != null) ? WorldEditPlugin.getInstance().wrapPlayer(bukkitPlayer) : null;
    }
    
    @Nullable
    @Override
    public BukkitWorld matchWorld(final World world) {
        if (world instanceof final BukkitWorld bukkitWorld2) {
            return bukkitWorld2;
        }
        final org.bukkit.World bukkitWorld = this.server.getWorld(world.getName());
        return (bukkitWorld != null) ? new BukkitWorld(bukkitWorld) : null;
    }
    
    @Override
    public void registerCommands(final CommandManager dispatcher) {
        final BukkitCommandInspector inspector = new BukkitCommandInspector(this.plugin, dispatcher);
        this.dynamicCommands.register((List<CommandInfo>)dispatcher.getAllCommands().map(command -> {
            final String[] permissionsArray = command.getCondition().as(PermissionCondition.class).map((Function<? super PermissionCondition, ?>)PermissionCondition::getPermissions).map(s -> s.toArray(new String[0])).orElseGet(() -> new String[0]);
            final String[] aliases = Stream.concat((Stream<?>)Stream.of(command.getName()), (Stream<?>)command.getAliases().stream()).toArray(String[]::new);
            return new CommandInfo(WorldEditText.reduceToText(command.getUsage(), WorldEdit.getInstance().getConfiguration().defaultLocale), WorldEditText.reduceToText(command.getDescription(), WorldEdit.getInstance().getConfiguration().defaultLocale), aliases, inspector, permissionsArray);
        }).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    @Override
    public void setGameHooksEnabled(final boolean enabled) {
        this.hookingEvents = enabled;
    }
    
    @Override
    public LocalConfiguration getConfiguration() {
        return this.plugin.getLocalConfiguration();
    }
    
    @Override
    public String getVersion() {
        return this.plugin.getDescription().getVersion();
    }
    
    @Override
    public String getPlatformName() {
        return "Bukkit-Official";
    }
    
    @Override
    public String getPlatformVersion() {
        return this.plugin.getDescription().getVersion();
    }
    
    @Override
    public String getId() {
        return "intellectualsites:bukkit";
    }
    
    @Override
    public Map<Capability, Preference> getCapabilities() {
        final Map<Capability, Preference> capabilities = new EnumMap<Capability, Preference>(Capability.class);
        capabilities.put(Capability.CONFIGURATION, Preference.NORMAL);
        capabilities.put(Capability.WORLDEDIT_CUI, Preference.NORMAL);
        capabilities.put(Capability.GAME_HOOKS, Preference.PREFERRED);
        capabilities.put(Capability.PERMISSIONS, Preference.PREFERRED);
        capabilities.put(Capability.USER_COMMANDS, Preference.PREFERRED);
        capabilities.put(Capability.WORLD_EDITING, Preference.PREFER_OTHERS);
        return capabilities;
    }
    
    @Override
    public Set<SideEffect> getSupportedSideEffects() {
        if (this.plugin.getBukkitImplAdapter() != null) {
            return this.plugin.getBukkitImplAdapter().getSupportedSideEffects();
        }
        return BukkitServerInterface.SUPPORTED_SIDE_EFFECTS;
    }
    
    public void unregisterCommands() {
        this.dynamicCommands.unregisterCommands();
    }
    
    @Override
    public Collection<Actor> getConnectedUsers() {
        final List<Actor> users = new ArrayList<Actor>();
        for (final org.bukkit.entity.Player player : Bukkit.getServer().getOnlinePlayers()) {
            users.add(WorldEditPlugin.getInstance().wrapPlayer(player));
        }
        return users;
    }
    
    @Nonnull
    @Override
    public RelighterFactory getRelighterFactory() {
        if (this.relighterFactory == null) {
            this.relighterFactory = this.plugin.getBukkitImplAdapter().getRelighterFactory();
            BukkitServerInterface.LOGGER.info("Using {} as relighter factory.", (Object)this.relighterFactory.getClass().getCanonicalName());
        }
        return this.relighterFactory;
    }
    
    @Override
    public int versionMinY() {
        return MinecraftVersion.getCurrent().isEqualOrHigherThan(MinecraftVersion.CAVES_18) ? -64 : 0;
    }
    
    @Override
    public int versionMaxY() {
        return MinecraftVersion.getCurrent().isEqualOrHigherThan(MinecraftVersion.CAVES_18) ? 319 : 255;
    }
    
    @Override
    public IBatchProcessor getPlatformPostProcessor(final boolean fastMode) {
        final boolean tickFluid = Settings.settings().EXPERIMENTAL.ALLOW_TICK_FLUIDS;
        if (!tickFluid) {
            return null;
        }
        if (Settings.settings().QUEUE.NO_TICK_FASTMODE && fastMode) {
            return null;
        }
        return this.plugin.getBukkitImplAdapter().getTickingPostProcessor();
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        SUPPORTED_SIDE_EFFECTS = (Set)Sets.immutableEnumSet((Enum)SideEffect.NEIGHBORS, (Enum[])new SideEffect[0]);
    }
}
