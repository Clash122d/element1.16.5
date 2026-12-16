// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.world.WorldUnloadEvent;
import org.bukkit.event.world.WorldLoadEvent;
import org.bukkit.event.world.ChunkUnloadEvent;
import org.bukkit.event.world.ChunkLoadEvent;
import java.util.Iterator;
import dev.lone.itemsadder.Core.OtherPlugins.MythicMobs.MythicMobsHook;
import dev.lone.itemsadder.Core.OtherPlugins.Citizens.CitizensHook;
import dev.lone.itemsadder.Main;
import org.bukkit.World;
import dev.lone.itemsadder.api.Events.ItemsAdderLoadDataEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.GameMode;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerAnimationType;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.entity.EntityCombustByEntityEvent;
import org.bukkit.event.entity.EntityCombustByBlockEvent;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.event.Event;
import dev.lone.itemsadder.api.Events.CustomEntityDeathEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityPortalExitEvent;
import org.bukkit.event.entity.EntityPortalEvent;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.entity.EntityDamageEvent$DamageCause;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.EventHandler;
import dev.lone.itemsadder.Core.OtherPlugins.viaversion.Protocol;
import org.spigotmc.event.entity.EntityDismountEvent;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.event.world.ChunkEvent;
import java.util.Objects;
import org.bukkit.entity.Player;
import com.comphenix.protocol.events.PacketListener;
import lonelibs.dev.lone.fastnbt.nms.Version;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;

public class aF implements Listener
{
    public void register(final Plugin plugin) {
        Bukkit.getPluginManager().registerEvents((Listener)this, plugin);
        if (Version.isAtLeast(Version.v1_17_R1)) {
            Bukkit.getPluginManager().registerEvents((Listener)new aG(), plugin);
        }
        ms.a((PacketListener)new aI());
        ms.a((PacketListener)new aK());
        ms.a((PacketListener)new aJ());
        ms.a((PacketListener)new aL());
    }
    
    private static void a(final Player player, final int n) {
        final ag x = ad.Y().x(player);
        if (x == null) {
            return;
        }
        final ag obj = x;
        Objects.requireNonNull(obj);
        rA.a(obj::aw, n != 0, n);
    }
    
    public static void a(final ChunkEvent chunkEvent, final boolean b) {
        if (b && !rs.v(chunkEvent.getChunk())) {
            return;
        }
        final Entity[] entities = chunkEvent.getChunk().getEntities();
        for (int length = entities.length, i = 0; i < length; ++i) {
            j(entities[i]);
        }
    }
    
