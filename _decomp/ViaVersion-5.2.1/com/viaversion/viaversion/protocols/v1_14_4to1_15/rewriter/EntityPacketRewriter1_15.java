// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_14_4to1_15.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.packet.ClientboundPackets1_15;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import java.util.List;
import com.viaversion.viaversion.api.type.types.version.Types1_14;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_15;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.Protocol1_14_4To1_15;
import com.viaversion.viaversion.protocols.v1_14_3to1_14_4.packet.ClientboundPackets1_14_4;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public class EntityPacketRewriter1_15 extends EntityRewriter<ClientboundPackets1_14_4, Protocol1_14_4To1_15>
{
    public EntityPacketRewriter1_15(final Protocol1_14_4To1_15 protocol) {
        super(protocol);
    }
    
    @Override
    protected void registerPackets() {
        ((EntityRewriter<ClientboundPackets1_14_4, T>)this).registerTrackerWithData(ClientboundPackets1_14_4.ADD_ENTITY, EntityTypes1_15.FALLING_BLOCK);
        ((AbstractProtocol<ClientboundPackets1_14_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_14_4.ADD_MOB, new PacketHandlers() {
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
                this.handler(EntityPacketRewriter1_15.this.trackerHandler());
                this.handler(wrapper -> EntityPacketRewriter1_15.this.sendEntityDataPacket(wrapper, wrapper.get((Type<Integer>)Types.VAR_INT, 0)));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_14_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_14_4.ADD_PLAYER, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.handler(wrapper -> {
                    final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    wrapper.user().getEntityTracker(Protocol1_14_4To1_15.class).addEntity(entityId, EntityTypes1_15.PLAYER);
                    EntityPacketRewriter1_15.this.sendEntityDataPacket(wrapper, entityId);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_14_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_14_4.RESPAWN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    EntityPacketRewriter1_15.this.tracker(wrapper.user()).clearEntities();
                    wrapper.write(Types.LONG, 0L);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_14_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_14_4.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.INT);
                this.handler(EntityPacketRewriter1_15.this.playerTrackerHandler());
                this.handler(wrapper -> wrapper.write(Types.LONG, 0L));
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map(Types.STRING);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(wrapper -> wrapper.write(Types.BOOLEAN, !Via.getConfig().is1_15InstantRespawn()));
            }
        });
        ((EntityRewriter<ClientboundPackets1_14_4, T>)this).registerSetEntityData(ClientboundPackets1_14_4.SET_ENTITY_DATA, Types1_14.ENTITY_DATA_LIST);
        ((EntityRewriter<ClientboundPackets1_14_4, T>)this).registerRemoveEntities(ClientboundPackets1_14_4.REMOVE_ENTITIES);
    }
    
    @Override
    protected void registerRewrites() {
        this.registerEntityDataTypeHandler(Types1_14.ENTITY_DATA_TYPES.itemType, Types1_14.ENTITY_DATA_TYPES.optionalBlockStateType, Types1_14.ENTITY_DATA_TYPES.particleType);
        this.registerBlockStateHandler(EntityTypes1_15.ABSTRACT_MINECART, 10);
        this.filter().type(EntityTypes1_15.LIVING_ENTITY).addIndex(12);
        this.filter().type(EntityTypes1_15.WOLF).removeIndex(18);
    }
    
    private void sendEntityDataPacket(final PacketWrapper wrapper, final int entityId) {
        final List<EntityData> entityData = wrapper.read(Types1_14.ENTITY_DATA_LIST);
        if (entityData.isEmpty()) {
            return;
        }
        wrapper.send(Protocol1_14_4To1_15.class);
        wrapper.cancel();
        this.handleEntityData(entityId, entityData, wrapper.user());
        final PacketWrapper entityDataPacket = PacketWrapper.create(ClientboundPackets1_15.SET_ENTITY_DATA, wrapper.user());
        entityDataPacket.write(Types.VAR_INT, entityId);
        entityDataPacket.write(Types1_14.ENTITY_DATA_LIST, entityData);
        entityDataPacket.send(Protocol1_14_4To1_15.class);
    }
    
    @Override
    public int newEntityId(final int id) {
        return (id >= 4) ? (id + 1) : id;
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_15.getTypeFromId(type);
    }
}
