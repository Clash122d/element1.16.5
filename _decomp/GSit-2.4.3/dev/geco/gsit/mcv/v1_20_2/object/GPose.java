// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_20_2.object;

import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.MinecraftServer;
import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import org.bukkit.craftbukkit.v1_20_R2.CraftWorld;
import org.bukkit.craftbukkit.v1_20_R2.CraftServer;
import net.minecraft.network.protocol.game.PacketPlayOutAnimation;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import com.mojang.datafixers.util.Pair;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.protocol.game.PacketPlayOutEntityHeadRotation;
import org.bukkit.SoundCategory;
import org.bukkit.Sound;
import java.util.stream.Stream;
import java.util.function.Consumer;
import java.util.Objects;
import net.minecraft.world.effect.MobEffects;
import org.bukkit.event.HandlerList;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import net.minecraft.network.protocol.game.PacketListenerPlayOut;
import net.minecraft.network.protocol.Packet;
import java.util.ArrayList;
import org.bukkit.Statistic;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Optional;
import net.minecraft.world.entity.EntityPose;
import net.minecraft.network.syncher.DataWatcherRegistry;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.GameMode;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.MainHand;
import org.bukkit.event.player.PlayerAnimationType;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerInteractEvent;
import net.minecraft.world.entity.Entity;
import java.util.List;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import net.minecraft.world.level.block.state.properties.BlockPropertyBedPart;
import net.minecraft.world.level.block.state.properties.IBlockState;
import net.minecraft.world.level.block.BlockBed;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.IBlockData;
import org.bukkit.craftbukkit.v1_20_R2.entity.CraftPlayer;
import java.util.HashSet;
import org.bukkit.event.Listener;
import java.util.UUID;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.PacketPlayOutEntity;
import net.minecraft.network.protocol.game.PacketPlayOutEntityTeleport;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.PacketPlayOutBlockChange;
import net.minecraft.core.EnumDirection;
import net.minecraft.core.BlockPosition;
import org.bukkit.block.Block;
import org.bukkit.Location;
import net.minecraft.server.level.EntityPlayer;
import java.util.Set;
import org.bukkit.entity.Pose;
import org.bukkit.entity.Player;
import dev.geco.gsit.object.GSeat;
import dev.geco.gsit.GSitMain;
import dev.geco.gsit.object.IGPose;

public class GPose implements IGPose
{
    private final GSitMain gSitMain;
    private final GSeat seat;
    private final Player seatPlayer;
    private final Pose pose;
    private Set<Player> nearbyPlayers;
    private final EntityPlayer serverPlayer;
    protected final EntityPlayer playerNpc;
    private final Location blockLocation;
    private final Block bedBlock;
    private final BlockPosition bedPos;
    private final EnumDirection direction;
    protected PacketPlayOutBlockChange setBedPacket;
    protected ClientboundPlayerInfoUpdatePacket addNpcInfoPacket;
    protected ClientboundPlayerInfoRemovePacket removeNpcInfoPacket;
    protected PacketPlayOutEntityDestroy removeNpcPacket;
    protected PacketPlayOutSpawnEntity createNpcPacket;
    protected PacketPlayOutEntityMetadata metaNpcPacket;
    protected PacketPlayOutEntityTeleport teleportNpcPacket;
    protected PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook rotateNpcPacket;
    protected ClientboundBundlePacket bundle;
    private NonNullList<ItemStack> equipmentSlotCache;
    private ItemStack mainSlotCache;
    private float directionCache;
    protected int renderRange;
    private UUID taskId;
    private final Listener listener;
    
