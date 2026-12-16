// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_8to1_9.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.types.version.Types1_8;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import java.util.List;
import com.viaversion.viaversion.api.type.types.version.Types1_9;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_9;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import java.util.ArrayList;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_9;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_8;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_9;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.EntityTracker1_9;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_8;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;
import com.viaversion.viaversion.api.protocol.remapper.ValueTransformer;

public class SpawnPacketRewriter1_9
{
    public static final ValueTransformer<Integer, Double> toNewDouble;
    
    public static void register(final Protocol1_8To1_9 protocol) {
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.ADD_ENTITY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int entityID = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    wrapper.write(Types.UUID, tracker.getEntityUUID(entityID));
                    return;
                });
                this.map((Type<Object>)Types.BYTE);
                this.handler(wrapper -> {
                    final int entityID2 = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final int typeID = wrapper.get((Type<Byte>)Types.BYTE, 0);
                    final EntityTracker1_9 tracker2 = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    final EntityType entityType = EntityTypes1_9.getTypeFromId(typeID, true);
                    if (entityType != null) {
                        tracker2.addEntity(entityID2, entityType);
                    }
                    return;
                });
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final int data = wrapper.get((Type<Integer>)Types.INT, 0);
                    short vX = 0;
                    short vY = 0;
                    short vZ = 0;
                    if (data > 0) {
                        vX = wrapper.read((Type<Short>)Types.SHORT);
                        vY = wrapper.read((Type<Short>)Types.SHORT);
                        vZ = wrapper.read((Type<Short>)Types.SHORT);
                    }
                    wrapper.write(Types.SHORT, vX);
                    wrapper.write(Types.SHORT, vY);
                    wrapper.write(Types.SHORT, vZ);
                    return;
                });
                this.handler(wrapper -> {
                    final Object val$protocol = protocol;
                    final int entityID3 = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final int data2 = wrapper.get((Type<Integer>)Types.INT, 0);
                    final int typeID2 = wrapper.get((Type<Byte>)Types.BYTE, 0);
                    if (EntityTypes1_8.getTypeFromId(typeID2, true) == EntityTypes1_8.EntityType.POTION) {
                        final PacketWrapper entityDataPacket = wrapper.create(ClientboundPackets1_9.SET_ENTITY_DATA, wrapper1 -> {
                            wrapper1.write(Types.VAR_INT, entityID);
                            final ArrayList<EntityData> entityData = new ArrayList<EntityData>();
                            final Item item = new DataItem(373, (byte)1, (short)data, null);
                            protocol.getItemRewriter().handleItemToClient(wrapper.user(), item);
                            final EntityData potion = new EntityData(5, EntityDataTypes1_9.ITEM, item);
                            entityData.add(potion);
                            wrapper1.write(Types1_9.ENTITY_DATA_LIST, entityData);
                            return;
                        });
                        wrapper.send(Protocol1_8To1_9.class);
                        entityDataPacket.send(Protocol1_8To1_9.class);
                        wrapper.cancel();
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.ADD_EXPERIENCE_ORB, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int entityID = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    tracker.addEntity(entityID, EntityTypes1_9.EntityType.EXPERIENCE_ORB);
                    return;
                });
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map((Type<Object>)Types.SHORT);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.ADD_GLOBAL_ENTITY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BYTE);
                this.handler(wrapper -> {
                    final int entityID = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    tracker.addEntity(entityID, EntityTypes1_9.EntityType.LIGHTNING_BOLT);
                    return;
                });
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.ADD_MOB, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int entityID = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    wrapper.write(Types.UUID, tracker.getEntityUUID(entityID));
                    return;
                });
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.handler(wrapper -> {
                    final int entityID2 = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final int typeID = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                    final EntityTracker1_9 tracker2 = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    final EntityType entityType = EntityTypes1_9.getTypeFromId(typeID, false);
                    if (entityType != null) {
                        tracker2.addEntity(entityID2, entityType);
                    }
                    return;
                });
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.map(Types1_8.ENTITY_DATA_LIST, Types1_9.ENTITY_DATA_LIST);
                this.handler(wrapper -> {
                    final Object val$protocol = protocol;
                    final List<EntityData> entityDataList = wrapper.get(Types1_9.ENTITY_DATA_LIST, 0);
                    final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker3 = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    if (tracker3.hasEntity(entityId)) {
                        protocol.getEntityRewriter().handleEntityData(entityId, entityDataList, wrapper.user());
                    }
                    else {
                        protocol.getLogger().warning("Unable to find entity for entity data, entity ID: " + entityId);
                        entityDataList.clear();
                    }
                    return;
                });
                this.handler(wrapper -> {
                    final List<EntityData> entityDataList2 = wrapper.get(Types1_9.ENTITY_DATA_LIST, 0);
                    final int entityID3 = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker4 = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    tracker4.handleEntityData(entityID3, entityDataList2);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.ADD_PAINTING, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int entityID = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    tracker.addEntity(entityID, EntityTypes1_9.EntityType.PAINTING);
                    return;
                });
                this.handler(wrapper -> {
                    final int entityID2 = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker2 = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    wrapper.write(Types.UUID, tracker2.getEntityUUID(entityID2));
                    return;
                });
                this.map(Types.STRING);
                this.map(Types.BLOCK_POSITION1_8);
                this.map((Type<Object>)Types.BYTE);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.ADD_PLAYER, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.handler(wrapper -> {
                    final int entityID = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    tracker.addEntity(entityID, EntityTypes1_9.EntityType.PLAYER);
                    return;
                });
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.handler(wrapper -> {
                    final short item = wrapper.read((Type<Short>)Types.SHORT);
                    if (item != 0) {
                        final PacketWrapper packet = PacketWrapper.create(ClientboundPackets1_9.SET_EQUIPPED_ITEM, null, wrapper.user());
                        packet.write((Type<Object>)Types.VAR_INT, wrapper.get((Type<T>)Types.VAR_INT, 0));
                        packet.write(Types.VAR_INT, 0);
                        packet.write((Type<DataItem>)Types.ITEM1_8, new DataItem(item, (byte)1, (short)0, null));
                        packet.send(Protocol1_8To1_9.class);
                    }
                    return;
                });
                this.map(Types1_8.ENTITY_DATA_LIST, Types1_9.ENTITY_DATA_LIST);
                this.handler(wrapper -> {
                    final Object val$protocol = protocol;
                    final List<EntityData> entityDataList = wrapper.get(Types1_9.ENTITY_DATA_LIST, 0);
                    final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker2 = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    if (tracker2.hasEntity(entityId)) {
                        protocol.getEntityRewriter().handleEntityData(entityId, entityDataList, wrapper.user());
                    }
                    else {
                        protocol.getLogger().warning("Unable to find entity for entity data, entity ID: " + entityId);
                        entityDataList.clear();
                    }
                    return;
                });
                this.handler(wrapper -> {
                    final List<EntityData> entityDataList2 = wrapper.get(Types1_9.ENTITY_DATA_LIST, 0);
                    final int entityID2 = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker3 = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    tracker3.handleEntityData(entityID2, entityDataList2);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)protocol).registerClientbound(ClientboundPackets1_8.REMOVE_ENTITIES, new PacketHandlers() {
            public void register() {
                this.map(Types.VAR_INT_ARRAY_PRIMITIVE);
                this.handler(wrapper -> {
                    final int[] entities = wrapper.get(Types.VAR_INT_ARRAY_PRIMITIVE, 0);
                    final EntityTracker tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    final int[] array;
                    int i = 0;
                    for (int length = array.length; i < length; ++i) {
                        final int entity = array[i];
                        tracker.removeEntity(entity);
                    }
                });
            }
        });
    }
    
    static {
        toNewDouble = new ValueTransformer<Integer, Double>() {
            @Override
            public Double transform(final PacketWrapper wrapper, final Integer inputValue) {
                return inputValue / 32.0;
            }
        };
    }
}
