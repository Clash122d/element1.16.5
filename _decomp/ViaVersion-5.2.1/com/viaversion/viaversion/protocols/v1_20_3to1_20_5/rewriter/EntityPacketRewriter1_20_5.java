// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataContainer;
import com.viaversion.viaversion.api.minecraft.item.StructuredItem;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ClientboundPackets1_20_5;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.util.KeyMappings;
import com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator;
import com.viaversion.viaversion.libs.fastutil.ints.IntSet;
import java.util.Iterator;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Attributes1_20_5;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.data.entity.DimensionData;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.storage.AcknowledgedMessagesStorage;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.BannerPatterns1_20_5;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.storage.ArmorTrimStorage;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Set;
import java.util.Arrays;
import com.viaversion.viaversion.libs.fastutil.ints.IntArraySet;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;
import com.viaversion.nbt.tag.Tag;
import java.util.Map;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.util.TagUtil;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ClientboundConfigurationPackets1_20_5;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ClientboundConfigurationPackets1_20_3;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.version.Types1_20_5;
import com.viaversion.viaversion.api.type.types.version.Types1_20_3;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_20_5;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ClientboundPackets1_20_3;
import java.util.UUID;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.Protocol1_20_3To1_20_5;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ClientboundPacket1_20_3;
import com.viaversion.viaversion.rewriter.EntityRewriter;

public final class EntityPacketRewriter1_20_5 extends EntityRewriter<ClientboundPacket1_20_3, Protocol1_20_3To1_20_5>
{
    private static final UUID CREATIVE_BLOCK_INTERACTION_RANGE;
    private static final UUID CREATIVE_ENTITY_INTERACTION_RANGE;
    private static final int CREATIVE_MODE_ID = 1;
    
    public EntityPacketRewriter1_20_5(final Protocol1_20_3To1_20_5 protocol) {
        super(protocol);
    }
    
