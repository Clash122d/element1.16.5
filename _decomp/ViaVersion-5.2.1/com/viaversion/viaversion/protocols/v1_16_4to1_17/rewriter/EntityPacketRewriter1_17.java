// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_16_4to1_17.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_14;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataFilter;
import java.util.Objects;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import java.util.Iterator;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.util.TagUtil;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ClientboundPackets1_17;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.version.Types1_17;
import com.viaversion.viaversion.api.type.types.version.Types1_16;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_17;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.Protocol1_16_4To1_17;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.packet.ClientboundPackets1_16_2;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public final class EntityPacketRewriter1_17 extends EntityRewriter<ClientboundPackets1_16_2, Protocol1_16_4To1_17>
{
    public EntityPacketRewriter1_17(final Protocol1_16_4To1_17 protocol) {
        super(protocol);
    }
    
    public void registerPackets() {
        ((EntityRewriter<ClientboundPackets1_16_2, T>)this).registerTrackerWithData(ClientboundPackets1_16_2.ADD_ENTITY, EntityTypes1_17.FALLING_BLOCK);
        ((EntityRewriter<ClientboundPackets1_16_2, T>)this).registerTracker(ClientboundPackets1_16_2.ADD_MOB);
        ((EntityRewriter<ClientboundPackets1_16_2, T>)this).registerTracker(ClientboundPackets1_16_2.ADD_PLAYER, EntityTypes1_17.PLAYER);
        ((EntityRewriter<ClientboundPackets1_16_2, T>)this).registerSetEntityData(ClientboundPackets1_16_2.SET_ENTITY_DATA, Types1_16.ENTITY_DATA_LIST, Types1_17.ENTITY_DATA_LIST);
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)this.protocol).appendClientbound(ClientboundPackets1_16_2.ADD_ENTITY, wrapper -> {
            final int entityType = wrapper.get((Type<Integer>)Types.VAR_INT, 1);
            if (entityType != EntityTypes1_17.ITEM_FRAME.getId()) {
                return;
            }
            else {
                final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                final byte pitch = wrapper.get((Type<Byte>)Types.BYTE, 0);
                final byte yaw = wrapper.get((Type<Byte>)Types.BYTE, 1);
                final PacketWrapper setDirection = PacketWrapper.create(ClientboundPackets1_17.MOVE_ENTITY_ROT, wrapper.user());
                setDirection.write(Types.VAR_INT, entityId);
                setDirection.write(Types.BYTE, yaw);
                setDirection.write(Types.BYTE, pitch);
                setDirection.write(Types.BOOLEAN, false);
                wrapper.send(Protocol1_16_4To1_17.class);
                wrapper.cancel();
                setDirection.send(Protocol1_16_4To1_17.class);
                return;
            }
        });
        ((Protocol<ClientboundPackets1_16_2, ClientboundPackets1_17, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_16_2.REMOVE_ENTITIES, null, wrapper -> {
            final int[] entityIds = wrapper.read(Types.VAR_INT_ARRAY_PRIMITIVE);
            wrapper.cancel();
            final EntityTracker entityTracker = wrapper.user().getEntityTracker(Protocol1_16_4To1_17.class);
            final int[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final int entityId2 = array[i];
                entityTracker.removeEntity(entityId2);
                final PacketWrapper newPacket = wrapper.create(ClientboundPackets1_17.REMOVE_ENTITY);
                newPacket.write(Types.VAR_INT, entityId2);
                newPacket.send(Protocol1_16_4To1_17.class);
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_16_2.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map(Types.STRING_ARRAY);
                this.map(Types.NAMED_COMPOUND_TAG);
                this.map(Types.NAMED_COMPOUND_TAG);
                this.handler(wrapper -> {
                    final CompoundTag registry = wrapper.get(Types.NAMED_COMPOUND_TAG, 0);
                    final ListTag<CompoundTag> dimensions = TagUtil.getRegistryEntries(registry, "dimension_type");
                    dimensions.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final CompoundTag dimension = iterator.next();
                        final CompoundTag dimensionCompound = dimension.getCompoundTag("element");
                        EntityPacketRewriter1_17.addNewDimensionData(dimensionCompound);
                    }
                    final CompoundTag currentDimensionTag = wrapper.get(Types.NAMED_COMPOUND_TAG, 1);
                    EntityPacketRewriter1_17.addNewDimensionData(currentDimensionTag);
                    return;
                });
                this.handler(EntityPacketRewriter1_17.this.playerTrackerHandler());
            }
        });
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_16_2.RESPAWN, wrapper -> {
            final CompoundTag dimensionData = wrapper.passthrough(Types.NAMED_COMPOUND_TAG);
            addNewDimensionData(dimensionData);
            this.tracker(wrapper.user()).clearEntities();
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_16_2.UPDATE_ATTRIBUTES, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> wrapper.write((Type<Object>)Types.VAR_INT, wrapper.read((Type<T>)Types.INT)));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_16_2.PLAYER_POSITION, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.VAR_INT);
                this.create(Types.BOOLEAN, false);
            }
        });
        ((Protocol<ClientboundPackets1_16_2, ClientboundPackets1_17, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_16_2.PLAYER_COMBAT, null, wrapper -> {
            final int type = wrapper.read((Type<Integer>)Types.VAR_INT);
            final ClientboundPacketType packetType = switch (type) {
                case 0 -> ClientboundPackets1_17.PLAYER_COMBAT_ENTER;
                case 1 -> ClientboundPackets1_17.PLAYER_COMBAT_END;
                case 2 -> ClientboundPackets1_17.PLAYER_COMBAT_KILL;
                default -> throw new IllegalArgumentException("Invalid combat type received: " + type);
            };
            wrapper.setPacketType(packetType);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)this.protocol).cancelClientbound(ClientboundPackets1_16_2.MOVE_ENTITY);
    }
    
    @Override
    protected void registerRewrites() {
        final EntityDataFilter.Builder filter = this.filter();
        final EntityDataTypes1_14 entity_DATA_TYPES = Types1_17.ENTITY_DATA_TYPES;
        Objects.requireNonNull(entity_DATA_TYPES);
        filter.mapDataType(entity_DATA_TYPES::byId);
        this.filter().dataType(Types1_17.ENTITY_DATA_TYPES.poseType).handler((event, data) -> {
            final int pose = data.value();
            if (pose > 5) {
                data.setValue(pose + 1);
            }
            return;
        });
        this.registerEntityDataTypeHandler(Types1_17.ENTITY_DATA_TYPES.itemType, Types1_17.ENTITY_DATA_TYPES.optionalBlockStateType, Types1_17.ENTITY_DATA_TYPES.particleType);
        this.filter().type(EntityTypes1_17.ENTITY).addIndex(7);
        this.registerBlockStateHandler(EntityTypes1_17.ABSTRACT_MINECART, 11);
        this.filter().type(EntityTypes1_17.SHULKER).removeIndex(17);
    }
    
    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_17.getTypeFromId(type);
    }
    
    private static void addNewDimensionData(final CompoundTag tag) {
        tag.put("min_y", new IntTag(0));
        tag.put("height", new IntTag(256));
    }
}
