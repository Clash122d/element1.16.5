// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc;

import com.google.common.collect.HashMultimap;
import org.bukkit.World;
import java.util.Map;
import net.citizensnpcs.util.PlayerAnimation;
import net.citizensnpcs.trait.ScoreboardTrait;
import com.google.common.base.Throwables;
import net.citizensnpcs.trait.SneakTrait;
import net.citizensnpcs.trait.Gravity;
import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import org.bukkit.Material;
import net.citizensnpcs.api.astar.pathfinder.SwimmingExaminer;
import net.citizensnpcs.api.trait.trait.MobType;
import net.citizensnpcs.api.event.NPCTeleportEvent;
import net.citizensnpcs.trait.SitTrait;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.entity.LivingEntity;
import com.google.common.collect.Iterables;
import net.citizensnpcs.api.event.NPCSpawnEvent;
import java.util.function.Consumer;
import net.citizensnpcs.NPCNeedsRespawnEvent;
import java.util.EnumSet;
import net.citizensnpcs.trait.SkinLayers;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.FixedMetadataValue;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.trait.HologramTrait;
import com.google.common.base.Preconditions;
import java.util.Set;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.event.SpawnReason;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.trait.PacketNPC;
import net.citizensnpcs.trait.CurrentLocation;
import net.citizensnpcs.api.ai.Navigator;
import org.bukkit.entity.Entity;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.api.npc.BlockBreaker;
import org.bukkit.block.Block;
import net.citizensnpcs.util.Util;
import java.util.Iterator;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import net.citizensnpcs.api.trait.Trait;
import java.util.Collection;
import java.util.ArrayList;
import net.citizensnpcs.util.PlayerUpdateTask;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.trait.trait.Spawned;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.citizensnpcs.Settings;
import net.citizensnpcs.api.event.NPCDespawnEvent;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.event.DespawnReason;
import net.citizensnpcs.api.npc.NPCRegistry;
import java.util.UUID;
import net.citizensnpcs.api.npc.NPC;
import com.google.common.collect.SetMultimap;
import org.bukkit.Location;
import net.citizensnpcs.npc.ai.CitizensNavigator;
import net.citizensnpcs.util.ChunkCoord;
import net.citizensnpcs.api.npc.AbstractNPC;

public class CitizensNPC extends AbstractNPC
{
    private ChunkCoord cachedCoord;
    private EntityController entityController;
    private final CitizensNavigator navigator;
    private int updateCounter;
    private static final Location CACHE_LOCATION;
    private static final SetMultimap<ChunkCoord, NPC> CHUNK_LOADERS;
    private static boolean SUPPORT_GLOWING;
    private static boolean SUPPORT_NODAMAGE_TICKS;
    private static boolean SUPPORT_PICKUP_ITEMS;
    private static boolean SUPPORT_SILENT;
    private static boolean SUPPORT_USE_ITEM;
    
    public CitizensNPC(final UUID uuid, final int id, final String name, final EntityController controller, final NPCRegistry registry) {
        super(uuid, id, name, registry);
        this.navigator = new CitizensNavigator(this);
        this.updateCounter = 0;
        this.setEntityController(controller);
    }
    
