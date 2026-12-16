// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs;

import net.citizensnpcs.trait.CurrentLocation;
import com.google.common.collect.Lists;
import org.bukkit.event.world.WorldUnloadEvent;
import org.bukkit.event.world.WorldLoadEvent;
import net.citizensnpcs.trait.Controllable;
import org.bukkit.entity.Vehicle;
import org.bukkit.entity.Minecart;
import org.bukkit.event.vehicle.VehicleEnterEvent;
import org.bukkit.event.vehicle.VehicleDestroyEvent;
import net.citizensnpcs.api.event.NPCVehicleDamageEvent;
import org.bukkit.event.vehicle.VehicleDamageEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.entity.FishHook;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.PotionSplashEvent;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import net.citizensnpcs.editor.Editor;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.entity.PlayerLeashEntityEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import net.citizensnpcs.trait.ShopTrait;
import net.citizensnpcs.util.PlayerAnimation;
import org.bukkit.Material;
import net.citizensnpcs.api.event.NPCRightClickEvent;
import net.citizensnpcs.util.Util;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerFishEvent;
import net.citizensnpcs.api.event.PlayerCreateNPCEvent;
import net.citizensnpcs.util.NMS;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import net.citizensnpcs.api.event.NPCSpawnEvent;
import net.citizensnpcs.api.trait.trait.PlayerFilter;
import net.citizensnpcs.api.event.NPCSeenByPlayerEvent;
import net.citizensnpcs.api.event.NPCRemoveEvent;
import com.google.common.base.Joiner;
import net.citizensnpcs.api.event.NPCDespawnEvent;
import net.citizensnpcs.api.ai.event.NavigationCompleteEvent;
import net.citizensnpcs.api.ai.event.NavigationBeginEvent;
import org.bukkit.event.entity.ItemDespawnEvent;
import net.citizensnpcs.api.event.EntityTargetNPCEvent;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.EntityPortalEvent;
import net.citizensnpcs.api.event.SpawnReason;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import net.citizensnpcs.api.event.DespawnReason;
import net.citizensnpcs.api.event.NPCDeathEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import net.citizensnpcs.api.event.NPCDamageEvent;
import net.citizensnpcs.api.event.NPCDamageByBlockEvent;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import net.citizensnpcs.trait.CommandTrait;
import net.citizensnpcs.api.event.NPCLeftClickEvent;
import net.citizensnpcs.trait.ClickRedirectTrait;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.event.NPCDamageByEntityEvent;
import net.citizensnpcs.api.event.NPCDamageEntityEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import net.citizensnpcs.api.event.NPCCombustEvent;
import net.citizensnpcs.api.event.NPCCombustByBlockEvent;
import org.bukkit.event.entity.EntityCombustByBlockEvent;
import net.citizensnpcs.api.event.NPCCombustByEntityEvent;
import org.bukkit.event.entity.EntityCombustByEntityEvent;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.entity.Snowman;
import org.bukkit.event.block.EntityBlockFormEvent;
import net.citizensnpcs.api.event.CitizensPreReloadEvent;
import java.util.Arrays;
import org.bukkit.event.world.ChunkUnloadEvent;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import com.google.common.base.Predicates;
import com.google.common.collect.Iterables;
import java.util.Iterator;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.api.trait.trait.Owner;
import net.citizensnpcs.api.event.CommandSenderCreateNPCEvent;
import org.bukkit.event.entity.EntityTransformEvent;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.entity.Entity;
import java.util.List;
import org.bukkit.event.world.EntitiesUnloadEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.world.ChunkEvent;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.Bukkit;
import com.google.common.collect.ArrayListMultimap;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.util.ChunkCoord;
import com.google.common.collect.ListMultimap;
import net.citizensnpcs.npc.skin.SkinUpdateTracker;
import net.citizensnpcs.api.npc.NPCRegistry;
import java.util.Map;
import org.bukkit.event.Listener;

public class EventListen implements Listener
{
    private Listener chunkEventListener;
    private final Map<String, NPCRegistry> registries;
    private final SkinUpdateTracker skinUpdateTracker;
    private final ListMultimap<ChunkCoord, NPC> toRespawn;
    private static boolean SUPPORT_STOP_USE_ITEM;
    
