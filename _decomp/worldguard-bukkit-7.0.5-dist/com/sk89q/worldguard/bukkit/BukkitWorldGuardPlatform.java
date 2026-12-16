// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit;

import com.sk89q.worldguard.config.ConfigurationManager;
import javax.annotation.Nullable;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.util.profile.resolver.CacheForwardingService;
import com.sk89q.worldguard.util.profile.resolver.CombinedProfileService;
import com.sk89q.worldguard.util.profile.resolver.HttpRepositoryService;
import com.sk89q.worldguard.util.profile.resolver.BukkitPlayerService;
import com.sk89q.worldguard.util.profile.resolver.PaperProfileService;
import com.sk89q.worldguard.bukkit.paperlib.PaperLib;
import java.util.ArrayList;
import com.sk89q.worldguard.util.profile.resolver.ProfileService;
import com.sk89q.worldguard.util.profile.cache.ProfileCache;
import com.sk89q.worldguard.bukkit.util.report.PerformanceReport;
import com.sk89q.worldguard.bukkit.util.report.WorldReport;
import com.sk89q.worldguard.bukkit.util.report.ServicesReport;
import com.sk89q.worldguard.bukkit.util.report.SchedulerReport;
import com.sk89q.worldguard.bukkit.util.report.PluginReport;
import com.sk89q.worldedit.util.report.Report;
import com.sk89q.worldguard.bukkit.util.report.ServerReport;
import com.sk89q.worldedit.util.report.ReportList;
import org.bukkit.inventory.ItemStack;
import java.nio.file.Path;
import com.sk89q.worldedit.world.gamemode.GameModes;
import com.sk89q.worldedit.world.gamemode.GameMode;
import com.sk89q.worldguard.internal.platform.DebugHandler;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldguard.LocalPlayer;
import java.util.List;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.Iterator;
import org.bukkit.permissions.Permissible;
import java.util.Set;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.sk89q.worldguard.session.SessionManager;
import org.bukkit.event.Event;
import com.sk89q.worldguard.bukkit.protection.events.flags.FlagContextCreateEvent;
import org.bukkit.Bukkit;
import com.sk89q.worldguard.protection.flags.FlagContext;
import com.sk89q.worldguard.internal.platform.StringMatcher;
import com.sk89q.worldguard.bukkit.session.BukkitSessionManager;
import com.sk89q.worldguard.internal.platform.WorldGuardPlatform;

public class BukkitWorldGuardPlatform implements WorldGuardPlatform
{
    private BukkitSessionManager sessionManager;
    private BukkitConfigurationManager configuration;
    private BukkitRegionContainer regionContainer;
    private BukkitDebugHandler debugHandler;
    private StringMatcher stringMatcher;
    
    @Override
    public String getPlatformName() {
        return "Bukkit-Official";
    }
    
    @Override
    public String getPlatformVersion() {
        return WorldGuardPlugin.inst().getDescription().getVersion();
    }
    
    @Override
    public void notifyFlagContextCreate(final FlagContext.FlagContextBuilder flagContextBuilder) {
        Bukkit.getServer().getPluginManager().callEvent((Event)new FlagContextCreateEvent(flagContextBuilder));
    }
    
    @Override
    public BukkitConfigurationManager getGlobalStateManager() {
        return this.configuration;
    }
    
    @Override
    public StringMatcher getMatcher() {
        return this.stringMatcher;
    }
    
    @Override
    public SessionManager getSessionManager() {
        return this.sessionManager;
    }
    
    @Override
    public void broadcastNotification(final String message) {
        Bukkit.broadcast(message, "worldguard.notify");
        final Set<Permissible> subs = Bukkit.getPluginManager().getPermissionSubscriptions("worldguard.notify");
        for (final Player player : Bukkit.getServer().getOnlinePlayers()) {
            if ((!subs.contains(player) || !player.hasPermission("worldguard.notify")) && WorldGuardPlugin.inst().hasPermission((CommandSender)player, "worldguard.notify")) {
                player.sendMessage(message);
            }
        }
        WorldGuard.logger.info(message);
    }
    
    @Override
    public void broadcastNotification(final TextComponent component) {
        LocalPlayer player = null;
        final List<LocalPlayer> wgPlayers = Bukkit.getServer().getOnlinePlayers().stream().map(player -> WorldGuardPlugin.inst().wrapPlayer(player)).collect((Collector<? super Object, ?, List<LocalPlayer>>)Collectors.toList());
        final Iterator<LocalPlayer> iterator = wgPlayers.iterator();
        while (iterator.hasNext()) {
            player = iterator.next();
            if (player.hasPermission("worldguard.notify")) {
                player.print((Component)component);
            }
        }
    }
    
