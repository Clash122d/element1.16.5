// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_5to1_21.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.minecraft.PaintingVariant;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundPackets1_20_5;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.storage.PlayerPositionStorage;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.storage.EfficiencyAttributeStorage;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Enchantments1_20_5;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.data.Paintings1_20_5;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import java.util.Objects;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ClientboundConfigurationPackets1_20_5;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.RegistryDataRewriter;
import com.viaversion.viaversion.api.type.types.version.Types1_21;
import com.viaversion.viaversion.api.type.types.version.Types1_20_5;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ClientboundPackets1_20_5;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.Protocol1_20_5To1_21;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ClientboundPacket1_20_5;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public final class EntityPacketRewriter1_21 extends EntityRewriter<ClientboundPacket1_20_5, Protocol1_20_5To1_21>
{
    public EntityPacketRewriter1_21(final Protocol1_20_5To1_21 protocol) {
        super(protocol);
    }
    
    public void registerPackets() {
        ((EntityRewriter<ClientboundPackets1_20_5, T>)this).registerTrackerWithData1_19(ClientboundPackets1_20_5.ADD_ENTITY, EntityTypes1_20_5.FALLING_BLOCK);
        ((EntityRewriter<ClientboundPackets1_20_5, T>)this).registerSetEntityData(ClientboundPackets1_20_5.SET_ENTITY_DATA, Types1_20_5.ENTITY_DATA_LIST, Types1_21.ENTITY_DATA_LIST);
        ((EntityRewriter<ClientboundPackets1_20_5, T>)this).registerRemoveEntities(ClientboundPackets1_20_5.REMOVE_ENTITIES);
        final RegistryDataRewriter registryDataRewriter = new RegistryDataRewriter(this.protocol);
        final CompoundTag campfireDamageType = new CompoundTag();
        campfireDamageType.putString("scaling", "when_caused_by_living_non_player");
        campfireDamageType.putString("message_id", "inFire");
        campfireDamageType.putFloat("exhaustion", 0.1f);
        registryDataRewriter.addEntries("damage_type", new RegistryEntry("minecraft:campfire", campfireDamageType));
        final Protocol1_20_5To1_21 protocol1_20_5To1_21 = (Protocol1_20_5To1_21)this.protocol;
        final ClientboundConfigurationPackets1_20_5 registry_DATA = ClientboundConfigurationPackets1_20_5.REGISTRY_DATA;
        final RegistryDataRewriter obj = registryDataRewriter;
        Objects.requireNonNull(obj);
        ((AbstractProtocol<ClientboundConfigurationPackets1_20_5, CM, SM, SU>)protocol1_20_5To1_21).registerClientbound(registry_DATA, obj::handle);
        ((AbstractProtocol<ClientboundConfigurationPackets1_20_5, CM, SM, SU>)this.protocol).registerFinishConfiguration(ClientboundConfigurationPackets1_20_5.FINISH_CONFIGURATION, wrapper -> {
            final PacketWrapper paintingRegistryPacket = wrapper.create(ClientboundConfigurationPackets1_20_5.REGISTRY_DATA);
            paintingRegistryPacket.write(Types.STRING, "minecraft:painting_variant");
            final RegistryEntry[] paintingsRegistry = new RegistryEntry[Paintings1_20_5.PAINTINGS.length];
            for (int i = 0; i < Paintings1_20_5.PAINTINGS.length; ++i) {
                final PaintingVariant painting = Paintings1_20_5.PAINTINGS[i];
                final CompoundTag tag = new CompoundTag();
                tag.putInt("width", painting.width());
                tag.putInt("height", painting.height());
                tag.putString("asset_id", painting.assetId());
                paintingsRegistry[i] = new RegistryEntry(painting.assetId(), tag);
            }
            paintingRegistryPacket.write(Types.REGISTRY_ENTRY_ARRAY, paintingsRegistry);
            paintingRegistryPacket.send(Protocol1_20_5To1_21.class);
            final PacketWrapper enchantmentRegistryPacket = wrapper.create(ClientboundConfigurationPackets1_20_5.REGISTRY_DATA);
            enchantmentRegistryPacket.write(Types.STRING, "minecraft:enchantment");
            final RegistryEntry[] enchantmentRegistry = new RegistryEntry[Enchantments1_20_5.ENCHANTMENTS.size()];
            for (int j = 0; j < Enchantments1_20_5.ENCHANTMENTS.size(); ++j) {
                final String key = Enchantments1_20_5.idToKey(j);
                final CompoundTag tag2 = ((Protocol1_20_5To1_21)this.protocol).getMappingData().enchantment(j);
                enchantmentRegistry[j] = new RegistryEntry(key, tag2);
            }
            enchantmentRegistryPacket.write(Types.REGISTRY_ENTRY_ARRAY, enchantmentRegistry);
            enchantmentRegistryPacket.send(Protocol1_20_5To1_21.class);
            final PacketWrapper jukeboxSongsPacket = wrapper.create(ClientboundConfigurationPackets1_20_5.REGISTRY_DATA);
            jukeboxSongsPacket.write(Types.STRING, "minecraft:jukebox_song");
            jukeboxSongsPacket.write(Types.REGISTRY_ENTRY_ARRAY, ((Protocol1_20_5To1_21)this.protocol).getMappingData().jukeboxSongs());
            jukeboxSongsPacket.send(Protocol1_20_5To1_21.class);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_5, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_5.LOGIN, new PacketHandlers() {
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
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.STRING);
                this.handler(EntityPacketRewriter1_21.this.worldDataTrackerHandlerByKey1_20_5(3));
                this.handler(EntityPacketRewriter1_21.this.playerTrackerHandler());
                this.handler(wrapper -> wrapper.user().get(EfficiencyAttributeStorage.class).onLoginSent(wrapper.get((Type<Integer>)Types.INT, 0), wrapper.user()));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_20_5, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_5.RESPAWN, wrapper -> {
            final int dimensionId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final String world = wrapper.passthrough(Types.STRING);
            this.trackWorldDataByKey1_20_5(wrapper.user(), dimensionId, world);
            wrapper.user().get(EfficiencyAttributeStorage.class).onRespawn(wrapper.user());
            wrapper.user().put(new PlayerPositionStorage());
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_5>)this.protocol).registerServerbound(ServerboundPackets1_20_5.MOVE_PLAYER_POS, wrapper -> {
            if (Via.getConfig().fix1_21PlacementRotation()) {
                this.storePosition(wrapper);
                this.storeOnGround(wrapper);
            }
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_5>)this.protocol).registerServerbound(ServerboundPackets1_20_5.MOVE_PLAYER_ROT, wrapper -> {
            if (Via.getConfig().fix1_21PlacementRotation()) {
                wrapper.passthrough((Type<Object>)Types.FLOAT);
                wrapper.passthrough((Type<Object>)Types.FLOAT);
                this.storeOnGround(wrapper);
            }
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_5>)this.protocol).registerServerbound(ServerboundPackets1_20_5.MOVE_PLAYER_POS_ROT, wrapper -> {
            if (Via.getConfig().fix1_21PlacementRotation()) {
                this.storePosition(wrapper);
                wrapper.passthrough((Type<Object>)Types.FLOAT);
                wrapper.passthrough((Type<Object>)Types.FLOAT);
                this.storeOnGround(wrapper);
            }
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_5>)this.protocol).registerServerbound(ServerboundPackets1_20_5.MOVE_PLAYER_STATUS_ONLY, wrapper -> {
            if (Via.getConfig().fix1_21PlacementRotation()) {
                this.storeOnGround(wrapper);
            }
        });
    }
    
    private void storePosition(final PacketWrapper wrapper) {
        final double x = wrapper.passthrough((Type<Double>)Types.DOUBLE);
        final double y = wrapper.passthrough((Type<Double>)Types.DOUBLE);
        final double z = wrapper.passthrough((Type<Double>)Types.DOUBLE);
        wrapper.user().get(PlayerPositionStorage.class).setPosition(x, y, z);
    }
    
    private void storeOnGround(final PacketWrapper wrapper) {
        final boolean onGround = wrapper.passthrough((Type<Boolean>)Types.BOOLEAN);
        wrapper.user().get(PlayerPositionStorage.class).setOnGround(onGround);
    }
    
    @Override
    protected void registerRewrites() {
        this.filter().handler((event, data) -> {
            final EntityDataType type = data.dataType();
            if (type == Types1_20_5.ENTITY_DATA_TYPES.wolfVariantType) {
                final int variant = data.value();
                data.setTypeAndValue(Types1_21.ENTITY_DATA_TYPES.wolfVariantType, Holder.of(variant));
            }
            else if (type == Types1_20_5.ENTITY_DATA_TYPES.paintingVariantType) {
                final int variant2 = data.value();
                data.setTypeAndValue(Types1_21.ENTITY_DATA_TYPES.paintingVariantType, Holder.of(variant2));
            }
            else {
                data.setDataType(Types1_21.ENTITY_DATA_TYPES.byId(type.typeId()));
            }
            return;
        });
        this.registerEntityDataTypeHandler(Types1_21.ENTITY_DATA_TYPES.itemType, Types1_21.ENTITY_DATA_TYPES.blockStateType, Types1_21.ENTITY_DATA_TYPES.optionalBlockStateType, Types1_21.ENTITY_DATA_TYPES.particleType, Types1_21.ENTITY_DATA_TYPES.particlesType, Types1_21.ENTITY_DATA_TYPES.componentType, Types1_21.ENTITY_DATA_TYPES.optionalComponentType);
        this.registerBlockStateHandler(EntityTypes1_20_5.ABSTRACT_MINECART, 11);
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_20_5.getTypeFromId(type);
    }
}