    private static void j(final Entity entity) {
        if (entity instanceof LivingEntity) {
            if (entity instanceof ArmorStand && Objects.equals(entity.getCustomName(), "IA_mount")) {
                entity.remove();
                return;
            }
            if (entity.getType() == EntityType.PLAYER || entity.getType() == EntityType.ITEM_FRAME || entity.getType() == EntityType.DROPPED_ITEM) {
                return;
            }
            ad.Y().a((LivingEntity)entity);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    private void a(final EntityDismountEvent entityDismountEvent) {
        if (entityDismountEvent.getEntity() instanceof LivingEntity && ad.Y().b((LivingEntity)entityDismountEvent.getEntity())) {
            if (entityDismountEvent.getEntity() instanceof Player && Protocol.is_1_16((Player)entityDismountEvent.getEntity())) {
                ad.Y().a((Player)entityDismountEvent.getEntity(), false);
            }
            else {
                entityDismountEvent.setCancelled(true);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void b(final EntityDamageByEntityEvent entityDamageByEntityEvent) {
        final ag c = ad.Y().c(entityDamageByEntityEvent.getEntity().getUniqueId());
        if (c != null) {
            if (c.fZ && entityDamageByEntityEvent.getDamager() instanceof Player && !c.A((Player)entityDamageByEntityEvent.getDamager())) {
                entityDamageByEntityEvent.setCancelled(true);
                return;
            }
            if (c.aF() instanceof Player) {
                final ac y = ad.Y().y((Player)c.aF());
                if (y != null && y.renderer.bq() != null && y.renderer.bq().hV) {
                    ad.Y().z((Player)c.aF());
                }
            }
            if (entityDamageByEntityEvent.getDamager() instanceof Player) {
                final ac y2 = ad.Y().y((Player)entityDamageByEntityEvent.getDamager());
                if (y2 != null && y2.renderer.bq() != null && y2.renderer.bq().hW) {
                    ad.Y().z((Player)entityDamageByEntityEvent.getDamager());
                }
            }
            if (entityDamageByEntityEvent.getDamager() instanceof Player && ad.Y().b((LivingEntity)entityDamageByEntityEvent.getDamager(), c)) {
                entityDamageByEntityEvent.setCancelled(true);
                return;
            }
            c.aO();
        }
        final ag c2 = ad.Y().c(entityDamageByEntityEvent.getDamager().getUniqueId());
        if (c2 != null) {
            c2.a(c2.ba(), 0);
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void a(final EntityDamageEvent entityDamageEvent) {
        if (entityDamageEvent instanceof EntityDamageByEntityEvent) {
            return;
        }
        if (entityDamageEvent.getEntity().getType() == EntityType.PLAYER) {
            if (entityDamageEvent.getCause() == EntityDamageEvent$DamageCause.SUFFOCATION && entityDamageEvent.getEntity() instanceof Player && ad.Y().c((LivingEntity)entityDamageEvent.getEntity()) != null) {
                entityDamageEvent.setCancelled(true);
            }
            return;
        }
        final ag c = ad.Y().c(entityDamageEvent.getEntity().getUniqueId());
        if (c == null) {
            return;
        }
        c.playDamageEffect(entityDamageEvent.getCause().equals((Object)EntityDamageEvent$DamageCause.FIRE) || entityDamageEvent.getCause().equals((Object)EntityDamageEvent$DamageCause.FIRE_TICK) || entityDamageEvent.getCause().equals((Object)EntityDamageEvent$DamageCause.HOT_FLOOR) || entityDamageEvent.getCause().equals((Object)EntityDamageEvent$DamageCause.LAVA));
    }
    
    @EventHandler(ignoreCancelled = true)
    private void a(final PlayerJoinEvent playerJoinEvent) {
        rA.b(() -> {
            playerJoinEvent2.getPlayer();
            if (!(!player.isOnline())) {
                ad.Y().t(playerJoinEvent3.getPlayer());
            }
        }, 50L);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final PlayerQuitEvent playerQuitEvent) {
        ad.Y().z(playerQuitEvent.getPlayer());
        ad.Y().removePassenger((LivingEntity)playerQuitEvent.getPlayer());
        ad.Y().u(playerQuitEvent.getPlayer());
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final PlayerGameModeChangeEvent playerGameModeChangeEvent) {
        ad.Y().z(playerGameModeChangeEvent.getPlayer());
    }
    
    @EventHandler
    private void a(final PlayerChangedWorldEvent playerChangedWorldEvent) {
        ad.Y().removePassenger((LivingEntity)playerChangedWorldEvent.getPlayer());
        ad.Y().z(playerChangedWorldEvent.getPlayer());
        ad.Y().a(playerChangedWorldEvent.getFrom(), playerChangedWorldEvent.getPlayer());
        ad.Y().v(playerChangedWorldEvent.getPlayer());
    }
    
    @EventHandler(ignoreCancelled = true)
    private void a(final PlayerTeleportEvent playerTeleportEvent) {
        if (!playerTeleportEvent.getFrom().getWorld().equals(playerTeleportEvent.getTo().getWorld())) {
            return;
        }
        if (mW.d(playerTeleportEvent)) {
            return;
        }
        ad.Y().removePassenger((LivingEntity)playerTeleportEvent.getPlayer());
        ad.Y().z(playerTeleportEvent.getPlayer());
    }
    
    @EventHandler(ignoreCancelled = true)
    private void a(final PlayerPortalEvent playerPortalEvent) {
        if (ad.Y().c((LivingEntity)playerPortalEvent.getPlayer()) != null) {
            playerPortalEvent.setCancelled(true);
        }
    }
    
    @EventHandler
    private void a(final EntityPortalEvent entityPortalEvent) {
        final ag e = ad.Y().e(entityPortalEvent.getEntity());
        if (e != null) {
            e.aL();
        }
    }
    
    @EventHandler
    private void a(final EntityPortalExitEvent entityPortalExitEvent) {
        if (entityPortalExitEvent.getTo() != null && entityPortalExitEvent.getEntity() instanceof LivingEntity) {
            final ag e = ad.Y().e(entityPortalExitEvent.getEntity());
            if (e != null) {
                if (!e.fZ) {
                    e.c(e.aE());
                }
                e.aJ();
            }
        }
    }
    
    @EventHandler
    private void a(final EntityDeathEvent entityDeathEvent) {
        final LivingEntity entity = entityDeathEvent.getEntity();
        if (entity.getType() == EntityType.PLAYER) {
            ad.Y().removePassenger(entity);
        }
        else if (ad.Y().c((Entity)entity)) {
            final ag c = ad.Y().c(entity.getUniqueId());
            if (c != null) {
                sf.a(new CustomEntityDeathEvent((Entity)entity, c));
                if (!c.fR.hg) {
                    entityDeathEvent.getDrops().clear();
                }
                c.bh();
                c.a(c.bb(), 0, () -> ad.Y().a(ag, (boolean)(1 != 0), (boolean)(1 != 0)));
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    private void a(final EntityCombustEvent entityCombustEvent) {
        if (entityCombustEvent instanceof EntityCombustByBlockEvent || entityCombustEvent instanceof EntityCombustByEntityEvent) {
            return;
        }
        final Entity entity = entityCombustEvent.getEntity();
        if (!kL.M(entity)) {
            return;
        }
        final ag c = ad.Y().c(entity.getUniqueId());
        if (c != null && !c.fR.hf) {
            entityCombustEvent.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void b(final PlayerAnimationEvent playerAnimationEvent) {
        if (playerAnimationEvent.getAnimationType() != PlayerAnimationType.ARM_SWING) {
            return;
        }
        final Player player = playerAnimationEvent.getPlayer();
        if (player.getOpenInventory().getType() != InventoryType.CRAFTING && player.getOpenInventory().getType() != InventoryType.CREATIVE) {
            return;
        }
        if (player.getGameMode() == GameMode.ADVENTURE || player.getGameMode() == GameMode.SPECTATOR) {
            return;
        }
        if (L.cd.b(player)) {
            return;
        }
        final Entity w = ad.Y().w(player);
        if (w == null) {
            return;
        }
        if (ad.Y().b((LivingEntity)player, ad.Y().e(w))) {
            return;
        }
        mW.kN().g(player, w);
        a(player, 0);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void a(final PlayerToggleSneakEvent playerToggleSneakEvent) {
        final ac y = ad.Y().y(playerToggleSneakEvent.getPlayer());
        if (y == null) {
            return;
        }
        if (y.renderer.bq() == null || y.renderer.bq().hU) {
            y.renderer.aA().c(false, false);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void a(final PlayerItemHeldEvent playerItemHeldEvent) {
        a(playerItemHeldEvent.getPlayer(), 2);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void a(final PlayerSwapHandItemsEvent playerSwapHandItemsEvent) {
        a(playerSwapHandItemsEvent.getPlayer(), 5);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void b(final PlayerDropItemEvent playerDropItemEvent) {
        a(playerDropItemEvent.getPlayer(), 0);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void b(final InventoryClickEvent inventoryClickEvent) {
        if (inventoryClickEvent.getWhoClicked() instanceof Player) {
            a((Player)inventoryClickEvent.getWhoClicked(), 0);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void a(final PlayerDeathEvent playerDeathEvent) {
        ad.Y().z(playerDeathEvent.getEntity());
    }
    
    @EventHandler
    private void a(final ItemsAdderLoadDataEvent itemsAdderLoadDataEvent) {
        final Iterator iterator = Bukkit.getWorlds().iterator();
        while (iterator.hasNext()) {
            for (final Entity entity : ((World)iterator.next()).getEntities()) {
                if (entity instanceof LivingEntity) {
                    ad.Y().a((LivingEntity)entity);
                }
            }
        }
        if (Main.Ar && R.di) {
            CitizensHook.reload();
        }
        if (Main.Ac) {
            MythicMobsHook.reload();
        }
    }
    
    @EventHandler
    private void a(final ChunkLoadEvent chunkLoadEvent) {
        if (iY.Gd) {
            return;
        }
        if (chunkLoadEvent.isNewChunk()) {
            return;
        }
        a((ChunkEvent)chunkLoadEvent, false);
    }
    
    @EventHandler
    private void a(final ChunkUnloadEvent chunkUnloadEvent) {
        for (final Entity entity : chunkUnloadEvent.getChunk().getEntities()) {
            if (entity instanceof LivingEntity && entity.getType() != EntityType.PLAYER && entity.getType() != EntityType.ITEM_FRAME) {
                if (entity.getType() != EntityType.DROPPED_ITEM) {
                    if (ad.Y().c(entity)) {
                        ad.Y().f(entity);
                    }
                }
            }
        }
    }
    
    @EventHandler
    private void a(final WorldLoadEvent worldLoadEvent) {
        final Iterator iterator = worldLoadEvent.getWorld().getEntities().iterator();
        while (iterator.hasNext()) {
            j((Entity)iterator.next());
        }
    }
    
    @EventHandler
    private void a(final WorldUnloadEvent worldUnloadEvent) {
        ad.Y().a(worldUnloadEvent.getWorld());
    }
}
