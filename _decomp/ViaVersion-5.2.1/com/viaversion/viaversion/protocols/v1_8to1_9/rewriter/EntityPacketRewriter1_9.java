// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_8to1_9.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.util.SerializerVersion;
import com.viaversion.viaversion.api.minecraft.EulerAngle;
import com.viaversion.viaversion.api.minecraft.Vector;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_9;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_8;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.protocols.v1_8to1_9.data.EntityDataIndex1_9;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import java.util.Iterator;
import java.util.Map;
import com.google.common.collect.ImmutableList;
import java.util.UUID;
import com.viaversion.viaversion.util.Triple;
import java.util.ArrayList;
import com.viaversion.viaversion.util.Pair;
import java.util.HashMap;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import java.util.List;
import com.viaversion.viaversion.api.type.types.version.Types1_9;
import com.viaversion.viaversion.api.type.types.version.Types1_8;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_9;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.EntityTracker1_9;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.protocol.remapper.ValueTransformer;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_8;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public class EntityPacketRewriter1_9 extends EntityRewriter<ClientboundPackets1_8, Protocol1_8To1_9>
{
    public static final ValueTransformer<Byte, Short> toNewShort;
    
    public EntityPacketRewriter1_9(final Protocol1_8To1_9 protocol) {
        super(protocol);
    }
    
    @Override
    protected void registerPackets() {
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.SET_ENTITY_LINK, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final short leashState = wrapper.read((Type<Short>)Types.UNSIGNED_BYTE);
                    final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    if (leashState == 0) {
                        final int passenger = wrapper.get((Type<Integer>)Types.INT, 0);
                        final int vehicle = wrapper.get((Type<Integer>)Types.INT, 1);
                        wrapper.cancel();
                        final PacketWrapper passengerPacket = wrapper.create(ClientboundPackets1_9.SET_PASSENGERS);
                        if (vehicle == -1) {
                            if (!tracker.getVehicleMap().containsKey(passenger)) {
                                return;
                            }
                            else {
                                passengerPacket.write(Types.VAR_INT, tracker.getVehicleMap().remove(passenger));
                                passengerPacket.write(Types.VAR_INT_ARRAY_PRIMITIVE, new int[0]);
                            }
                        }
                        else {
                            passengerPacket.write(Types.VAR_INT, vehicle);
                            passengerPacket.write(Types.VAR_INT_ARRAY_PRIMITIVE, new int[] { passenger });
                            tracker.getVehicleMap().put(passenger, vehicle);
                        }
                        passengerPacket.send(Protocol1_8To1_9.class);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.TELEPORT_ENTITY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map(Types.INT, SpawnPacketRewriter1_9.toNewDouble);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(wrapper -> {
                    final int entityID = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (Via.getConfig().isHologramPatch()) {
                        final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                        if (tracker.getKnownHolograms().contains(entityID)) {
                            final Double newValue = wrapper.get((Type<Double>)Types.DOUBLE, 1);
                            final Double newValue2 = newValue + Via.getConfig().getHologramYOffset();
                            wrapper.set(Types.DOUBLE, 1, newValue2);
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.MOVE_ENTITY_POS_ROT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.BYTE, EntityPacketRewriter1_9.toNewShort);
                this.map(Types.BYTE, EntityPacketRewriter1_9.toNewShort);
                this.map(Types.BYTE, EntityPacketRewriter1_9.toNewShort);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BOOLEAN);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.MOVE_ENTITY_POS, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.BYTE, EntityPacketRewriter1_9.toNewShort);
                this.map(Types.BYTE, EntityPacketRewriter1_9.toNewShort);
                this.map(Types.BYTE, EntityPacketRewriter1_9.toNewShort);
                this.map((Type<Object>)Types.BOOLEAN);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.SET_EQUIPPED_ITEM, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.SHORT, (ValueTransformer<Object, Object>)new ValueTransformer<Short, Integer>(Types.VAR_INT) {
                    @Override
                    public Integer transform(final PacketWrapper wrapper, final Short slot) {
                        final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                        final int receiverId = wrapper.user().getEntityTracker(Protocol1_8To1_9.class).clientEntityId();
                        if (slot < 0 || slot > 4 || (entityId == receiverId && slot > 3)) {
                            wrapper.cancel();
                            return 0;
                        }
                        if (entityId == receiverId) {
                            return slot + 2;
                        }
                        return (Integer)((slot > 0) ? (slot + 1) : slot);
                    }
                });
                this.map(Types.ITEM1_8);
                this.handler(wrapper -> {
                    final Item stack = wrapper.get(Types.ITEM1_8, 0);
                    ((Protocol1_8To1_9)EntityPacketRewriter1_9.this.protocol).getItemRewriter().handleItemToClient(wrapper.user(), stack);
                    return;
                });
                this.handler(wrapper -> {
                    final EntityTracker1_9 entityTracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    final int entityID = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final Item stack2 = wrapper.get(Types.ITEM1_8, 0);
                    if (stack2 != null && Protocol1_8To1_9.isSword(stack2.identifier())) {
                        entityTracker.getValidBlocking().add(entityID);
                    }
                    else {
                        entityTracker.getValidBlocking().remove(entityID);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.SET_ENTITY_DATA, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types1_8.ENTITY_DATA_LIST, Types1_9.ENTITY_DATA_LIST);
                this.handler(wrapper -> {
                    final List<EntityData> entityDataList = wrapper.get(Types1_9.ENTITY_DATA_LIST, 0);
                    final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    if (tracker.hasEntity(entityId)) {
                        EntityPacketRewriter1_9.this.handleEntityData(entityId, entityDataList, wrapper.user());
                    }
                    else {
                        wrapper.cancel();
                    }
                    return;
                });
                this.handler(wrapper -> {
                    final List<EntityData> entityDataList2 = wrapper.get(Types1_9.ENTITY_DATA_LIST, 0);
                    final int entityID = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityTracker1_9 tracker2 = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    tracker2.handleEntityData(entityID, entityDataList2);
                    return;
                });
                this.handler(wrapper -> {
                    final List<EntityData> entityDataList3 = wrapper.get(Types1_9.ENTITY_DATA_LIST, 0);
                    if (entityDataList3.isEmpty()) {
                        wrapper.cancel();
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.UPDATE_MOB_EFFECT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final boolean showParticles = wrapper.read((Type<Boolean>)Types.BOOLEAN);
                    final boolean newEffect = Via.getConfig().isNewEffectIndicator();
                    wrapper.write(Types.BYTE, (byte)(showParticles ? (newEffect ? 2 : 1) : 0));
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).cancelClientbound(ClientboundPackets1_8.UPDATE_ENTITY_NBT);
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.PLAYER_COMBAT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    if (wrapper.get((Type<Integer>)Types.VAR_INT, 0) == 2) {
                        wrapper.passthrough((Type<Object>)Types.VAR_INT);
                        wrapper.passthrough((Type<Object>)Types.INT);
                        Protocol1_8To1_9.STRING_TO_JSON.write(wrapper, wrapper.read(Types.STRING));
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.UPDATE_ATTRIBUTES, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final EntityTracker1_9 tracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    if (wrapper.get((Type<Integer>)Types.VAR_INT, 0) == tracker.getProvidedEntityId()) {
                        final int propertiesToRead = wrapper.read((Type<Integer>)Types.INT);
                        final HashMap<String, Pair> properties = new HashMap<String, Pair>(propertiesToRead);
                        for (int i = 0; i < propertiesToRead; ++i) {
                            final String key = wrapper.read(Types.STRING);
                            final Double value = wrapper.read((Type<Double>)Types.DOUBLE);
                            final int modifiersToRead = wrapper.read((Type<Integer>)Types.VAR_INT);
                            final ArrayList<Triple<UUID, Double, Byte>> modifiers = new ArrayList<Triple<UUID, Double, Byte>>(modifiersToRead);
                            for (int j = 0; j < modifiersToRead; ++j) {
                                modifiers.add(new Triple<UUID, Double, Byte>(wrapper.read(Types.UUID), wrapper.read((Type<Double>)Types.DOUBLE), wrapper.read((Type<Byte>)Types.BYTE)));
                            }
                            properties.put(key, new Pair<Double, List<Triple<UUID, Double, Byte>>>(value, modifiers));
                        }
                        new Pair(20.0, ImmutableList.of((Object)new Triple(UUID.fromString("FA233E1C-4180-4865-B01B-BCCE9785ACA3"), 0.0, 0), (Object)new Triple(UUID.fromString("AF8B6E3F-3328-4C0A-AA36-5BA2BB9DBEF3"), 0.0, 2), (Object)new Triple(UUID.fromString("55FCED67-E92A-486E-9800-B47F202C4386"), 0.0, 2)));
                        final Pair pair;
                        final Object o;
                        final String s;
                        ((Map<String, Pair>)o).put(s, pair);
                        wrapper.write(Types.INT, properties.size());
                        properties.entrySet().iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final Map.Entry<String, Pair<Double, List<Triple<UUID, Double, Byte>>>> entry = iterator.next();
                            wrapper.write(Types.STRING, entry.getKey());
                            wrapper.write(Types.DOUBLE, (Double)((Pair<T, Y>)entry.getValue()).key());
                            wrapper.write(Types.VAR_INT, ((Pair<X, List>)entry.getValue()).value().size());
                            ((Pair<X, List>)entry.getValue()).value().iterator();
                            final Iterator iterator2;
                            while (iterator2.hasNext()) {
                                final Triple<UUID, Double, Byte> modifier = iterator2.next();
                                wrapper.write(Types.UUID, modifier.first());
                                wrapper.write(Types.DOUBLE, modifier.second());
                                wrapper.write(Types.BYTE, modifier.third());
                            }
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.ANIMATE, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.handler(wrapper -> {
                    if (wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0) == 3) {
                        wrapper.cancel();
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)this.protocol).registerServerbound(ServerboundPackets1_9.PLAYER_COMMAND, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int action = wrapper.get((Type<Integer>)Types.VAR_INT, 1);
                    if (action == 6 || action == 8) {
                        wrapper.cancel();
                    }
                    if (action == 7) {
                        wrapper.set(Types.VAR_INT, 1, 6);
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)this.protocol).registerServerbound(ServerboundPackets1_9.INTERACT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int type = wrapper.get((Type<Integer>)Types.VAR_INT, 1);
                    if (type == 2) {
                        wrapper.passthrough((Type<Object>)Types.FLOAT);
                        wrapper.passthrough((Type<Object>)Types.FLOAT);
                        wrapper.passthrough((Type<Object>)Types.FLOAT);
                    }
                    if (type == 0 || type == 2) {
                        final int hand = wrapper.read((Type<Integer>)Types.VAR_INT);
                        if (hand == 1) {
                            wrapper.cancel();
                        }
                    }
                });
            }
        });
    }
    
    @Override
    protected void registerRewrites() {
        this.filter().handler(this::handleEntityData);
    }
    
    private void handleEntityData(final EntityDataHandlerEvent event, final EntityData data) {
        final EntityType type = event.entityType();
        final EntityDataIndex1_9 dataIndex = EntityDataIndex1_9.searchIndex(type, data.id());
        if (dataIndex == null) {
            event.cancel();
            return;
        }
        if (dataIndex.getNewType() == null) {
            event.cancel();
            return;
        }
        data.setId(dataIndex.getNewIndex());
        data.setDataTypeUnsafe(dataIndex.getNewType());
        final Object value = data.getValue();
        switch (dataIndex.getNewType()) {
            case BYTE: {
                if (dataIndex.getOldType() == EntityDataTypes1_8.BYTE) {
                    data.setValue(value);
                }
                if (dataIndex.getOldType() == EntityDataTypes1_8.INT) {
                    data.setValue(((Integer)value).byteValue());
                }
                if (dataIndex == EntityDataIndex1_9.ENTITY_STATUS && type == EntityTypes1_9.EntityType.PLAYER) {
                    byte val = 0;
                    if (((byte)value & 0x10) == 0x10) {
                        val = 1;
                    }
                    final int newIndex = EntityDataIndex1_9.PLAYER_HAND.getNewIndex();
                    final EntityDataType dataType = EntityDataIndex1_9.PLAYER_HAND.getNewType();
                    event.createExtraData(new EntityData(newIndex, dataType, val));
                    break;
                }
                break;
            }
            case OPTIONAL_UUID: {
                final String owner = (String)value;
                UUID toWrite = null;
                if (!owner.isEmpty()) {
                    try {
                        toWrite = UUID.fromString(owner);
                    }
                    catch (final Exception ex) {}
                }
                data.setValue(toWrite);
                break;
            }
            case VAR_INT: {
                if (dataIndex.getOldType() == EntityDataTypes1_8.BYTE) {
                    data.setValue((int)value);
                }
                if (dataIndex.getOldType() == EntityDataTypes1_8.SHORT) {
                    data.setValue((int)value);
                }
                if (dataIndex.getOldType() == EntityDataTypes1_8.INT) {
                    data.setValue(value);
                    break;
                }
                break;
            }
            case FLOAT:
            case STRING: {
                data.setValue(value);
                break;
            }
            case BOOLEAN: {
                if (dataIndex == EntityDataIndex1_9.ABSTRACT_AGEABLE_AGE) {
                    data.setValue((byte)value < 0);
                    break;
                }
                data.setValue((byte)value != 0);
                break;
            }
            case ITEM: {
                data.setValue(value);
                ((Protocol1_8To1_9)this.protocol).getItemRewriter().handleItemToClient(event.user(), (Item)data.getValue());
                break;
            }
            case BLOCK_POSITION: {
                final Vector vector = (Vector)value;
                data.setValue(vector);
                break;
            }
            case ROTATIONS: {
                final EulerAngle angle = (EulerAngle)value;
                data.setValue(angle);
                break;
            }
            case COMPONENT: {
                final String text = (String)value;
                data.setValue(ComponentUtil.convertJsonOrEmpty(text, SerializerVersion.V1_8, SerializerVersion.V1_9));
                break;
            }
            case OPTIONAL_BLOCK_STATE: {
                data.setValue(((Number)value).intValue());
                break;
            }
            default: {
                throw new RuntimeException("Unhandled EntityDataType: " + dataIndex.getNewType());
            }
        }
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_9.getTypeFromId(type, false);
    }
    
    @Override
    public EntityType objectTypeFromId(final int type) {
        return EntityTypes1_9.getTypeFromId(type, true);
    }
    
    static {
        toNewShort = new ValueTransformer<Byte, Short>() {
            @Override
            public Short transform(final PacketWrapper wrapper, final Byte inputValue) {
                return (short)(inputValue * 128);
            }
        };
    }
}
