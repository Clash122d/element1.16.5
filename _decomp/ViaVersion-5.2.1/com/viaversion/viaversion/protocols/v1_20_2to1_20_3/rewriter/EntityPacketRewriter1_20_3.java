// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_2to1_20_3.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.viaversion.api.data.ParticleMappings;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ClientboundPackets1_20_3;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ClientboundConfigurationPackets1_20_2;
import com.viaversion.viaversion.api.type.types.version.Types1_20_3;
import com.viaversion.viaversion.api.type.types.version.Types1_20_2;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_20_3;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ClientboundPackets1_20_2;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.Protocol1_20_2To1_20_3;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ClientboundPacket1_20_2;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public final class EntityPacketRewriter1_20_3 extends EntityRewriter<ClientboundPacket1_20_2, Protocol1_20_2To1_20_3>
{
    public EntityPacketRewriter1_20_3(final Protocol1_20_2To1_20_3 protocol) {
        super(protocol);
    }
    
    public void registerPackets() {
        ((EntityRewriter<ClientboundPackets1_20_2, T>)this).registerTrackerWithData1_19(ClientboundPackets1_20_2.ADD_ENTITY, EntityTypes1_20_3.FALLING_BLOCK);
        ((EntityRewriter<ClientboundPackets1_20_2, T>)this).registerSetEntityData(ClientboundPackets1_20_2.SET_ENTITY_DATA, Types1_20_2.ENTITY_DATA_LIST, Types1_20_3.ENTITY_DATA_LIST);
        ((EntityRewriter<ClientboundPackets1_20_2, T>)this).registerRemoveEntities(ClientboundPackets1_20_2.REMOVE_ENTITIES);
        ((AbstractProtocol<ClientboundConfigurationPackets1_20_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundConfigurationPackets1_20_2.REGISTRY_DATA, new PacketHandlers() {
            @Override
            protected void register() {
                this.map(Types.COMPOUND_TAG);
                this.handler(EntityPacketRewriter1_20_3.this.configurationDimensionDataHandler());
                this.handler(EntityPacketRewriter1_20_3.this.configurationBiomeSizeTracker());
            }
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_2.LOGIN, new PacketHandlers() {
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
                this.map(Types.STRING);
                this.map(Types.STRING);
                this.handler(EntityPacketRewriter1_20_3.this.worldDataTrackerHandlerByKey());
                this.handler(wrapper -> EntityPacketRewriter1_20_3.this.sendChunksSentGameEvent(wrapper));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_2.RESPAWN, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map(Types.STRING);
                this.handler(EntityPacketRewriter1_20_3.this.worldDataTrackerHandlerByKey());
                this.handler(wrapper -> EntityPacketRewriter1_20_3.this.sendChunksSentGameEvent(wrapper));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_2.INITIALIZE_BORDER, this::sendChunksSentGameEvent);
    }
    
    private void sendChunksSentGameEvent(final PacketWrapper wrapper) {
        wrapper.send(Protocol1_20_2To1_20_3.class);
        wrapper.cancel();
        final PacketWrapper gameEventPacket = wrapper.create(ClientboundPackets1_20_3.GAME_EVENT);
        gameEventPacket.write(Types.UNSIGNED_BYTE, (Short)13);
        gameEventPacket.write(Types.FLOAT, 0.0f);
        gameEventPacket.send(Protocol1_20_2To1_20_3.class);
    }
    
    @Override
    protected void registerRewrites() {
        this.filter().handler((event, data) -> {
            final EntityDataType type = data.dataType();
            if (type == Types1_20_2.ENTITY_DATA_TYPES.componentType) {
                data.setTypeAndValue(Types1_20_3.ENTITY_DATA_TYPES.componentType, ComponentUtil.jsonToTag(data.value()));
            }
            else if (type == Types1_20_2.ENTITY_DATA_TYPES.optionalComponentType) {
                data.setTypeAndValue(Types1_20_3.ENTITY_DATA_TYPES.optionalComponentType, ComponentUtil.jsonToTag(data.value()));
            }
            else {
                data.setDataType(Types1_20_3.ENTITY_DATA_TYPES.byId(type.typeId()));
            }
            return;
        });
        this.filter().dataType(Types1_20_3.ENTITY_DATA_TYPES.particleType).handler((event, data) -> {
            final Particle particle = data.value();
            final ParticleMappings particleMappings = ((Protocol1_20_2To1_20_3)this.protocol).getMappingData().getParticleMappings();
            if (particle.id() == particleMappings.id("vibration")) {
                final String resourceLocation = particle.removeArgument(0).getValue();
                if (Key.stripMinecraftNamespace(resourceLocation).equals("block")) {
                    particle.add(0, Types.VAR_INT, 0);
                }
                else {
                    particle.add(0, Types.VAR_INT, 1);
                }
            }
            return;
        });
        this.registerEntityDataTypeHandler(Types1_20_3.ENTITY_DATA_TYPES.itemType, Types1_20_3.ENTITY_DATA_TYPES.blockStateType, Types1_20_3.ENTITY_DATA_TYPES.optionalBlockStateType, Types1_20_3.ENTITY_DATA_TYPES.particleType, null);
        this.registerBlockStateHandler(EntityTypes1_20_3.ABSTRACT_MINECART, 11);
    }
    
    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_20_3.getTypeFromId(type);
    }
}
