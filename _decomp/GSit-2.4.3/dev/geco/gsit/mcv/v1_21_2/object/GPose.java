// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_21_2.object;

import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.MinecraftServer;
import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import org.bukkit.craftbukkit.v1_21_R2.CraftWorld;
import org.bukkit.craftbukkit.v1_21_R2.CraftServer;
import net.minecraft.network.protocol.game.PacketPlayOutAnimation;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import com.mojang.datafixers.util.Pair;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.protocol.game.PacketPlayOutEntityHeadRotation;
import java.util.stream.Stream;
import java.util.function.Consumer;
import java.util.Objects;
import net.minecraft.world.effect.MobEffects;
import org.bukkit.event.HandlerList;
import java.util.Iterator;
import org.bukkit.SoundCategory;
import org.bukkit.Sound;
import org.bukkit.craftbukkit.v1_21_R2.entity.CraftEntity;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import net.minecraft.network.protocol.game.PacketPlayOutMount;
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
import net.minecraft.world.entity.PositionMoveRotation;
import java.util.List;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import net.minecraft.world.level.block.state.properties.BlockPropertyBedPart;
import net.minecraft.world.level.block.state.properties.IBlockState;
import net.minecraft.world.level.block.BlockBed;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.IBlockData;
import org.bukkit.craftbukkit.v1_21_R2.entity.CraftPlayer;
import java.util.HashSet;
import org.bukkit.event.Listener;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.PacketPlayOutEntity;
import net.minecraft.network.protocol.game.PacketPlayOutEntityTeleport;
import net.minecraft.network.protocol.game.PacketPlayOutUpdateAttributes;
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
    private final PlayerSeatEntity hideNameEntity;
    private final Location blockLocation;
    private final Block bedBlock;
    private final BlockPosition bedPos;
    private final double height;
    private final EnumDirection direction;
    protected PacketPlayOutBlockChange setBedPacket;
    protected ClientboundPlayerInfoUpdatePacket addNpcInfoPacket;
    protected ClientboundPlayerInfoRemovePacket removeNpcInfoPacket;
    protected PacketPlayOutEntityDestroy removeNpcPacket;
    protected PacketPlayOutSpawnEntity createNpcPacket;
    protected PacketPlayOutEntityMetadata metaNpcPacket;
    protected PacketPlayOutUpdateAttributes attributeNpcPacket;
    protected PacketPlayOutEntityTeleport teleportNpcPacket;
    protected PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook rotateNpcPacket;
    protected ClientboundBundlePacket bundle;
    private NonNullList<ItemStack> equipmentSlotCache;
    private ItemStack mainSlotCache;
    private float directionCache;
    protected int renderRange;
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
        this.playerNpc = this.createNPC();
        this.height = seatLocation.getY() + this.gSitMain.getSitService().getBaseOffset();
        final double scale = this.serverPlayer.ek();
        double offset = this.height;
        if (pose == Pose.SLEEPING) {
            offset += 0.1125 * scale;
        }
        if (pose == Pose.SWIMMING) {
            offset += -0.19 * scale;
        }
        this.playerNpc.b(seatLocation.getX(), offset, seatLocation.getZ(), 0.0f, 0.0f);
        this.direction = this.getDirection();
        if (pose == Pose.SLEEPING) {
            this.setBedPacket = new PacketPlayOutBlockChange(this.bedPos, (IBlockData)((IBlockData)Blocks.bg.m().b((IBlockState)BlockBed.aF, (Comparable)this.direction.g())).b((IBlockState)BlockBed.b, (Comparable)BlockPropertyBedPart.a));
        }
        this.addNpcInfoPacket = new ClientboundPlayerInfoUpdatePacket((EnumSet)EnumSet.of(ClientboundPlayerInfoUpdatePacket.a.a, ClientboundPlayerInfoUpdatePacket.a.b, ClientboundPlayerInfoUpdatePacket.a.c, ClientboundPlayerInfoUpdatePacket.a.e, ClientboundPlayerInfoUpdatePacket.a.f), (Collection)Collections.singletonList(this.playerNpc));
        this.removeNpcInfoPacket = new ClientboundPlayerInfoRemovePacket((List)Collections.singletonList(this.playerNpc.cG()));
        this.removeNpcPacket = new PacketPlayOutEntityDestroy(new int[] { this.playerNpc.ar() });
        this.createNpcPacket = new PacketPlayOutSpawnEntity(this.playerNpc.ar(), this.playerNpc.cG(), this.playerNpc.dB(), this.playerNpc.dD(), this.playerNpc.dH(), this.playerNpc.dO(), this.playerNpc.dM(), this.playerNpc.aq(), 0, this.playerNpc.dz(), (double)this.playerNpc.cA());
        if (pose == Pose.SLEEPING) {
            this.teleportNpcPacket = new PacketPlayOutEntityTeleport(this.playerNpc.ar(), PositionMoveRotation.a((Entity)this.playerNpc), (Set)Set.of(), false);
        }
        if (pose == Pose.SPIN_ATTACK) {
            this.rotateNpcPacket = new PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook(this.playerNpc.ar(), (short)0, (short)0, (short)0, (byte)0, this.getFixedRotation(-90.0f), true);
        }
        this.hideNameEntity = new PlayerSeatEntity(this.seatPlayer.getLocation());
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
                    GPose.this.serverPlayer.k(true);
                }
            }
        };
    }
    
    @Override
    public void spawn() {
        this.nearbyPlayers = this.getNearbyPlayers();
        this.playerNpc.j(this.serverPlayer.cn());
        if (this.serverPlayer.cn()) {
            this.serverPlayer.j(false);
        }
        this.playerNpc.au().a(DataWatcherRegistry.w.a(6), (Object)EntityPose.values()[this.pose.ordinal()]);
        if (this.pose == Pose.SPIN_ATTACK) {
            this.playerNpc.au().a(DataWatcherRegistry.a.a(8), (Object)4);
        }
        if (this.pose == Pose.SLEEPING) {
            this.playerNpc.au().a(DataWatcherRegistry.p.a(14), (Object)Optional.of(this.bedPos));
        }
        this.playerNpc.au().a(DataWatcherRegistry.a.a(17), (Object)this.serverPlayer.au().a(DataWatcherRegistry.a.a(17)));
        this.playerNpc.au().a(DataWatcherRegistry.a.a(18), (Object)this.serverPlayer.au().a(DataWatcherRegistry.a.a(18)));
        this.playerNpc.au().a(DataWatcherRegistry.t.a(19), (Object)this.serverPlayer.au().a(DataWatcherRegistry.t.a(19)));
        this.playerNpc.au().a(DataWatcherRegistry.t.a(20), (Object)this.serverPlayer.au().a(DataWatcherRegistry.t.a(20)));
        this.serverPlayer.au().a(DataWatcherRegistry.t.a(19), (Object)new NBTTagCompound());
        this.serverPlayer.au().a(DataWatcherRegistry.t.a(20), (Object)new NBTTagCompound());
        this.serverPlayer.k(true);
        this.setEquipmentVisibility(false);
        if (this.pose == Pose.SLEEPING) {
            if (this.gSitMain.getConfigService().P_LAY_NIGHT_SKIP) {
                this.seatPlayer.setSleepingIgnored(true);
            }
            if (this.gSitMain.getConfigService().P_LAY_REST) {
                this.seatPlayer.setStatistic(Statistic.TIME_SINCE_REST, 0);
            }
        }
        this.metaNpcPacket = new PacketPlayOutEntityMetadata(this.playerNpc.ar(), this.playerNpc.au().a() ? this.playerNpc.au().b() : this.playerNpc.au().c());
        this.attributeNpcPacket = new PacketPlayOutUpdateAttributes(this.playerNpc.ar(), this.serverPlayer.eY().c());
        final List<Packet<? super PacketListenerPlayOut>> packages = new ArrayList<Packet<? super PacketListenerPlayOut>>();
        packages.add((Packet<? super PacketListenerPlayOut>)this.addNpcInfoPacket);
        packages.add((Packet<? super PacketListenerPlayOut>)this.createNpcPacket);
        if (this.pose == Pose.SLEEPING) {
            packages.add((Packet<? super PacketListenerPlayOut>)this.setBedPacket);
        }
        packages.add((Packet<? super PacketListenerPlayOut>)this.metaNpcPacket);
        packages.add((Packet<? super PacketListenerPlayOut>)this.attributeNpcPacket);
        if (this.pose == Pose.SPIN_ATTACK) {
            packages.add((Packet<? super PacketListenerPlayOut>)this.rotateNpcPacket);
        }
        if (this.pose == Pose.SLEEPING) {
            packages.add((Packet<? super PacketListenerPlayOut>)this.teleportNpcPacket);
        }
        this.bundle = new ClientboundBundlePacket((Iterable)packages);
        for (final Player nearbyPlayer : this.nearbyPlayers) {
            this.addViewerPlayer(nearbyPlayer);
        }
        this.hideNameEntity.setVehicle((Entity)this.playerNpc);
        final List<Packet<? super PacketListenerPlayOut>> playerPackages = new ArrayList<Packet<? super PacketListenerPlayOut>>();
        playerPackages.add((Packet<? super PacketListenerPlayOut>)new PacketPlayOutSpawnEntity(this.hideNameEntity.ar(), this.hideNameEntity.cG(), this.hideNameEntity.dB(), this.hideNameEntity.dD(), this.hideNameEntity.dH(), this.hideNameEntity.dO(), this.hideNameEntity.dM(), this.hideNameEntity.aq(), 0, this.hideNameEntity.dz(), (double)this.hideNameEntity.cA()));
        playerPackages.add((Packet<? super PacketListenerPlayOut>)new PacketPlayOutEntityMetadata(this.hideNameEntity.ar(), this.hideNameEntity.au().c()));
        playerPackages.add((Packet<? super PacketListenerPlayOut>)new PacketPlayOutMount((Entity)this.playerNpc));
        this.sendPacket(this.serverPlayer, (Packet<?>)new ClientboundBundlePacket((Iterable)playerPackages));
        Bukkit.getPluginManager().registerEvents(this.listener, (Plugin)this.gSitMain);
        ((SeatEntity)((CraftEntity)this.seat.getSeatEntity()).getHandle()).setRunnable(() -> {
            final Set<Player> currentNearbyPlayers = this.getNearbyPlayers();
            currentNearbyPlayers.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Player nearbyPlayer2 = iterator2.next();
                if (this.nearbyPlayers.contains(nearbyPlayer2)) {
                    continue;
                }
                else {
                    this.nearbyPlayers.add(nearbyPlayer2);
                    this.addViewerPlayer(nearbyPlayer2);
                }
            }
            new ArrayList(this.nearbyPlayers).iterator();
            final Iterator iterator3;
            while (iterator3.hasNext()) {
                final Player nearbyPlayer3 = iterator3.next();
                if (currentNearbyPlayers.contains(nearbyPlayer3)) {
                    continue;
                }
                else {
                    this.nearbyPlayers.remove(nearbyPlayer3);
                    this.removeViewerPlayer(nearbyPlayer3);
                }
            }
            if (this.pose != Pose.SPIN_ATTACK) {
                this.updateDirection();
            }
            this.serverPlayer.k(true);
            this.updateEquipment();
            this.setEquipmentVisibility(false);
            this.updateSkin();
            if (this.pose == Pose.SLEEPING && this.gSitMain.getConfigService().P_LAY_SNORING_SOUNDS) {
                final long tick = this.serverPlayer.getPlayerTime();
                if ((!this.gSitMain.getConfigService().P_LAY_SNORING_NIGHT_ONLY || (tick >= 12500L && tick <= 23500L)) && tick % 90L == 0L) {
                    this.nearbyPlayers.iterator();
                    final Iterator iterator4;
                    while (iterator4.hasNext()) {
                        final Player nearbyPlayer4 = iterator4.next();
                        nearbyPlayer4.playSound(this.seat.getLocation(), Sound.ENTITY_FOX_SLEEP, SoundCategory.PLAYERS, 1.5f, 0.0f);
                    }
                }
            }
        });
    }
    
    private void addViewerPlayer(final Player player) {
        this.sendPacket(player, (Packet<?>)this.bundle);
        if (this.pose != Pose.SLEEPING || this.height < 1.0) {
            return;
        }
        this.gSitMain.getTaskService().runDelayed(() -> {
            this.sendPacket(player, (Packet<?>)this.teleportNpcPacket);
            this.gSitMain.getTaskService().runDelayed(() -> this.sendPacket(player, (Packet<?>)this.teleportNpcPacket), (org.bukkit.entity.Entity)player, 1L);
        }, (org.bukkit.entity.Entity)player, 1L);
    }
    
    @Override
    public void remove() {
        ((SeatEntity)((CraftEntity)this.seat.getSeatEntity()).getHandle()).setRunnable(null);
        HandlerList.unregisterAll(this.listener);
        this.seatPlayer.removeScoreboardTag("GSit_POSE");
        for (final Player nearbyPlayer : this.nearbyPlayers) {
            this.removeViewerPlayer(nearbyPlayer);
        }
        this.sendPacket(this.serverPlayer, (Packet<?>)new PacketPlayOutEntityDestroy(new int[] { this.hideNameEntity.ar() }));
        if (this.pose == Pose.SLEEPING && this.gSitMain.getConfigService().P_LAY_NIGHT_SKIP) {
            this.seatPlayer.setSleepingIgnored(false);
        }
        if (!this.serverPlayer.bU.containsKey(MobEffects.n)) {
            this.serverPlayer.k(false);
        }
        this.setEquipmentVisibility(true);
        this.serverPlayer.au().a(DataWatcherRegistry.t.a(19), (Object)this.playerNpc.au().a(DataWatcherRegistry.t.a(19)));
        this.serverPlayer.au().a(DataWatcherRegistry.t.a(20), (Object)this.playerNpc.au().a(DataWatcherRegistry.t.a(20)));
        this.serverPlayer.j(this.playerNpc.cn());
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
            final PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook moveEntityPacket = new PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook(this.playerNpc.ar(), (short)0, (short)0, (short)0, fixedRotation, (byte)0, true);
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
        this.playerNpc.k(this.serverPlayer.bU.containsKey(MobEffects.n));
        final DataWatcher entityData = this.playerNpc.au();
        entityData.a(DataWatcherRegistry.a.a(17), (Object)this.serverPlayer.au().a(DataWatcherRegistry.a.a(17)));
        entityData.a(DataWatcherRegistry.a.a(18), (Object)this.serverPlayer.au().a(DataWatcherRegistry.a.a(18)));
        if (!entityData.a()) {
            return;
        }
        final PacketPlayOutEntityMetadata entityDataPacket = new PacketPlayOutEntityMetadata(this.playerNpc.ar(), entityData.b());
        for (final Player nearbyPlayer : this.nearbyPlayers) {
            this.sendPacket(nearbyPlayer, (Packet<?>)entityDataPacket);
        }
    }
    
    private void updateEquipment() {
        final ItemStack mainItemStack = this.serverPlayer.a(EnumItemSlot.a);
        if (this.equipmentSlotCache != null && this.equipmentSlotCache.equals((Object)this.serverPlayer.gi().getContents()) && this.mainSlotCache == mainItemStack) {
            return;
        }
        (this.equipmentSlotCache = (NonNullList<ItemStack>)NonNullList.a()).addAll((Collection)this.serverPlayer.gi().getContents());
        this.mainSlotCache = mainItemStack;
        final List<Pair<EnumItemSlot, ItemStack>> equipmentList = new ArrayList<Pair<EnumItemSlot, ItemStack>>();
        for (final EnumItemSlot equipmentSlot : EnumItemSlot.values()) {
            final ItemStack itemStack = this.serverPlayer.a(equipmentSlot);
            equipmentList.add((Pair<EnumItemSlot, ItemStack>)Pair.of((Object)equipmentSlot, (Object)itemStack));
        }
        final PacketPlayOutEntityEquipment setEquipmentPacket = new PacketPlayOutEntityEquipment(this.playerNpc.ar(), (List)equipmentList);
        for (final Player nearbyPlayer : this.nearbyPlayers) {
            this.sendPacket(nearbyPlayer, (Packet<?>)setEquipmentPacket);
        }
        this.serverPlayer.cd.b();
    }
    
    private void setEquipmentVisibility(final boolean visibility) {
        final List<Pair<EnumItemSlot, ItemStack>> equipmentList = new ArrayList<Pair<EnumItemSlot, ItemStack>>();
        for (final EnumItemSlot equipmentSlot : EnumItemSlot.values()) {
            final ItemStack itemStack = visibility ? this.serverPlayer.a(equipmentSlot) : null;
            equipmentList.add((Pair<EnumItemSlot, ItemStack>)Pair.of((Object)equipmentSlot, (Object)((itemStack != null) ? itemStack : ItemStack.j)));
        }
        final PacketPlayOutEntityEquipment setEquipmentPacket = new PacketPlayOutEntityEquipment(this.serverPlayer.ar(), (List)equipmentList);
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
        gameProfile.getProperties().putAll((Multimap)this.serverPlayer.gh().getProperties());
        final ClientInformation clientInformation = this.serverPlayer.C();
        final EntityPlayer npc = new EntityPlayer(minecraftServer, serverLevel, gameProfile, clientInformation);
        npc.f = this.serverPlayer.f;
        return npc;
    }
    
    private void sendPacket(final Player player, final Packet<?> packet) {
        this.sendPacket(((CraftPlayer)player).getHandle(), packet);
    }
    
    private void sendPacket(final EntityPlayer player, final Packet<?> packet) {
        player.f.b((Packet)packet);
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