    EventListen(final Map<String, NPCRegistry> registries) {
        this.toRespawn = (ListMultimap<ChunkCoord, NPC>)ArrayListMultimap.create(64, 4);
        this.registries = registries;
        this.skinUpdateTracker = new SkinUpdateTracker(registries);
        try {
            Class.forName("org.bukkit.event.world.EntitiesLoadEvent");
            Bukkit.getPluginManager().registerEvents((Listener)new Listener() {
                @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
                public void onEntitiesLoad(final EntitiesLoadEvent event) {
                    EventListen.this.loadNPCs((ChunkEvent)event);
                }
                
                @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
                public void onEntitiesUnload(final EntitiesUnloadEvent event) {
                    EventListen.this.unloadNPCs((ChunkEvent)event, event.getEntities());
                }
            }, CitizensAPI.getPlugin());
        }
        catch (final Throwable t) {}
        try {
            Class.forName("org.bukkit.event.entity.EntityTransformEvent");
            Bukkit.getPluginManager().registerEvents((Listener)new Listener() {
                @EventHandler
                public void onEntityTransform(final EntityTransformEvent event) {
                    final NPC npc = CitizensAPI.getNPCRegistry().getNPC(event.getEntity());
                    if (npc == null) {
                        return;
                    }
                    if (npc.isProtected()) {
                        event.setCancelled(true);
                    }
                }
            }, CitizensAPI.getPlugin());
        }
        catch (final Throwable t2) {}
    }
    
    private void checkCreationEvent(final CommandSenderCreateNPCEvent event) {
        if (event.getCreator().hasPermission("citizens.admin.avoid-limits")) {
            return;
        }
        int limit = Settings.Setting.DEFAULT_NPC_LIMIT.asInt();
        int i;
        for (int maxChecks = i = Settings.Setting.MAX_NPC_LIMIT_CHECKS.asInt(); i >= 0; --i) {
            if (event.getCreator().hasPermission("citizens.npc.limit." + i)) {
                limit = i;
                break;
            }
        }
        if (limit < 0) {
            return;
        }
        int owned = 0;
        for (final NPC npc : CitizensAPI.getNPCRegistry()) {
            if (!event.getNPC().equals(npc) && npc.hasTrait(Owner.class) && npc.getTraitNullable(Owner.class).isOwnedBy(event.getCreator())) {
                ++owned;
            }
        }
        final int wouldOwn = owned + 1;
        if (wouldOwn > limit) {
            event.setCancelled(true);
            event.setCancelReason(Messaging.tr("citizens.limits.over-npc-limit", limit));
        }
    }
    
    private Iterable<NPC> getAllNPCs() {
        return Iterables.filter(Iterables.concat((Iterable)CitizensAPI.getNPCRegistry(), Iterables.concat((Iterable)this.registries.values())), Predicates.notNull());
    }
    
