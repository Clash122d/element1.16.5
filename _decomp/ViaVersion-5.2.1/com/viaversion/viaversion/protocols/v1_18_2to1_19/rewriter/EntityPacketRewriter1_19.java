// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_18_2to1_19.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.viaversion.api.data.ParticleMappings;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_19;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataFilter;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.api.minecraft.Particle;
import java.util.Objects;
import com.viaversion.nbt.tag.IntTag;
import java.util.Comparator;
import com.google.common.collect.Maps;
import com.viaversion.viaversion.util.Pair;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.minecraft.ProfileKey;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.nbt.tag.NumberTag;
import java.util.Iterator;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.api.minecraft.GlobalBlockPosition;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.storage.DimensionRegistryStorage;
import java.util.Map;
import com.viaversion.viaversion.data.entity.DimensionDataImpl;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.data.entity.DimensionData;
import java.util.HashMap;
import com.viaversion.viaversion.util.TagUtil;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.CompoundTag;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import java.util.ArrayList;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ClientboundPackets1_19;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.types.version.Types1_19;
import com.viaversion.viaversion.api.type.types.version.Types1_18;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_19;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.Protocol1_18_2To1_19;
import com.viaversion.viaversion.protocols.v1_17_1to1_18.packet.ClientboundPackets1_18;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public final class EntityPacketRewriter1_19 extends EntityRewriter<ClientboundPackets1_18, Protocol1_18_2To1_19>
{
    public EntityPacketRewriter1_19(final Protocol1_18_2To1_19 protocol) {
        super(protocol);
    }
    
    public void registerPackets() {
        ((EntityRewriter<ClientboundPackets1_18, T>)this).registerTracker(ClientboundPackets1_18.ADD_PLAYER, EntityTypes1_19.PLAYER);
        ((EntityRewriter<ClientboundPackets1_18, T>)this).registerSetEntityData(ClientboundPackets1_18.SET_ENTITY_DATA, Types1_18.ENTITY_DATA_LIST, Types1_19.ENTITY_DATA_LIST);
        ((EntityRewriter<ClientboundPackets1_18, T>)this).registerRemoveEntities(ClientboundPackets1_18.REMOVE_ENTITIES);
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_18.ADD_ENTITY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.handler(wrapper -> {
                    final byte yaw = wrapper.get((Type<Byte>)Types.BYTE, 1);
                    wrapper.write(Types.BYTE, yaw);
                    return;
                });
                this.map(Types.INT, Types.VAR_INT);
                this.handler(EntityPacketRewriter1_19.this.trackerHandler());
                this.handler(wrapper -> {
                    final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityType entityType = EntityPacketRewriter1_19.this.tracker(wrapper.user()).entityType(entityId);
                    if (entityType == EntityTypes1_19.FALLING_BLOCK) {
                        wrapper.set(Types.VAR_INT, 2, ((Protocol1_18_2To1_19)EntityPacketRewriter1_19.this.protocol).getMappingData().getNewBlockStateId(wrapper.get((Type<Integer>)Types.VAR_INT, 2)));
                    }
                });
            }
        });
        ((Protocol<ClientboundPackets1_18, ClientboundPackets1_19, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_18.ADD_PAINTING, ClientboundPackets1_19.ADD_ENTITY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.handler(wrapper -> {
                    wrapper.write(Types.VAR_INT, EntityTypes1_19.PAINTING.getId());
                    final int motive = wrapper.read((Type<Integer>)Types.VAR_INT);
                    final BlockPosition blockPosition = wrapper.read(Types.BLOCK_POSITION1_14);
                    final byte direction = wrapper.read((Type<Byte>)Types.BYTE);
                    wrapper.write(Types.DOUBLE, blockPosition.x() + 0.5);
                    wrapper.write(Types.DOUBLE, blockPosition.y() + 0.5);
                    wrapper.write(Types.DOUBLE, blockPosition.z() + 0.5);
                    wrapper.write(Types.BYTE, (Byte)0);
                    wrapper.write(Types.BYTE, (Byte)0);
                    wrapper.write(Types.BYTE, (Byte)0);
                    wrapper.write(Types.VAR_INT, EntityPacketRewriter1_19.this.to3dId(direction));
                    wrapper.write(Types.SHORT, (Short)0);
                    wrapper.write(Types.SHORT, (Short)0);
                    wrapper.write(Types.SHORT, (Short)0);
                    wrapper.send(Protocol1_18_2To1_19.class);
                    wrapper.cancel();
                    final PacketWrapper entityDataPacket = wrapper.create(ClientboundPackets1_19.SET_ENTITY_DATA);
                    entityDataPacket.write((Type<Object>)Types.VAR_INT, wrapper.get((Type<T>)Types.VAR_INT, 0));
                    final ArrayList<EntityData> entityData = new ArrayList<EntityData>();
                    entityData.add(new EntityData(8, Types1_19.ENTITY_DATA_TYPES.paintingVariantType, ((Protocol1_18_2To1_19)EntityPacketRewriter1_19.this.protocol).getMappingData().getPaintingMappings().getNewIdOrDefault(motive, 0)));
                    entityDataPacket.write(Types1_19.ENTITY_DATA_LIST, entityData);
                    entityDataPacket.send(Protocol1_18_2To1_19.class);
                });
            }
        });
        ((Protocol<ClientboundPackets1_18, ClientboundPackets1_19, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_18.ADD_MOB, ClientboundPackets1_19.ADD_ENTITY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.handler(wrapper -> {
                    final byte yaw = wrapper.read((Type<Byte>)Types.BYTE);
                    final byte pitch = wrapper.read((Type<Byte>)Types.BYTE);
                    wrapper.write(Types.BYTE, pitch);
                    wrapper.write(Types.BYTE, yaw);
                    return;
                });
                this.map((Type<Object>)Types.BYTE);
                this.create(Types.VAR_INT, 0);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.handler(EntityPacketRewriter1_19.this.trackerHandler());
            }
        });
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_18.UPDATE_MOB_EFFECT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BYTE);
                this.create(Types.OPTIONAL_NAMED_COMPOUND_TAG, null);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_18.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map(Types.STRING_ARRAY);
                this.map(Types.NAMED_COMPOUND_TAG);
                this.handler(wrapper -> {
                    final CompoundTag tag = wrapper.get(Types.NAMED_COMPOUND_TAG, 0);
                    tag.put("minecraft:chat_type", ((Protocol1_18_2To1_19)EntityPacketRewriter1_19.this.protocol).getMappingData().chatRegistry());
                    final ListTag<CompoundTag> dimensions = TagUtil.getRegistryEntries(tag, "dimension_type");
                    final HashMap dimensionDataMap = new HashMap<String, DimensionData>(dimensions.size());
                    final HashMap dimensionsMap = new HashMap<CompoundTag, String>(dimensions.size());
                    dimensions.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final CompoundTag dimension = iterator.next();
                        final NumberTag idTag = dimension.getNumberTag("id");
                        final CompoundTag element = dimension.getCompoundTag("element");
                        final String name = dimension.getStringTag("name").getValue();
                        EntityPacketRewriter1_19.this.addMonsterSpawnData(element);
                        dimensionDataMap.put(Key.stripMinecraftNamespace(name), new DimensionDataImpl(idTag.asInt(), element));
                        dimensionsMap.put(element.copy(), name);
                    }
                    EntityPacketRewriter1_19.this.tracker(wrapper.user()).setDimensions((Map<String, DimensionData>)dimensionDataMap);
                    final DimensionRegistryStorage registryStorage = wrapper.user().get(DimensionRegistryStorage.class);
                    registryStorage.setDimensions((Map<CompoundTag, String>)dimensionsMap);
                    EntityPacketRewriter1_19.this.writeDimensionKey(wrapper, registryStorage);
                    return;
                });
                this.map(Types.STRING);
                this.map((Type<Object>)Types.LONG);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BOOLEAN);
                this.create(Types.OPTIONAL_GLOBAL_POSITION, null);
                this.handler(EntityPacketRewriter1_19.this.playerTrackerHandler());
                this.handler(EntityPacketRewriter1_19.this.worldDataTrackerHandlerByKey());
                this.handler(EntityPacketRewriter1_19.this.biomeSizeTracker());
                this.handler(wrapper -> {
                    final PacketWrapper displayPreviewPacket = wrapper.create(ClientboundPackets1_19.SET_DISPLAY_CHAT_PREVIEW);
                    displayPreviewPacket.write(Types.BOOLEAN, false);
                    displayPreviewPacket.scheduleSend(Protocol1_18_2To1_19.class);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_18.RESPAWN, new PacketHandlers() {
            public void register() {
                this.handler(wrapper -> EntityPacketRewriter1_19.this.writeDimensionKey(wrapper, wrapper.user().get(DimensionRegistryStorage.class)));
                this.map(Types.STRING);
                this.map((Type<Object>)Types.LONG);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BOOLEAN);
                this.create(Types.OPTIONAL_GLOBAL_POSITION, null);
                this.handler(EntityPacketRewriter1_19.this.worldDataTrackerHandlerByKey());
            }
        });
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_18.PLAYER_INFO, wrapper -> {
            final int action = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            for (int entries = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < entries; ++i) {
                wrapper.passthrough(Types.UUID);
                if (action == 0) {
                    wrapper.passthrough(Types.STRING);
                    for (int properties = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < properties; ++j) {
                        wrapper.passthrough(Types.STRING);
                        wrapper.passthrough(Types.STRING);
                        wrapper.passthrough(Types.OPTIONAL_STRING);
                    }
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    final JsonElement displayName = wrapper.read(Types.OPTIONAL_COMPONENT);
                    if (!Protocol1_18_2To1_19.isTextComponentNull(displayName)) {
                        wrapper.write(Types.OPTIONAL_COMPONENT, displayName);
                    }
                    else {
                        wrapper.write(Types.OPTIONAL_COMPONENT, null);
                    }
                    wrapper.write(Types.OPTIONAL_PROFILE_KEY, null);
                }
                else if (action == 1 || action == 2) {
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                }
                else if (action == 3) {
                    final JsonElement displayName2 = wrapper.read(Types.OPTIONAL_COMPONENT);
                    if (!Protocol1_18_2To1_19.isTextComponentNull(displayName2)) {
                        wrapper.write(Types.OPTIONAL_COMPONENT, displayName2);
                    }
                    else {
                        wrapper.write(Types.OPTIONAL_COMPONENT, null);
                    }
                }
            }
        });
    }
    
    private void writeDimensionKey(final PacketWrapper wrapper, final DimensionRegistryStorage registryStorage) {
        final CompoundTag currentDimension = wrapper.read(Types.NAMED_COMPOUND_TAG);
        this.addMonsterSpawnData(currentDimension);
        String dimensionKey = registryStorage.dimensionKey(currentDimension);
        if (dimensionKey == null) {
            if (!Via.getConfig().isSuppressConversionWarnings()) {
                ((Protocol1_18_2To1_19)this.protocol).getLogger().warning("The server tried to send dimension data from a dimension the client wasn't told about on join. Plugins and mods have to make sure they are not creating new dimension types while players are online, and proxies need to make sure they don't scramble dimension data. Received dimension: " + currentDimension + ". Known dimensions: " + registryStorage.dimensions());
            }
            dimensionKey = registryStorage.dimensions().entrySet().stream().map(it -> new Pair(it, Maps.difference((Map)currentDimension.getValue(), (Map)it.getKey().getValue()).entriesInCommon())).filter(it -> it.value().containsKey("min_y") && it.value().containsKey("height")).max(Comparator.comparingInt(it -> it.value().size())).orElseThrow(() -> new IllegalArgumentException("Dimension not found in registry data from join packet: " + currentDimension)).key().getValue();
        }
        wrapper.write(Types.STRING, dimensionKey);
    }
    
    private int to3dId(final int id) {
        return switch (id) {
            case -1 -> 1;
            case 2 -> 2;
            case 0 -> 3;
            case 1 -> 4;
            case 3 -> 5;
            default -> throw new IllegalArgumentException("Unknown 2d id: " + id);
        };
    }
    
    private void addMonsterSpawnData(final CompoundTag dimension) {
        dimension.put("monster_spawn_block_light_limit", new IntTag(0));
        dimension.put("monster_spawn_light_level", new IntTag(11));
    }
    
    @Override
    protected void registerRewrites() {
        final EntityDataFilter.Builder filter = this.filter();
        final EntityDataTypes1_19 entity_DATA_TYPES = Types1_19.ENTITY_DATA_TYPES;
        Objects.requireNonNull(entity_DATA_TYPES);
        filter.mapDataType(entity_DATA_TYPES::byId);
        this.filter().dataType(Types1_19.ENTITY_DATA_TYPES.particleType).handler((event, data) -> {
            final Particle particle = (Particle)data.getValue();
            final ParticleMappings particleMappings = ((Protocol1_18_2To1_19)this.protocol).getMappingData().getParticleMappings();
            if (particle.id() == particleMappings.id("vibration")) {
                particle.getArguments().remove(0);
                final String resourceLocation = Key.stripMinecraftNamespace(particle.getArgument(0).getValue());
                if (resourceLocation.equals("entity")) {
                    particle.getArguments().add(2, new Particle.ParticleData<Object>((Type<Object>)Types.FLOAT, 0.0f));
                }
            }
            ((Protocol1_18_2To1_19)this.protocol).getParticleRewriter().rewriteParticle(event.user(), particle);
            return;
        });
        this.registerEntityDataTypeHandler(Types1_19.ENTITY_DATA_TYPES.itemType, Types1_19.ENTITY_DATA_TYPES.optionalBlockStateType, null);
        this.registerBlockStateHandler(EntityTypes1_19.ABSTRACT_MINECART, 11);
        this.filter().type(EntityTypes1_19.CAT).index(19).mapDataType(typeId -> Types1_19.ENTITY_DATA_TYPES.catVariantType);
    }
    
    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_19.getTypeFromId(type);
    }
}
