// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_19_1to1_19_3.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.viaversion.libs.gson.JsonElement;
import java.util.BitSet;
import java.util.UUID;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.packet.ClientboundPackets1_19_3;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.types.version.Types1_19_3;
import com.viaversion.viaversion.api.type.types.version.Types1_19;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_19_3;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.Protocol1_19_1To1_19_3;
import com.viaversion.viaversion.protocols.v1_19to1_19_1.packet.ClientboundPackets1_19_1;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public final class EntityPacketRewriter1_19_3 extends EntityRewriter<ClientboundPackets1_19_1, Protocol1_19_1To1_19_3>
{
    public EntityPacketRewriter1_19_3(final Protocol1_19_1To1_19_3 protocol) {
        super(protocol);
    }
    
    public void registerPackets() {
        ((EntityRewriter<ClientboundPackets1_19_1, T>)this).registerTrackerWithData1_19(ClientboundPackets1_19_1.ADD_ENTITY, EntityTypes1_19_3.FALLING_BLOCK);
        ((EntityRewriter<ClientboundPackets1_19_1, T>)this).registerTracker(ClientboundPackets1_19_1.ADD_EXPERIENCE_ORB, EntityTypes1_19_3.EXPERIENCE_ORB);
        ((EntityRewriter<ClientboundPackets1_19_1, T>)this).registerTracker(ClientboundPackets1_19_1.ADD_PLAYER, EntityTypes1_19_3.PLAYER);
        ((EntityRewriter<ClientboundPackets1_19_1, T>)this).registerSetEntityData(ClientboundPackets1_19_1.SET_ENTITY_DATA, Types1_19.ENTITY_DATA_LIST, Types1_19_3.ENTITY_DATA_LIST);
        ((EntityRewriter<ClientboundPackets1_19_1, T>)this).registerRemoveEntities(ClientboundPackets1_19_1.REMOVE_ENTITIES);
        ((AbstractProtocol<ClientboundPackets1_19_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_1.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map(Types.STRING_ARRAY);
                this.map(Types.NAMED_COMPOUND_TAG);
                this.map(Types.STRING);
                this.map(Types.STRING);
                this.handler(EntityPacketRewriter1_19_3.this.dimensionDataHandler());
                this.handler(EntityPacketRewriter1_19_3.this.biomeSizeTracker());
                this.handler(EntityPacketRewriter1_19_3.this.worldDataTrackerHandlerByKey());
                this.handler(EntityPacketRewriter1_19_3.this.playerTrackerHandler());
                this.handler(wrapper -> {
                    final PacketWrapper enableFeaturesPacket = wrapper.create(ClientboundPackets1_19_3.UPDATE_ENABLED_FEATURES);
                    enableFeaturesPacket.write(Types.STRING_ARRAY, new String[] { "minecraft:vanilla" });
                    if (wrapper.user().getProtocolInfo().protocolVersion().newerThanOrEqualTo(ProtocolVersion.v1_20_2)) {
                        enableFeaturesPacket.send(Protocol1_19_1To1_19_3.class);
                    }
                    else {
                        enableFeaturesPacket.scheduleSend(Protocol1_19_1To1_19_3.class);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_19_1, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_1.RESPAWN, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map(Types.STRING);
                this.map((Type<Object>)Types.LONG);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(EntityPacketRewriter1_19_3.this.worldDataTrackerHandlerByKey());
                this.handler(wrapper -> {
                    final boolean keepAttributes = wrapper.read((Type<Boolean>)Types.BOOLEAN);
                    byte keepDataMask = 2;
                    if (keepAttributes) {
                        keepDataMask |= 0x1;
                    }
                    wrapper.write(Types.BYTE, keepDataMask);
                });
            }
        });
        ((Protocol<ClientboundPackets1_19_1, ClientboundPackets1_19_3, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_1.PLAYER_INFO, ClientboundPackets1_19_3.PLAYER_INFO_UPDATE, wrapper -> {
            final int action = wrapper.read((Type<Integer>)Types.VAR_INT);
            if (action == 4) {
                final int entries = wrapper.read((Type<Integer>)Types.VAR_INT);
                final UUID[] uuidsToRemove = new UUID[entries];
                for (int i = 0; i < entries; ++i) {
                    uuidsToRemove[i] = wrapper.read(Types.UUID);
                }
                wrapper.write(Types.UUID_ARRAY, uuidsToRemove);
                wrapper.setPacketType(ClientboundPackets1_19_3.PLAYER_INFO_REMOVE);
            }
            else {
                final BitSet set = new BitSet(6);
                if (action == 0) {
                    set.set(0, 6);
                }
                else {
                    set.set((action == 1) ? (action + 1) : (action + 2));
                }
                wrapper.write(Types.PROFILE_ACTIONS_ENUM1_19_3, set);
                for (int entries2 = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < entries2; ++j) {
                    wrapper.passthrough(Types.UUID);
                    if (action == 0) {
                        wrapper.passthrough(Types.STRING);
                        for (int properties = wrapper.passthrough((Type<Integer>)Types.VAR_INT), k = 0; k < properties; ++k) {
                            wrapper.passthrough(Types.STRING);
                            wrapper.passthrough(Types.STRING);
                            wrapper.passthrough(Types.OPTIONAL_STRING);
                        }
                        final int gamemode = wrapper.read((Type<Integer>)Types.VAR_INT);
                        final int ping = wrapper.read((Type<Integer>)Types.VAR_INT);
                        final JsonElement displayName = wrapper.read(Types.OPTIONAL_COMPONENT);
                        wrapper.read(Types.OPTIONAL_PROFILE_KEY);
                        wrapper.write(Types.BOOLEAN, false);
                        wrapper.write(Types.VAR_INT, gamemode);
                        wrapper.write(Types.BOOLEAN, true);
                        wrapper.write(Types.VAR_INT, ping);
                        wrapper.write(Types.OPTIONAL_COMPONENT, displayName);
                    }
                    else if (action == 1 || action == 2) {
                        wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    }
                    else if (action == 3) {
                        wrapper.passthrough(Types.OPTIONAL_COMPONENT);
                    }
                }
            }
        });
    }
    
    @Override
    protected void registerRewrites() {
        this.filter().mapDataType(typeId -> Types1_19_3.ENTITY_DATA_TYPES.byId((typeId >= 2) ? (typeId + 1) : typeId));
        this.registerEntityDataTypeHandler(Types1_19_3.ENTITY_DATA_TYPES.itemType, Types1_19_3.ENTITY_DATA_TYPES.optionalBlockStateType, Types1_19_3.ENTITY_DATA_TYPES.particleType);
        this.registerBlockStateHandler(EntityTypes1_19_3.ABSTRACT_MINECART, 11);
        this.filter().type(EntityTypes1_19_3.ENTITY).index(6).handler((event, data) -> {
            final int pose = data.value();
            if (pose >= 10) {
                data.setValue(pose + 1);
            }
        });
    }
    
    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_19_3.getTypeFromId(type);
    }
}
