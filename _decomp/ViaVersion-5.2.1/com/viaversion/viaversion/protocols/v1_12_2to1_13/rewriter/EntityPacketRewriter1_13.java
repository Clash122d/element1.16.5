// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.EntityIdMappings1_13;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.data.ParticleIdMappings1_13;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections.ConnectionData;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.api.type.types.version.Types1_13;
import com.viaversion.viaversion.api.type.types.version.Types1_12;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_13;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.Protocol1_12_2To1_13;
import com.viaversion.viaversion.protocols.v1_12to1_12_1.packet.ClientboundPackets1_12_1;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public class EntityPacketRewriter1_13 extends EntityRewriter<ClientboundPackets1_12_1, Protocol1_12_2To1_13>
{
    public EntityPacketRewriter1_13(final Protocol1_12_2To1_13 protocol) {
        super(protocol);
    }
    
    @Override
    protected void registerPackets() {
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_12_1.ADD_ENTITY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final byte type = wrapper.get((Type<Byte>)Types.BYTE, 0);
                    final EntityTypes1_13.EntityType entType = EntityTypes1_13.getTypeFromId(type, true);
                    if (entType != null) {
                        wrapper.user().getEntityTracker(Protocol1_12_2To1_13.class).addEntity(entityId, entType);
                        if (entType.is(EntityTypes1_13.EntityType.FALLING_BLOCK)) {
                            final int oldId = wrapper.get((Type<Integer>)Types.INT, 0);
                            final int combined = (oldId & 0xFFF) << 4 | (oldId >> 12 & 0xF);
                            wrapper.set(Types.INT, 0, WorldPacketRewriter1_13.toNewId(combined));
                        }
                        if (entType.is(EntityTypes1_13.EntityType.ITEM_FRAME)) {
                            int data = wrapper.get((Type<Integer>)Types.INT, 0);
                            switch (data) {
                                case 0: {
                                    data = 3;
                                    break;
                                }
                                case 1: {
                                    data = 4;
                                    break;
                                }
                                case 3: {
                                    data = 5;
                                    break;
                                }
                            }
                            wrapper.set(Types.INT, 0, data);
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_12_1.ADD_MOB, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.map(Types1_12.ENTITY_DATA_LIST, Types1_13.ENTITY_DATA_LIST);
                this.handler(EntityPacketRewriter1_13.this.trackerAndRewriterHandler(Types1_13.ENTITY_DATA_LIST));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_12_1.ADD_PLAYER, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map(Types1_12.ENTITY_DATA_LIST, Types1_13.ENTITY_DATA_LIST);
                this.handler(EntityPacketRewriter1_13.this.trackerAndRewriterHandler(Types1_13.ENTITY_DATA_LIST, EntityTypes1_13.EntityType.PLAYER));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_12_1.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final ClientWorld clientChunks = wrapper.user().getClientWorld(Protocol1_12_2To1_13.class);
                    final int dimensionId = wrapper.get((Type<Integer>)Types.INT, 1);
                    clientChunks.setEnvironment(dimensionId);
                    return;
                });
                this.handler(EntityPacketRewriter1_13.this.playerTrackerHandler());
                this.handler(Protocol1_12_2To1_13.SEND_DECLARE_COMMANDS_AND_TAGS);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_12_1.RESPAWN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_12_2To1_13.class);
                    final int dimensionId = wrapper.get((Type<Integer>)Types.INT, 0);
                    if (clientWorld.setEnvironment(dimensionId)) {
                        if (Via.getConfig().isServersideBlockConnections()) {
                            ConnectionData.clearBlockStorage(wrapper.user());
                        }
                        EntityPacketRewriter1_13.this.tracker(wrapper.user()).clearEntities();
                    }
                    return;
                });
                this.handler(Protocol1_12_2To1_13.SEND_DECLARE_COMMANDS_AND_TAGS);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_12_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_12_1.UPDATE_MOB_EFFECT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(packetWrapper -> {
                    byte flags = packetWrapper.read((Type<Byte>)Types.BYTE);
                    if (Via.getConfig().isNewEffectIndicator()) {
                        flags |= 0x4;
                    }
                    packetWrapper.write(Types.BYTE, flags);
                });
            }
        });
        ((EntityRewriter<ClientboundPackets1_12_1, T>)this).registerRemoveEntities(ClientboundPackets1_12_1.REMOVE_ENTITIES);
        ((EntityRewriter<ClientboundPackets1_12_1, T>)this).registerSetEntityData(ClientboundPackets1_12_1.SET_ENTITY_DATA, Types1_12.ENTITY_DATA_LIST, Types1_13.ENTITY_DATA_LIST);
    }
    
    @Override
    protected void registerRewrites() {
        this.filter().mapDataType(typeId -> Types1_13.ENTITY_DATA_TYPES.byId((typeId > 4) ? (typeId + 1) : typeId));
        this.filter().dataType(Types1_13.ENTITY_DATA_TYPES.itemType).handler((event, data) -> ((Protocol1_12_2To1_13)this.protocol).getItemRewriter().handleItemToClient(event.user(), data.value()));
        this.filter().dataType(Types1_13.ENTITY_DATA_TYPES.optionalBlockStateType).handler((event, data) -> {
            final int oldId = data.value();
            if (oldId != 0) {
                final int combined = (oldId & 0xFFF) << 4 | (oldId >> 12 & 0xF);
                final int newId = WorldPacketRewriter1_13.toNewId(combined);
                data.setValue(newId);
            }
            return;
        });
        this.filter().index(0).handler((event, data) -> data.setValue((byte)((byte)data.getValue() & 0xFFFFFFEF)));
        this.filter().index(2).handler((event, data) -> {
            if (data.getValue() != null && !((String)data.getValue()).isEmpty()) {
                data.setTypeAndValue(Types1_13.ENTITY_DATA_TYPES.optionalComponentType, ComponentUtil.legacyToJson((String)data.getValue()));
            }
            else {
                data.setTypeAndValue(Types1_13.ENTITY_DATA_TYPES.optionalComponentType, null);
            }
            return;
        });
        this.filter().type(EntityTypes1_13.EntityType.WOLF).index(17).handler((event, data) -> data.setValue(15 - (int)data.getValue()));
        this.filter().type(EntityTypes1_13.EntityType.ZOMBIE).addIndex(15);
        this.filter().type(EntityTypes1_13.EntityType.ABSTRACT_MINECART).index(9).handler((event, data) -> {
            final int oldId2 = data.value();
            final int combined2 = (oldId2 & 0xFFF) << 4 | (oldId2 >> 12 & 0xF);
            final int newId2 = WorldPacketRewriter1_13.toNewId(combined2);
            data.setValue(newId2);
            return;
        });
        this.filter().type(EntityTypes1_13.EntityType.AREA_EFFECT_CLOUD).handler((event, data) -> {
            if (data.id() == 9) {
                final int particleId = data.value();
                final EntityData parameter1Data = event.dataAtIndex(10);
                final EntityData parameter2Data = event.dataAtIndex(11);
                final int parameter1 = (parameter1Data != null) ? parameter1Data.value() : 0;
                final int parameter2 = (parameter2Data != null) ? parameter2Data.value() : 0;
                final Particle particle = ParticleIdMappings1_13.rewriteParticle(particleId, new Integer[] { parameter1, parameter2 });
                if (particle != null && particle.id() != -1) {
                    event.createExtraData(new EntityData(9, Types1_13.ENTITY_DATA_TYPES.particleType, particle));
                }
            }
            if (data.id() >= 9) {
                event.cancel();
            }
        });
    }
    
    @Override
    public int newEntityId(final int id) {
        return EntityIdMappings1_13.getNewId(id);
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_13.getTypeFromId(type, false);
    }
    
    @Override
    public EntityType objectTypeFromId(final int type) {
        return EntityTypes1_13.getTypeFromId(type, true);
    }
}
