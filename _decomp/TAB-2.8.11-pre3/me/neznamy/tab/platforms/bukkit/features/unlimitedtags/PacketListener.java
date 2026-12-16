// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.features.unlimitedtags;

import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import java.util.Map;
import com.google.common.collect.Sets;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.bukkit.entity.Entity;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.ProtocolVersion;
import java.util.Iterator;
import org.bukkit.entity.Player;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.platforms.bukkit.nms.NMSStorage;
import me.neznamy.tab.shared.features.interfaces.PlayerInfoPacketListener;
import me.neznamy.tab.shared.features.interfaces.RawPacketFeature;

public class PacketListener implements RawPacketFeature, PlayerInfoPacketListener
{
    private NameTagX nameTagX;
    private NMSStorage nms;
    private TAB tab;
    private boolean modifyNPCnames;
    
    public PacketListener(final NameTagX nameTagX, final NMSStorage nms, final TAB tab) {
        this.nameTagX = nameTagX;
        this.nms = nms;
        this.tab = tab;
        this.modifyNPCnames = tab.getConfiguration().config.getBoolean("unlimited-nametag-prefix-suffix-mode.modify-npc-names", false);
    }
    
    @Override
    public Object onPacketReceive(final TabPlayer sender, final Object packet) throws Throwable {
        if (sender.getVersion().getMinorVersion() == 8 && this.nms.PacketPlayInUseEntity.isInstance(packet)) {
            final int entityId = this.nms.PacketPlayInUseEntity_ENTITY.getInt(packet);
            TabPlayer attacked = null;
            for (final TabPlayer all : this.tab.getPlayers()) {
                if (!all.isLoaded()) {
                    continue;
                }
                if (all.getArmorStandManager().hasArmorStandWithID(entityId)) {
                    attacked = all;
                    break;
                }
            }
            if (attacked != null && attacked != sender) {
                this.nms.PacketPlayInUseEntity_ENTITY.set(packet, ((Player)attacked.getPlayer()).getEntityId());
            }
        }
        return packet;
    }
    