    @Override
    public void load() {
        this.stringMatcher = new BukkitStringMatcher();
        this.sessionManager = new BukkitSessionManager();
        (this.configuration = new BukkitConfigurationManager(WorldGuardPlugin.inst())).load();
        this.sessionManager.setUsingTimings(this.configuration.timedSessionHandlers);
        (this.regionContainer = new BukkitRegionContainer(WorldGuardPlugin.inst())).initialize();
        this.debugHandler = new BukkitDebugHandler(WorldGuardPlugin.inst());
    }
    
    @Override
    public void unload() {
        this.configuration.unload();
        this.regionContainer.shutdown();
    }
    
    @Override
    public RegionContainer getRegionContainer() {
        return this.regionContainer;
    }
    
    @Override
    public DebugHandler getDebugHandler() {
        return this.debugHandler;
    }
    
    @Override
    public GameMode getDefaultGameMode() {
        return GameModes.get(Bukkit.getServer().getDefaultGameMode().name().toLowerCase());
    }
    
    @Override
    public Path getConfigDir() {
        return WorldGuardPlugin.inst().getDataFolder().toPath();
    }
    
    @Override
    public void stackPlayerInventory(final LocalPlayer localPlayer) {
        final boolean ignoreMax = localPlayer.hasPermission("worldguard.stack.illegitimate");
        final boolean ignoreDamaged = localPlayer.hasPermission("worldguard.stack.damaged");
        final Player player = ((BukkitPlayer)localPlayer).getPlayer();
        final ItemStack[] items = player.getInventory().getContents();
        final int len = items.length;
        int affected = 0;
        for (int i = 0; i < len; ++i) {
            final ItemStack item = items[i];
            if (item != null && item.getAmount() > 0) {
                if (ignoreMax || item.getMaxStackSize() != 1) {
                    final int max = ignoreMax ? 64 : item.getMaxStackSize();
                    if (item.getAmount() < max) {
                        int needed = max - item.getAmount();
                        for (int j = i + 1; j < len; ++j) {
                            final ItemStack item2 = items[j];
                            if (item2 != null && item2.getAmount() > 0) {
                                if (ignoreMax || item.getMaxStackSize() != 1) {
                                    if (item2.getType() == item.getType() && (ignoreDamaged || item.getDurability() == item2.getDurability()) && ((item.getItemMeta() == null && item2.getItemMeta() == null) || (item.getItemMeta() != null && item.getItemMeta().equals(item2.getItemMeta())))) {
                                        if (item2.getAmount() > needed) {
                                            item.setAmount(max);
                                            item2.setAmount(item2.getAmount() - needed);
                                            break;
                                        }
                                        items[j] = null;
                                        item.setAmount(item.getAmount() + item2.getAmount());
                                        needed = max - item.getAmount();
                                        ++affected;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (affected > 0) {
            player.getInventory().setContents(items);
        }
    }
    
    @Override
    public void addPlatformReports(final ReportList report) {
        report.add((Report)new ServerReport());
        report.add((Report)new PluginReport());
        report.add((Report)new SchedulerReport());
        report.add((Report)new ServicesReport());
        report.add((Report)new WorldReport());
        report.add((Report)new PerformanceReport());
    }
    
    @Override
    public ProfileService createProfileService(final ProfileCache profileCache) {
        final List<ProfileService> services = new ArrayList<ProfileService>();
        if (PaperLib.isPaper()) {
            services.add(PaperProfileService.getInstance());
        }
        else {
            services.add(BukkitPlayerService.getInstance());
        }
        services.add(HttpRepositoryService.forMinecraft());
        return new CacheForwardingService(new CombinedProfileService(services), profileCache);
    }
    
    @Nullable
    @Override
    public ProtectedRegion getSpawnProtection(final World world) {
        if (world instanceof BukkitWorld) {
            final org.bukkit.World bWorld = ((BukkitWorld)world).getWorld();
            if (bWorld.getUID().equals(Bukkit.getServer().getWorlds().get(0).getUID())) {
                final int radius = Bukkit.getServer().getSpawnRadius();
                if (radius > 0) {
                    final BlockVector3 spawnLoc = BukkitAdapter.asBlockVector(bWorld.getSpawnLocation());
                    return new ProtectedCuboidRegion("__spawn_protection__", spawnLoc.subtract(radius, 0, radius).withY(world.getMinimumPoint().getY()), spawnLoc.add(radius, 0, radius).withY(world.getMaxY()));
                }
            }
        }
        return null;
    }
}
