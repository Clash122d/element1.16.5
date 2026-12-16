// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.template;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import java.util.Objects;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundConfigurationPackets1_21;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.RegistryDataRewriter;
import com.viaversion.viaversion.api.type.types.version.Types1_21_4;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_21_4;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPackets1_21_2;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPacket1_21_2;
import com.viaversion.viaversion.rewriter.EntityRewriter;

final class EntityPacketRewriter1_99 extends EntityRewriter<ClientboundPacket1_21_2, Protocol1_99To_98>
{
    public EntityPacketRewriter1_99(final Protocol1_99To_98 protocol) {
        super(protocol);
    }
    
    public void registerPackets() {
        ((EntityRewriter<ClientboundPackets1_21_2, T>)this).registerTrackerWithData1_19(ClientboundPackets1_21_2.ADD_ENTITY, EntityTypes1_21_4.FALLING_BLOCK);
        ((EntityRewriter<ClientboundPackets1_21_2, T>)this).registerSetEntityData(ClientboundPackets1_21_2.SET_ENTITY_DATA, Types1_21_4.ENTITY_DATA_LIST);
        ((EntityRewriter<ClientboundPackets1_21_2, T>)this).registerRemoveEntities(ClientboundPackets1_21_2.REMOVE_ENTITIES);
        final RegistryDataRewriter registryDataRewriter = new RegistryDataRewriter(this.protocol);
        final Protocol1_99To_98 protocol1_99To_98 = (Protocol1_99To_98)this.protocol;
        final ClientboundConfigurationPackets1_21 registry_DATA = ClientboundConfigurationPackets1_21.REGISTRY_DATA;
        final RegistryDataRewriter obj = registryDataRewriter;
        Objects.requireNonNull(obj);
        ((AbstractProtocol<ClientboundConfigurationPackets1_21, CM, SM, SU>)protocol1_99To_98).registerClientbound(registry_DATA, obj::handle);
        ((AbstractProtocol<ClientboundPackets1_21_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21_2.LOGIN, wrapper -> {
            final int entityId = wrapper.passthrough((Type<Integer>)Types.INT);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough(Types.STRING_ARRAY);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            final int dimensionId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final String world = wrapper.passthrough(Types.STRING);
            this.trackWorldDataByKey1_20_5(wrapper.user(), dimensionId, world);
            this.trackPlayer(wrapper.user(), entityId);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21_2.RESPAWN, wrapper -> {
            final int dimensionId2 = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final String world2 = wrapper.passthrough(Types.STRING);
            this.trackWorldDataByKey1_20_5(wrapper.user(), dimensionId2, world2);
        });
    }
    
    @Override
    protected void registerRewrites() {
        this.registerEntityDataTypeHandler(Types1_21_4.ENTITY_DATA_TYPES.itemType, Types1_21_4.ENTITY_DATA_TYPES.blockStateType, Types1_21_4.ENTITY_DATA_TYPES.optionalBlockStateType, Types1_21_4.ENTITY_DATA_TYPES.particleType, Types1_21_4.ENTITY_DATA_TYPES.particlesType, Types1_21_4.ENTITY_DATA_TYPES.componentType, Types1_21_4.ENTITY_DATA_TYPES.optionalComponentType);
        this.registerBlockStateHandler(EntityTypes1_21_4.ABSTRACT_MINECART, 11);
    }
    
    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_21_4.getTypeFromId(type);
    }
}
