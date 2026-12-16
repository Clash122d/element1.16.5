// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.listener;

import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldguard.internal.permission.RegionPermissionModel;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import ru.elementcraft.wgaddons.flags.Flags;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.Material;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.Location;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import org.bukkit.event.player.PlayerTeleportEvent;
import com.earth2me.essentials.User;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import java.util.UUID;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import org.bukkit.World;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import java.util.List;
import org.bukkit.ChatColor;
import java.util.Collection;
import kotlin.text.StringsKt;
import java.util.Locale;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import com.sk89q.worldguard.session.handler.Handler;
import ru.elementcraft.wgaddons.flags.handler.ConsoleCommandOnEntryFlagHandler;
import com.sk89q.worldguard.WorldGuard;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import com.earth2me.essentials.Essentials;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000~
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003\u0018\u0000 *2\u00020\u0001:\u0002*+B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020!H\u0007J\u0018\u0010"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010$\u001a\u00020%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006,""" }, d2 = { "Lru/elementcraft/wgaddons/listener/WorldGuardListener;", "Lorg/bukkit/event/Listener;", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "worldGuardPlugin", "Lcom/sk89q/worldguard/bukkit/WorldGuardPlugin;", "essentials", "Lcom/earth2me/essentials/Essentials;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lcom/sk89q/worldguard/bukkit/WorldGuardPlugin;Lcom/earth2me/essentials/Essentials;)V", "setup", "", "onCommandRegionClaim", "event", "Lorg/bukkit/event/player/PlayerCommandPreprocessEvent;", "onCommandRegionMembers", "findProtectedRegion", "Lcom/sk89q/worldguard/protection/regions/ProtectedRegion;", "world", "Lorg/bukkit/World;", "regionName", "", "findPlayerUuid", "Ljava/util/UUID;", "playerName", "onTeleportWithChorus", "Lorg/bukkit/event/player/PlayerTeleportEvent;", "onEatChorus", "Lorg/bukkit/event/player/PlayerItemConsumeEvent;", "canUseChorus", "", "player", "Lorg/bukkit/entity/Player;", "location", "Lorg/bukkit/Location;", "getPermissionModel", "Lcom/sk89q/worldguard/internal/permission/RegionPermissionModel;", "Companion", "ArgumentException", "element-wg-addons" })
@SourceDebugExtension({ """
                        SMAP
                        WorldGuardListener.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 WorldGuardListener.kt
                        ru/elementcraft/wgaddons/listener/WorldGuardListener
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,323:1
                        1755#2,3:324
                        *S KotlinDebug
                        *F
                        + 1 WorldGuardListener.kt
                        ru/elementcraft/wgaddons/listener/WorldGuardListener
                        *L
                        48#1:324,3
                        *E
                        """ })
