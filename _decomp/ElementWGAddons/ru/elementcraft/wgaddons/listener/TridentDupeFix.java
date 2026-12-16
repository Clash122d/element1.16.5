// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.listener;

import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Trident;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.Material;
import kotlin.collections.SetsKt;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import java.util.UUID;
import java.util.Set;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000H
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010#
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0017H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0018""" }, d2 = { "Lru/elementcraft/wgaddons/listener/TridentDupeFix;", "Lorg/bukkit/event/Listener;", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;)V", "readyThrow", "", "Ljava/util/UUID;", "setup", "", "onInventoryClick", "event", "Lorg/bukkit/event/inventory/InventoryClickEvent;", "onPlayerInteract", "Lorg/bukkit/event/player/PlayerInteractEvent;", "onPlayerItemHeld", "Lorg/bukkit/event/player/PlayerItemHeldEvent;", "onPlayerQuit", "Lorg/bukkit/event/player/PlayerQuitEvent;", "onProjectileLaunch", "Lorg/bukkit/event/entity/ProjectileLaunchEvent;", "element-wg-addons" })
public final class TridentDupeFix implements Listener
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final Set<UUID> readyThrow;
    
    @Inject
    public TridentDupeFix(@NotNull final Plugin plugin, @NotNull final Server server) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        this.plugin = plugin;
        this.server = server;
        this.readyThrow = new LinkedHashSet<UUID>();
    }
    
    public final void setup() {
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public final void onInventoryClick(@NotNull final InventoryClickEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final HumanEntity whoClicked = event.getWhoClicked();
        final Player player2 = (whoClicked instanceof Player) ? whoClicked : null;
        if (player2 == null) {
            return;
        }
        final Player player = player2;
        if (this.readyThrow.contains(player.getUniqueId())) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public final void onPlayerInteract(@NotNull final PlayerInteractEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final ItemStack item2 = event.getItem();
        if (item2 == null) {
            return;
        }
        final ItemStack item = item2;
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        if (SetsKt.setOf((Object[])new Action[] { Action.RIGHT_CLICK_AIR, Action.RIGHT_CLICK_BLOCK }).contains(event.getAction()) && item.getType() == Material.TRIDENT && !item.containsEnchantment(Enchantment.RIPTIDE)) {
            final Set<UUID> readyThrow = this.readyThrow;
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            readyThrow.add(uniqueId);
        }
    }
    
    @EventHandler
    public final void onPlayerItemHeld(@NotNull final PlayerItemHeldEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        final ItemStack item;
        final ItemStack newItem = item = player.getInventory().getItem(event.getNewSlot());
        if (((item != null) ? item.getType() : null) != Material.TRIDENT) {
            this.readyThrow.remove(player.getUniqueId());
        }
    }
    
    @EventHandler
    public final void onPlayerQuit(@NotNull final PlayerQuitEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        this.readyThrow.remove(event.getPlayer().getUniqueId());
    }
    
    @EventHandler
    public final void onProjectileLaunch(@NotNull final ProjectileLaunchEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Projectile entity = event.getEntity();
        Intrinsics.checkNotNullExpressionValue((Object)entity, "getEntity(...)");
        final Projectile projectile = entity;
        if (projectile instanceof Trident && ((Trident)projectile).getShooter() instanceof Player) {
            final Set<UUID> readyThrow = this.readyThrow;
            final ProjectileSource shooter = ((Trident)projectile).getShooter();
            Intrinsics.checkNotNull((Object)shooter, "null cannot be cast to non-null type org.bukkit.entity.Player");
            readyThrow.remove(((Player)shooter).getUniqueId());
        }
    }
}