    public GPose(final GSeat seat, final Pose pose) {
        this.gSitMain = GSitMain.getInstance();
        this.nearbyPlayers = new HashSet<Player>();
        this.seat = seat;
        this.seatPlayer = (Player)seat.getEntity();
        this.pose = pose;
        this.serverPlayer = ((CraftPlayer)this.seatPlayer).getHandle();
        this.renderRange = this.seatPlayer.getWorld().getSimulationDistance() * 16;
        final Location seatLocation = seat.getLocation();
        (this.blockLocation = seatLocation.clone()).setY((double)this.blockLocation.getWorld().getMinHeight());
        this.bedBlock = this.blockLocation.getBlock();
        this.bedPos = new BlockPosition(this.blockLocation.getBlockX(), this.blockLocation.getBlockY(), this.blockLocation.getBlockZ());
        (this.playerNpc = this.createNPC()).b(seatLocation.getX(), seatLocation.getY() + this.gSitMain.getSitService().getBaseOffset() + ((pose == Pose.SLEEPING) ? 0.1125 : 0.0), seatLocation.getZ(), 0.0f, 0.0f);
        this.direction = this.getDirection();
        if (pose == Pose.SLEEPING) {
            this.setBedPacket = new PacketPlayOutBlockChange(this.bedPos, (IBlockData)((IBlockData)Blocks.aZ.n().a((IBlockState)BlockBed.aC, (Comparable)this.direction.g())).a((IBlockState)BlockBed.a, (Comparable)BlockPropertyBedPart.a));
        }
        this.addNpcInfoPacket = new ClientboundPlayerInfoUpdatePacket((EnumSet)EnumSet.of(ClientboundPlayerInfoUpdatePacket.a.a, ClientboundPlayerInfoUpdatePacket.a.b, ClientboundPlayerInfoUpdatePacket.a.c, ClientboundPlayerInfoUpdatePacket.a.e, ClientboundPlayerInfoUpdatePacket.a.f), (Collection)Collections.singletonList(this.playerNpc));
        this.removeNpcInfoPacket = new ClientboundPlayerInfoRemovePacket((List)Collections.singletonList(this.playerNpc.cv()));
        this.removeNpcPacket = new PacketPlayOutEntityDestroy(new int[] { this.playerNpc.ah() });
        this.createNpcPacket = new PacketPlayOutSpawnEntity((Entity)this.playerNpc);
        if (pose == Pose.SLEEPING) {
            this.teleportNpcPacket = new PacketPlayOutEntityTeleport((Entity)this.playerNpc);
        }
        if (pose == Pose.SPIN_ATTACK) {
            this.rotateNpcPacket = new PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook(this.playerNpc.ah(), (short)0, (short)0, (short)0, (byte)0, this.getFixedRotation(-90.0f), true);
        }
        this.listener = (Listener)new Listener() {
            @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
            public void playerInteractEvent(final PlayerInteractEvent Event) {
                if (Event.getPlayer() == GPose.this.seatPlayer && !GPose.this.gSitMain.getConfigService().P_INTERACT) {
                    Event.setCancelled(true);
                }
            }
            
            @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
            public void playerInteractEntityEvent(final PlayerInteractEntityEvent Event) {
                if (Event.getPlayer() == GPose.this.seatPlayer) {
                    Event.setCancelled(true);
                }
            }
            
            @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
            public void entityDamageByEntityEvent(final EntityDamageByEntityEvent Event) {
                if (Event.getDamager() == GPose.this.seatPlayer && !GPose.this.gSitMain.getConfigService().P_INTERACT) {
                    Event.setCancelled(true);
                }
            }
            
            @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
            public void entityDamageEvent(final EntityDamageEvent Event) {
                if (Event.getEntity() == GPose.this.seatPlayer) {
                    GPose.this.playAnimation(1);
                }
            }
            
            @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
            public void projectileLaunchEvent(final ProjectileLaunchEvent Event) {
                if (Event.getEntity().getShooter() == GPose.this.seatPlayer && !GPose.this.gSitMain.getConfigService().P_INTERACT) {
                    Event.setCancelled(true);
                }
            }
            
            @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
            public void playerAnimationEvent(final PlayerAnimationEvent Event) {
                if (Event.getPlayer() == GPose.this.seatPlayer && Event.getAnimationType() == PlayerAnimationType.ARM_SWING) {
                    GPose.this.playAnimation(Event.getPlayer().getMainHand().equals((Object)MainHand.RIGHT) ? 0 : 3);
                }
            }
            
            @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
            public void inventoryClickEvent(final InventoryClickEvent Event) {
                if (Event.getWhoClicked() == GPose.this.seatPlayer && GPose.this.seatPlayer.getGameMode() == GameMode.CREATIVE) {
                    Event.setCancelled(true);
                }
            }
            
            @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
            public void playerDropItemEvent(final PlayerDropItemEvent Event) {
                if (Event.getPlayer() == GPose.this.seatPlayer && GPose.this.seatPlayer.getGameMode() == GameMode.CREATIVE) {
                    Event.setCancelled(true);
                }
            }
            
            @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
            public void entityPotionEffectEvent(final EntityPotionEffectEvent Event) {
                if (Event.getEntity() == GPose.this.seatPlayer) {
                    GPose.this.serverPlayer.j(true);
                }
            }
        };
    }
    