    void loadNPCs(final ChunkEvent event) {
        final ChunkCoord coord = new ChunkCoord(event.getChunk());
        final Runnable runnable = new Runnable() {
            @Override
            public void run() {
                EventListen.this.respawnAllFromCoord(coord, (Event)event);
            }
        };
        if (Messaging.isDebugging() && Settings.Setting.DEBUG_CHUNK_LOADS.asBoolean() && this.toRespawn.containsKey((Object)coord)) {
            new Exception("CITIZENS CHUNK LOAD DEBUG " + coord).printStackTrace();
        }
        if (event instanceof Cancellable) {
            runnable.run();
        }
        else {
            Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), runnable);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onChunkLoad(final ChunkLoadEvent event) {
        if (this.chunkEventListener != null) {
            return;
        }
        this.loadNPCs((ChunkEvent)event);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onChunkUnload(final ChunkUnloadEvent event) {
        if (this.chunkEventListener != null) {
            return;
        }
        this.unloadNPCs((ChunkEvent)event, Arrays.asList(event.getChunk().getEntities()));
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onCitizensReload(final CitizensPreReloadEvent event) {
        this.skinUpdateTracker.reset();
        this.toRespawn.clear();
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onCommandSenderCreateNPC(final CommandSenderCreateNPCEvent event) {
        this.checkCreationEvent(event);
    }
    
    @EventHandler
    public void onEntityBlockForm(final EntityBlockFormEvent event) {
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC(event.getEntity());
        if (npc == null) {
            return;
        }
        if (npc.getEntity() instanceof Snowman) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onEntityCombust(final EntityCombustEvent event) {
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC(event.getEntity());
        if (npc == null) {
            return;
        }
        event.setCancelled(npc.isProtected());
        if (event instanceof EntityCombustByEntityEvent) {
            Bukkit.getPluginManager().callEvent((Event)new NPCCombustByEntityEvent((EntityCombustByEntityEvent)event, npc));
        }
        else if (event instanceof EntityCombustByBlockEvent) {
            Bukkit.getPluginManager().callEvent((Event)new NPCCombustByBlockEvent((EntityCombustByBlockEvent)event, npc));
        }
        else {
            Bukkit.getPluginManager().callEvent((Event)new NPCCombustEvent(event, npc));
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onEntityDamage(final EntityDamageEvent event) {
        NPC npc = CitizensAPI.getNPCRegistry().getNPC(event.getEntity());
        if (npc == null) {
            if (event instanceof EntityDamageByEntityEvent) {
                npc = CitizensAPI.getNPCRegistry().getNPC(((EntityDamageByEntityEvent)event).getDamager());
                if (npc == null) {
                    return;
                }
                event.setCancelled(!npc.data().get(NPC.Metadata.DAMAGE_OTHERS, true));
                final NPCDamageEntityEvent damageEvent = new NPCDamageEntityEvent(npc, (EntityDamageByEntityEvent)event);
                Bukkit.getPluginManager().callEvent((Event)damageEvent);
            }
            return;
        }
        event.setCancelled(npc.isProtected());
        if (event instanceof EntityDamageByEntityEvent) {
            final NPCDamageByEntityEvent damageEvent2 = new NPCDamageByEntityEvent(npc, (EntityDamageByEntityEvent)event);
            Bukkit.getPluginManager().callEvent((Event)damageEvent2);
            if (!damageEvent2.isCancelled() || !(damageEvent2.getDamager() instanceof Player)) {
                return;
            }
            final Player damager = (Player)damageEvent2.getDamager();
            if (npc.hasTrait(ClickRedirectTrait.class)) {
                npc = npc.getTraitNullable(ClickRedirectTrait.class).getRedirectNPC();
                if (npc == null) {
                    return;
                }
            }
            final NPCLeftClickEvent leftClickEvent = new NPCLeftClickEvent(npc, damager);
            Bukkit.getPluginManager().callEvent((Event)leftClickEvent);
            if (npc.hasTrait(CommandTrait.class)) {
                npc.getTraitNullable(CommandTrait.class).dispatch(damager, CommandTrait.Hand.LEFT);
            }
        }
        else if (event instanceof EntityDamageByBlockEvent) {
            Bukkit.getPluginManager().callEvent((Event)new NPCDamageByBlockEvent(npc, (EntityDamageByBlockEvent)event));
        }
        else {
            Bukkit.getPluginManager().callEvent((Event)new NPCDamageEvent(npc, event));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityDeath(final EntityDeathEvent event) {
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC((Entity)event.getEntity());
        if (npc == null) {
            return;
        }
        if (!npc.data().get(NPC.Metadata.DROPS_ITEMS, false)) {
            event.getDrops().clear();
        }
        final Location location = npc.getStoredLocation();
        Bukkit.getPluginManager().callEvent((Event)new NPCDeathEvent(npc, event));
        npc.despawn(DespawnReason.DEATH);
        final int delay = npc.data().get(NPC.Metadata.RESPAWN_DELAY, -1);
        if (delay < 0) {
            return;
        }
        final int deathAnimationTicks = (event.getEntity() instanceof LivingEntity) ? 20 : 2;
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
            @Override
            public void run() {
                if (!npc.isSpawned() && npc.getOwningRegistry().getByUniqueId(npc.getUniqueId()) == npc) {
                    npc.spawn(location, SpawnReason.TIMED_RESPAWN);
                }
            }
        }, (long)(delay + deathAnimationTicks));
    }
    
    @EventHandler
    public void onEntityPortal(final EntityPortalEvent event) {
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC(event.getEntity());
        if (npc == null || npc.getEntity().getType() != EntityType.PLAYER) {
            return;
        }
        event.setCancelled(true);
        npc.despawn(DespawnReason.PENDING_RESPAWN);
        event.getTo().getChunk();
        npc.spawn(event.getTo(), SpawnReason.RESPAWN);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onEntitySpawn(final CreatureSpawnEvent event) {
        if (event.isCancelled() && CitizensAPI.getNPCRegistry().isNPC((Entity)event.getEntity())) {
            event.setCancelled(false);
        }
    }
    
    @EventHandler
    public void onEntityTarget(final EntityTargetEvent event) {
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC(event.getTarget());
        if (npc == null) {
            return;
        }
        event.setCancelled(!npc.data().get(NPC.Metadata.TARGETABLE, !npc.isProtected()));
        Bukkit.getPluginManager().callEvent((Event)new EntityTargetNPCEvent(event, npc));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onItemDespawn(final ItemDespawnEvent event) {
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC((Entity)event.getEntity());
        if (npc == null) {
            return;
        }
        event.setCancelled(true);
    }
    
    @EventHandler
    public void onNavigationBegin(final NavigationBeginEvent event) {
        this.skinUpdateTracker.onNPCNavigationBegin(event.getNPC());
    }
    
    @EventHandler
    public void onNavigationComplete(final NavigationCompleteEvent event) {
        this.skinUpdateTracker.onNPCNavigationComplete(event.getNPC());
    }
    
    @EventHandler
    public void onNeedsRespawn(final NPCNeedsRespawnEvent event) {
        final ChunkCoord coord = new ChunkCoord(event.getSpawnLocation());
        if (this.toRespawn.containsEntry((Object)coord, (Object)event.getNPC())) {
            return;
        }
        Messaging.debug("Stored", event.getNPC(), "for respawn from NPCNeedsRespawnEvent");
        this.toRespawn.put((Object)coord, (Object)event.getNPC());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onNPCDespawn(final NPCDespawnEvent event) {
        if (event.getReason() == DespawnReason.PLUGIN || event.getReason() == DespawnReason.REMOVAL || event.getReason() == DespawnReason.RELOAD) {
            Messaging.idebug(() -> Joiner.on(' ').join((Object)"Preventing further respawns of", (Object)event.getNPC(), new Object[] { "due to DespawnReason." + event.getReason() }));
            this.toRespawn.values().remove(event.getNPC());
        }
        else {
            Messaging.idebug(() -> Joiner.on(' ').join((Object)"Removing", (Object)event.getNPC(), new Object[] { "from skin tracker due to DespawnReason." + event.getReason().name() }));
        }
        this.skinUpdateTracker.onNPCDespawn(event.getNPC());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onNPCRemove(final NPCRemoveEvent event) {
        this.toRespawn.values().remove(event.getNPC());
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onNPCSeenByPlayer(final NPCSeenByPlayerEvent event) {
        if (event.getNPC().hasTrait(PlayerFilter.class)) {
            event.setCancelled(event.getNPC().getOrAddTrait(PlayerFilter.class).onSeenByPlayer(event.getPlayer()));
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onNPCSpawn(final NPCSpawnEvent event) {
        this.skinUpdateTracker.onNPCSpawn(event.getNPC());
        Messaging.idebug(() -> Joiner.on(' ').join((Object)"Removing respawns of", (Object)event.getNPC(), new Object[] { "due to SpawnReason." + event.getReason() }));
        this.toRespawn.values().remove(event.getNPC());
    }
    
    @EventHandler
    public void onPlayerChangedWorld(final PlayerChangedWorldEvent event) {
        this.skinUpdateTracker.removePlayer(event.getPlayer().getUniqueId());
        this.skinUpdateTracker.updatePlayer(event.getPlayer(), 20L, true);
        if (CitizensAPI.getNPCRegistry().getNPC((Entity)event.getPlayer()) == null) {
            return;
        }
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
            NMS.replaceTracker((Entity)event.getPlayer());
            NMS.removeFromServerPlayerList(event.getPlayer());
        }, 1L);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerCreateNPC(final PlayerCreateNPCEvent event) {
        this.checkCreationEvent(event);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerFish(final PlayerFishEvent event) {
        if (CitizensAPI.getNPCRegistry().isNPC(event.getCaught()) && CitizensAPI.getNPCRegistry().getNPC(event.getCaught()).isProtected()) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onPlayerInteractEntity(final PlayerInteractEntityEvent event) {
        NPC npc = CitizensAPI.getNPCRegistry().getNPC(event.getRightClicked());
        if (npc == null || Util.isOffHand(event)) {
            return;
        }
        if (npc.hasTrait(ClickRedirectTrait.class)) {
            npc = npc.getTraitNullable(ClickRedirectTrait.class).getRedirectNPC();
            if (npc == null) {
                return;
            }
        }
        final Player player = event.getPlayer();
        final NPCRightClickEvent rightClickEvent = new NPCRightClickEvent(npc, player);
        if (event.getPlayer().getItemInHand().getType() == Material.NAME_TAG) {
            rightClickEvent.setCancelled(npc.isProtected());
        }
        Bukkit.getPluginManager().callEvent((Event)rightClickEvent);
        if (rightClickEvent.isCancelled()) {
            event.setCancelled(true);
            return;
        }
        if (EventListen.SUPPORT_STOP_USE_ITEM) {
            try {
                PlayerAnimation.STOP_USE_ITEM.play(player);
            }
            catch (final UnsupportedOperationException e) {
                EventListen.SUPPORT_STOP_USE_ITEM = false;
            }
        }
        if (npc.hasTrait(CommandTrait.class)) {
            npc.getTraitNullable(CommandTrait.class).dispatch(player, CommandTrait.Hand.RIGHT);
            rightClickEvent.setDelayedCancellation(true);
        }
        if (npc.hasTrait(ShopTrait.class)) {
            npc.getTraitNullable(ShopTrait.class).onRightClick(player);
            rightClickEvent.setDelayedCancellation(true);
        }
        if (rightClickEvent.isDelayedCancellation()) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoin(final PlayerJoinEvent event) {
        this.skinUpdateTracker.updatePlayer(event.getPlayer(), Settings.Setting.INITIAL_PLAYER_JOIN_SKIN_PACKET_DELAY.asTicks(), true);
        CitizensAPI.getLocationLookup().onJoin(event);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerLeashEntity(final PlayerLeashEntityEvent event) {
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC(event.getEntity());
        if (npc == null) {
            return;
        }
        final boolean leashProtected = npc.isProtected();
        if (npc.data().get(NPC.Metadata.LEASH_PROTECTED, leashProtected)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerMove(final PlayerMoveEvent event) {
        this.skinUpdateTracker.onPlayerMove(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerQuit(final PlayerQuitEvent event) {
        Editor.leave(event.getPlayer());
        if (event.getPlayer().isInsideVehicle()) {
            final NPC npc = CitizensAPI.getNPCRegistry().getNPC(event.getPlayer().getVehicle());
            if (npc != null) {
                event.getPlayer().leaveVehicle();
            }
        }
        this.skinUpdateTracker.removePlayer(event.getPlayer().getUniqueId());
        CitizensAPI.getLocationLookup().onQuit(event);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerRespawn(final PlayerRespawnEvent event) {
        this.skinUpdateTracker.updatePlayer(event.getPlayer(), 15L, true);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerTeleport(final PlayerTeleportEvent event) {
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC((Entity)event.getPlayer());
        if (event.getCause() == PlayerTeleportEvent.TeleportCause.PLUGIN && !event.getPlayer().hasMetadata("citizens-force-teleporting") && npc != null && Settings.Setting.PLAYER_TELEPORT_DELAY.asTicks() > 0) {
            event.setCancelled(true);
            Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
                @Override
                public void run() {
                    event.getPlayer().setMetadata("citizens-force-teleporting", (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), (Object)true));
                    event.getPlayer().teleport(event.getTo());
                    event.getPlayer().removeMetadata("citizens-force-teleporting", CitizensAPI.getPlugin());
                }
            }, (long)Settings.Setting.PLAYER_TELEPORT_DELAY.asTicks());
        }
        this.skinUpdateTracker.updatePlayer(event.getPlayer(), 15L, true);
    }
    
    @EventHandler
    public void onPluginDisable(final PluginDisableEvent event) {
        final PluginDescriptionFile file = event.getPlugin().getDescription();
        for (final String plugin : Iterables.concat((Iterable)file.getDepend(), (Iterable)file.getSoftDepend())) {
            if (plugin.equalsIgnoreCase("citizens") && CitizensAPI.hasImplementation()) {
                ((Citizens)CitizensAPI.getPlugin()).onDependentPluginDisable();
                break;
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPotionSplashEvent(final PotionSplashEvent event) {
        for (final LivingEntity entity : event.getAffectedEntities()) {
            final NPC npc = CitizensAPI.getNPCRegistry().getNPC((Entity)entity);
            if (npc == null) {
                continue;
            }
            if (!npc.isProtected()) {
                continue;
            }
            event.setIntensity(entity, 0.0);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onProjectileHit(final ProjectileHitEvent event) {
        if (!(event.getEntity() instanceof FishHook)) {
            return;
        }
        NMS.removeHookIfNecessary(CitizensAPI.getNPCRegistry(), (FishHook)event.getEntity());
        new BukkitRunnable() {
            int n = 0;
            
            public void run() {
                if (this.n++ > 5) {
                    this.cancel();
                }
                NMS.removeHookIfNecessary(CitizensAPI.getNPCRegistry(), (FishHook)event.getEntity());
            }
        }.runTaskTimer(CitizensAPI.getPlugin(), 0L, 1L);
    }
    
    @EventHandler
    public void onVehicleDamage(final VehicleDamageEvent event) {
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC((Entity)event.getVehicle());
        if (npc == null) {
            return;
        }
        event.setCancelled(npc.isProtected());
        final NPCVehicleDamageEvent damageEvent = new NPCVehicleDamageEvent(npc, event);
        Bukkit.getPluginManager().callEvent((Event)damageEvent);
        if (!damageEvent.isCancelled() || !(damageEvent.getDamager() instanceof Player)) {
            return;
        }
        final Player damager = (Player)damageEvent.getDamager();
        final NPCLeftClickEvent leftClickEvent = new NPCLeftClickEvent(npc, damager);
        Bukkit.getPluginManager().callEvent((Event)leftClickEvent);
        if (npc.hasTrait(CommandTrait.class)) {
            npc.getTraitNullable(CommandTrait.class).dispatch(damager, CommandTrait.Hand.LEFT);
        }
    }
    
    @EventHandler
    public void onVehicleDestroy(final VehicleDestroyEvent event) {
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC((Entity)event.getVehicle());
        if (npc == null) {
            return;
        }
        event.setCancelled(npc.isProtected());
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onVehicleEnter(final VehicleEnterEvent event) {
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC((Entity)event.getVehicle());
        final NPC rider = CitizensAPI.getNPCRegistry().getNPC(event.getEntered());
        if (npc == null) {
            if (rider != null && rider.isProtected() && (event.getVehicle().getType().name().contains("BOAT") || event.getVehicle() instanceof Minecart)) {
                event.setCancelled(true);
            }
            return;
        }
        if (npc.getEntity() instanceof Vehicle && (!npc.hasTrait(Controllable.class) || !npc.getTraitNullable(Controllable.class).isEnabled())) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onWorldLoad(final WorldLoadEvent event) {
        for (final ChunkCoord chunk : this.toRespawn.keySet()) {
            if (chunk.worldUUID.equals(event.getWorld().getUID())) {
                if (!event.getWorld().isChunkLoaded(chunk.x, chunk.z)) {
                    continue;
                }
                this.respawnAllFromCoord(chunk, (Event)event);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onWorldUnload(final WorldUnloadEvent event) {
        for (final NPC npc : this.getAllNPCs()) {
            if (npc != null && npc.isSpawned()) {
                if (!npc.getEntity().getWorld().equals(event.getWorld())) {
                    continue;
                }
                final boolean despawned = npc.despawn(DespawnReason.WORLD_UNLOAD);
                if (event.isCancelled() || !despawned) {
                    for (final ChunkCoord coord : this.toRespawn.keySet()) {
                        if (event.getWorld().getUID().equals(coord.worldUUID)) {
                            this.respawnAllFromCoord(coord, (Event)event);
                        }
                    }
                    event.setCancelled(true);
                    return;
                }
                if (!npc.isSpawned()) {
                    continue;
                }
                this.toRespawn.put((Object)new ChunkCoord(npc.getEntity().getLocation()), (Object)npc);
                Messaging.debug("Despawned", npc, "due to world unload at", event.getWorld().getName());
            }
        }
        CitizensAPI.getLocationLookup().onWorldUnload(event);
    }
    
    private void respawnAllFromCoord(final ChunkCoord coord, final Event event) {
        final List<NPC> ids = Lists.newArrayList((Iterable)this.toRespawn.get((Object)coord));
        if (ids.size() > 0) {
            Messaging.debug("Respawning all NPCs at", coord, "due to", event);
        }
        for (int i = 0; i < ids.size(); ++i) {
            final NPC npc = ids.get(i);
            if (npc.getOwningRegistry().getById(npc.getId()) != npc) {
                Messaging.idebug(() -> "Prevented deregistered NPC from respawning " + npc);
            }
            else if (npc.isSpawned()) {
                Messaging.idebug(() -> "Can't respawn NPC " + npc + ": already spawned");
            }
            else {
                final boolean success = this.spawn(npc);
                if (!success) {
                    ids.remove(i--);
                    Messaging.idebug(() -> Joiner.on(' ').join((Object)"Couldn't respawn", (Object)npc, new Object[] { "during", event, "at", coord }));
                }
                else {
                    Messaging.idebug(() -> Joiner.on(' ').join((Object)"Spawned", (Object)npc, new Object[] { "during", event, "at", coord }));
                }
            }
        }
        final Iterator<NPC> iterator = ids.iterator();
        while (iterator.hasNext()) {
            final NPC npc = iterator.next();
            this.toRespawn.remove((Object)coord, (Object)npc);
        }
    }
    
    private boolean spawn(final NPC npc) {
        final Location spawn = npc.getOrAddTrait(CurrentLocation.class).getLocation();
        if (spawn == null) {
            Messaging.idebug(() -> Joiner.on(' ').join((Object)"Couldn't find a spawn location for despawned NPC", (Object)npc, new Object[0]));
            return false;
        }
        return npc.spawn(spawn, SpawnReason.CHUNK_LOAD);
    }
    
    void unloadNPCs(final ChunkEvent event, final List<Entity> entities) {
        final List<NPC> toDespawn = Lists.newArrayList();
        NPC npc = null;
        for (final Entity entity : entities) {
            npc = CitizensAPI.getNPCRegistry().getNPC(entity);
            if (npc != null) {
                if (npc.getEntity() == null) {
                    continue;
                }
                toDespawn.add(npc);
            }
        }
        if (toDespawn.isEmpty()) {
            return;
        }
        final ChunkCoord coord = new ChunkCoord(event.getChunk());
        boolean loadChunk = false;
        for (final NPC npc2 : toDespawn) {
            if (!npc2.despawn(DespawnReason.CHUNK_UNLOAD)) {
                if (event instanceof Cancellable) {
                    ((Cancellable)event).setCancelled(true);
                    Messaging.debug("Cancelled chunk unload at", coord);
                    this.respawnAllFromCoord(coord, (Event)event);
                    return;
                }
                Messaging.idebug(() -> Joiner.on(' ').join((Object)"Reloading chunk because", (Object)npc, new Object[] { "couldn't despawn" }));
                loadChunk = true;
                this.toRespawn.put((Object)coord, (Object)npc2);
            }
            else {
                this.toRespawn.put((Object)coord, (Object)npc2);
                Messaging.idebug(() -> Joiner.on(' ').join((Object)"Despawned", (Object)npc, new Object[] { "due to chunk unload at", coord }));
            }
        }
        if (Messaging.isDebugging() && Settings.Setting.DEBUG_CHUNK_LOADS.asBoolean()) {
            new Exception("CITIZENS CHUNK UNLOAD DEBUG " + coord).printStackTrace();
        }
        if (loadChunk) {
            Messaging.idebug(() -> Joiner.on(' ').join((Object)"Loading chunk in 10 ticks due to forced chunk load at", (Object)coord, new Object[0]));
            Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
                @Override
                public void run() {
                    if (!event.getChunk().isLoaded()) {
                        event.getChunk().load();
                    }
                }
            }, 10L);
        }
    }
    
    static {
        EventListen.SUPPORT_STOP_USE_ITEM = true;
    }
}