    @Override
    public void onPacketSend(final TabPlayer receiver, final Object packet) throws Throwable {
        if (this.nms.PacketPlayOutEntity.isInstance(packet)) {
            this.onEntityMove(receiver, this.nms.PacketPlayOutEntity_ENTITYID.getInt(packet));
        }
        if (this.nms.PacketPlayOutEntityTeleport.isInstance(packet)) {
            this.onEntityMove(receiver, this.nms.PacketPlayOutEntityTeleport_ENTITYID.getInt(packet));
        }
        if (this.nms.PacketPlayOutNamedEntitySpawn.isInstance(packet)) {
            this.onEntitySpawn(receiver, this.nms.PacketPlayOutNamedEntitySpawn_ENTITYID.getInt(packet));
        }
        if (this.nms.PacketPlayOutEntityDestroy.isInstance(packet)) {
            this.onEntityDestroy(receiver, (int[])this.nms.PacketPlayOutEntityDestroy_ENTITIES.get(packet));
        }
        if (this.nms.PacketPlayOutMount != null && this.nms.PacketPlayOutMount.isInstance(packet)) {
            this.onMount(receiver, this.nms.PacketPlayOutMount_VEHICLE.getInt(packet), (int[])this.nms.PacketPlayOutMount_PASSENGERS.get(packet));
        }
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() == 8 && this.nms.PacketPlayOutAttachEntity.isInstance(packet) && this.nms.PacketPlayOutAttachEntity_A.getInt(packet) == 0) {
            this.onAttach(receiver, this.nms.PacketPlayOutAttachEntity_VEHICLE.getInt(packet), this.nms.PacketPlayOutAttachEntity_PASSENGER.getInt(packet));
        }
    }
    
    public void onEntityMove(final TabPlayer receiver, final int entityId) {
        final TabPlayer pl = this.nameTagX.entityIdMap.get(entityId);
        if (pl != null) {
            if (!pl.isLoaded() || this.nameTagX.isDisabledWorld(pl.getWorldName())) {
                return;
            }
            this.tab.getCPUManager().runMeasuredTask("processing EntityMove", this.getFeatureType(), UsageType.PACKET_ENTITY_MOVE, () -> pl.getArmorStandManager().teleport(receiver));
            final List<Entity> riders = this.nameTagX.getPassengers((Entity)pl.getPlayer());
            for (final Entity e : riders) {
                final TabPlayer rider = this.nameTagX.entityIdMap.get(e.getEntityId());
                if (rider != null && !this.nameTagX.isDisabledWorld(rider.getWorldName())) {
                    this.tab.getCPUManager().runMeasuredTask("processing EntityMove", this.getFeatureType(), UsageType.PACKET_ENTITY_MOVE, () -> {
                        rider.getArmorStandManager().teleport(receiver);
                        rider.getArmorStandManager().teleport(pl);
                    });
                }
            }
        }
        else {
            final Set<Integer> vehicleList;
            if ((vehicleList = this.nameTagX.vehicles.get(entityId)) != null) {
                for (final Integer entity : vehicleList) {
                    final TabPlayer passenger = this.nameTagX.entityIdMap.get(entity);
                    if (passenger != null && !this.nameTagX.isDisabledWorld(passenger.getWorldName())) {
                        this.tab.getCPUManager().runMeasuredTask("processing EntityMove", this.getFeatureType(), UsageType.PACKET_ENTITY_MOVE, () -> passenger.getArmorStandManager().teleport(receiver));
                    }
                }
            }
        }
    }
    
    public void onEntitySpawn(final TabPlayer receiver, final int entityId) {
        if (receiver.getVersion().getMinorVersion() < 8) {
            return;
        }
        final TabPlayer spawnedPlayer = this.nameTagX.entityIdMap.get(entityId);
        if (spawnedPlayer != null && !this.nameTagX.isDisabledWorld(((Player)spawnedPlayer.getPlayer()).getWorld().getName()) && spawnedPlayer.isLoaded()) {
            this.tab.getCPUManager().runMeasuredTask("processing NamedEntitySpawn", this.getFeatureType(), UsageType.PACKET_NAMED_ENTITY_SPAWN, () -> spawnedPlayer.getArmorStandManager().spawn(receiver));
        }
    }
    
    public void onEntityDestroy(final TabPlayer receiver, final int[] entities) {
        for (final int id : entities) {
            final TabPlayer despawnedPlayer = this.nameTagX.entityIdMap.get(id);
            if (despawnedPlayer != null && despawnedPlayer.isLoaded()) {
                this.tab.getCPUManager().runMeasuredTask("processing EntityDestroy", this.getFeatureType(), UsageType.PACKET_ENTITY_DESTROY, () -> despawnedPlayer.getArmorStandManager().destroy(receiver));
            }
        }
    }
    
    public void onMount(final TabPlayer receiver, final int vehicle, final int[] passengers) {
        if (passengers.length == 0) {
            this.nameTagX.vehicles.remove(vehicle);
        }
        else {
            this.nameTagX.vehicles.put(vehicle, Arrays.stream(passengers).boxed().collect((Collector<? super Integer, ?, Set<Integer>>)Collectors.toSet()));
        }
        for (final int entity : passengers) {
            final TabPlayer pass = this.nameTagX.entityIdMap.get(entity);
            if (pass != null && pass.isLoaded()) {
                this.tab.getCPUManager().runMeasuredTask("processing Mount", this.getFeatureType(), UsageType.PACKET_MOUNT, () -> pass.getArmorStandManager().teleport(receiver));
            }
        }
    }
    
    public void onAttach(final TabPlayer receiver, final int vehicle, final int passenger) {
        if (vehicle != -1) {
            this.nameTagX.vehicles.put(vehicle, Sets.newHashSet((Object[])new Integer[] { passenger }));
        }
        else {
            for (final Map.Entry<Integer, Set<Integer>> entry : this.nameTagX.vehicles.entrySet()) {
                if (entry.getValue().contains(passenger)) {
                    this.nameTagX.vehicles.remove(entry.getKey());
                }
            }
        }
        final TabPlayer pass = this.nameTagX.entityIdMap.get(passenger);
        if (pass != null && pass.isLoaded()) {
            this.tab.getCPUManager().runMeasuredTask("processing Mount", this.getFeatureType(), UsageType.PACKET_MOUNT, () -> pass.getArmorStandManager().teleport(receiver));
        }
    }
    
    @Override
    public void onPacketSend(final TabPlayer receiver, final PacketPlayOutPlayerInfo info) {
        if (!this.modifyNPCnames || info.action != PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER) {
            return;
        }
        for (final PacketPlayOutPlayerInfo.PlayerInfoData playerInfoData : info.entries) {
            if (this.tab.getPlayerByTablistUUID(playerInfoData.uniqueId) == null && playerInfoData.name.length() <= 15) {
                if (playerInfoData.name.length() <= 14) {
                    final StringBuilder sb = new StringBuilder();
                    final PacketPlayOutPlayerInfo.PlayerInfoData playerInfoData2 = playerInfoData;
                    playerInfoData2.name = sb.append(playerInfoData2.name).append("§r").toString();
                }
                else {
                    final StringBuilder sb2 = new StringBuilder();
                    final PacketPlayOutPlayerInfo.PlayerInfoData playerInfoData3 = playerInfoData;
                    playerInfoData3.name = sb2.append(playerInfoData3.name).append(" ").toString();
                }
            }
        }
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.NAMETAGX;
    }
}
