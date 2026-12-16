// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_10to1_11.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import java.util.Iterator;
import java.util.Optional;
import java.util.logging.Level;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.protocols.v1_10to1_11.data.BlockEntityMappings1_11;
import com.viaversion.viaversion.protocols.v1_10to1_11.data.EntityMappings1_11;
import com.viaversion.viaversion.protocols.v1_10to1_11.storage.EntityTracker1_11;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_11;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import java.util.List;
import com.viaversion.viaversion.api.type.types.version.Types1_9;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_9;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import java.util.ArrayList;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_10;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_10to1_11.Protocol1_10To1_11;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.packet.ClientboundPackets1_9_3;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public class EntityPacketRewriter1_11 extends EntityRewriter<ClientboundPackets1_9_3, Protocol1_10To1_11>
{
    public EntityPacketRewriter1_11(final Protocol1_10To1_11 protocol) {
        super(protocol);
    }
    
    @Override
    protected void registerPackets() {
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_9_3.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_10To1_11.class);
                    final int dimensionId = wrapper.get((Type<Integer>)Types.INT, 1);
                    clientWorld.setEnvironment(dimensionId);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_9_3.RESPAWN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_10To1_11.class);
                    final int dimensionId = wrapper.get((Type<Integer>)Types.INT, 0);
                    if (clientWorld.setEnvironment(dimensionId)) {
                        EntityPacketRewriter1_11.this.tracker(wrapper.user()).clearEntities();
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_9_3.ADD_ENTITY, new PacketHandlers() {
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
                this.handler(EntityPacketRewriter1_11.this.objectTrackerHandler());
                this.handler(wrapper -> {
                    final byte type = wrapper.get((Type<Byte>)Types.BYTE, 0);
                    if (type == EntityTypes1_10.ObjectType.FISHIHNG_HOOK.getId()) {
                        EntityPacketRewriter1_11.this.tryFixFishingHookVelocity(wrapper);
                    }
                    else if (type == EntityTypes1_10.ObjectType.ITEM.getId()) {
                        wrapper.send(Protocol1_10To1_11.class);
                        wrapper.cancel();
                        final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                        final ArrayList<EntityData> list;
                        final ArrayList<EntityData> entityDataList = list = new ArrayList<EntityData>();
                        new EntityData(6, EntityDataTypes1_9.ITEM, new DataItem(1, (byte)1, null));
                        final EntityData entityData;
                        list.add(entityData);
                        final PacketWrapper setItem = PacketWrapper.create(ClientboundPackets1_9_3.SET_ENTITY_DATA, wrapper.user());
                        setItem.write(Types.VAR_INT, entityId);
                        setItem.write(Types1_9.ENTITY_DATA_LIST, entityDataList);
                        setItem.send(Protocol1_10To1_11.class);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_9_3.ADD_MOB, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map(Types.UNSIGNED_BYTE, Types.VAR_INT);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.map(Types1_9.ENTITY_DATA_LIST);
                this.handler(wrapper -> {
                    final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final int type = wrapper.get((Type<Integer>)Types.VAR_INT, 1);
                    final EntityTypes1_11.EntityType entType = EntityPacketRewriter1_11.this.rewriteEntityType(type, wrapper.get(Types1_9.ENTITY_DATA_LIST, 0));
                    if (entType != null) {
                        wrapper.set(Types.VAR_INT, 1, entType.getId());
                        wrapper.user().getEntityTracker(Protocol1_10To1_11.class).addEntity(entityId, entType);
                        EntityPacketRewriter1_11.this.handleEntityData(entityId, wrapper.get(Types1_9.ENTITY_DATA_LIST, 0), wrapper.user());
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_9_3.TAKE_ITEM_ENTITY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> wrapper.write(Types.VAR_INT, 1));
            }
        });
        ((EntityRewriter<ClientboundPackets1_9_3, T>)this).registerSetEntityData(ClientboundPackets1_9_3.SET_ENTITY_DATA, Types1_9.ENTITY_DATA_LIST);
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_9_3.TELEPORT_ENTITY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(wrapper -> {
                    final int entityID = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (Via.getConfig().isHologramPatch()) {
                        final EntityTracker1_11 tracker = wrapper.user().getEntityTracker(Protocol1_10To1_11.class);
                        if (tracker.isHologram(entityID)) {
                            final Double newValue = wrapper.get((Type<Double>)Types.DOUBLE, 1);
                            final Double newValue2 = newValue - Via.getConfig().getHologramYOffset();
                            wrapper.set(Types.DOUBLE, 1, newValue2);
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_9_3.SET_ENTITY_MOTION, wrapper -> {
            final int entityId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            if (this.tracker(wrapper.user()).entityType(entityId) == EntityTypes1_10.EntityType.FISHING_HOOK) {
                this.tryFixFishingHookVelocity(wrapper);
            }
            return;
        });
        ((EntityRewriter<ClientboundPackets1_9_3, T>)this).registerRemoveEntities(ClientboundPackets1_9_3.REMOVE_ENTITIES);
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_9_3.BLOCK_ENTITY_DATA, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map(Types.NAMED_COMPOUND_TAG);
                this.handler(wrapper -> {
                    final CompoundTag tag = wrapper.get(Types.NAMED_COMPOUND_TAG, 0);
                    if (wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0) == 1) {
                        EntityMappings1_11.toClientSpawner(tag);
                    }
                    final StringTag idTag = tag.getStringTag("id");
                    if (idTag != null) {
                        idTag.setValue(BlockEntityMappings1_11.toNewIdentifier(idTag.getValue()));
                    }
                });
            }
        });
    }
    
    @Override
    protected void registerRewrites() {
        this.filter().handler((event, data) -> {
            if (data.getValue() instanceof DataItem) {
                EntityMappings1_11.toClientItem(data.value());
            }
            return;
        });
        this.filter().type(EntityTypes1_11.EntityType.GUARDIAN).index(12).handler((event, data) -> {
            final boolean value = ((byte)data.getValue() & 0x2) == 0x2;
            data.setTypeAndValue(EntityDataTypes1_9.BOOLEAN, value);
            return;
        });
        this.filter().type(EntityTypes1_11.EntityType.ABSTRACT_SKELETON).removeIndex(12);
        this.filter().type(EntityTypes1_11.EntityType.ZOMBIE).handler((event, data) -> {
            if ((event.entityType() == EntityTypes1_11.EntityType.ZOMBIE || event.entityType() == EntityTypes1_11.EntityType.HUSK) && data.id() == 14) {
                event.cancel();
            }
            else if (data.id() == 15) {
                data.setId(14);
            }
            return;
        });
        this.filter().type(EntityTypes1_11.EntityType.ABSTRACT_HORSE).handler((event, data) -> {
            final EntityType type = event.entityType();
            final int id = data.id();
            if (id == 14) {
                event.cancel();
                return;
            }
            else {
                if (id == 16) {
                    data.setId(14);
                }
                else if (id == 17) {
                    data.setId(16);
                }
                if ((!type.is(EntityTypes1_11.EntityType.HORSE) && data.id() == 15) || data.id() == 16) {
                    event.cancel();
                    return;
                }
                else {
                    if ((type == EntityTypes1_11.EntityType.DONKEY || type == EntityTypes1_11.EntityType.MULE) && data.id() == 13) {
                        if (((byte)data.getValue() & 0x8) == 0x8) {
                            event.createExtraData(new EntityData(15, EntityDataTypes1_9.BOOLEAN, true));
                        }
                        else {
                            event.createExtraData(new EntityData(15, EntityDataTypes1_9.BOOLEAN, false));
                        }
                    }
                    return;
                }
            }
        });
        this.filter().type(EntityTypes1_11.EntityType.ARMOR_STAND).index(0).handler((event, data) -> {
            if (!(!Via.getConfig().isHologramPatch())) {
                final EntityData flags = event.dataAtIndex(11);
                final EntityData customName = event.dataAtIndex(2);
                final EntityData customNameVisible = event.dataAtIndex(3);
                if (flags != null && customName != null && customNameVisible != null) {
                    final byte value2 = data.value();
                    if ((value2 & 0x20) == 0x20 && ((byte)flags.getValue() & 0x1) == 0x1 && !((String)customName.getValue()).isEmpty() && (boolean)customNameVisible.getValue()) {
                        final EntityTracker1_11 tracker = this.tracker(event.user());
                        final int entityId = event.entityId();
                        if (tracker.addHologram(entityId)) {
                            final PacketWrapper wrapper = PacketWrapper.create(ClientboundPackets1_9_3.MOVE_ENTITY_POS, null, event.user());
                            wrapper.write(Types.VAR_INT, entityId);
                            wrapper.write(Types.SHORT, (Short)0);
                            wrapper.write(Types.SHORT, (short)(128.0 * (-Via.getConfig().getHologramYOffset() * 32.0)));
                            wrapper.write(Types.SHORT, (Short)0);
                            wrapper.write(Types.BOOLEAN, true);
                            wrapper.send(Protocol1_10To1_11.class);
                        }
                    }
                }
            }
        });
    }
    
    private void tryFixFishingHookVelocity(final PacketWrapper wrapper) {
        final short x = wrapper.read((Type<Short>)Types.SHORT);
        final short y = wrapper.read((Type<Short>)Types.SHORT);
        final short z = wrapper.read((Type<Short>)Types.SHORT);
        wrapper.write(Types.SHORT, (short)(x * 1.33));
        wrapper.write(Types.SHORT, (short)(y * 1.2));
        wrapper.write(Types.SHORT, (short)(z * 1.33));
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_11.getTypeFromId(type, false);
    }
    
    @Override
    public EntityType objectTypeFromId(final int type) {
        return EntityTypes1_11.getTypeFromId(type, true);
    }
    
    public EntityTypes1_11.EntityType rewriteEntityType(final int numType, final List<EntityData> entityData) {
        final EntityTypes1_11.EntityType type = EntityTypes1_11.EntityType.findById(numType);
        if (type == null) {
            return null;
        }
        try {
            if (type.is(EntityTypes1_11.EntityType.GUARDIAN)) {
                final Optional<EntityData> options = this.getById(entityData, 12);
                if (options.isPresent() && ((byte)options.get().getValue() & 0x4) == 0x4) {
                    return EntityTypes1_11.EntityType.ELDER_GUARDIAN;
                }
            }
            if (type.is(EntityTypes1_11.EntityType.SKELETON)) {
                final Optional<EntityData> options = this.getById(entityData, 12);
                if (options.isPresent()) {
                    if ((int)options.get().getValue() == 1) {
                        return EntityTypes1_11.EntityType.WITHER_SKELETON;
                    }
                    if ((int)options.get().getValue() == 2) {
                        return EntityTypes1_11.EntityType.STRAY;
                    }
                }
            }
            if (type.is(EntityTypes1_11.EntityType.ZOMBIE)) {
                final Optional<EntityData> options = this.getById(entityData, 13);
                if (options.isPresent()) {
                    final int value = (int)options.get().getValue();
                    if (value > 0 && value < 6) {
                        entityData.add(new EntityData(16, EntityDataTypes1_9.VAR_INT, value - 1));
                        return EntityTypes1_11.EntityType.ZOMBIE_VILLAGER;
                    }
                    if (value == 6) {
                        return EntityTypes1_11.EntityType.HUSK;
                    }
                }
            }
            if (type.is(EntityTypes1_11.EntityType.HORSE)) {
                final Optional<EntityData> options = this.getById(entityData, 14);
                if (options.isPresent()) {
                    if ((int)options.get().getValue() == 0) {
                        return EntityTypes1_11.EntityType.HORSE;
                    }
                    if ((int)options.get().getValue() == 1) {
                        return EntityTypes1_11.EntityType.DONKEY;
                    }
                    if ((int)options.get().getValue() == 2) {
                        return EntityTypes1_11.EntityType.MULE;
                    }
                    if ((int)options.get().getValue() == 3) {
                        return EntityTypes1_11.EntityType.ZOMBIE_HORSE;
                    }
                    if ((int)options.get().getValue() == 4) {
                        return EntityTypes1_11.EntityType.SKELETON_HORSE;
                    }
                }
            }
        }
        catch (final Exception e) {
            if (!Via.getConfig().isSuppressMetadataErrors() || Via.getManager().isDebug()) {
                ((Protocol1_10To1_11)this.protocol).getLogger().warning("An error occurred with entity type rewriter");
                ((Protocol1_10To1_11)this.protocol).getLogger().warning("Entity data: " + entityData);
                ((Protocol1_10To1_11)this.protocol).getLogger().log(Level.WARNING, "Error: ", e);
            }
        }
        return type;
    }
    
    public Optional<EntityData> getById(final List<EntityData> entityData, final int id) {
        for (final EntityData data : entityData) {
            if (data.id() == id) {
                return Optional.of(data);
            }
        }
        return Optional.empty();
    }
}
