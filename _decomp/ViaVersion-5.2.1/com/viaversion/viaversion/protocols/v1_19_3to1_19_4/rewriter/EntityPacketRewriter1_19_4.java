// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_19_3to1_19_4.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.api.type.types.version.Types1_19_4;
import com.viaversion.viaversion.api.type.types.version.Types1_19_3;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_19_4;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.packet.ClientboundPackets1_19_4;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.storage.PlayerVehicleTracker;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.nbt.tag.StringTag;
import java.util.Iterator;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.viaversion.util.TagUtil;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.Protocol1_19_3To1_19_4;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.packet.ClientboundPackets1_19_3;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public final class EntityPacketRewriter1_19_4 extends EntityRewriter<ClientboundPackets1_19_3, Protocol1_19_3To1_19_4>
{
    public EntityPacketRewriter1_19_4(final Protocol1_19_3To1_19_4 protocol) {
        super(protocol);
    }
    
    public void registerPackets() {
        ((AbstractProtocol<ClientboundPackets1_19_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_3.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map(Types.STRING_ARRAY);
                this.map(Types.NAMED_COMPOUND_TAG);
                this.map(Types.STRING);
                this.map(Types.STRING);
                this.handler(EntityPacketRewriter1_19_4.this.dimensionDataHandler());
                this.handler(EntityPacketRewriter1_19_4.this.biomeSizeTracker());
                this.handler(EntityPacketRewriter1_19_4.this.worldDataTrackerHandlerByKey());
                this.handler(EntityPacketRewriter1_19_4.this.playerTrackerHandler());
                this.handler(wrapper -> {
                    final CompoundTag registry = wrapper.get(Types.NAMED_COMPOUND_TAG, 0);
                    final CompoundTag damageTypeRegistry = ((Protocol1_19_3To1_19_4)EntityPacketRewriter1_19_4.this.protocol).getMappingData().damageTypesRegistry();
                    registry.put("minecraft:damage_type", damageTypeRegistry);
                    final ListTag<CompoundTag> biomes = TagUtil.getRegistryEntries(registry, "worldgen/biome");
                    biomes.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final CompoundTag biomeTag = iterator.next();
                        final CompoundTag biomeData = biomeTag.getCompoundTag("element");
                        final StringTag precipitation = biomeData.getStringTag("precipitation");
                        final byte precipitationByte = (byte)(precipitation.getValue().equals("none") ? 0 : 1);
                        biomeData.put("has_precipitation", new ByteTag(precipitationByte));
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_19_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_3.PLAYER_POSITION, new PacketHandlers() {
            @Override
            protected void register() {
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    if (wrapper.read((Type<Boolean>)Types.BOOLEAN)) {
                        final PlayerVehicleTracker playerVehicleTracker = wrapper.user().get(PlayerVehicleTracker.class);
                        if (playerVehicleTracker.getVehicleId() != -1) {
                            final PacketWrapper bundleStart = wrapper.create(ClientboundPackets1_19_4.BUNDLE_DELIMITER);
                            bundleStart.send(Protocol1_19_3To1_19_4.class);
                            final PacketWrapper setPassengers = wrapper.create(ClientboundPackets1_19_4.SET_PASSENGERS);
                            setPassengers.write(Types.VAR_INT, playerVehicleTracker.getVehicleId());
                            setPassengers.write(Types.VAR_INT_ARRAY_PRIMITIVE, new int[0]);
                            setPassengers.send(Protocol1_19_3To1_19_4.class);
                            wrapper.send(Protocol1_19_3To1_19_4.class);
                            wrapper.cancel();
                            final PacketWrapper bundleEnd = wrapper.create(ClientboundPackets1_19_4.BUNDLE_DELIMITER);
                            bundleEnd.send(Protocol1_19_3To1_19_4.class);
                            playerVehicleTracker.setVehicleId(-1);
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_19_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_3.SET_PASSENGERS, new PacketHandlers() {
            @Override
            protected void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.VAR_INT_ARRAY_PRIMITIVE);
                this.handler(wrapper -> {
                    final PlayerVehicleTracker playerVehicleTracker = wrapper.user().get(PlayerVehicleTracker.class);
                    final int clientEntityId = wrapper.user().getEntityTracker(Protocol1_19_3To1_19_4.class).clientEntityId();
                    final int vehicleId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (playerVehicleTracker.getVehicleId() == vehicleId) {
                        playerVehicleTracker.setVehicleId(-1);
                    }
                    final int[] array;
                    final int[] passengerIds = array = wrapper.get(Types.VAR_INT_ARRAY_PRIMITIVE, 0);
                    final int length = array.length;
                    int i = 0;
                    while (i < length) {
                        final int passengerId = array[i];
                        if (passengerId == clientEntityId) {
                            playerVehicleTracker.setVehicleId(vehicleId);
                            break;
                        }
                        else {
                            ++i;
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_19_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_3.TELEPORT_ENTITY, new PacketHandlers() {
            @Override
            protected void register() {
                this.handler(wrapper -> {
                    final int entityId = wrapper.read((Type<Integer>)Types.VAR_INT);
                    final int clientEntityId = wrapper.user().getEntityTracker(Protocol1_19_3To1_19_4.class).clientEntityId();
                    if (entityId != clientEntityId) {
                        wrapper.write(Types.VAR_INT, entityId);
                    }
                    else {
                        wrapper.setPacketType(ClientboundPackets1_19_4.PLAYER_POSITION);
                        wrapper.passthrough((Type<Object>)Types.DOUBLE);
                        wrapper.passthrough((Type<Object>)Types.DOUBLE);
                        wrapper.passthrough((Type<Object>)Types.DOUBLE);
                        wrapper.write(Types.FLOAT, wrapper.read((Type<Byte>)Types.BYTE) * 360.0f / 256.0f);
                        wrapper.write(Types.FLOAT, wrapper.read((Type<Byte>)Types.BYTE) * 360.0f / 256.0f);
                        wrapper.read((Type<Object>)Types.BOOLEAN);
                        wrapper.write(Types.BYTE, (Byte)0);
                        wrapper.write(Types.VAR_INT, -1);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_19_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_3.ANIMATE, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final short action = wrapper.read((Type<Short>)Types.UNSIGNED_BYTE);
                    if (action != 1) {
                        wrapper.write(Types.UNSIGNED_BYTE, action);
                    }
                    else {
                        wrapper.setPacketType(ClientboundPackets1_19_4.HURT_ANIMATION);
                        wrapper.write(Types.FLOAT, 0.0f);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_19_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_3.RESPAWN, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map(Types.STRING);
                this.handler(EntityPacketRewriter1_19_4.this.worldDataTrackerHandlerByKey());
                this.handler(wrapper -> wrapper.user().put(new PlayerVehicleTracker()));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_19_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_3.ENTITY_EVENT, wrapper -> {
            final int entityId = wrapper.read((Type<Integer>)Types.INT);
            final byte event = wrapper.read((Type<Byte>)Types.BYTE);
            final int damageType = this.damageTypeFromEntityEvent(event);
            if (damageType != -1) {
                wrapper.setPacketType(ClientboundPackets1_19_4.DAMAGE_EVENT);
                wrapper.write(Types.VAR_INT, entityId);
                wrapper.write(Types.VAR_INT, damageType);
                wrapper.write(Types.VAR_INT, 0);
                wrapper.write(Types.VAR_INT, 0);
                wrapper.write(Types.BOOLEAN, false);
                return;
            }
            else {
                wrapper.write(Types.INT, entityId);
                wrapper.write(Types.BYTE, event);
                return;
            }
        });
        ((EntityRewriter<ClientboundPackets1_19_3, T>)this).registerTrackerWithData1_19(ClientboundPackets1_19_3.ADD_ENTITY, EntityTypes1_19_4.FALLING_BLOCK);
        ((EntityRewriter<ClientboundPackets1_19_3, T>)this).registerRemoveEntities(ClientboundPackets1_19_3.REMOVE_ENTITIES);
        ((EntityRewriter<ClientboundPackets1_19_3, T>)this).registerSetEntityData(ClientboundPackets1_19_3.SET_ENTITY_DATA, Types1_19_3.ENTITY_DATA_LIST, Types1_19_4.ENTITY_DATA_LIST);
    }
    
    private int damageTypeFromEntityEvent(final byte entityEvent) {
        return switch (entityEvent) {
            case 33 -> 36;
            case 36 -> 5;
            case 37 -> 27;
            case 57 -> 15;
            case 2,  44 -> 16;
            default -> -1;
        };
    }
    
    @Override
    protected void registerRewrites() {
        this.filter().mapDataType(typeId -> Types1_19_4.ENTITY_DATA_TYPES.byId((typeId >= 14) ? (typeId + 1) : typeId));
        this.registerEntityDataTypeHandler(Types1_19_4.ENTITY_DATA_TYPES.itemType, Types1_19_4.ENTITY_DATA_TYPES.blockStateType, Types1_19_4.ENTITY_DATA_TYPES.optionalBlockStateType, Types1_19_4.ENTITY_DATA_TYPES.particleType, null);
        this.registerBlockStateHandler(EntityTypes1_19_4.ABSTRACT_MINECART, 11);
        this.filter().type(EntityTypes1_19_4.BOAT).index(11).handler((event, data) -> {
            final int boatType = data.value();
            if (boatType > 4) {
                data.setValue(boatType + 1);
            }
            return;
        });
        this.filter().type(EntityTypes1_19_4.ABSTRACT_HORSE).removeIndex(18);
    }
    
    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_19_4.getTypeFromId(type);
    }
}
