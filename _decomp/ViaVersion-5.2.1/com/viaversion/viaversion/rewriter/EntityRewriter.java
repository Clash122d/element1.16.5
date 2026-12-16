// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import java.util.logging.Level;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Comparator;
import com.viaversion.viaversion.api.Via;
import java.util.Map;
import com.viaversion.viaversion.data.entity.DimensionDataImpl;
import com.viaversion.viaversion.util.Key;
import java.util.HashMap;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.util.TagUtil;
import com.viaversion.viaversion.api.data.entity.DimensionData;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.api.data.Int2IntMapMappings;
import com.viaversion.viaversion.api.data.FullMappings;
import java.util.Iterator;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.data.entity.TrackedEntity;
import java.util.Collection;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEventImpl;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import com.viaversion.viaversion.api.data.Mappings;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataFilter;
import java.util.List;
import com.viaversion.viaversion.api.rewriter.RewriterBase;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public abstract class EntityRewriter<C extends ClientboundPacketType, T extends Protocol<C, ?, ?, ?>> extends RewriterBase<T> implements com.viaversion.viaversion.api.rewriter.EntityRewriter<T>
{
    protected final List<EntityDataFilter> entityDataFilters;
    protected final boolean trackMappedType;
    protected Mappings typeMappings;
    
    protected EntityRewriter(final T protocol) {
        this(protocol, true);
    }
    
    protected EntityRewriter(final T protocol, final boolean trackMappedType) {
        super(protocol);
        this.entityDataFilters = new ArrayList<EntityDataFilter>();
        this.trackMappedType = trackMappedType;
        protocol.put(this);
    }
    
    public EntityDataFilter.Builder filter() {
        return new EntityDataFilter.Builder(this);
    }
    
    public void registerFilter(final EntityDataFilter filter) {
        Preconditions.checkArgument(!this.entityDataFilters.contains(filter));
        this.entityDataFilters.add(filter);
    }
    
    @Override
    public void handleEntityData(final int entityId, final List<EntityData> dataList, final UserConnection connection) {
        final TrackedEntity entity = this.tracker(connection).entity(entityId);
        final EntityType type = (entity != null) ? entity.entityType() : null;
        for (int size = dataList.size(), i = 0; i < size; ++i) {
            final EntityData entityData = dataList.get(i);
            EntityDataHandlerEvent event = null;
            for (final EntityDataFilter filter : this.entityDataFilters) {
                if (!filter.isFiltered(type, entityData)) {
                    continue;
                }
                if (event == null) {
                    event = new EntityDataHandlerEventImpl(connection, entity, entityId, entityData, dataList);
                }
                try {
                    filter.handler().handle(event, entityData);
                }
                catch (final Exception e) {
                    this.logException(e, type, dataList, entityData);
                    dataList.remove(i--);
                    --size;
                    break;
                }
                if (event.cancelled()) {
                    dataList.remove(i--);
                    --size;
                    break;
                }
            }
            if (event != null && event.hasExtraData()) {
                dataList.addAll(event.extraData());
            }
        }
        if (entity != null) {
            entity.sentEntityData(true);
        }
    }
    
    @Override
    public int newEntityId(final int id) {
        return (this.typeMappings != null) ? this.typeMappings.getNewIdOrDefault(id, id) : id;
    }
    
    @Override
    public String mappedEntityIdentifier(final String identifier) {
        final Mappings typeMappings = this.typeMappings;
        if (typeMappings instanceof final FullMappings fullMappings) {
            final String mappedIdentifier = fullMappings.mappedIdentifier(identifier);
            if (mappedIdentifier != null) {
                return mappedIdentifier;
            }
        }
        return identifier;
    }
    
    public void mapEntityType(final EntityType type, final EntityType mappedType) {
        Preconditions.checkArgument(type.getClass() != mappedType.getClass(), (Object)"EntityTypes should not be of the same class/enum");
        this.mapEntityType(type.getId(), mappedType.getId());
    }
    
    protected void mapEntityType(final int id, final int mappedId) {
        if (this.typeMappings == null) {
            this.typeMappings = Int2IntMapMappings.of();
        }
        this.typeMappings.setNewId(id, mappedId);
    }
    
    public void mapTypes() {
        Preconditions.checkArgument(this.typeMappings == null, (Object)"Type mappings have already been set - manual type mappings should be set *after* this");
        Preconditions.checkNotNull((Object)this.protocol.getMappingData().getEntityMappings(), (Object)"Protocol does not have entity mappings");
        this.typeMappings = this.protocol.getMappingData().getEntityMappings();
    }
    
    public void registerEntityDataTypeHandler(final EntityDataType itemType, final EntityDataType blockStateType, final EntityDataType particleType) {
        this.registerEntityDataTypeHandler(itemType, null, blockStateType, particleType, null);
    }
    
    public void registerEntityDataTypeHandler(final EntityDataType itemType, final EntityDataType blockStateType, final EntityDataType optionalBlockStateType, final EntityDataType particleType, final EntityDataType particlesType) {
        this.registerEntityDataTypeHandler(itemType, blockStateType, optionalBlockStateType, particleType, particlesType, null, null);
    }
    
    public void registerEntityDataTypeHandler(final EntityDataType itemType, final EntityDataType blockStateType, final EntityDataType optionalBlockStateType, final EntityDataType particleType, final EntityDataType particlesType, final EntityDataType componentType, final EntityDataType optionalComponentType) {
        this.filter().handler((event, data) -> {
            final EntityDataType type = data.dataType();
            if (type == itemType) {
                data.setValue(this.protocol.getItemRewriter().handleItemToClient(event.user(), data.value()));
            }
            else if (type == blockStateType) {
                final int value = data.value();
                data.setValue(this.protocol.getMappingData().getNewBlockStateId(value));
            }
            else if (type == optionalBlockStateType) {
                final int value2 = data.value();
                if (value2 != 0) {
                    data.setValue(this.protocol.getMappingData().getNewBlockStateId(value2));
                }
            }
            else if (type == particleType) {
                this.protocol.getParticleRewriter().rewriteParticle(event.user(), data.value());
            }
            else if (type == particlesType) {
                final Particle[] array;
                final Particle[] particles = array = data.value();
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final Particle particle = array[i];
                    this.protocol.getParticleRewriter().rewriteParticle(event.user(), particle);
                }
            }
            else if ((type == componentType || type == optionalComponentType) && this.protocol.getComponentRewriter() != null) {
                final Tag component = data.value();
                this.protocol.getComponentRewriter().processTag(event.user(), component);
            }
        });
    }
    
    public void registerBlockStateHandler(final EntityType entityType, final int index) {
        this.filter().type(entityType).index(index).handler((event, data) -> {
            final int state = (int)data.getValue();
            data.setValue(this.protocol.getMappingData().getNewBlockStateId(state));
        });
    }
    
    public void registerTracker(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough(Types.UUID);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            this.trackerHandler().handle(wrapper);
        });
    }
    
    public void registerTrackerWithData(final C packetType, final EntityType fallingBlockType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.INT);
                this.handler(EntityRewriter.this.trackerHandler());
                this.handler(wrapper -> {
                    final Object val$fallingBlockType = fallingBlockType;
                    final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final EntityType entityType = EntityRewriter.this.tracker(wrapper.user()).entityType(entityId);
                    if (entityType == fallingBlockType) {
                        wrapper.set(Types.INT, 0, EntityRewriter.this.protocol.getMappingData().getNewBlockStateId(wrapper.get((Type<Integer>)Types.INT, 0)));
                    }
                });
            }
        });
    }
    
    public void registerTrackerWithData1_19(final C packetType, final EntityType fallingBlockType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            final int entityId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            wrapper.passthrough(Types.UUID);
            final int entityTypeId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            final int data = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final EntityType entityType = this.trackAndRewrite(wrapper, entityTypeId, entityId);
            if (this.protocol.getMappingData() != null && entityType == fallingBlockType) {
                final int mappedBlockStateId = this.protocol.getMappingData().getNewBlockStateId(data);
                wrapper.set(Types.VAR_INT, 2, mappedBlockStateId);
            }
        });
    }
    
    public void registerTracker(final C packetType, final EntityType entityType, final Type<Integer> intType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            final int entityId = wrapper.passthrough((Type<Integer>)intType);
            this.tracker(wrapper.user()).addEntity(entityId, entityType);
        });
    }
    
    public void registerTracker(final C packetType, final EntityType entityType) {
        this.registerTracker(packetType, entityType, Types.VAR_INT);
    }
    
    public void registerRemoveEntities(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            final int[] entityIds = wrapper.passthrough(Types.VAR_INT_ARRAY_PRIMITIVE);
            final EntityTracker entityTracker = this.tracker(wrapper.user());
            final int[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final int entity = array[i];
                entityTracker.removeEntity(entity);
            }
        });
    }
    
    public void registerSetEntityData(final C packetType, final Type<List<EntityData>> dataType, final Type<List<EntityData>> mappedDataType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            final int entityId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            List<EntityData> entityData;
            if (dataType != null) {
                entityData = wrapper.read((Type<List<EntityData>>)dataType);
                wrapper.write(mappedDataType, entityData);
            }
            else {
                entityData = wrapper.passthrough((Type<List<EntityData>>)mappedDataType);
            }
            this.handleEntityData(entityId, entityData, wrapper.user());
        });
    }
    
    public void registerSetEntityData(final C packetType, final Type<List<EntityData>> dataType) {
        this.registerSetEntityData(packetType, null, dataType);
    }
    
    public void clearEntities(final UserConnection connection) {
        final EntityTracker tracker = this.tracker(connection);
        tracker.clearEntities();
    }
    
    public PacketHandler trackerHandler() {
        return this.trackerAndRewriterHandler(null);
    }
    
    public PacketHandler playerTrackerHandler() {
        return wrapper -> this.trackPlayer(wrapper.user(), wrapper.get((Type<Integer>)Types.INT, 0));
    }
    
    public void trackPlayer(final UserConnection connection, final int entityId) {
        final EntityTracker tracker = this.tracker(connection);
        tracker.setClientEntityId(entityId);
        tracker.addEntity(entityId, tracker.playerType());
    }
    
    public PacketHandler worldDataTrackerHandler(final int nbtIndex) {
        return wrapper -> {
            final EntityTracker tracker = this.tracker(wrapper.user());
            final CompoundTag registryData = wrapper.get(Types.NAMED_COMPOUND_TAG, nbtIndex);
            final NumberTag height = registryData.getNumberTag("height");
            if (height != null) {
                final int blockHeight = height.asInt();
                tracker.setCurrentWorldSectionHeight(blockHeight >> 4);
            }
            else {
                this.protocol.getLogger().warning("Height missing in dimension data: " + registryData);
            }
            final NumberTag minY = registryData.getNumberTag("min_y");
            if (minY != null) {
                tracker.setCurrentMinY(minY.asInt());
            }
            else {
                this.protocol.getLogger().warning("Min Y missing in dimension data: " + registryData);
            }
            final String world = wrapper.get(Types.STRING, 0);
            if (tracker.currentWorld() != null && !tracker.currentWorld().equals(world)) {
                tracker.clearEntities();
            }
            tracker.setCurrentWorld(world);
        };
    }
    
    public PacketHandler worldDataTrackerHandlerByKey() {
        return wrapper -> {
            final EntityTracker tracker = this.tracker(wrapper.user());
            final String dimensionKey = wrapper.get(Types.STRING, 0);
            DimensionData dimensionData = tracker.dimensionData(dimensionKey);
            if (dimensionData == null) {
                this.protocol.getLogger().severe("Dimension data missing for dimension: " + dimensionKey + ", falling back to overworld");
                dimensionData = tracker.dimensionData("minecraft:overworld");
                Preconditions.checkNotNull((Object)dimensionData, (Object)"Overworld data missing");
            }
            tracker.setCurrentWorldSectionHeight(dimensionData.height() >> 4);
            tracker.setCurrentMinY(dimensionData.minY());
            final String world = wrapper.get(Types.STRING, 1);
            if (tracker.currentWorld() != null && !tracker.currentWorld().equals(world)) {
                tracker.clearEntities();
            }
            tracker.setCurrentWorld(world);
        };
    }
    
    public PacketHandler worldDataTrackerHandlerByKey1_20_5(final int dimensionIdIndex) {
        return wrapper -> {
            final int dimensionId = wrapper.get((Type<Integer>)Types.VAR_INT, dimensionIdIndex);
            final String world = wrapper.get(Types.STRING, 0);
            this.trackWorldDataByKey1_20_5(wrapper.user(), dimensionId, world);
        };
    }
    
    public void trackWorldDataByKey1_20_5(final UserConnection connection, final int dimensionId, final String world) {
        final EntityTracker tracker = this.tracker(connection);
        DimensionData dimensionData = tracker.dimensionData(dimensionId);
        if (dimensionData == null) {
            this.protocol.getLogger().severe("Dimension data missing for dimension: " + dimensionId + ", falling back to overworld");
            dimensionData = tracker.dimensionData("overworld");
            Preconditions.checkNotNull((Object)dimensionData, (Object)"Overworld data missing");
        }
        tracker.setCurrentWorldSectionHeight(dimensionData.height() >> 4);
        tracker.setCurrentMinY(dimensionData.minY());
        if (tracker.currentWorld() != null && !tracker.currentWorld().equals(world)) {
            tracker.clearEntities();
        }
        tracker.setCurrentWorld(world);
    }
    
    public PacketHandler biomeSizeTracker() {
        return wrapper -> this.trackBiomeSize(wrapper.user(), wrapper.get(Types.NAMED_COMPOUND_TAG, 0));
    }
    
    public PacketHandler configurationBiomeSizeTracker() {
        return wrapper -> this.trackBiomeSize(wrapper.user(), wrapper.get(Types.COMPOUND_TAG, 0));
    }
    
    public void trackBiomeSize(final UserConnection connection, final CompoundTag registry) {
        final ListTag<?> biomes = TagUtil.getRegistryEntries(registry, "worldgen/biome");
        this.tracker(connection).setBiomesSent(biomes.size());
    }
    
    public PacketHandler dimensionDataHandler() {
        return wrapper -> this.cacheDimensionData(wrapper.user(), wrapper.get(Types.NAMED_COMPOUND_TAG, 0));
    }
    
    public PacketHandler configurationDimensionDataHandler() {
        return wrapper -> this.cacheDimensionData(wrapper.user(), wrapper.get(Types.COMPOUND_TAG, 0));
    }
    
    public void cacheDimensionData(final UserConnection connection, final CompoundTag registry) {
        final ListTag<CompoundTag> dimensions = TagUtil.getRegistryEntries(registry, "dimension_type");
        final Map<String, DimensionData> dimensionDataMap = new HashMap<String, DimensionData>(dimensions.size());
        for (final CompoundTag dimension : dimensions) {
            final NumberTag idTag = dimension.getNumberTag("id");
            final CompoundTag element = dimension.getCompoundTag("element");
            final String name = dimension.getStringTag("name").getValue();
            dimensionDataMap.put(Key.stripMinecraftNamespace(name), new DimensionDataImpl(idTag.asInt(), element));
        }
        this.tracker(connection).setDimensions(dimensionDataMap);
    }
    
    public EntityType trackAndRewrite(final PacketWrapper wrapper, final int typeId, final int entityId) {
        final int mappedTypeId = this.newEntityId(typeId);
        if (mappedTypeId != typeId) {
            wrapper.set(Types.VAR_INT, 1, mappedTypeId);
        }
        final EntityType entityType = this.typeFromId(this.trackMappedType ? mappedTypeId : typeId);
        if (entityType == null) {
            return null;
        }
        this.tracker(wrapper.user()).addEntity(entityId, entityType);
        return entityType;
    }
    
    public PacketHandler trackerAndRewriterHandler(final Type<List<EntityData>> dataType) {
        return wrapper -> {
            final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
            final int type = wrapper.get((Type<Integer>)Types.VAR_INT, 1);
            this.trackAndRewrite(wrapper, type, entityId);
            if (dataType != null) {
                this.handleEntityData(entityId, wrapper.get((Type<List<EntityData>>)dataType, 0), wrapper.user());
            }
        };
    }
    
    public PacketHandler trackerAndRewriterHandler(final Type<List<EntityData>> dataType, final EntityType entityType) {
        return wrapper -> {
            final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
            this.tracker(wrapper.user()).addEntity(entityId, entityType);
            if (dataType != null) {
                this.handleEntityData(entityId, wrapper.get((Type<List<EntityData>>)dataType, 0), wrapper.user());
            }
        };
    }
    
    public PacketHandler objectTrackerHandler() {
        return wrapper -> {
            final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
            final byte type = wrapper.get((Type<Byte>)Types.BYTE, 0);
            final EntityType entType = this.objectTypeFromId(type);
            if (entType != null) {
                this.tracker(wrapper.user()).addEntity(entityId, entType);
            }
        };
    }
    
    private void logException(final Exception e, final EntityType type, final List<EntityData> entityDataList, final EntityData entityData) {
        if (!Via.getConfig().isSuppressMetadataErrors() || Via.getManager().isDebug()) {
            this.protocol.getLogger().severe("An error occurred in entity data handler " + this.getClass().getSimpleName() + " for " + ((type != null) ? type.name() : "untracked") + " entity type: " + entityData);
            this.protocol.getLogger().severe(entityDataList.stream().sorted(Comparator.comparingInt(EntityData::id)).map((Function<? super Object, ?>)EntityData::toString).collect((Collector<? super Object, ?, String>)Collectors.joining("\n", "Full entity data: ", "")));
            this.protocol.getLogger().log(Level.SEVERE, "Error: ", e);
        }
    }
}
