// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_16_1to1_16_2.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.types.version.Types1_16;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_16_2;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.Protocol1_16_1To1_16_2;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.packet.ClientboundPackets1_16;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public class EntityPacketRewriter1_16_2 extends EntityRewriter<ClientboundPackets1_16, Protocol1_16_1To1_16_2>
{
    public EntityPacketRewriter1_16_2(final Protocol1_16_1To1_16_2 protocol) {
        super(protocol);
    }
    
    @Override
    protected void registerPackets() {
        ((EntityRewriter<ClientboundPackets1_16, T>)this).registerTrackerWithData(ClientboundPackets1_16.ADD_ENTITY, EntityTypes1_16_2.FALLING_BLOCK);
        ((EntityRewriter<ClientboundPackets1_16, T>)this).registerTracker(ClientboundPackets1_16.ADD_MOB);
        ((EntityRewriter<ClientboundPackets1_16, T>)this).registerTracker(ClientboundPackets1_16.ADD_PLAYER, EntityTypes1_16_2.PLAYER);
        ((EntityRewriter<ClientboundPackets1_16, T>)this).registerSetEntityData(ClientboundPackets1_16.SET_ENTITY_DATA, Types1_16.ENTITY_DATA_LIST);
        ((EntityRewriter<ClientboundPackets1_16, T>)this).registerRemoveEntities(ClientboundPackets1_16.REMOVE_ENTITIES);
        ((AbstractProtocol<ClientboundPackets1_16, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_16.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final short gamemode = wrapper.read((Type<Short>)Types.UNSIGNED_BYTE);
                    wrapper.write(Types.BOOLEAN, (gamemode & 0x8) != 0x0);
                    wrapper.write(Types.BYTE, (byte)(gamemode & 0xFFFFFFF7));
                    return;
                });
                this.map((Type<Object>)Types.BYTE);
                this.map(Types.STRING_ARRAY);
                this.handler(wrapper -> {
                    wrapper.read(Types.NAMED_COMPOUND_TAG);
                    wrapper.write(Types.NAMED_COMPOUND_TAG, ((Protocol1_16_1To1_16_2)EntityPacketRewriter1_16_2.this.protocol).getMappingData().getDimensionRegistry());
                    final String dimensionType = wrapper.read(Types.STRING);
                    wrapper.write(Types.NAMED_COMPOUND_TAG, EntityPacketRewriter1_16_2.this.getDimensionData(dimensionType));
                    return;
                });
                this.map(Types.STRING);
                this.map((Type<Object>)Types.LONG);
                this.map(Types.UNSIGNED_BYTE, Types.VAR_INT);
                this.handler(EntityPacketRewriter1_16_2.this.playerTrackerHandler());
            }
        });
        ((AbstractProtocol<ClientboundPackets1_16, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_16.RESPAWN, wrapper -> {
            final String dimensionType = wrapper.read(Types.STRING);
            wrapper.write(Types.NAMED_COMPOUND_TAG, this.getDimensionData(dimensionType));
            this.tracker(wrapper.user()).clearEntities();
        });
    }
    
    @Override
    protected void registerRewrites() {
        this.registerEntityDataTypeHandler(Types1_16.ENTITY_DATA_TYPES.itemType, Types1_16.ENTITY_DATA_TYPES.optionalBlockStateType, Types1_16.ENTITY_DATA_TYPES.particleType);
        this.registerBlockStateHandler(EntityTypes1_16_2.ABSTRACT_MINECART, 10);
        this.filter().type(EntityTypes1_16_2.ABSTRACT_PIGLIN).handler((event, data) -> {
            if (data.id() == 15) {
                data.setId(16);
            }
            else if (data.id() == 16) {
                data.setId(15);
            }
        });
    }
    
    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_16_2.getTypeFromId(type);
    }
    
    private CompoundTag getDimensionData(final String dimensionType) {
        final CompoundTag tag = Protocol1_16_1To1_16_2.MAPPINGS.getDimensionDataMap().get(dimensionType);
        if (tag == null) {
            ((Protocol1_16_1To1_16_2)this.protocol).getLogger().severe("Could not get dimension data of " + dimensionType);
            throw new NullPointerException("Dimension data for " + dimensionType + " is null!");
        }
        return tag.copy();
    }
}