public final class WorldGuardListener implements Listener
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final WorldGuardPlugin worldGuardPlugin;
    @NotNull
    private final Essentials essentials;
    @NotNull
    private static final Set<String> detectionRegionClaim;
    @NotNull
    private static final Set<String> detectionRegion;
    @NotNull
    private static final Set<String> detectionAddMember;
    @NotNull
    private static final Set<String> detectionAddOwner;
    @NotNull
    private static final Set<String> detectionRemoveMember;
    @NotNull
    private static final Set<String> detectionRemoveOwner;
    
    @Inject
    public WorldGuardListener(@NotNull final Plugin plugin, @NotNull final Server server, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final WorldGuardPlugin worldGuardPlugin, @NotNull final Essentials essentials) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)worldGuardPlugin, "worldGuardPlugin");
        Intrinsics.checkNotNullParameter((Object)essentials, "essentials");
        this.plugin = plugin;
        this.server = server;
        this.configurationProvider = configurationProvider;
        this.worldGuardPlugin = worldGuardPlugin;
        this.essentials = essentials;
    }
    
    public final void setup() {
        WorldGuard.getInstance().getPlatform().getSessionManager().registerHandler((Handler.Factory)ConsoleCommandOnEntryFlagHandler.Companion.factory(), (Handler.Factory)null);
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public final void onCommandRegionClaim(@NotNull final PlayerCommandPreprocessEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final String message = event.getMessage();
        Intrinsics.checkNotNullExpressionValue((Object)message, "getMessage(...)");
        final String lowerCase = message.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)lowerCase, "toLowerCase(...)");
        final String command = lowerCase;
        final List split = StringsKt.split$default((CharSequence)command, new String[] { " " }, false, 0, 6, (Object)null);
        if (split.size() > 2 && StringsKt.startsWith$default((String)split.get(2), "0", false, 2, (Object)null)) {
            final Iterable $this$any$iv = WorldGuardListener.detectionRegionClaim;
            final int $i$f$any = 0;
            boolean b = false;
            Label_0178: {
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $this$any$iv) {
                        final String it = (String)element$iv;
                        final int n = 0;
                        if (StringsKt.startsWith$default(command, it, false, 2, (Object)null)) {
                            b = true;
                            break Label_0178;
                        }
                    }
                    b = false;
                }
            }
            if (b) {
                event.setCancelled(true);
                event.getPlayer().sendMessage(ChatColor.RED + "\u041d\u0430\u0437\u0432\u0430\u043d\u0438\u0435 \u0440\u0435\u0433\u0438\u043e\u043d\u0430 \u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u043d\u0430\u0447\u0438\u043d\u0430\u0442\u044c\u0441\u044f \u0441 0.");
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onCommandRegionMembers(@NotNull final PlayerCommandPreprocessEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final String message = event.getMessage();
        Intrinsics.checkNotNullExpressionValue((Object)message, "getMessage(...)");
        final String command = message;
        final List args = StringsKt.split$default((CharSequence)command, new String[] { " " }, false, 0, 6, (Object)null);
        if (args.size() < 4) {
            return;
        }
        final Set<String> detectionRegion = WorldGuardListener.detectionRegion;
        final String lowerCase = args.get(0).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)lowerCase, "toLowerCase(...)");
        if (!detectionRegion.contains(lowerCase)) {
            return;
        }
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        final World world2 = event.getPlayer().getWorld();
        Intrinsics.checkNotNullExpressionValue((Object)world2, "getWorld(...)");
        final World world = world2;
        final Set<String> detectionAddMember = WorldGuardListener.detectionAddMember;
        final String lowerCase2 = args.get(1).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)lowerCase2, "toLowerCase(...)");
        if (detectionAddMember.contains(lowerCase2)) {
            event.setCancelled(true);
            final String regionName = args.get(2);
            final String targetName = args.get(3);
            try {
                final ProtectedRegion region = this.findProtectedRegion(world, regionName);
                final UUID target = this.findPlayerUuid(targetName);
                if (!this.getPermissionModel(player).mayAddMembers(region)) {
                    player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getNoPermissions());
                    return;
                }
                if (region.getMembers().contains(target)) {
                    player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getMemberAlreadyExists(), "{NAME}", targetName));
                    return;
                }
                region.getMembers().addPlayer(target);
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getSuccessfullyAddMember(), "{NAME}", targetName), "{REGION}", regionName));
                return;
            }
            catch (final ArgumentException e) {
                player.sendMessage(e.getComponent());
                return;
            }
        }
        final Set<String> detectionAddOwner = WorldGuardListener.detectionAddOwner;
        final String lowerCase3 = args.get(1).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)lowerCase3, "toLowerCase(...)");
        if (detectionAddOwner.contains(lowerCase3)) {
            event.setCancelled(true);
            final String regionName = args.get(2);
            final String targetName = args.get(3);
            try {
                final ProtectedRegion region = this.findProtectedRegion(world, regionName);
                final UUID target = this.findPlayerUuid(targetName);
                if (!this.getPermissionModel(player).mayAddOwners(region)) {
                    player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getNoPermissions());
                    return;
                }
                if (region.getOwners().contains(target)) {
                    player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getOwnerAlreadyExists(), "{NAME}", targetName));
                    return;
                }
                region.getOwners().addPlayer(target);
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getSuccessfullyAddOwner(), "{NAME}", targetName), "{REGION}", regionName));
                return;
            }
            catch (final ArgumentException e) {
                player.sendMessage(e.getComponent());
                return;
            }
        }
        final Set<String> detectionRemoveMember = WorldGuardListener.detectionRemoveMember;
        final String lowerCase4 = args.get(1).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)lowerCase4, "toLowerCase(...)");
        if (detectionRemoveMember.contains(lowerCase4)) {
            event.setCancelled(true);
            final String regionName = args.get(2);
            final String targetName = args.get(3);
            try {
                final ProtectedRegion region = this.findProtectedRegion(world, regionName);
                final UUID target = this.findPlayerUuid(targetName);
                if (!this.getPermissionModel(player).mayRemoveMembers(region)) {
                    player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getNoPermissions());
                    return;
                }
                if (!region.getMembers().contains(target)) {
                    player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getMemberNotExists(), "{NAME}", targetName));
                    return;
                }
                region.getMembers().removePlayer(target);
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getSuccessfullyRemoveMember(), "{NAME}", targetName), "{REGION}", regionName));
                return;
            }
            catch (final ArgumentException e) {
                player.sendMessage(e.getComponent());
                return;
            }
        }
        final Set<String> detectionRemoveOwner = WorldGuardListener.detectionRemoveOwner;
        final String lowerCase5 = args.get(1).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)lowerCase5, "toLowerCase(...)");
        if (detectionRemoveOwner.contains(lowerCase5)) {
            event.setCancelled(true);
            final String regionName = args.get(2);
            final String targetName = args.get(3);
            try {
                final ProtectedRegion region = this.findProtectedRegion(world, regionName);
                final UUID target = this.findPlayerUuid(targetName);
                if (!this.getPermissionModel(player).mayRemoveOwners(region)) {
                    player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getNoPermissions());
                    return;
                }
                if (!region.getOwners().contains(target)) {
                    player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getOwnerNotExists(), "{NAME}", targetName));
                    return;
                }
                region.getOwners().removePlayer(target);
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getSuccessfullyRemoveOwner(), "{NAME}", targetName), "{REGION}", regionName));
            }
            catch (final ArgumentException e) {
                player.sendMessage(e.getComponent());
            }
        }
    }
    
    private final ProtectedRegion findProtectedRegion(final World world, final String regionName) {
        final RegionManager value = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(world));
        if (value == null) {
            throw new ArgumentException((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getRegionNotFound());
        }
        final RegionManager regionManager = value;
        if (Intrinsics.areEqual((Object)regionName, (Object)"__global__")) {
            throw new ArgumentException((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getRegionNotFound());
        }
        final ProtectedRegion region2 = regionManager.getRegion(regionName);
        if (region2 == null) {
            throw new ArgumentException((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getRegionNotFound());
        }
        final ProtectedRegion region = region2;
        return region;
    }
    
    private final UUID findPlayerUuid(final String playerName) {
        final User user2 = this.essentials.getUser(playerName);
        if (user2 == null) {
            throw new ArgumentException((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getPlayerNotFound());
        }
        final User user = user2;
        final UUID uuid2 = user.getUUID();
        if (uuid2 == null) {
            throw new ArgumentException((ComponentLike)((Configuration)this.configurationProvider.get()).getWorldGuardMembers().getPlayerNotFound());
        }
        final UUID uuid = uuid2;
        return uuid;
    }
    
    @EventHandler(ignoreCancelled = true)
    public final void onTeleportWithChorus(@NotNull final PlayerTeleportEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (event.getCause() != PlayerTeleportEvent.TeleportCause.CHORUS_FRUIT) {
            return;
        }
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player3;
        final Player player = player3 = player2;
        final Location to = event.getTo();
        Intrinsics.checkNotNullExpressionValue((Object)to, "getTo(...)");
        if (!this.canUseChorus(player3, to)) {
            event.setCancelled(true);
            player.sendMessage((Component)Component.text("\u0412\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 \u0442\u0443\u0434\u0430 \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c\u0441\u044f", (TextColor)NamedTextColor.RED));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public final void onEatChorus(@NotNull final PlayerItemConsumeEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (event.getItem().getType() != Material.CHORUS_FRUIT) {
            return;
        }
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player3;
        final Player player = player3 = player2;
        final Location location = player.getLocation();
        Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
        if (!this.canUseChorus(player3, location)) {
            event.setCancelled(true);
            player.sendMessage((Component)Component.text("\u0412\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 \u0435\u0441\u0442\u044c \u0445\u043e\u0440\u0443\u0441 \u0437\u0434\u0435\u0441\u044c", (TextColor)NamedTextColor.RED));
        }
    }
    
    private final boolean canUseChorus(final Player player, final Location location) {
        final RegionManager value = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(location.getWorld()));
        if (value != null) {
            final ApplicableRegionSet applicableRegions = value.getApplicableRegions(BlockVector3.at(location.getX(), location.getY(), location.getZ()));
            if (applicableRegions != null) {
                final Collection queryAllValues = applicableRegions.queryAllValues((RegionAssociable)this.worldGuardPlugin.wrapPlayer(player), (Flag)Flags.Companion.getBLOCK_CHORUS());
                if (queryAllValues != null) {
                    final Collection booleans = queryAllValues;
                    for (final Set set1 : booleans) {
                        for (final Boolean bool : set1) {
                            if (bool) {
                                return false;
                            }
                        }
                    }
                    return true;
                }
            }
        }
        throw new IllegalStateException();
    }
    
    private final RegionPermissionModel getPermissionModel(final Player player) {
        final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
        return new RegionPermissionModel((Actor)localPlayer);
    }
    
    static {
        Companion = new Companion(null);
        detectionRegionClaim = SetsKt.setOf((Object[])new String[] { "/rg claim ", "/region claim ", "/regions claim ", "/worldguard:rg claim ", "/worldguard:region claim ", "/worldguard:regions claim " });
        detectionRegion = SetsKt.setOf((Object[])new String[] { "/rg", "/region", "/regions", "/worldguard:rg", "/worldguard:region", "/worldguard:regions" });
        detectionAddMember = SetsKt.setOf((Object[])new String[] { "addmember", "addmember", "addmem", "am" });
        detectionAddOwner = SetsKt.setOf((Object[])new String[] { "addowner", "addowner", "ao" });
        detectionRemoveMember = SetsKt.setOf((Object[])new String[] { "removemember", "remmember", "removemem", "remmem", "rm" });
        detectionRemoveOwner = SetsKt.setOf((Object[])new String[] { "removeowner", "remowner", "ro" });
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0018
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0010"
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010	\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010
                                                       \u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\f""" }, d2 = { "Lru/elementcraft/wgaddons/listener/WorldGuardListener$Companion;", "", "<init>", "()V", "detectionRegionClaim", "", "", "detectionRegion", "detectionAddMember", "detectionAddOwner", "detectionRemoveMember", "detectionRemoveOwner", "element-wg-addons" })
    public static final class Companion
    {
        private Companion() {
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0016
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0007\u0010\b¨\u0006	""" }, d2 = { "Lru/elementcraft/wgaddons/listener/WorldGuardListener$ArgumentException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "component", "Lnet/kyori/adventure/text/ComponentLike;", "<init>", "(Lnet/kyori/adventure/text/ComponentLike;)V", "getComponent", "()Lnet/kyori/adventure/text/ComponentLike;", "element-wg-addons" })
    public static final class ArgumentException extends RuntimeException
    {
        @NotNull
        private final ComponentLike component;
        
        public ArgumentException(@NotNull final ComponentLike component) {
            Intrinsics.checkNotNullParameter((Object)component, "component");
            this.component = component;
        }
        
        @NotNull
        public final ComponentLike getComponent() {
            return this.component;
        }
    }
}