    @Override
    public void spawn() {
        this.nearbyPlayers = this.getNearbyPlayers();
        this.playerNpc.i(this.serverPlayer.cb());
        if (this.serverPlayer.cb()) {
            this.serverPlayer.i(false);
        }
        this.playerNpc.al().b(DataWatcherRegistry.v.a(6), (Object)EntityPose.values()[this.pose.ordinal()]);
        if (this.pose == Pose.SPIN_ATTACK) {
            this.playerNpc.al().b(DataWatcherRegistry.a.a(8), (Object)4);
        }
        if (this.pose == Pose.SLEEPING) {
            this.playerNpc.al().b(DataWatcherRegistry.o.a(14), (Object)Optional.of(this.bedPos));
        }
        this.playerNpc.al().b(DataWatcherRegistry.a.a(17), (Object)this.serverPlayer.al().b(DataWatcherRegistry.a.a(17)));
        this.playerNpc.al().b(DataWatcherRegistry.a.a(18), (Object)this.serverPlayer.al().b(DataWatcherRegistry.a.a(18)));
        this.playerNpc.al().b(DataWatcherRegistry.s.a(19), (Object)this.serverPlayer.al().b(DataWatcherRegistry.s.a(19)));
        this.playerNpc.al().b(DataWatcherRegistry.s.a(20), (Object)this.serverPlayer.al().b(DataWatcherRegistry.s.a(20)));
        this.serverPlayer.al().b(DataWatcherRegistry.s.a(19), (Object)new NBTTagCompound());
        this.serverPlayer.al().b(DataWatcherRegistry.s.a(20), (Object)new NBTTagCompound());
        this.serverPlayer.j(true);
        this.setEquipmentVisibility(false);
        if (this.pose == Pose.SLEEPING) {
            if (this.gSitMain.getConfigService().P_LAY_NIGHT_SKIP) {
                this.seatPlayer.setSleepingIgnored(true);
            }
            if (this.gSitMain.getConfigService().P_LAY_REST) {
                this.seatPlayer.setStatistic(Statistic.TIME_SINCE_REST, 0);
            }
        }
        this.metaNpcPacket = new PacketPlayOutEntityMetadata(this.playerNpc.ah(), this.playerNpc.al().a() ? this.playerNpc.al().b() : this.playerNpc.al().c());
        final List<Packet<PacketListenerPlayOut>> packages = new ArrayList<Packet<PacketListenerPlayOut>>();
        packages.add((Packet<PacketListenerPlayOut>)this.addNpcInfoPacket);
        packages.add((Packet<PacketListenerPlayOut>)this.createNpcPacket);
        if (this.pose == Pose.SLEEPING) {
            packages.add((Packet<PacketListenerPlayOut>)this.setBedPacket);
        }
        packages.add((Packet<PacketListenerPlayOut>)this.metaNpcPacket);
        if (this.pose == Pose.SLEEPING) {
            packages.add((Packet<PacketListenerPlayOut>)this.teleportNpcPacket);
        }
        if (this.pose == Pose.SPIN_ATTACK) {
            packages.add((Packet<PacketListenerPlayOut>)this.rotateNpcPacket);
        }
        this.bundle = new ClientboundBundlePacket((Iterable)packages);
        for (final Player nearbyPlayer : this.nearbyPlayers) {
            this.addViewerPlayer(nearbyPlayer);
        }
        Bukkit.getPluginManager().registerEvents(this.listener, (Plugin)this.gSitMain);
        this.startUpdate();
    }
    
