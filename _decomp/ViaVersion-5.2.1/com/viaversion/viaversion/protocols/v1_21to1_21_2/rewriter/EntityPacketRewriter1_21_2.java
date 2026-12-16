// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21to1_21_2.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import java.util.Iterator;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_21_2;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataFilter;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.rewriter.RegistryDataRewriter;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ServerboundPackets1_21_2;
import java.util.concurrent.ThreadLocalRandom;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPackets1_21_2;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.BundleStateTracker;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.PlayerPositionStorage;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.ClientVehicleStorage;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.GroundFlagTracker;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.ChunkLoadTracker;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import java.util.Objects;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundConfigurationPackets1_21;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.EntityTracker1_21_2;
import java.util.UUID;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.version.Types1_21_2;
import com.viaversion.viaversion.api.type.types.version.Types1_21;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_21_2;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundPackets1_21;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.Protocol1_21To1_21_2;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundPacket1_21;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public final class EntityPacketRewriter1_21_2 extends EntityRewriter<ClientboundPacket1_21, Protocol1_21To1_21_2>
{
    private static final String[] GOAT_HORN_INSTRUMENTS;
    private static final float IMPULSE = 0.98f;
    
    public EntityPacketRewriter1_21_2(final Protocol1_21To1_21_2 protocol) {
        super(protocol);
    }
    
    public void registerPackets() {
        ((EntityRewriter<ClientboundPackets1_21, T>)this).registerTrackerWithData1_19(ClientboundPackets1_21.ADD_ENTITY, EntityTypes1_21_2.FALLING_BLOCK);
        ((EntityRewriter<ClientboundPackets1_21, T>)this).registerSetEntityData(ClientboundPackets1_21.SET_ENTITY_DATA, Types1_21.ENTITY_DATA_LIST, Types1_21_2.ENTITY_DATA_LIST);
        ((EntityRewriter<ClientboundPackets1_21, T>)this).registerRemoveEntities(ClientboundPackets1_21.REMOVE_ENTITIES);
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).appendClientbound(ClientboundPackets1_21.ADD_ENTITY, wrapper -> {
            final int entityType = wrapper.get((Type<Integer>)Types.VAR_INT, 1);
            final EntityType type = this.typeFromId(entityType);
            if (type == null || !type.isOrHasParent(EntityTypes1_21_2.ABSTRACT_BOAT)) {
                return;
            }
            else {
                final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                final UUID uuid = wrapper.get(Types.UUID, 0);
                final double x = wrapper.get((Type<Double>)Types.DOUBLE, 0);
                final double y = wrapper.get((Type<Double>)Types.DOUBLE, 1);
                final double z = wrapper.get((Type<Double>)Types.DOUBLE, 2);
                final float pitch = wrapper.get((Type<Byte>)Types.BYTE, 0) * 256.0f / 360.0f;
                final float yaw = wrapper.get((Type<Byte>)Types.BYTE, 1) * 256.0f / 360.0f;
                final int data = wrapper.get((Type<Integer>)Types.VAR_INT, 2);
                final EntityTracker1_21_2 tracker = this.tracker(wrapper.user());
                final EntityTracker1_21_2.BoatEntity entity = tracker.trackBoatEntity(entityId, uuid, data);
                entity.setPosition(x, y, z);
                entity.setRotation(yaw, pitch);
                return;
            }
        });
        ((AbstractProtocol<ClientboundConfigurationPackets1_21, CM, SM, SU>)this.protocol).registerFinishConfiguration(ClientboundConfigurationPackets1_21.FINISH_CONFIGURATION, wrapper -> {
            final PacketWrapper instrumentsPacket = wrapper.create(ClientboundConfigurationPackets1_21.REGISTRY_DATA);
            instrumentsPacket.write(Types.STRING, "minecraft:instrument");
            final RegistryEntry[] entries = new RegistryEntry[EntityPacketRewriter1_21_2.GOAT_HORN_INSTRUMENTS.length];
            for (int i = 0; i < EntityPacketRewriter1_21_2.GOAT_HORN_INSTRUMENTS.length; ++i) {
                final CompoundTag tag = new CompoundTag();
                tag.putString("sound_event", "item.goat_horn.sound." + i);
                tag.putFloat("use_duration", 7.0f);
                tag.putInt("range", 256);
                tag.putString("description", "");
                entries[i] = new RegistryEntry(EntityPacketRewriter1_21_2.GOAT_HORN_INSTRUMENTS[i], tag);
            }
            instrumentsPacket.write(Types.REGISTRY_ENTRY_ARRAY, entries);
            instrumentsPacket.send(Protocol1_21To1_21_2.class);
            return;
        });
        final RegistryDataRewriter registryDataRewriter = this.registryDataRewriter();
        final Protocol1_21To1_21_2 protocol1_21To1_21_2 = (Protocol1_21To1_21_2)this.protocol;
        final ClientboundConfigurationPackets1_21 registry_DATA = ClientboundConfigurationPackets1_21.REGISTRY_DATA;
        final RegistryDataRewriter obj = registryDataRewriter;
        Objects.requireNonNull(obj);
        ((AbstractProtocol<ClientboundConfigurationPackets1_21, CM, SM, SU>)protocol1_21To1_21_2).registerClientbound(registry_DATA, obj::handle);
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map(Types.STRING_ARRAY);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.STRING);
                this.map((Type<Object>)Types.LONG);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map(Types.OPTIONAL_GLOBAL_POSITION);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(EntityPacketRewriter1_21_2.this.worldDataTrackerHandlerByKey1_20_5(3));
                this.handler(EntityPacketRewriter1_21_2.this.playerTrackerHandler());
                this.create(Types.VAR_INT, 64);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.RESPAWN, wrapper -> {
            final int dimensionId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final String world = wrapper.passthrough(Types.STRING);
            wrapper.passthrough((Type<Object>)Types.LONG);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough(Types.OPTIONAL_GLOBAL_POSITION);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.write(Types.VAR_INT, 64);
            final EntityTracker entityTracker = this.tracker(wrapper.user());
            if (entityTracker.currentWorld() != null && !entityTracker.currentWorld().equals(world)) {
                final ChunkLoadTracker chunkLoadTracker = wrapper.user().get(ChunkLoadTracker.class);
                if (chunkLoadTracker != null) {
                    chunkLoadTracker.clear();
                }
            }
            this.trackWorldDataByKey1_20_5(wrapper.user(), dimensionId, world);
            wrapper.user().put(new GroundFlagTracker());
            wrapper.user().remove(ClientVehicleStorage.class);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.PLAYER_POSITION, wrapper -> {
            wrapper.write(Types.VAR_INT, 0);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.write(Types.DOUBLE, 0.0);
            wrapper.write(Types.DOUBLE, 0.0);
            wrapper.write(Types.DOUBLE, 0.0);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            int relativeArguments = wrapper.read((Type<Byte>)Types.BYTE) & 0x1F;
            if ((relativeArguments & 0x1) != 0x0) {
                relativeArguments |= 0x20;
            }
            if ((relativeArguments & 0x2) != 0x0) {
                relativeArguments |= 0x40;
            }
            if ((relativeArguments & 0x4) != 0x0) {
                relativeArguments |= 0x80;
            }
            wrapper.write(Types.INT, relativeArguments);
            final int teleportId = wrapper.read((Type<Integer>)Types.VAR_INT);
            wrapper.set(Types.VAR_INT, 0, teleportId);
            final PlayerPositionStorage positionStorage = wrapper.user().get(PlayerPositionStorage.class);
            if (positionStorage == null) {
                return;
            }
            else {
                final boolean isBundling = wrapper.user().get(BundleStateTracker.class).isBundling();
                if (!isBundling) {
                    final PacketWrapper bundleStart = wrapper.create(ClientboundPackets1_21_2.BUNDLE_DELIMITER);
                    bundleStart.send(Protocol1_21To1_21_2.class);
                }
                final int pingId = ThreadLocalRandom.current().nextInt();
                positionStorage.addPendingPong(pingId);
                final PacketWrapper ping = wrapper.create(ClientboundPackets1_21_2.PING);
                ping.write(Types.INT, pingId);
                ping.send(Protocol1_21To1_21_2.class);
                wrapper.send(Protocol1_21To1_21_2.class);
                wrapper.cancel();
                if (!isBundling) {
                    final PacketWrapper bundleEnd = wrapper.create(ClientboundPackets1_21_2.BUNDLE_DELIMITER);
                    bundleEnd.send(Protocol1_21To1_21_2.class);
                }
                return;
            }
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.SET_PASSENGERS, wrapper -> {
            final int vehicleId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final int[] passengerIds = wrapper.passthrough(Types.VAR_INT_ARRAY_PRIMITIVE);
            final ClientVehicleStorage storage = wrapper.user().get(ClientVehicleStorage.class);
            if (storage != null && vehicleId == storage.vehicleId()) {
                wrapper.user().remove(ClientVehicleStorage.class);
            }
            final EntityTracker1_21_2 tracker2 = this.tracker(wrapper.user());
            final EntityTracker1_21_2.BoatEntity entity2 = tracker2.trackedBoatEntity(vehicleId);
            if (entity2 != null) {
                entity2.setPassengers(passengerIds);
            }
            final int clientEntityId = this.tracker(wrapper.user()).clientEntityId();
            final int[] array;
            final int length = array.length;
            int j = 0;
            while (j < length) {
                final int passenger = array[j];
                if (passenger == clientEntityId) {
                    wrapper.user().put(new ClientVehicleStorage(vehicleId));
                    break;
                }
                else {
                    ++j;
                }
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).appendClientbound(ClientboundPackets1_21.REMOVE_ENTITIES, wrapper -> {
            final ClientVehicleStorage vehicleStorage = wrapper.user().get(ClientVehicleStorage.class);
            if (vehicleStorage == null) {
                return;
            }
            else {
                final int[] array2;
                final int[] entityIds = array2 = wrapper.get(Types.VAR_INT_ARRAY_PRIMITIVE, 0);
                final int length2 = array2.length;
                int k = 0;
                while (k < length2) {
                    final int entityId2 = array2[k];
                    if (entityId2 == vehicleStorage.vehicleId()) {
                        wrapper.user().remove(ClientVehicleStorage.class);
                        break;
                    }
                    else {
                        ++k;
                    }
                }
                return;
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this.protocol).registerServerbound(ServerboundPackets1_21_2.PLAYER_INPUT, wrapper -> {
            if (!wrapper.user().has(ClientVehicleStorage.class)) {
                wrapper.cancel();
                return;
            }
            else {
                final byte flags = wrapper.read((Type<Byte>)Types.BYTE);
                final boolean left = (flags & 0x4) != 0x0;
                final boolean right = (flags & 0x8) != 0x0;
                wrapper.write(Types.FLOAT, left ? 0.98f : (right ? -0.98f : 0.0f));
                final boolean forward = (flags & 0x1) != 0x0;
                final boolean backward = (flags & 0x2) != 0x0;
                wrapper.write(Types.FLOAT, forward ? 0.98f : (backward ? -0.98f : 0.0f));
                byte updatedFlags = 0;
                if ((flags & 0x10) != 0x0) {
                    updatedFlags |= 0x1;
                }
                if ((flags & 0x20) != 0x0) {
                    updatedFlags |= 0x2;
                }
                wrapper.write(Types.BYTE, updatedFlags);
                return;
            }
        });
        ((Protocol<ClientboundPackets1_21, ClientboundPackets1_21_2, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.TELEPORT_ENTITY, ClientboundPackets1_21_2.ENTITY_POSITION_SYNC, wrapper -> {
            final int entityId3 = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final double x2 = wrapper.passthrough((Type<Double>)Types.DOUBLE);
            final double y2 = wrapper.passthrough((Type<Double>)Types.DOUBLE);
            final double z2 = wrapper.passthrough((Type<Double>)Types.DOUBLE);
            wrapper.write(Types.DOUBLE, 0.0);
            wrapper.write(Types.DOUBLE, 0.0);
            wrapper.write(Types.DOUBLE, 0.0);
            final float yaw2 = wrapper.read((Type<Byte>)Types.BYTE) * 360.0f / 256.0f;
            final float pitch2 = wrapper.read((Type<Byte>)Types.BYTE) * 360.0f / 256.0f;
            wrapper.write(Types.FLOAT, yaw2);
            wrapper.write(Types.FLOAT, pitch2);
            final EntityTracker1_21_2 tracker3 = this.tracker(wrapper.user());
            final EntityTracker1_21_2.BoatEntity trackedEntity = tracker3.trackedBoatEntity(entityId3);
            if (trackedEntity == null) {
                return;
            }
            else {
                trackedEntity.setPosition(x2, y2, z2);
                trackedEntity.setRotation(yaw2, pitch2);
                return;
            }
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.MOVE_ENTITY_POS, wrapper -> this.storeEntityPositionRotation(wrapper, true, false));
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.MOVE_ENTITY_POS_ROT, wrapper -> this.storeEntityPositionRotation(wrapper, true, true));
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21.MOVE_ENTITY_ROT, wrapper -> this.storeEntityPositionRotation(wrapper, false, true));
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this.protocol).registerServerbound(ServerboundPackets1_21_2.MOVE_PLAYER_POS, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            this.handleOnGround(wrapper);
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this.protocol).registerServerbound(ServerboundPackets1_21_2.MOVE_PLAYER_POS_ROT, wrapper -> {
            final double x3 = wrapper.passthrough((Type<Double>)Types.DOUBLE);
            final double y3 = wrapper.passthrough((Type<Double>)Types.DOUBLE);
            final double z3 = wrapper.passthrough((Type<Double>)Types.DOUBLE);
            final float yaw3 = wrapper.passthrough((Type<Float>)Types.FLOAT);
            final float pitch3 = wrapper.passthrough((Type<Float>)Types.FLOAT);
            this.handleOnGround(wrapper);
            final PlayerPositionStorage playerPositionStorage = wrapper.user().get(PlayerPositionStorage.class);
            if (playerPositionStorage != null && playerPositionStorage.checkCaptureNextPlayerPositionPacket()) {
                final boolean onGround = wrapper.get((Type<Boolean>)Types.BOOLEAN, 0);
                playerPositionStorage.setPlayerPosition(new PlayerPositionStorage.PlayerPosition(x3, y3, z3, yaw3, pitch3, onGround));
                wrapper.cancel();
            }
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this.protocol).registerServerbound(ServerboundPackets1_21_2.MOVE_PLAYER_ROT, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            this.handleOnGround(wrapper);
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this.protocol).registerServerbound(ServerboundPackets1_21_2.MOVE_PLAYER_STATUS_ONLY, wrapper -> {
            final GroundFlagTracker tracker4 = wrapper.user().get(GroundFlagTracker.class);
            final boolean prevOnGround = tracker4.onGround();
            final boolean prevHorizontalCollision = tracker4.horizontalCollision();
            this.handleOnGround(wrapper);
            if (prevOnGround == tracker4.onGround() && prevHorizontalCollision != tracker4.horizontalCollision()) {
                wrapper.cancel();
            }
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this.protocol).registerServerbound(ServerboundPackets1_21_2.ACCEPT_TELEPORTATION, wrapper -> {
            final PlayerPositionStorage playerPositionStorage2 = wrapper.user().get(PlayerPositionStorage.class);
            if (playerPositionStorage2 != null && playerPositionStorage2.checkHasPlayerPosition()) {
                wrapper.sendToServer(Protocol1_21To1_21_2.class);
                wrapper.cancel();
                playerPositionStorage2.sendMovePlayerPosRot(wrapper.user());
            }
        });
    }
    
    private RegistryDataRewriter registryDataRewriter() {
        final CompoundTag enderpearlData = new CompoundTag();
        enderpearlData.putString("scaling", "when_caused_by_living_non_player");
        enderpearlData.putString("message_id", "fall");
        enderpearlData.putFloat("exhaustion", 0.0f);
        final CompoundTag maceSmashData = new CompoundTag();
        maceSmashData.putString("scaling", "when_caused_by_living_non_player");
        maceSmashData.putString("message_id", "mace_smash");
        maceSmashData.putFloat("exhaustion", 0.1f);
        final RegistryDataRewriter registryDataRewriter = new RegistryDataRewriter(this.protocol);
        registryDataRewriter.addEntries("damage_type", new RegistryEntry("minecraft:ender_pearl", enderpearlData), new RegistryEntry("minecraft:mace_smash", maceSmashData));
        registryDataRewriter.addEnchantmentEffectRewriter("damage_item", tag -> tag.putString("type", "change_item_damage"));
        return registryDataRewriter;
    }
    
    private void handleOnGround(final PacketWrapper wrapper) {
        final GroundFlagTracker tracker = wrapper.user().get(GroundFlagTracker.class);
        final short data = wrapper.read((Type<Short>)Types.UNSIGNED_BYTE);
        wrapper.write(Types.BOOLEAN, tracker.setOnGround((data & 0x1) != 0x0));
        tracker.setHorizontalCollision((data & 0x2) != 0x0);
    }
    
    private void storeEntityPositionRotation(final PacketWrapper wrapper, final boolean position, final boolean rotation) {
        final int entityId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
        final EntityTracker1_21_2 tracker = this.tracker(wrapper.user());
        final EntityTracker1_21_2.BoatEntity trackedEntity = tracker.trackedBoatEntity(entityId);
        if (trackedEntity == null) {
            return;
        }
        if (position) {
            final double x = wrapper.passthrough((Type<Short>)Types.SHORT) / 4096.0;
            final double y = wrapper.passthrough((Type<Short>)Types.SHORT) / 4096.0;
            final double z = wrapper.passthrough((Type<Short>)Types.SHORT) / 4096.0;
            trackedEntity.setPosition(trackedEntity.x() + x, trackedEntity.y() + y, trackedEntity.z() + z);
        }
        if (rotation) {
            final float yaw = wrapper.passthrough((Type<Byte>)Types.BYTE) * 360.0f / 256.0f;
            final float pitch = wrapper.passthrough((Type<Byte>)Types.BYTE) * 360.0f / 256.0f;
            trackedEntity.setRotation(yaw, pitch);
        }
    }
    
    @Override
    protected void registerRewrites() {
        final EntityDataFilter.Builder filter = this.filter();
        final EntityDataTypes1_21_2 entity_DATA_TYPES = Types1_21_2.ENTITY_DATA_TYPES;
        Objects.requireNonNull(entity_DATA_TYPES);
        filter.mapDataType(entity_DATA_TYPES::byId);
        this.registerEntityDataTypeHandler(Types1_21_2.ENTITY_DATA_TYPES.itemType, Types1_21_2.ENTITY_DATA_TYPES.blockStateType, Types1_21_2.ENTITY_DATA_TYPES.optionalBlockStateType, Types1_21_2.ENTITY_DATA_TYPES.particleType, Types1_21_2.ENTITY_DATA_TYPES.particlesType, Types1_21_2.ENTITY_DATA_TYPES.componentType, Types1_21_2.ENTITY_DATA_TYPES.optionalComponentType);
        this.registerBlockStateHandler(EntityTypes1_21_2.ABSTRACT_MINECART, 11);
        this.filter().type(EntityTypes1_21_2.ABSTRACT_BOAT).handler((event, data) -> {
            final int dataIndex = event.index();
            if (dataIndex > 11) {
                event.setIndex(dataIndex - 1);
                return;
            }
            else if (dataIndex != 11) {
                return;
            }
            else {
                event.cancel();
                final EntityTracker1_21_2 tracker = this.tracker(event.user());
                final EntityTracker1_21_2.BoatEntity entity = tracker.trackedBoatEntity(event.entityId());
                if (entity == null) {
                    return;
                }
                else {
                    final boolean isBundling = event.user().get(BundleStateTracker.class).isBundling();
                    if (!isBundling) {
                        final PacketWrapper bundleStart = PacketWrapper.create(ClientboundPackets1_21_2.BUNDLE_DELIMITER, event.user());
                        bundleStart.send(Protocol1_21To1_21_2.class);
                    }
                    final PacketWrapper removeEntityPacket = PacketWrapper.create(ClientboundPackets1_21_2.REMOVE_ENTITIES, event.user());
                    removeEntityPacket.write(Types.VAR_INT_ARRAY_PRIMITIVE, new int[] { event.entityId() });
                    removeEntityPacket.send(Protocol1_21To1_21_2.class);
                    final int boatType = (int)data.getValue();
                    EntityType entityType;
                    if (tracker.entityType(event.entityId()).isOrHasParent(EntityTypes1_21_2.ABSTRACT_CHEST_BOAT)) {
                        entityType = this.entityTypeFromChestBoatType(boatType);
                    }
                    else {
                        entityType = this.entityTypeFromBoatType(boatType);
                    }
                    final PacketWrapper spawnEntityPacket = PacketWrapper.create(ClientboundPackets1_21_2.ADD_ENTITY, event.user());
                    spawnEntityPacket.write(Types.VAR_INT, event.entityId());
                    spawnEntityPacket.write(Types.UUID, entity.uuid());
                    spawnEntityPacket.write(Types.VAR_INT, entityType.getId());
                    spawnEntityPacket.write(Types.DOUBLE, entity.x());
                    spawnEntityPacket.write(Types.DOUBLE, entity.y());
                    spawnEntityPacket.write(Types.DOUBLE, entity.z());
                    spawnEntityPacket.write(Types.BYTE, (byte)Math.floor(entity.pitch() * 256.0f / 360.0f));
                    spawnEntityPacket.write(Types.BYTE, (byte)Math.floor(entity.yaw() * 256.0f / 360.0f));
                    spawnEntityPacket.write(Types.BYTE, (Byte)0);
                    spawnEntityPacket.write(Types.VAR_INT, entity.data());
                    spawnEntityPacket.write(Types.SHORT, (Short)0);
                    spawnEntityPacket.write(Types.SHORT, (Short)0);
                    spawnEntityPacket.write(Types.SHORT, (Short)0);
                    spawnEntityPacket.send(Protocol1_21To1_21_2.class);
                    tracker.updateBoatType(event.entityId(), entityType);
                    final PacketWrapper setEntityDataPacket = PacketWrapper.create(ClientboundPackets1_21_2.SET_ENTITY_DATA, event.user());
                    setEntityDataPacket.write(Types.VAR_INT, event.entityId());
                    setEntityDataPacket.write(Types1_21_2.ENTITY_DATA_LIST, entity.entityData());
                    setEntityDataPacket.send(Protocol1_21To1_21_2.class);
                    if (entity.passengers() != null) {
                        final PacketWrapper setPassengersPacket = PacketWrapper.create(ClientboundPackets1_21_2.SET_PASSENGERS, event.user());
                        setPassengersPacket.write(Types.VAR_INT, event.entityId());
                        setPassengersPacket.write(Types.VAR_INT_ARRAY_PRIMITIVE, entity.passengers());
                        setPassengersPacket.send(Protocol1_21To1_21_2.class);
                    }
                    if (!isBundling) {
                        final PacketWrapper bundleEnd = PacketWrapper.create(ClientboundPackets1_21_2.BUNDLE_DELIMITER, event.user());
                        bundleEnd.send(Protocol1_21To1_21_2.class);
                    }
                    return;
                }
            }
        });
        this.filter().type(EntityTypes1_21_2.SALMON).addIndex(17);
        this.filter().type(EntityTypes1_21_2.AGEABLE_WATER_CREATURE).addIndex(16);
        this.filter().type(EntityTypes1_21_2.ABSTRACT_ARROW).addIndex(10);
    }
    
    @Override
    public void handleEntityData(final int entityId, final List<EntityData> dataList, final UserConnection connection) {
        super.handleEntityData(entityId, dataList, connection);
        final EntityTracker1_21_2 tracker = this.tracker(connection);
        final EntityType entityType = tracker.entityType(entityId);
        if (entityType == null || !entityType.isOrHasParent(EntityTypes1_21_2.ABSTRACT_BOAT)) {
            return;
        }
        final List<EntityData> entityData = tracker.trackedBoatEntity(entityId).entityData();
        entityData.removeIf(first -> dataList.stream().anyMatch(second -> first.id() == second.id()));
        for (final EntityData data : dataList) {
            final Object value = data.value();
            if (value instanceof final Item item) {
                entityData.add(new EntityData(data.id(), data.dataType(), item.copy()));
            }
            else {
                entityData.add(new EntityData(data.id(), data.dataType(), value));
            }
        }
    }
    
    private EntityType entityTypeFromBoatType(final int boatType) {
        if (boatType == 0) {
            return EntityTypes1_21_2.OAK_BOAT;
        }
        if (boatType == 1) {
            return EntityTypes1_21_2.SPRUCE_BOAT;
        }
        if (boatType == 2) {
            return EntityTypes1_21_2.BIRCH_BOAT;
        }
        if (boatType == 3) {
            return EntityTypes1_21_2.JUNGLE_BOAT;
        }
        if (boatType == 4) {
            return EntityTypes1_21_2.ACACIA_BOAT;
        }
        if (boatType == 5) {
            return EntityTypes1_21_2.CHERRY_BOAT;
        }
        if (boatType == 6) {
            return EntityTypes1_21_2.DARK_OAK_BOAT;
        }
        if (boatType == 7) {
            return EntityTypes1_21_2.MANGROVE_BOAT;
        }
        if (boatType == 8) {
            return EntityTypes1_21_2.BAMBOO_RAFT;
        }
        return EntityTypes1_21_2.OAK_BOAT;
    }
    
    private EntityType entityTypeFromChestBoatType(final int chestBoatType) {
        if (chestBoatType == 0) {
            return EntityTypes1_21_2.OAK_CHEST_BOAT;
        }
        if (chestBoatType == 1) {
            return EntityTypes1_21_2.SPRUCE_CHEST_BOAT;
        }
        if (chestBoatType == 2) {
            return EntityTypes1_21_2.BIRCH_CHEST_BOAT;
        }
        if (chestBoatType == 3) {
            return EntityTypes1_21_2.JUNGLE_CHEST_BOAT;
        }
        if (chestBoatType == 4) {
            return EntityTypes1_21_2.ACACIA_CHEST_BOAT;
        }
        if (chestBoatType == 5) {
            return EntityTypes1_21_2.CHERRY_CHEST_BOAT;
        }
        if (chestBoatType == 6) {
            return EntityTypes1_21_2.DARK_OAK_CHEST_BOAT;
        }
        if (chestBoatType == 7) {
            return EntityTypes1_21_2.MANGROVE_CHEST_BOAT;
        }
        if (chestBoatType == 8) {
            return EntityTypes1_21_2.BAMBOO_CHEST_RAFT;
        }
        return EntityTypes1_21_2.OAK_CHEST_BOAT;
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_21_2.getTypeFromId(type);
    }
    
    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
    }
    
    static {
        GOAT_HORN_INSTRUMENTS = new String[] { "ponder_goat_horn", "sing_goat_horn", "seek_goat_horn", "feel_goat_horn", "admire_goat_horn", "call_goat_horn", "yearn_goat_horn", "dream_goat_horn" };
    }
}