    @Override
    public boolean despawn(final DespawnReason reason) {
        if (this.getEntity() == null && reason != DespawnReason.DEATH) {
            Messaging.debug("Tried to despawn", this, "while already despawned, DespawnReason." + reason);
            if (reason == DespawnReason.RELOAD) {
                this.unloadEvents();
            }
            return true;
        }
        final NPCDespawnEvent event = new NPCDespawnEvent(this, reason);
        if (reason == DespawnReason.CHUNK_UNLOAD) {
            event.setCancelled(this.data().get(NPC.Metadata.KEEP_CHUNK_LOADED, Settings.Setting.KEEP_CHUNKS_LOADED.asBoolean()));
        }
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled() && reason != DespawnReason.DEATH) {
            Messaging.debug("Couldn't despawn", this, "due to despawn event cancellation. Will load chunk.", this.getEntity().isValid(), ", DespawnReason." + reason);
            return false;
        }
        final boolean keepSelected = this.getOrAddTrait(Spawned.class).shouldSpawn();
        if (!keepSelected) {
            this.data().remove("selectors");
        }
        if (this.getEntity() instanceof Player) {
            PlayerUpdateTask.deregisterPlayer(this.getEntity());
        }
        this.navigator.onDespawn();
        if (reason == DespawnReason.RELOAD) {
            this.unloadEvents();
        }
        for (final Trait trait : new ArrayList(this.traits.values())) {
            trait.onDespawn(reason);
        }
        Messaging.debug("Despawned", this, "DespawnReason." + reason);
        if (this.getEntity() instanceof SkinnableEntity) {
            ((SkinnableEntity)this.getEntity()).getSkinTracker().onRemoveNPC();
        }
        if (reason == DespawnReason.DEATH) {
            this.entityController.die();
        }
        else {
            this.entityController.remove();
        }
        return true;
    }
    
    @Override
    public void destroy() {
        super.destroy();
        this.resetCachedCoord();
    }
    
    @Override
    public void faceLocation(final Location location) {
        if (!this.isSpawned()) {
            return;
        }
        Util.faceLocation(this.getEntity(), location);
    }
    
    @Override
    public BlockBreaker getBlockBreaker(final Block targetBlock, final BlockBreaker.BlockBreakerConfiguration config) {
        return NMS.getBlockBreaker(this.getEntity(), targetBlock, config);
    }
    
    @Override
    public Entity getEntity() {
        return (this.entityController == null) ? null : this.entityController.getBukkitEntity();
    }
    
    public EntityController getEntityController() {
        return this.entityController;
    }
    
    @Override
    public Navigator getNavigator() {
        return this.navigator;
    }
    
    @Override
    public Location getStoredLocation() {
        return this.isSpawned() ? this.getEntity().getLocation() : this.getOrAddTrait(CurrentLocation.class).getLocation();
    }
    
    @Override
    public boolean isFlyable() {
        this.updateFlyableState();
        return super.isFlyable();
    }
    
    @Override
    public boolean isSpawned() {
        return this.getEntity() != null && (this.hasTrait(PacketNPC.class) || NMS.isValid(this.getEntity()));
    }
    
    @Override
    public boolean isUpdating(final NPC.NPCUpdate update) {
        return update == NPC.NPCUpdate.PACKET && this.updateCounter > this.data().get(NPC.Metadata.PACKET_UPDATE_DELAY, Settings.Setting.PACKET_UPDATE_DELAY.asTicks());
    }
    
    @Override
    public void load(final DataKey root) {
        super.load(root);
        final CurrentLocation spawnLocation = this.getOrAddTrait(CurrentLocation.class);
        if (this.getOrAddTrait(Spawned.class).shouldSpawn() && spawnLocation.getLocation() != null) {
            if (spawnLocation.getLocation() != null) {
                this.spawn(spawnLocation.getLocation(), SpawnReason.RESPAWN);
            }
            else {
                Messaging.debug("Tried to spawn", this, "on load but world was null");
            }
        }
        this.navigator.load(root.getRelative("navigator"));
    }
    
    @Override
    public boolean requiresNameHologram() {
        return super.requiresNameHologram() || (this.getEntityType() != EntityType.ARMOR_STAND && !this.getEntityType().name().equals("TEXT_DISPLAY") && Settings.Setting.ALWAYS_USE_NAME_HOLOGRAM.asBoolean());
    }
    
    private void resetCachedCoord() {
        if (this.cachedCoord == null) {
            return;
        }
        final Set<NPC> npcs = CitizensNPC.CHUNK_LOADERS.get((Object)this.cachedCoord);
        npcs.remove(this);
        if (npcs.size() == 0) {
            this.cachedCoord.setForceLoaded(false);
        }
        this.cachedCoord = null;
    }
    
    @Override
    public void save(final DataKey root) {
        super.save(root);
        if (!this.data().get(NPC.Metadata.SHOULD_SAVE, true)) {
            return;
        }
        this.navigator.save(root.getRelative("navigator"));
    }
    
    @Override
    public void scheduleUpdate(final NPC.NPCUpdate update) {
        if (update == NPC.NPCUpdate.PACKET) {
            this.updateCounter = this.data().get(NPC.Metadata.PACKET_UPDATE_DELAY, Settings.Setting.PACKET_UPDATE_DELAY.asTicks()) + 1;
        }
    }
    
    @Override
    public void setBukkitEntityType(final EntityType type) {
        final EntityController controller = EntityControllers.createForType(type);
        if (controller == null) {
            throw new IllegalArgumentException("Unsupported entity type " + type);
        }
        this.setEntityController(controller);
    }
    
    public void setEntityController(EntityController newController) {
        Preconditions.checkNotNull((Object)newController);
        final boolean wasSpawned = this.entityController != null && this.isSpawned();
        Location prev = null;
        if (wasSpawned) {
            prev = this.getEntity().getLocation(CitizensNPC.CACHE_LOCATION);
            this.despawn(DespawnReason.PENDING_RESPAWN);
        }
        final PacketNPC packet = this.getTraitNullable(PacketNPC.class);
        if (packet != null) {
            newController = packet.wrap(newController);
        }
        this.entityController = newController;
        if (wasSpawned) {
            this.spawn(prev, SpawnReason.RESPAWN);
        }
    }
    
    @Override
    public void setFlyable(final boolean flyable) {
        super.setFlyable(flyable);
        this.updateFlyableState();
    }
    
    @Override
    public void setMoveDestination(final Location destination) {
        if (!this.isSpawned()) {
            return;
        }
        if (destination == null) {
            NMS.cancelMoveDestination(this.getEntity());
        }
        else {
            NMS.setDestination(this.getEntity(), destination.getX(), destination.getY(), destination.getZ(), 1.0f);
        }
    }
    
    @Override
    public void setName(final String name) {
        super.setName(name);
        if (this.requiresNameHologram() && !this.hasTrait(HologramTrait.class)) {
            this.addTrait(HologramTrait.class);
        }
    }
    
    @Override
    public boolean spawn(final Location at) {
        return this.spawn(at, SpawnReason.PLUGIN);
    }
    
    @Override
    public boolean spawn(Location at, final SpawnReason reason) {
        Preconditions.checkNotNull((Object)at, (Object)"location cannot be null");
        Preconditions.checkNotNull((Object)reason, (Object)"reason cannot be null");
        if (this.getEntity() != null) {
            Messaging.debug("Tried to spawn", this, "while already spawned. SpawnReason." + reason);
            return false;
        }
        if (at.getWorld() == null) {
            Messaging.debug("Tried to spawn", this, "but the world was null. SpawnReason." + reason);
            return false;
        }
        at = at.clone();
        if (reason == SpawnReason.CHUNK_LOAD || reason == SpawnReason.COMMAND) {
            at.getChunk().load();
        }
        this.getOrAddTrait(CurrentLocation.class).setLocation(at);
        this.entityController.create(at.clone(), this);
        this.getEntity().setMetadata("NPC", (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), (Object)true));
        if (this.getEntity() instanceof SkinnableEntity && !this.hasTrait(SkinLayers.class)) {
            ((SkinnableEntity)this.getEntity()).setSkinFlags(EnumSet.allOf(SkinLayers.Layer.class));
        }
        final Collection<Trait> onPreSpawn = this.traits.values();
        for (final Trait trait : onPreSpawn.toArray(new Trait[onPreSpawn.size()])) {
            try {
                trait.onPreSpawn();
            }
            catch (final Throwable ex) {
                Messaging.severeTr("citizens.notifications.trait-onspawn-failed", trait.getName(), this.getId());
                ex.printStackTrace();
            }
        }
        final boolean loaded = !Messaging.isDebugging() && Util.isLoaded(at);
        final boolean couldSpawn = this.entityController.spawn(at);
        if (!couldSpawn) {
            if (Messaging.isDebugging()) {
                Messaging.debug("Retrying spawn of", this, "later, SpawnReason." + reason + ". Was loaded", loaded, "is loaded", Util.isLoaded(at));
            }
            this.entityController.remove();
            Bukkit.getPluginManager().callEvent((Event)new NPCNeedsRespawnEvent(this, at));
            return false;
        }
        final SkinnableEntity skinnable = (this.getEntity() instanceof SkinnableEntity) ? this.getEntity() : null;
        if (skinnable != null) {
            skinnable.getSkinTracker().onSpawnNPC();
        }
        NMS.setLocationDirectly(this.getEntity(), at);
        NMS.setHeadYaw(this.getEntity(), at.getYaw());
        NMS.setBodyYaw(this.getEntity(), at.getYaw());
        final Location to = at;
        final Consumer<Runnable> postSpawn = new Consumer<Runnable>() {
            private int timer;
            
            @Override
            public void accept(final Runnable cancel) {
                if (CitizensNPC.this.getEntity() == null || (!CitizensNPC.this.hasTrait(PacketNPC.class) && !CitizensNPC.this.getEntity().isValid())) {
                    if (this.timer++ > Settings.Setting.ENTITY_SPAWN_WAIT_DURATION.asTicks()) {
                        Messaging.debug("Couldn't spawn ", CitizensNPC.this, "waited", this.timer, "ticks but entity not added to world");
                        CitizensNPC.this.entityController.remove();
                        cancel.run();
                        Bukkit.getPluginManager().callEvent((Event)new NPCNeedsRespawnEvent(CitizensNPC.this, to));
                    }
                    return;
                }
                CitizensNPC.this.getOrAddTrait(CurrentLocation.class).setLocation(to);
                CitizensNPC.this.getOrAddTrait(Spawned.class).setSpawned(true);
                final NPCSpawnEvent spawnEvent = new NPCSpawnEvent(CitizensNPC.this, to, reason);
                Bukkit.getPluginManager().callEvent((Event)spawnEvent);
                if (spawnEvent.isCancelled()) {
                    Messaging.debug("Couldn't spawn", CitizensNPC.this, "SpawnReason." + reason, "due to event cancellation.");
                    CitizensNPC.this.entityController.remove();
                    cancel.run();
                    return;
                }
                CitizensNPC.this.navigator.onSpawn();
                for (final Trait trait : (Trait[])Iterables.toArray((Iterable)CitizensNPC.this.traits.values(), (Class)Trait.class)) {
                    try {
                        trait.onSpawn();
                    }
                    catch (final Throwable ex) {
                        Messaging.severeTr("citizens.notifications.trait-onspawn-failed", trait.getName(), CitizensNPC.this.getId());
                        ex.printStackTrace();
                    }
                }
                final EntityType type = CitizensNPC.this.getEntity().getType();
                NMS.replaceTracker(CitizensNPC.this.getEntity());
                Label_0591: {
                    if (type.isAlive()) {
                        final LivingEntity entity = (LivingEntity)CitizensNPC.this.getEntity();
                        entity.setRemoveWhenFarAway(false);
                        if (NMS.getStepHeight((Entity)entity) < 1.0f) {
                            NMS.setStepHeight((Entity)entity, 1.0f);
                        }
                        if (type == EntityType.PLAYER) {
                            PlayerUpdateTask.registerPlayer(CitizensNPC.this.getEntity());
                        }
                        else if (CitizensNPC.this.data().has(NPC.Metadata.AGGRESSIVE)) {
                            NMS.setAggressive((Entity)entity, CitizensNPC.this.data().get(NPC.Metadata.AGGRESSIVE));
                        }
                        if (CitizensNPC.SUPPORT_NODAMAGE_TICKS) {
                            if (Settings.Setting.DEFAULT_SPAWN_NODAMAGE_DURATION.asTicks() == 20) {
                                if (!CitizensNPC.this.data().has(NPC.Metadata.SPAWN_NODAMAGE_TICKS)) {
                                    break Label_0591;
                                }
                            }
                            try {
                                entity.setNoDamageTicks((int)CitizensNPC.this.data().get(NPC.Metadata.SPAWN_NODAMAGE_TICKS, Settings.Setting.DEFAULT_SPAWN_NODAMAGE_DURATION.asTicks()));
                            }
                            catch (final NoSuchMethodError err) {
                                CitizensNPC.SUPPORT_NODAMAGE_TICKS = false;
                            }
                        }
                    }
                }
                if (CitizensNPC.this.requiresNameHologram() && !CitizensNPC.this.hasTrait(HologramTrait.class)) {
                    CitizensNPC.this.addTrait(HologramTrait.class);
                }
                CitizensNPC.this.updateFlyableState();
                CitizensNPC.this.updateCustomNameVisibility();
                CitizensNPC.this.updateScoreboard();
                Messaging.debug("Spawned", CitizensNPC.this, "SpawnReason." + reason);
                cancel.run();
            }
        };
        if (this.getEntity() != null && this.getEntity().isValid()) {
            postSpawn.accept(() -> {});
        }
        else {
            new BukkitRunnable() {
                public void run() {
                    postSpawn.accept(() -> this.cancel());
                }
            }.runTaskTimer(CitizensAPI.getPlugin(), 0L, 1L);
        }
        return true;
    }
    
    @Override
    public void teleport(final Location location, final PlayerTeleportEvent.TeleportCause reason) {
        if (!this.isSpawned()) {
            return;
        }
        if (this.hasTrait(SitTrait.class)) {
            this.getOrAddTrait(SitTrait.class).setSitting(location);
        }
        final Location npcLoc = this.getEntity().getLocation(CitizensNPC.CACHE_LOCATION);
        if (this.isSpawned() && npcLoc.getWorld() == location.getWorld()) {
            if (npcLoc.distance(location) < 1.0) {
                NMS.setHeadYaw(this.getEntity(), location.getYaw());
            }
            if (this.getEntity().getType() == EntityType.PLAYER && !this.getEntity().isInsideVehicle() && NMS.getPassengers(this.getEntity()).size() == 0) {
                final NPCTeleportEvent event = new NPCTeleportEvent(this, location);
                Bukkit.getPluginManager().callEvent((Event)event);
                if (event.isCancelled()) {
                    return;
                }
                NMS.setLocationDirectly(this.getEntity(), location);
                return;
            }
        }
        super.teleport(location, reason);
    }
    
    @Override
    public String toString() {
        final EntityType mobType = this.hasTrait(MobType.class) ? this.getTraitNullable(MobType.class).getType() : null;
        return this.getId() + "{" + this.getRawName() + ", " + mobType + "}";
    }
    
    @Override
    public void update() {
        try {
            super.update();
            if (!this.isSpawned()) {
                this.resetCachedCoord();
                return;
            }
            if (this.data().has(NPC.Metadata.ACTIVATION_RANGE)) {
                final int range = this.data().get(NPC.Metadata.ACTIVATION_RANGE);
                if (range == -1 || CitizensAPI.getLocationLookup().getNearbyPlayers(this.getStoredLocation(), range).iterator().hasNext()) {
                    NMS.activate(this.getEntity());
                }
            }
            final boolean shouldSwim = this.data().get(NPC.Metadata.SWIMMING, SwimmingExaminer.isWaterMob(this.getEntity())) && MinecraftBlockExaminer.isLiquid(this.getEntity().getLocation().getBlock().getType());
            if (this.navigator.isNavigating()) {
                if (shouldSwim) {
                    this.getEntity().setVelocity(this.getEntity().getVelocity().multiply((float)this.data().get(NPC.Metadata.WATER_SPEED_MODIFIER, Settings.Setting.NPC_WATER_SPEED_MODIFIER.asFloat())));
                    final Location currentDest = this.navigator.getPathStrategy().getCurrentDestination();
                    if (currentDest == null || currentDest.getY() > this.getStoredLocation().getY()) {
                        NMS.trySwim(this.getEntity());
                    }
                }
            }
            else if (shouldSwim) {
                final Gravity trait = this.getTraitNullable(Gravity.class);
                if (trait == null || trait.hasGravity()) {
                    NMS.trySwim(this.getEntity());
                }
            }
            if (CitizensNPC.SUPPORT_GLOWING && this.data().has(NPC.Metadata.GLOWING)) {
                try {
                    this.getEntity().setGlowing((boolean)this.data().get(NPC.Metadata.GLOWING, false));
                }
                catch (final NoSuchMethodError e) {
                    CitizensNPC.SUPPORT_GLOWING = false;
                }
            }
            if (CitizensNPC.SUPPORT_SILENT && this.data().has(NPC.Metadata.SILENT)) {
                try {
                    this.getEntity().setSilent(Boolean.parseBoolean(this.data().get(NPC.Metadata.SILENT).toString()));
                }
                catch (final NoSuchMethodError e) {
                    CitizensNPC.SUPPORT_SILENT = false;
                }
            }
            final boolean isLiving = this.getEntity() instanceof LivingEntity;
            if (this.isUpdating(NPC.NPCUpdate.PACKET)) {
                if (this.data().get(NPC.Metadata.KEEP_CHUNK_LOADED, Settings.Setting.KEEP_CHUNKS_LOADED.asBoolean())) {
                    final ChunkCoord currentCoord = new ChunkCoord(this.getStoredLocation());
                    if (!currentCoord.equals(this.cachedCoord)) {
                        this.resetCachedCoord();
                        currentCoord.setForceLoaded(true);
                        CitizensNPC.CHUNK_LOADERS.put((Object)currentCoord, (Object)this);
                        this.cachedCoord = currentCoord;
                    }
                }
                if (isLiving) {
                    this.updateScoreboard();
                }
                this.updateCounter = 0;
            }
            this.updateCustomNameVisibility();
            if (isLiving) {
                NMS.setKnockbackResistance((LivingEntity)this.getEntity(), this.isProtected() ? 1.0 : 0.0);
                if (CitizensNPC.SUPPORT_PICKUP_ITEMS) {
                    try {
                        ((LivingEntity)this.getEntity()).setCanPickupItems((boolean)this.data().get(NPC.Metadata.PICKUP_ITEMS, false));
                    }
                    catch (final Throwable t) {
                        CitizensNPC.SUPPORT_PICKUP_ITEMS = false;
                    }
                }
                if (this.getEntity() instanceof Player) {
                    this.updateUsingItemState((Player)this.getEntity());
                    if (this.data().has(NPC.Metadata.SNEAKING) && !this.hasTrait(SneakTrait.class)) {
                        this.addTrait(SneakTrait.class);
                    }
                }
            }
            this.navigator.run();
            ++this.updateCounter;
        }
        catch (final Exception ex) {
            final Throwable error = Throwables.getRootCause((Throwable)ex);
            Messaging.logTr("citizens.notifications.exception-updating-npc", this.getId(), error.getMessage());
            error.printStackTrace();
        }
    }
    
    @Override
    public void updateCustomName() {
        if (this.coloredNameComponentCache != null) {
            NMS.setCustomName(this.getEntity(), this.coloredNameComponentCache, this.coloredNameStringCache);
        }
        else {
            super.updateCustomName();
        }
    }
    
    private void updateCustomNameVisibility() {
        String nameplateVisible = this.data().get(NPC.Metadata.NAMEPLATE_VISIBLE, true).toString();
        if (this.requiresNameHologram()) {
            nameplateVisible = "false";
        }
        if (nameplateVisible.equals("true") || nameplateVisible.equals("hover")) {
            this.updateCustomName();
        }
        this.getEntity().setCustomNameVisible(Boolean.parseBoolean(nameplateVisible));
    }
    
    private void updateFlyableState() {
        final EntityType type = this.isSpawned() ? this.getEntity().getType() : this.getOrAddTrait(MobType.class).getType();
        if (type == null) {
            return;
        }
        if (!Util.isAlwaysFlyable(type)) {
            return;
        }
        if (!this.data().has(NPC.Metadata.FLYABLE)) {
            this.data().setPersistent(NPC.Metadata.FLYABLE, true);
        }
        if (!this.hasTrait(Gravity.class)) {
            this.getOrAddTrait(Gravity.class).setEnabled(true);
        }
    }
    
    private void updateScoreboard() {
        if (this.data().has(NPC.Metadata.SCOREBOARD_FAKE_TEAM_NAME)) {
            this.getOrAddTrait(ScoreboardTrait.class).update();
        }
    }
    
    private void updateUsingItemState(final Player player) {
        final boolean useItem = this.data().get(NPC.Metadata.USING_HELD_ITEM, false);
        final boolean offhand = this.data().get(NPC.Metadata.USING_OFFHAND_ITEM, false);
        if (!CitizensNPC.SUPPORT_USE_ITEM) {
            return;
        }
        try {
            if (useItem) {
                NMS.playAnimation(PlayerAnimation.STOP_USE_ITEM, player, 64);
                NMS.playAnimation(PlayerAnimation.START_USE_MAINHAND_ITEM, player, 64);
            }
            else if (offhand) {
                NMS.playAnimation(PlayerAnimation.STOP_USE_ITEM, player, 64);
                NMS.playAnimation(PlayerAnimation.START_USE_OFFHAND_ITEM, player, 64);
            }
        }
        catch (final UnsupportedOperationException ex) {
            CitizensNPC.SUPPORT_USE_ITEM = false;
        }
    }
    
    static {
        CACHE_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
        CHUNK_LOADERS = (SetMultimap)HashMultimap.create();
        CitizensNPC.SUPPORT_GLOWING = true;
        CitizensNPC.SUPPORT_NODAMAGE_TICKS = true;
        CitizensNPC.SUPPORT_PICKUP_ITEMS = true;
        CitizensNPC.SUPPORT_SILENT = true;
        CitizensNPC.SUPPORT_USE_ITEM = true;
    }
}
