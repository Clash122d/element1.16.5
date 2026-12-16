// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_13_2to1_14.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_14;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataFilter;
import com.viaversion.viaversion.api.minecraft.VillagerData;
import io.netty.buffer.ByteBuf;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import com.viaversion.viaversion.api.Via;
import java.util.Objects;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import java.util.ArrayList;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.storage.EntityTracker1_14;
import com.viaversion.viaversion.api.type.types.version.Types1_14;
import com.viaversion.viaversion.api.type.types.version.Types1_13_2;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ClientboundPackets1_14;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_13;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_14;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.Protocol1_13_2To1_14;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public class EntityPacketRewriter1_14 extends EntityRewriter<ClientboundPackets1_13, Protocol1_13_2To1_14>
{
    public EntityPacketRewriter1_14(final Protocol1_13_2To1_14 protocol) {
        super(protocol);
    }
    
    @Override
    protected void registerPackets() {
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_13.ADD_EXPERIENCE_ORB, wrapper -> {
            final int entityId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            this.tracker(wrapper.user()).addEntity(entityId, EntityTypes1_14.EXPERIENCE_ORB);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_13.ADD_GLOBAL_ENTITY, wrapper -> {
            final int entityId2 = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            if (wrapper.passthrough((Type<Byte>)Types.BYTE) == 1) {
                this.tracker(wrapper.user()).addEntity(entityId2, EntityTypes1_14.LIGHTNING_BOLT);
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_13.ADD_ENTITY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map(Types.BYTE, Types.VAR_INT);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.handler(wrapper -> {
                    final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final int typeId = wrapper.get((Type<Integer>)Types.VAR_INT, 1);
                    final EntityTypes1_13.EntityType type1_13 = EntityTypes1_13.getTypeFromId(typeId, true);
                    if (type1_13 != null) {
                        int typeId2 = EntityPacketRewriter1_14.this.newEntityId(type1_13.getId());
                        final EntityType type1_14 = EntityTypes1_14.getTypeFromId(typeId2);
                        final int data = wrapper.get((Type<Integer>)Types.INT, 0);
                        if (type1_14.is(EntityTypes1_14.FALLING_BLOCK)) {
                            wrapper.set(Types.INT, 0, ((Protocol1_13_2To1_14)EntityPacketRewriter1_14.this.protocol).getMappingData().getNewBlockStateId(data));
                        }
                        else if (type1_14.is(EntityTypes1_14.MINECART)) {
                            switch (data) {
                                case 1: {
                                    EntityTypes1_14.CHEST_MINECART.getId();
                                    break;
                                }
                                case 2: {
                                    EntityTypes1_14.FURNACE_MINECART.getId();
                                    break;
                                }
                                case 3: {
                                    EntityTypes1_14.TNT_MINECART.getId();
                                    break;
                                }
                                case 4: {
                                    EntityTypes1_14.SPAWNER_MINECART.getId();
                                    break;
                                }
                                case 5: {
                                    EntityTypes1_14.HOPPER_MINECART.getId();
                                    break;
                                }
                                case 6: {
                                    EntityTypes1_14.COMMAND_BLOCK_MINECART.getId();
                                    break;
                                }
                                default: {
                                    break;
                                }
                            }
                            final int n;
                            typeId2 = n;
                        }
                        else if ((type1_14.is(EntityTypes1_14.ITEM) && data > 0) || type1_14.isOrHasParent(EntityTypes1_14.ABSTRACT_ARROW)) {
                            if (type1_14.isOrHasParent(EntityTypes1_14.ABSTRACT_ARROW)) {
                                wrapper.set(Types.INT, 0, data - 1);
                            }
                            final PacketWrapper velocity = wrapper.create(ClientboundPackets1_14.SET_ENTITY_MOTION);
                            velocity.write(Types.VAR_INT, entityId);
                            velocity.write((Type<Object>)Types.SHORT, wrapper.get((Type<T>)Types.SHORT, 0));
                            velocity.write((Type<Object>)Types.SHORT, wrapper.get((Type<T>)Types.SHORT, 1));
                            velocity.write((Type<Object>)Types.SHORT, wrapper.get((Type<T>)Types.SHORT, 2));
                            velocity.scheduleSend(Protocol1_13_2To1_14.class);
                        }
                        wrapper.user().getEntityTracker(Protocol1_13_2To1_14.class).addEntity(entityId, type1_14);
                        wrapper.set(Types.VAR_INT, 1, typeId2);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_13.ADD_MOB, new PacketHandlers() {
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
                this.map(Types1_13_2.ENTITY_DATA_LIST, Types1_14.ENTITY_DATA_LIST);
                this.handler(wrapper -> {
                    final int entityType = wrapper.get((Type<Integer>)Types.VAR_INT, 1);
                    if (EntityTypes1_13.getTypeFromId(entityType, false) == null) {
                        wrapper.cancel();
                    }
                    else {
                        EntityPacketRewriter1_14.this.trackerAndRewriterHandler(Types1_14.ENTITY_DATA_LIST).handle(wrapper);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_13.ADD_PAINTING, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.BLOCK_POSITION1_8, Types.BLOCK_POSITION1_14);
                this.map((Type<Object>)Types.BYTE);
                this.handler(wrapper -> EntityPacketRewriter1_14.this.tracker(wrapper.user()).addEntity(wrapper.get((Type<Integer>)Types.VAR_INT, 0), EntityTypes1_14.PAINTING));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_13.ADD_PLAYER, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.UUID);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map(Types1_13_2.ENTITY_DATA_LIST, Types1_14.ENTITY_DATA_LIST);
                this.handler(EntityPacketRewriter1_14.this.trackerAndRewriterHandler(Types1_14.ENTITY_DATA_LIST, EntityTypes1_14.PLAYER));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_13.ANIMATE, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final short animation = wrapper.passthrough((Type<Short>)Types.UNSIGNED_BYTE);
                    if (animation == 2) {
                        final EntityTracker1_14 tracker = wrapper.user().getEntityTracker(Protocol1_13_2To1_14.class);
                        final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                        tracker.setSleeping(entityId, false);
                        final PacketWrapper entityDataPacket = wrapper.create(ClientboundPackets1_14.SET_ENTITY_DATA);
                        entityDataPacket.write(Types.VAR_INT, entityId);
                        final ArrayList<EntityData> entityDataList = new ArrayList<EntityData>();
                        if (tracker.clientEntityId() != entityId) {
                            entityDataList.add(new EntityData(6, Types1_14.ENTITY_DATA_TYPES.poseType, EntityPacketRewriter1_14.recalculatePlayerPose(entityId, tracker)));
                        }
                        entityDataList.add(new EntityData(12, Types1_14.ENTITY_DATA_TYPES.optionalBlockPositionType, null));
                        entityDataPacket.write(Types1_14.ENTITY_DATA_LIST, entityDataList);
                        entityDataPacket.scheduleSend(Protocol1_13_2To1_14.class);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_13.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final ClientWorld clientChunks = wrapper.user().getClientWorld(Protocol1_13_2To1_14.class);
                    final int dimensionId = wrapper.get((Type<Integer>)Types.INT, 1);
                    clientChunks.setEnvironment(dimensionId);
                    return;
                });
                this.handler(EntityPacketRewriter1_14.this.playerTrackerHandler());
                this.handler(wrapper -> {
                    final short difficulty = wrapper.read((Type<Short>)Types.UNSIGNED_BYTE);
                    final PacketWrapper difficultyPacket = wrapper.create(ClientboundPackets1_14.CHANGE_DIFFICULTY);
                    difficultyPacket.write(Types.UNSIGNED_BYTE, difficulty);
                    difficultyPacket.write(Types.BOOLEAN, false);
                    difficultyPacket.scheduleSend(EntityPacketRewriter1_14.this.protocol.getClass());
                    wrapper.passthrough((Type<Object>)Types.UNSIGNED_BYTE);
                    wrapper.passthrough(Types.STRING);
                    wrapper.write(Types.VAR_INT, 64);
                    return;
                });
                this.handler(wrapper -> {
                    wrapper.send(Protocol1_13_2To1_14.class);
                    wrapper.cancel();
                    WorldPacketRewriter1_14.sendViewDistancePacket(wrapper.user());
                });
            }
        });
        ((Protocol<ClientboundPackets1_13, ClientboundPackets1_14, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_13.PLAYER_SLEEP, ClientboundPackets1_14.SET_ENTITY_DATA, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final EntityTracker1_14 tracker = wrapper.user().getEntityTracker(Protocol1_13_2To1_14.class);
                    final int entityId = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    tracker.setSleeping(entityId, true);
                    final BlockPosition position = wrapper.read(Types.BLOCK_POSITION1_8);
                    final ArrayList<EntityData> entityDataList = new ArrayList<EntityData>();
                    entityDataList.add(new EntityData(12, Types1_14.ENTITY_DATA_TYPES.optionalBlockPositionType, position));
                    if (tracker.clientEntityId() != entityId) {
                        entityDataList.add(new EntityData(6, Types1_14.ENTITY_DATA_TYPES.poseType, EntityPacketRewriter1_14.recalculatePlayerPose(entityId, tracker)));
                    }
                    wrapper.write(Types1_14.ENTITY_DATA_LIST, entityDataList);
                });
            }
        });
        ((EntityRewriter<ClientboundPackets1_13, T>)this).registerRemoveEntities(ClientboundPackets1_13.REMOVE_ENTITIES);
        ((EntityRewriter<ClientboundPackets1_13, T>)this).registerSetEntityData(ClientboundPackets1_13.SET_ENTITY_DATA, Types1_13_2.ENTITY_DATA_LIST, Types1_14.ENTITY_DATA_LIST);
    }
    
    @Override
    protected void registerRewrites() {
        final EntityDataFilter.Builder filter = this.filter();
        final EntityDataTypes1_14 entity_DATA_TYPES = Types1_14.ENTITY_DATA_TYPES;
        Objects.requireNonNull(entity_DATA_TYPES);
        filter.mapDataType(entity_DATA_TYPES::byId);
        this.registerEntityDataTypeHandler(Types1_14.ENTITY_DATA_TYPES.itemType, Types1_14.ENTITY_DATA_TYPES.optionalBlockStateType, Types1_14.ENTITY_DATA_TYPES.particleType);
        this.filter().type(EntityTypes1_14.ENTITY).addIndex(6);
        this.registerBlockStateHandler(EntityTypes1_14.ABSTRACT_MINECART, 10);
        this.filter().type(EntityTypes1_14.LIVING_ENTITY).addIndex(12);
        this.filter().type(EntityTypes1_14.LIVING_ENTITY).index(8).handler((event, data) -> {
            final float value = ((Number)data.getValue()).floatValue();
            if (Float.isNaN(value) && Via.getConfig().is1_14HealthNaNFix()) {
                data.setValue(1.0f);
            }
            return;
        });
        this.filter().type(EntityTypes1_14.MOB).index(13).handler((event, data) -> {
            final EntityTracker1_14 tracker = this.tracker(event.user());
            final int entityId = event.entityId();
            tracker.setInsentientData(entityId, (byte)((((Number)data.getValue()).byteValue() & 0xFFFFFFFB) | (tracker.getInsentientData(entityId) & 0x4)));
            data.setValue(tracker.getInsentientData(entityId));
            return;
        });
        this.filter().type(EntityTypes1_14.PLAYER).handler((event, data) -> {
            final EntityTracker1_14 tracker2 = this.tracker(event.user());
            final int entityId2 = event.entityId();
            if (entityId2 != tracker2.clientEntityId()) {
                if (data.id() == 0) {
                    final byte flags = ((Number)data.getValue()).byteValue();
                    tracker2.setEntityFlags(entityId2, flags);
                }
                else if (data.id() == 7) {
                    tracker2.setRiptide(entityId2, (((Number)data.getValue()).byteValue() & 0x4) != 0x0);
                }
                if (data.id() == 0 || data.id() == 7) {
                    event.createExtraData(new EntityData(6, Types1_14.ENTITY_DATA_TYPES.poseType, recalculatePlayerPose(entityId2, tracker2)));
                }
            }
            return;
        });
        this.filter().type(EntityTypes1_14.ZOMBIE).handler((event, data) -> {
            if (data.id() == 16) {
                final EntityTracker1_14 tracker3 = this.tracker(event.user());
                final int entityId3 = event.entityId();
                tracker3.setInsentientData(entityId3, (byte)((tracker3.getInsentientData(entityId3) & 0xFFFFFFFB) | (data.getValue() ? 4 : 0)));
                event.createExtraData(new EntityData(13, Types1_14.ENTITY_DATA_TYPES.byteType, tracker3.getInsentientData(entityId3)));
                event.cancel();
            }
            else if (data.id() > 16) {
                data.setId(data.id() - 1);
            }
            return;
        });
        this.filter().type(EntityTypes1_14.HORSE).index(18).handler((event, data) -> {
            event.cancel();
            final int armorType = data.value();
            Item armorItem = null;
            if (armorType == 1) {
                armorItem = new DataItem(((Protocol1_13_2To1_14)this.protocol).getMappingData().getNewItemId(727), (byte)1, null);
            }
            else if (armorType == 2) {
                armorItem = new DataItem(((Protocol1_13_2To1_14)this.protocol).getMappingData().getNewItemId(728), (byte)1, null);
            }
            else if (armorType == 3) {
                armorItem = new DataItem(((Protocol1_13_2To1_14)this.protocol).getMappingData().getNewItemId(729), (byte)1, null);
            }
            final PacketWrapper equipmentPacket = PacketWrapper.create(ClientboundPackets1_14.SET_EQUIPPED_ITEM, null, event.user());
            equipmentPacket.write(Types.VAR_INT, event.entityId());
            equipmentPacket.write(Types.VAR_INT, 4);
            equipmentPacket.write(Types.ITEM1_13_2, armorItem);
            try {
                equipmentPacket.scheduleSend(Protocol1_13_2To1_14.class);
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
            return;
        });
        this.filter().type(EntityTypes1_14.VILLAGER).index(15).handler((event, data) -> data.setTypeAndValue(Types1_14.ENTITY_DATA_TYPES.villagerDatatType, new VillagerData(2, getNewProfessionId(data.value()), 0)));
        this.filter().type(EntityTypes1_14.ZOMBIE_VILLAGER).index(18).handler((event, data) -> data.setTypeAndValue(Types1_14.ENTITY_DATA_TYPES.villagerDatatType, new VillagerData(2, getNewProfessionId(data.value()), 0)));
        this.filter().type(EntityTypes1_14.ABSTRACT_ARROW).addIndex(9);
        this.filter().type(EntityTypes1_14.FIREWORK_ROCKET).index(8).handler((event, data) -> {
            data.setDataType(Types1_14.ENTITY_DATA_TYPES.optionalVarIntType);
            if (data.getValue().equals(0)) {
                data.setValue(null);
            }
            return;
        });
        this.filter().type(EntityTypes1_14.ABSTRACT_SKELETON).index(14).handler((event, data) -> {
            final EntityTracker1_14 tracker4 = this.tracker(event.user());
            final int entityId4 = event.entityId();
            tracker4.setInsentientData(entityId4, (byte)((tracker4.getInsentientData(entityId4) & 0xFFFFFFFB) | (data.getValue() ? 4 : 0)));
            event.createExtraData(new EntityData(13, Types1_14.ENTITY_DATA_TYPES.byteType, tracker4.getInsentientData(entityId4)));
            event.cancel();
            return;
        });
        this.filter().type(EntityTypes1_14.ABSTRACT_ILLAGER).handler((event, data) -> {
            if (event.index() == 14) {
                final EntityTracker1_14 tracker5 = this.tracker(event.user());
                final int entityId5 = event.entityId();
                tracker5.setInsentientData(entityId5, (byte)((tracker5.getInsentientData(entityId5) & 0xFFFFFFFB) | ((((Number)data.getValue()).byteValue() != 0) ? 4 : 0)));
                event.createExtraData(new EntityData(13, Types1_14.ENTITY_DATA_TYPES.byteType, tracker5.getInsentientData(entityId5)));
                event.cancel();
            }
            else if (event.index() > 14) {
                data.setId(data.id() - 1);
            }
            return;
        });
        this.filter().type(EntityTypes1_14.OCELOT).removeIndex(17);
        this.filter().type(EntityTypes1_14.OCELOT).removeIndex(16);
        this.filter().type(EntityTypes1_14.OCELOT).removeIndex(15);
        this.filter().type(EntityTypes1_14.ABSTRACT_RAIDER).addIndex(14);
    }
    
    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
        if (Via.getConfig().translateOcelotToCat()) {
            this.mapEntityType(EntityTypes1_13.EntityType.OCELOT, EntityTypes1_14.CAT);
        }
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_14.getTypeFromId(type);
    }
    
    private static boolean isSneaking(final byte flags) {
        return (flags & 0x2) != 0x0;
    }
    
    private static boolean isSwimming(final byte flags) {
        return (flags & 0x10) != 0x0;
    }
    
    private static int getNewProfessionId(final int old) {
        return switch (old) {
            case 0 -> 5;
            case 1 -> 9;
            case 2 -> 4;
            case 3 -> 1;
            case 4 -> 2;
            case 5 -> 11;
            default -> 0;
        };
    }
    
    private static boolean isFallFlying(final int entityFlags) {
        return (entityFlags & 0x80) != 0x0;
    }
    
    public static int recalculatePlayerPose(final int entityId, final EntityTracker1_14 tracker) {
        final byte flags = tracker.getEntityFlags(entityId);
        int pose = 0;
        if (isFallFlying(flags)) {
            pose = 1;
        }
        else if (tracker.isSleeping(entityId)) {
            pose = 2;
        }
        else if (isSwimming(flags)) {
            pose = 3;
        }
        else if (tracker.isRiptide(entityId)) {
            pose = 4;
        }
        else if (isSneaking(flags)) {
            pose = 5;
        }
        return pose;
    }
}