    private void addViewerPlayer(final Player player) {
        this.sendPacket(player, (Packet<?>)this.bundle);
    }
    
    @Override
    public void remove() {
        this.stopUpdate();
        HandlerList.unregisterAll(this.listener);
        this.seatPlayer.removeScoreboardTag("GSit_POSE");
        for (final Player nearbyPlayer : this.nearbyPlayers) {
            this.removeViewerPlayer(nearbyPlayer);
        }
        if (this.pose == Pose.SLEEPING && this.gSitMain.getConfigService().P_LAY_NIGHT_SKIP) {
            this.seatPlayer.setSleepingIgnored(false);
        }
        if (!this.serverPlayer.bQ.containsKey(MobEffects.n)) {
            this.serverPlayer.j(false);
        }
        this.setEquipmentVisibility(true);
        this.serverPlayer.al().b(DataWatcherRegistry.s.a(19), (Object)this.playerNpc.al().b(DataWatcherRegistry.s.a(19)));
        this.serverPlayer.al().b(DataWatcherRegistry.s.a(20), (Object)this.playerNpc.al().b(DataWatcherRegistry.s.a(20)));
        this.serverPlayer.i(this.playerNpc.cb());
    }
    
    private void removeViewerPlayer(final Player player) {
        final EntityPlayer removePlayer = ((CraftPlayer)player).getHandle();
        this.sendPacket(removePlayer, (Packet<?>)this.removeNpcInfoPacket);
        this.sendPacket(removePlayer, (Packet<?>)this.removeNpcPacket);
        player.sendBlockChange(this.blockLocation, this.bedBlock.getBlockData());
    }
    
    private Set<Player> getNearbyPlayers() {
        final Set<Player> currentNearbyPlayers = new HashSet<Player>();
        final Stream filter = this.seatPlayer.getWorld().getPlayers().stream().filter(player -> this.seat.getLocation().distance(player.getLocation()) <= this.renderRange && player.canSee(this.seatPlayer));
        final Set<Player> obj = currentNearbyPlayers;
        Objects.requireNonNull((HashSet)obj);
        filter.forEach(obj::add);
        return currentNearbyPlayers;
    }
    
