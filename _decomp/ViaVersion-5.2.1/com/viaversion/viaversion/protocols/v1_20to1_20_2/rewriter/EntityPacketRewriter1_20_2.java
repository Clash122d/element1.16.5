// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20to1_20_2.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_20_2;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataFilter;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import java.util.Objects;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.storage.LastResourcePack;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.storage.ConfigurationState;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ClientboundPackets1_20_2;
import com.viaversion.viaversion.api.type.types.version.Types1_20_2;
import com.viaversion.viaversion.api.type.types.version.Types1_20;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_19_4;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.Protocol1_20To1_20_2;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.packet.ClientboundPackets1_19_4;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public final class EntityPacketRewriter1_20_2 extends EntityRewriter<ClientboundPackets1_19_4, Protocol1_20To1_20_2>
{
    public EntityPacketRewriter1_20_2(final Protocol1_20To1_20_2 protocol) {
        super(protocol);
    }
    
    public void registerPackets() {
        ((EntityRewriter<ClientboundPackets1_19_4, T>)this).registerTrackerWithData1_19(ClientboundPackets1_19_4.ADD_ENTITY, EntityTypes1_19_4.FALLING_BLOCK);
        ((EntityRewriter<ClientboundPackets1_19_4, T>)this).registerSetEntityData(ClientboundPackets1_19_4.SET_ENTITY_DATA, Types1_20.ENTITY_DATA_LIST, Types1_20_2.ENTITY_DATA_LIST);
        ((EntityRewriter<ClientboundPackets1_19_4, T>)this).registerRemoveEntities(ClientboundPackets1_19_4.REMOVE_ENTITIES);
        ((Protocol<ClientboundPackets1_19_4, ClientboundPackets1_20_2, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.ADD_PLAYER, ClientboundPackets1_20_2.ADD_ENTITY, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough(Types.UUID);
            wrapper.write(Types.VAR_INT, EntityTypes1_19_4.PLAYER.getId());
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            final byte yaw = wrapper.read((Type<Byte>)Types.BYTE);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.write(Types.BYTE, yaw);
            wrapper.write(Types.BYTE, yaw);
            wrapper.write(Types.VAR_INT, 0);
            wrapper.write(Types.SHORT, (Short)0);
            wrapper.write(Types.SHORT, (Short)0);
            wrapper.write(Types.SHORT, (Short)0);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.LOGIN, new PacketHandlers() {
            public void register() {
                this.handler(wrapper -> {
                    wrapper.passthrough((Type<Object>)Types.INT);
                    wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                    final byte gamemode = wrapper.read((Type<Byte>)Types.BYTE);
                    final byte previousGamemode = wrapper.read((Type<Byte>)Types.BYTE);
                    wrapper.passthrough(Types.STRING_ARRAY);
                    final CompoundTag dimensionRegistry = wrapper.read(Types.NAMED_COMPOUND_TAG);
                    final String dimensionType = wrapper.read(Types.STRING);
                    final String world = wrapper.read(Types.STRING);
                    final long seed = wrapper.read((Type<Long>)Types.LONG);
                    EntityPacketRewriter1_20_2.this.trackBiomeSize(wrapper.user(), dimensionRegistry);
                    EntityPacketRewriter1_20_2.this.cacheDimensionData(wrapper.user(), dimensionRegistry);
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                    wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                    wrapper.write(Types.BOOLEAN, false);
                    wrapper.write(Types.STRING, dimensionType);
                    wrapper.write(Types.STRING, world);
                    wrapper.write(Types.LONG, seed);
                    wrapper.write(Types.BYTE, gamemode);
                    wrapper.write(Types.BYTE, previousGamemode);
                    final ConfigurationState configurationBridge = wrapper.user().get(ConfigurationState.class);
                    if (!configurationBridge.setLastDimensionRegistry(dimensionRegistry)) {
                        final PacketWrapper clientInformationPacket = configurationBridge.clientInformationPacket(wrapper.user());
                        if (clientInformationPacket != null) {
                            clientInformationPacket.scheduleSendToServer(Protocol1_20To1_20_2.class);
                        }
                        return;
                    }
                    else if (configurationBridge.bridgePhase() == ConfigurationState.BridgePhase.NONE) {
                        final PacketWrapper configurationPacket = wrapper.create(ClientboundPackets1_20_2.START_CONFIGURATION);
                        configurationPacket.send(Protocol1_20To1_20_2.class);
                        configurationBridge.setBridgePhase(ConfigurationState.BridgePhase.REENTERING_CONFIGURATION);
                        configurationBridge.setJoinGamePacket(wrapper);
                        wrapper.cancel();
                        return;
                    }
                    else {
                        configurationBridge.setJoinGamePacket(wrapper);
                        wrapper.cancel();
                        Protocol1_20To1_20_2.sendConfigurationPackets(wrapper.user(), dimensionRegistry, null);
                        return;
                    }
                });
                this.handler(EntityPacketRewriter1_20_2.this.worldDataTrackerHandlerByKey());
            }
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.RESPAWN, new PacketHandlers() {
            public void register() {
                this.handler(wrapper -> {
                    wrapper.passthrough(Types.STRING);
                    wrapper.passthrough(Types.STRING);
                    wrapper.passthrough((Type<Object>)Types.LONG);
                    wrapper.write(Types.BYTE, wrapper.read((Type<Short>)Types.UNSIGNED_BYTE).byteValue());
                    wrapper.passthrough((Type<Object>)Types.BYTE);
                    wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                    wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                    final byte dataToKeep = wrapper.read((Type<Byte>)Types.BYTE);
                    wrapper.passthrough(Types.OPTIONAL_GLOBAL_POSITION);
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    wrapper.write(Types.BYTE, dataToKeep);
                    return;
                });
                this.handler(EntityPacketRewriter1_20_2.this.worldDataTrackerHandlerByKey());
            }
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.UPDATE_MOB_EFFECT, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.write(Types.VAR_INT, wrapper.read((Type<Integer>)Types.VAR_INT) - 1);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.write(Types.OPTIONAL_COMPOUND_TAG, (CompoundTag)wrapper.read((Type<T>)Types.OPTIONAL_NAMED_COMPOUND_TAG));
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.REMOVE_MOB_EFFECT, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.write(Types.VAR_INT, wrapper.read((Type<Integer>)Types.VAR_INT) - 1);
        });
    }
    
    @Override
    protected void registerRewrites() {
        final EntityDataFilter.Builder filter = this.filter();
        final EntityDataTypes1_20_2 entity_DATA_TYPES = Types1_20_2.ENTITY_DATA_TYPES;
        Objects.requireNonNull(entity_DATA_TYPES);
        filter.mapDataType(entity_DATA_TYPES::byId);
        this.registerEntityDataTypeHandler(Types1_20_2.ENTITY_DATA_TYPES.itemType, Types1_20_2.ENTITY_DATA_TYPES.blockStateType, Types1_20_2.ENTITY_DATA_TYPES.optionalBlockStateType, Types1_20_2.ENTITY_DATA_TYPES.particleType, null);
        this.registerBlockStateHandler(EntityTypes1_19_4.ABSTRACT_MINECART, 11);
        this.filter().type(EntityTypes1_19_4.DISPLAY).addIndex(10);
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_19_4.getTypeFromId(type);
    }
}