    public void registerPackets() {
        ((EntityRewriter<ClientboundPackets1_20_3, T>)this).registerTrackerWithData1_19(ClientboundPackets1_20_3.ADD_ENTITY, EntityTypes1_20_5.FALLING_BLOCK);
        ((EntityRewriter<ClientboundPackets1_20_3, T>)this).registerSetEntityData(ClientboundPackets1_20_3.SET_ENTITY_DATA, Types1_20_3.ENTITY_DATA_LIST, Types1_20_5.ENTITY_DATA_LIST);
        ((EntityRewriter<ClientboundPackets1_20_3, T>)this).registerRemoveEntities(ClientboundPackets1_20_3.REMOVE_ENTITIES);
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.SET_EQUIPMENT, wrapper -> {
            final int entityId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final EntityType type = this.tracker(wrapper.user()).entityType(entityId);
            byte slot;
            do {
                slot = wrapper.read((Type<Byte>)Types.BYTE);
                final int rawSlot = slot & 0x7F;
                if (type != null && type.isOrHasParent(EntityTypes1_20_5.ABSTRACT_HORSE) && rawSlot == 4) {
                    final boolean lastSlot = (slot & 0xFFFFFF80) == 0x0;
                    slot = (byte)(lastSlot ? 6 : -122);
                }
                wrapper.write(Types.BYTE, slot);
                final Item item = ((Protocol1_20_3To1_20_5)this.protocol).getItemRewriter().handleItemToClient(wrapper.user(), wrapper.read(Types.ITEM1_20_2));
                wrapper.write(Types1_20_5.ITEM, item);
            } while ((slot & 0xFFFFFF80) != 0x0);
            return;
        });
        ((AbstractProtocol<ClientboundConfigurationPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundConfigurationPackets1_20_3.REGISTRY_DATA, wrapper -> {
            final PacketWrapper knownPacksPacket = wrapper.create(ClientboundConfigurationPackets1_20_5.SELECT_KNOWN_PACKS);
            knownPacksPacket.write(Types.VAR_INT, 0);
            knownPacksPacket.send(Protocol1_20_3To1_20_5.class);
            final CompoundTag registryData = wrapper.read(Types.COMPOUND_TAG);
            this.cacheDimensionData(wrapper.user(), registryData);
            this.trackBiomeSize(wrapper.user(), registryData);
            final ListTag<CompoundTag> dimensionTypes = TagUtil.getRegistryEntries(registryData, "dimension_type");
            dimensionTypes.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final CompoundTag dimensionType = iterator.next();
                final CompoundTag elementTag = dimensionType.getCompoundTag("element");
                final CompoundTag monsterSpawnLightLevel = elementTag.getCompoundTag("monster_spawn_light_level");
                if (monsterSpawnLightLevel != null) {
                    final CompoundTag value = monsterSpawnLightLevel.removeUnchecked("value");
                    monsterSpawnLightLevel.putInt("min_inclusive", value.getInt("min_inclusive"));
                    monsterSpawnLightLevel.putInt("max_inclusive", value.getInt("max_inclusive"));
                }
            }
            final ListTag<CompoundTag> biomes = TagUtil.getRegistryEntries(registryData, "worldgen/biome");
            biomes.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final CompoundTag biome = iterator2.next();
                final CompoundTag effects = biome.getCompoundTag("element").getCompoundTag("effects");
                this.checkSoundTag(effects.getCompoundTag("mood_sound"), "sound");
                this.checkSoundTag(effects.getCompoundTag("additions_sound"), "sound");
                this.checkSoundTag(effects.getCompoundTag("music"), "sound");
                this.checkSoundTag(effects, "ambient_sound");
                final CompoundTag particle = effects.getCompoundTag("particle");
                if (particle != null) {
                    final CompoundTag particleOptions = particle.getCompoundTag("options");
                    final String particleType = particleOptions.getString("type");
                    this.updateParticleFormat(particleOptions, Key.stripMinecraftNamespace(particleType));
                }
            }
            registryData.entrySet().iterator();
            final Iterator iterator3;
            while (iterator3.hasNext()) {
                final Map.Entry<String, Tag> entry = iterator3.next();
                final CompoundTag entryTag = entry.getValue();
                final String type2 = entryTag.getString("type");
                final ListTag<CompoundTag> valueTag = entryTag.getListTag("value", CompoundTag.class);
                RegistryEntry[] registryEntries = new RegistryEntry[valueTag.stream().map(e -> e.getInt("id")).distinct().toArray().length];
                boolean requiresDummyValues = false;
                int highestId = -1;
                final IntSet ids = new IntArraySet();
                valueTag.iterator();
                final Iterator iterator4;
                while (iterator4.hasNext()) {
                    final CompoundTag tag = iterator4.next();
                    final String name = tag.getString("name");
                    final int id = tag.getInt("id");
                    if (ids.add(id)) {
                        highestId = Math.max(highestId, id);
                        if (id >= registryEntries.length) {
                            registryEntries = Arrays.copyOf(registryEntries, Math.max(registryEntries.length * 2, id + 1));
                            requiresDummyValues = true;
                        }
                    }
                    registryEntries[id] = new RegistryEntry(name, tag.get("element"));
                }
                final String strippedKey = Key.stripMinecraftNamespace(type2);
                if (strippedKey.equals("damage_type")) {
                    ++highestId;
                    registryEntries = Arrays.copyOf(registryEntries, highestId + 1);
                    final CompoundTag spitData = new CompoundTag();
                    spitData.putString("scaling", "when_caused_by_living_non_player");
                    spitData.putString("message_id", "mob");
                    spitData.putFloat("exhaustion", 0.1f);
                    registryEntries[highestId] = new RegistryEntry("minecraft:spit", spitData);
                    final Set<String> registryEntryKeys = Arrays.stream(registryEntries).map(e -> Key.stripMinecraftNamespace(e.key())).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
                    ((Protocol1_20_3To1_20_5)this.protocol).getMappingData().damageKeys().iterator();
                    final ObjectIterator objectIterator;
                    while (objectIterator.hasNext()) {
                        final String key = (String)objectIterator.next();
                        if (registryEntryKeys.contains(key)) {
                            continue;
                        }
                        else {
                            ++highestId;
                            registryEntries = Arrays.copyOf(registryEntries, highestId + 1);
                            registryEntries[highestId] = new RegistryEntry(Key.namespaced(key), ((Protocol1_20_3To1_20_5)this.protocol).getMappingData().damageType(key));
                        }
                    }
                }
                if (requiresDummyValues) {
                    final int finalLength = highestId + 1;
                    if (registryEntries.length != finalLength) {
                        registryEntries = Arrays.copyOf(registryEntries, finalLength);
                    }
                    this.replaceNullValues(registryEntries);
                }
                if (strippedKey.equals("trim_pattern")) {
                    wrapper.user().get(ArmorTrimStorage.class).setTrimPatterns(this.toMappings(registryEntries));
                }
                else if (strippedKey.equals("trim_material")) {
                    wrapper.user().get(ArmorTrimStorage.class).setTrimMaterials(this.toMappings(registryEntries));
                }
                final PacketWrapper registryPacket = wrapper.create(ClientboundConfigurationPackets1_20_5.REGISTRY_DATA);
                registryPacket.write(Types.STRING, type2);
                registryPacket.write(Types.REGISTRY_ENTRY_ARRAY, registryEntries);
                registryPacket.send(Protocol1_20_3To1_20_5.class);
            }
            wrapper.cancel();
            final PacketWrapper wolfVariantsPacket = wrapper.create(ClientboundConfigurationPackets1_20_5.REGISTRY_DATA);
            wolfVariantsPacket.write(Types.STRING, "minecraft:wolf_variant");
            final CompoundTag paleWolf = new CompoundTag();
            paleWolf.putString("wild_texture", "entity/wolf/wolf");
            paleWolf.putString("tame_texture", "entity/wolf/wolf_tame");
            paleWolf.putString("angry_texture", "entity/wolf/wolf_angry");
            paleWolf.put("biomes", new ListTag<Object>(StringTag.class));
            wolfVariantsPacket.write(Types.REGISTRY_ENTRY_ARRAY, new RegistryEntry[] { new RegistryEntry("minecraft:pale", paleWolf) });
            wolfVariantsPacket.send(Protocol1_20_3To1_20_5.class);
            final PacketWrapper bannerPatternsPacket = wrapper.create(ClientboundConfigurationPackets1_20_5.REGISTRY_DATA);
            bannerPatternsPacket.write(Types.STRING, "minecraft:banner_pattern");
            final RegistryEntry[] patternEntries = new RegistryEntry[BannerPatterns1_20_5.keys().length];
            final String[] keys = BannerPatterns1_20_5.keys();
            for (int i = 0; i < keys.length; ++i) {
                final CompoundTag pattern = new CompoundTag();
                final String key2 = keys[i];
                final String resourceLocation = "minecraft:" + key2;
                pattern.putString("asset_id", key2);
                pattern.putString("translation_key", "block.minecraft.banner." + key2);
                patternEntries[i] = new RegistryEntry(resourceLocation, pattern);
            }
            bannerPatternsPacket.write(Types.REGISTRY_ENTRY_ARRAY, patternEntries);
            bannerPatternsPacket.send(Protocol1_20_3To1_20_5.class);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.LOGIN, new PacketHandlers() {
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
                this.handler(wrapper -> {
                    final String dimensionKey = wrapper.read(Types.STRING);
                    final DimensionData data = EntityPacketRewriter1_20_5.this.tracker(wrapper.user()).dimensionData(dimensionKey);
                    wrapper.write(Types.VAR_INT, data.id());
                    return;
                });
                this.map(Types.STRING);
                this.map((Type<Object>)Types.LONG);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map(Types.OPTIONAL_GLOBAL_POSITION);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(EntityPacketRewriter1_20_5.this.worldDataTrackerHandlerByKey1_20_5(3));
                this.handler(EntityPacketRewriter1_20_5.this.playerTrackerHandler());
                this.handler(wrapper -> {
                    final AcknowledgedMessagesStorage storage = wrapper.user().get(AcknowledgedMessagesStorage.class);
                    if (storage.secureChatEnforced() != null) {
                        wrapper.write(Types.BOOLEAN, storage.isSecureChatEnforced());
                    }
                    else {
                        wrapper.write(Types.BOOLEAN, Via.getConfig().enforceSecureChat());
                    }
                    storage.clear();
                    final byte gamemode = wrapper.get((Type<Byte>)Types.BYTE, 0);
                    if (gamemode == 1) {
                        EntityPacketRewriter1_20_5.this.sendRangeAttributes(wrapper.user(), true);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.RESPAWN, wrapper -> {
            final String dimensionKey = wrapper.read(Types.STRING);
            final DimensionData data = this.tracker(wrapper.user()).dimensionData(dimensionKey);
            wrapper.write(Types.VAR_INT, data.id());
            wrapper.passthrough(Types.STRING);
            this.worldDataTrackerHandlerByKey1_20_5(0).handle(wrapper);
            wrapper.passthrough((Type<Object>)Types.LONG);
            final byte gamemode = wrapper.passthrough((Type<Byte>)Types.BYTE);
            this.sendRangeAttributes(wrapper.user(), gamemode == 1);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.UPDATE_MOB_EFFECT, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            final byte amplifier = wrapper.read((Type<Byte>)Types.BYTE);
            wrapper.write(Types.VAR_INT, (int)amplifier);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.read(Types.OPTIONAL_COMPOUND_TAG);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.UPDATE_ATTRIBUTES, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < size; ++j) {
                final String attributeIdentifier = wrapper.read(Types.STRING);
                final int mappedId = Attributes1_20_5.keyToId(attributeIdentifier);
                wrapper.write(Types.VAR_INT, (mappedId != -1) ? mappedId : 0);
                wrapper.passthrough((Type<Object>)Types.DOUBLE);
                for (int modifierSize = wrapper.passthrough((Type<Integer>)Types.VAR_INT), k = 0; k < modifierSize; ++k) {
                    wrapper.passthrough(Types.UUID);
                    wrapper.passthrough((Type<Object>)Types.DOUBLE);
                    wrapper.passthrough((Type<Object>)Types.BYTE);
                }
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.GAME_EVENT, wrapper -> {
            final short event = wrapper.passthrough((Type<Short>)Types.UNSIGNED_BYTE);
            if (event == 3) {
                final float value2 = wrapper.passthrough((Type<Float>)Types.FLOAT);
                this.sendRangeAttributes(wrapper.user(), value2 == 1.0f);
            }
        });
    }
    
    private KeyMappings toMappings(final RegistryEntry[] entries) {
        final String[] keys = new String[entries.length];
        for (int i = 0; i < entries.length; ++i) {
            keys[i] = Key.stripMinecraftNamespace(entries[i].key());
        }
        return new KeyMappings(keys);
    }
    
    private void updateParticleFormat(final CompoundTag options, final String particleType) {
        if ("block".equals(particleType) || "block_marker".equals(particleType) || "falling_dust".equals(particleType) || "dust_pillar".equals(particleType)) {
            this.moveTag(options, "value", "block_state");
        }
        else if ("item".equals(particleType)) {
            this.moveTag(options, "value", "item");
        }
        else if ("dust_color_transition".equals(particleType)) {
            this.moveTag(options, "fromColor", "from_color");
            this.moveTag(options, "toColor", "to_color");
        }
        else if ("entity_effect".equals(particleType)) {
            this.moveTag(options, "value", "color");
        }
    }
    
    private void moveTag(final CompoundTag compoundTag, final String from, final String to) {
        final Tag tag = compoundTag.remove(from);
        if (tag != null) {
            compoundTag.put(to, tag);
        }
    }
    
    private void checkSoundTag(final CompoundTag tag, final String key) {
        if (tag == null) {
            return;
        }
        final String sound = tag.getString(key);
        if (sound != null && ((Protocol1_20_3To1_20_5)this.protocol).getMappingData().soundId(sound) == -1) {
            final CompoundTag directSoundValue = new CompoundTag();
            directSoundValue.putString("sound_id", sound);
            tag.put(key, directSoundValue);
        }
    }
    
    private void replaceNullValues(final RegistryEntry[] entries) {
        RegistryEntry first = null;
        for (final RegistryEntry registryEntry : entries) {
            if (registryEntry != null) {
                first = registryEntry;
                break;
            }
        }
        for (int i = 0; i < entries.length; ++i) {
            if (entries[i] == null) {
                entries[i] = first.withKey(UUID.randomUUID().toString());
            }
        }
    }
    
    private void sendRangeAttributes(final UserConnection connection, final boolean creativeMode) {
        final PacketWrapper wrapper = PacketWrapper.create(ClientboundPackets1_20_5.UPDATE_ATTRIBUTES, connection);
        wrapper.write(Types.VAR_INT, this.tracker(connection).clientEntityId());
        wrapper.write(Types.VAR_INT, 2);
        this.writeAttribute(wrapper, "player.block_interaction_range", 4.5, creativeMode ? EntityPacketRewriter1_20_5.CREATIVE_BLOCK_INTERACTION_RANGE : null, 0.5);
        this.writeAttribute(wrapper, "player.entity_interaction_range", 3.0, creativeMode ? EntityPacketRewriter1_20_5.CREATIVE_ENTITY_INTERACTION_RANGE : null, 2.0);
        wrapper.scheduleSend(Protocol1_20_3To1_20_5.class);
    }
    
    private void writeAttribute(final PacketWrapper wrapper, final String attributeId, final double base, final UUID modifierId, final double amount) {
        wrapper.write(Types.VAR_INT, Attributes1_20_5.keyToId(attributeId));
        wrapper.write(Types.DOUBLE, base);
        if (modifierId != null) {
            wrapper.write(Types.VAR_INT, 1);
            wrapper.write(Types.UUID, modifierId);
            wrapper.write(Types.DOUBLE, amount);
            wrapper.write(Types.BYTE, (Byte)0);
        }
        else {
            wrapper.write(Types.VAR_INT, 0);
        }
    }
    
    static int withAlpha(final int rgb) {
        return 0xFF000000 | (rgb & 0xFFFFFF);
    }
    
    @Override
    protected void registerRewrites() {
        this.filter().mapDataType(typeId -> {
            int id = typeId;
            if (id >= Types1_20_5.ENTITY_DATA_TYPES.particlesType.typeId()) {
                ++id;
            }
            if (id >= Types1_20_5.ENTITY_DATA_TYPES.wolfVariantType.typeId()) {
                ++id;
            }
            if (id >= Types1_20_5.ENTITY_DATA_TYPES.armadilloState.typeId()) {
                ++id;
            }
            return Types1_20_5.ENTITY_DATA_TYPES.byId(id);
        });
        this.registerEntityDataTypeHandler(Types1_20_5.ENTITY_DATA_TYPES.itemType, Types1_20_5.ENTITY_DATA_TYPES.blockStateType, Types1_20_5.ENTITY_DATA_TYPES.optionalBlockStateType, Types1_20_5.ENTITY_DATA_TYPES.particleType, null, Types1_20_5.ENTITY_DATA_TYPES.componentType, Types1_20_5.ENTITY_DATA_TYPES.optionalComponentType);
        this.registerBlockStateHandler(EntityTypes1_20_5.ABSTRACT_MINECART, 11);
        this.filter().type(EntityTypes1_20_5.LIVING_ENTITY).index(10).handler((event, data) -> {
            final int effectColor = data.value();
            if (effectColor == 0) {
                data.setTypeAndValue(Types1_20_5.ENTITY_DATA_TYPES.particlesType, new Particle[0]);
                return;
            }
            else {
                final Particle particle = new Particle(((Protocol1_20_3To1_20_5)this.protocol).getMappingData().getParticleMappings().mappedId("entity_effect"));
                particle.add(Types.INT, withAlpha(effectColor));
                data.setTypeAndValue(Types1_20_5.ENTITY_DATA_TYPES.particlesType, new Particle[] { particle });
                return;
            }
        });
        this.filter().type(EntityTypes1_20_5.LLAMA).handler((event, data) -> {
            final int dataIndex = event.index();
            if (dataIndex == 20) {
                event.cancel();
                final int color = data.value();
                final PacketWrapper setEquipment = PacketWrapper.create(ClientboundPackets1_20_5.SET_EQUIPMENT, event.user());
                setEquipment.write(Types.VAR_INT, event.entityId());
                setEquipment.write(Types.BYTE, (Byte)6);
                final Type<Item> item = Types1_20_5.ITEM;
                new StructuredItem(color + 446, 1, new StructuredDataContainer());
                final StructuredItem structuredItem;
                final Object o;
                ((PacketWrapper)o).write((Type<StructuredItem>)item, structuredItem);
                setEquipment.scheduleSend(Protocol1_20_3To1_20_5.class);
            }
            else if (dataIndex > 20) {
                event.setIndex(dataIndex - 1);
            }
            return;
        });
        this.filter().type(EntityTypes1_20_5.AREA_EFFECT_CLOUD).handler((event, data) -> {
            final int dataIndex2 = event.index();
            if (dataIndex2 == 9) {
                final EntityData particleData = event.dataAtIndex(11);
                final int color2 = data.value();
                if (particleData == null) {
                    if (color2 != 0) {
                        final Particle particle2 = new Particle(((Protocol1_20_3To1_20_5)this.protocol).getMappingData().getParticleMappings().mappedId("entity_effect"));
                        particle2.add(Types.INT, withAlpha(color2));
                        event.createExtraData(new EntityData(10, Types1_20_5.ENTITY_DATA_TYPES.particleType, particle2));
                    }
                }
                else {
                    this.addColor(particleData, color2);
                }
                event.cancel();
                return;
            }
            else {
                if (dataIndex2 == 11) {
                    final EntityData colorData = event.dataAtIndex(9);
                    if (colorData != null && colorData.dataType() == Types1_20_5.ENTITY_DATA_TYPES.varIntType) {
                        this.addColor(data, colorData.value());
                    }
                }
                if (dataIndex2 > 9) {
                    event.setIndex(dataIndex2 - 1);
                }
                return;
            }
        });
        this.filter().type(EntityTypes1_20_5.ARROW).index(10).handler((event, data) -> {
            final int color3 = data.value();
            if (color3 != -1) {
                data.setValue(withAlpha(color3));
            }
            return;
        });
        this.filter().type(EntityTypes1_20_5.ITEM_PROJECTILE).index(8).handler((event, data) -> {
            final Item item2 = data.value();
            if (item2 == null || item2.isEmpty()) {
                event.cancel();
            }
        });
    }
    
    private void addColor(final EntityData particleMeta, final int color) {
        if (particleMeta == null) {
            return;
        }
        final Particle particle = particleMeta.value();
        if (particle.id() == ((Protocol1_20_3To1_20_5)this.protocol).getMappingData().getParticleMappings().mappedId("entity_effect")) {
            particle.getArgument(0).setValue(withAlpha(color));
        }
    }
    
    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
    }
    
    @Override
    public EntityType typeFromId(final int type) {
        return EntityTypes1_20_5.getTypeFromId(type);
    }
    
    static {
        CREATIVE_BLOCK_INTERACTION_RANGE = UUID.fromString("736565d2-e1a7-403d-a3f8-1aeb3e302542");
        CREATIVE_ENTITY_INTERACTION_RANGE = UUID.fromString("98491ef6-97b1-4584-ae82-71a8cc85cf73");
    }
}