    private void startUpdate() {
        this.taskId = this.gSitMain.getTaskService().runAtFixedRate(() -> {
            final Set<Player> currentNearbyPlayers = this.getNearbyPlayers();
            currentNearbyPlayers.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Player nearbyPlayer = iterator.next();
                if (this.nearbyPlayers.contains(nearbyPlayer)) {
                    continue;
                }
                else {
                    this.nearbyPlayers.add(nearbyPlayer);
                    this.addViewerPlayer(nearbyPlayer);
                }
            }
            new ArrayList(this.nearbyPlayers).iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Player nearbyPlayer2 = iterator2.next();
                if (currentNearbyPlayers.contains(nearbyPlayer2)) {
                    continue;
                }
                else {
                    this.nearbyPlayers.remove(nearbyPlayer2);
                    this.removeViewerPlayer(nearbyPlayer2);
                }
            }
            if (this.pose != Pose.SPIN_ATTACK) {
                this.updateDirection();
            }
            this.serverPlayer.j(true);
            this.updateEquipment();
            this.setEquipmentVisibility(false);
            this.updateSkin();
            if (this.pose == Pose.SLEEPING && this.gSitMain.getConfigService().P_LAY_SNORING_SOUNDS) {
                final long tick = this.serverPlayer.getPlayerTime();
                if ((!this.gSitMain.getConfigService().P_LAY_SNORING_NIGHT_ONLY || (tick >= 12500L && tick <= 23500L)) && tick % 90L == 0L) {
                    this.nearbyPlayers.iterator();
                    final Iterator iterator3;
                    while (iterator3.hasNext()) {
                        final Player nearbyPlayer3 = iterator3.next();
                        nearbyPlayer3.playSound(this.seat.getLocation(), Sound.ENTITY_FOX_SLEEP, SoundCategory.PLAYERS, 1.5f, 0.0f);
                    }
                }
            }
        }, false, 5L, 1L);
    }
    
    private void stopUpdate() {
        this.gSitMain.getTaskService().cancel(this.taskId);
    }
    
    private float fixYaw(final float yaw) {
        return ((yaw < 0.0f) ? (360.0f + yaw) : yaw) % 360.0f;
    }
    
    private void updateDirection() {
        if (this.pose == Pose.SWIMMING) {
            final byte fixedRotation = this.getFixedRotation(this.seatPlayer.getLocation().getYaw());
            if (this.directionCache == fixedRotation) {
                return;
            }
            this.directionCache = fixedRotation;
            final PacketPlayOutEntityHeadRotation rotateHeadPacket = new PacketPlayOutEntityHeadRotation((Entity)this.playerNpc, fixedRotation);
            final PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook moveEntityPacket = new PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook(this.playerNpc.ah(), (short)0, (short)0, (short)0, fixedRotation, (byte)0, true);
            for (final Player nearbyPlayer : this.nearbyPlayers) {
                final EntityPlayer player = ((CraftPlayer)nearbyPlayer).getHandle();
                this.sendPacket(player, (Packet<?>)rotateHeadPacket);
                this.sendPacket(player, (Packet<?>)moveEntityPacket);
            }
        }
        else {
            float playerYaw = this.seatPlayer.getLocation().getYaw();
            if (this.directionCache == playerYaw) {
                return;
            }
            this.directionCache = playerYaw;
            if (this.direction == EnumDirection.e) {
                playerYaw -= 90.0f;
            }
            if (this.direction == EnumDirection.f) {
                playerYaw += 90.0f;
            }
            if (this.direction == EnumDirection.c) {
                playerYaw -= 180.0f;
            }
            playerYaw = this.fixYaw(playerYaw);
            final byte fixedRotation2 = this.getFixedRotation((playerYaw >= 315.0f) ? (playerYaw - 360.0f) : ((playerYaw <= 45.0f) ? playerYaw : ((playerYaw >= 180.0f) ? -45.0f : 45.0f)));
            final PacketPlayOutEntityHeadRotation rotateHeadPacket2 = new PacketPlayOutEntityHeadRotation((Entity)this.playerNpc, fixedRotation2);
            for (final Player nearbyPlayer : this.nearbyPlayers) {
                this.sendPacket(nearbyPlayer, (Packet<?>)rotateHeadPacket2);
            }
        }
    }
    
    private void updateSkin() {
        this.playerNpc.j(this.serverPlayer.bQ.containsKey(MobEffects.n));
        final DataWatcher entityData = this.playerNpc.al();
        entityData.b(DataWatcherRegistry.a.a(17), (Object)this.serverPlayer.al().b(DataWatcherRegistry.a.a(17)));
        entityData.b(DataWatcherRegistry.a.a(18), (Object)this.serverPlayer.al().b(DataWatcherRegistry.a.a(18)));
        if (!entityData.a()) {
            return;
        }
        final PacketPlayOutEntityMetadata entityDataPacket = new PacketPlayOutEntityMetadata(this.playerNpc.ah(), entityData.b());
        for (final Player nearbyPlayer : this.nearbyPlayers) {
            this.sendPacket(nearbyPlayer, (Packet<?>)entityDataPacket);
        }
    }
    
    private void updateEquipment() {
        final ItemStack mainItemStack = this.serverPlayer.c(EnumItemSlot.a);
        if (this.equipmentSlotCache != null && this.equipmentSlotCache.equals((Object)this.serverPlayer.fR().getContents()) && this.mainSlotCache == mainItemStack) {
            return;
        }
        (this.equipmentSlotCache = (NonNullList<ItemStack>)NonNullList.a()).addAll((Collection)this.serverPlayer.fR().getContents());
        this.mainSlotCache = mainItemStack;
        final List<Pair<EnumItemSlot, ItemStack>> equipmentList = new ArrayList<Pair<EnumItemSlot, ItemStack>>();
        for (final EnumItemSlot equipmentSlot : EnumItemSlot.values()) {
            final ItemStack itemStack = this.serverPlayer.c(equipmentSlot);
            equipmentList.add((Pair<EnumItemSlot, ItemStack>)Pair.of((Object)equipmentSlot, (Object)itemStack));
        }
        final PacketPlayOutEntityEquipment setEquipmentPacket = new PacketPlayOutEntityEquipment(this.playerNpc.ah(), (List)equipmentList);
        for (final Player nearbyPlayer : this.nearbyPlayers) {
            this.sendPacket(nearbyPlayer, (Packet<?>)setEquipmentPacket);
        }
        this.serverPlayer.bS.b();
    }
    
    private void setEquipmentVisibility(final boolean visibility) {
        final List<Pair<EnumItemSlot, ItemStack>> equipmentList = new ArrayList<Pair<EnumItemSlot, ItemStack>>();
        for (final EnumItemSlot equipmentSlot : EnumItemSlot.values()) {
            final ItemStack itemStack = visibility ? this.serverPlayer.c(equipmentSlot) : null;
            equipmentList.add((Pair<EnumItemSlot, ItemStack>)Pair.of((Object)equipmentSlot, (Object)((itemStack != null) ? itemStack : ItemStack.b)));
        }
        final PacketPlayOutEntityEquipment setEquipmentPacket = new PacketPlayOutEntityEquipment(this.serverPlayer.ah(), (List)equipmentList);
        for (final Player nearbyPlayer : this.nearbyPlayers) {
            this.sendPacket(nearbyPlayer, (Packet<?>)setEquipmentPacket);
        }
    }
    
    private void playAnimation(final int animationId) {
        final PacketPlayOutAnimation animatePacket = new PacketPlayOutAnimation((Entity)this.playerNpc, animationId);
        for (final Player nearbyPlayer : this.nearbyPlayers) {
            this.sendPacket(nearbyPlayer, (Packet<?>)animatePacket);
        }
    }
    
    private byte getFixedRotation(final float rotation) {
        return (byte)(rotation * 256.0f / 360.0f);
    }
    
    private EnumDirection getDirection() {
        final float yaw = this.seat.getLocation().getYaw();
        return (yaw >= 135.0f || yaw < -135.0f) ? EnumDirection.c : ((yaw >= -135.0f && yaw < -45.0f) ? EnumDirection.f : ((yaw >= -45.0f && yaw < 45.0f) ? EnumDirection.d : ((yaw >= 45.0f) ? EnumDirection.e : EnumDirection.c)));
    }
    
    private EntityPlayer createNPC() {
        final MinecraftServer minecraftServer = (MinecraftServer)((CraftServer)Bukkit.getServer()).getServer();
        final WorldServer serverLevel = ((CraftWorld)this.seat.getLocation().getWorld()).getHandle();
        final GameProfile gameProfile = new GameProfile(UUID.randomUUID(), this.seatPlayer.getName());
        gameProfile.getProperties().putAll((Multimap)this.serverPlayer.fQ().getProperties());
        final ClientInformation clientInformation = this.serverPlayer.z();
        final EntityPlayer npc = new EntityPlayer(minecraftServer, serverLevel, gameProfile, clientInformation);
        npc.c = this.serverPlayer.c;
        return npc;
    }
    
    private void sendPacket(final Player player, final Packet<?> packet) {
        this.sendPacket(((CraftPlayer)player).getHandle(), packet);
    }
    
    private void sendPacket(final EntityPlayer player, final Packet<?> packet) {
        player.c.b((Packet)packet);
    }
    
    @Override
    public GSeat getSeat() {
        return this.seat;
    }
    
    @Override
    public Player getPlayer() {
        return this.seatPlayer;
    }
    
    @Override
    public Pose getPose() {
        return this.pose;
    }
    
    @Override
    public String toString() {
        return this.seat.toString();
    }
}
