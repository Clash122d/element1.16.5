// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.DyeColors;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.BannerPatterns1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.storage.BannerPatternStorage;
import com.viaversion.viaversion.api.minecraft.item.data.DyedColor;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.MapDecorations1_20_5;
import com.viaversion.viaversion.api.minecraft.item.data.Bee;
import java.util.UUID;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Enchantments1_20_5;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntOpenHashMap;
import com.viaversion.viaversion.api.minecraft.item.data.Enchantments;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.api.minecraft.item.data.WrittenBook;
import com.viaversion.viaversion.api.minecraft.item.data.FilterableComponent;
import com.viaversion.viaversion.api.minecraft.item.data.FilterableString;
import com.viaversion.viaversion.api.minecraft.item.data.LodestoneTracker;
import com.viaversion.viaversion.api.minecraft.GlobalBlockPosition;
import com.viaversion.viaversion.api.minecraft.item.data.SuspiciousStewEffect;
import com.viaversion.viaversion.api.minecraft.item.data.Fireworks;
import com.viaversion.viaversion.api.minecraft.item.data.FireworkExplosion;
import com.viaversion.viaversion.api.minecraft.item.data.BlockStateProperties;
import java.util.HashMap;
import com.viaversion.viaversion.api.minecraft.item.data.ArmorTrim;
import com.viaversion.viaversion.api.minecraft.item.data.ArmorTrimPattern;
import com.viaversion.viaversion.api.minecraft.item.data.ArmorTrimMaterial;
import java.util.Map;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.storage.ArmorTrimStorage;
import com.viaversion.viaversion.api.minecraft.item.data.PotionContents;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.PotionEffects1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Potions1_20_5;
import com.viaversion.viaversion.api.minecraft.item.data.PotionEffectData;
import com.viaversion.viaversion.util.UUIDUtil;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Attributes1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.EquipmentSlots1_20_5;
import java.util.logging.Level;
import com.viaversion.viaversion.util.SerializerVersion;
import com.viaversion.viaversion.util.Either;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import com.viaversion.viaversion.api.minecraft.item.data.BlockPredicate;
import com.viaversion.viaversion.api.minecraft.item.data.AdventureModePredicate;
import com.viaversion.viaversion.api.minecraft.item.data.BannerPattern;
import com.viaversion.viaversion.api.minecraft.item.data.BannerPatternLayer;
import com.viaversion.viaversion.api.minecraft.item.data.ToolProperties;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import com.viaversion.viaversion.api.minecraft.item.data.ToolRule;
import com.viaversion.viaversion.api.minecraft.item.data.PotionEffect;
import com.viaversion.viaversion.api.minecraft.item.data.FoodProperties1_20_5;
import java.util.ArrayList;
import com.viaversion.viaversion.api.minecraft.item.data.Instrument1_20_5;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.viaversion.util.MathUtil;
import com.viaversion.viaversion.api.minecraft.item.data.PotDecorations;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.viaversion.api.minecraft.item.data.AttributeModifiers1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.Instruments1_20_3;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.api.minecraft.item.data.Unbreakable;
import java.util.Iterator;
import com.viaversion.viaversion.api.minecraft.data.StructuredData;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.MaxStackSize1_20_3;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import com.viaversion.viaversion.api.minecraft.item.StructuredItem;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.data.ParticleMappings;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.type.types.version.Types1_20_3;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import java.util.concurrent.ThreadLocalRandom;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundPackets1_20_5;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataContainer;
import com.viaversion.viaversion.api.minecraft.blockentity.BlockEntity;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_20_2;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ClientboundPackets1_20_3;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.api.type.types.version.Types1_20_5;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.minecraft.item.data.StatePropertyMatcher;
import com.viaversion.viaversion.api.minecraft.GameProfile;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.Protocol1_20_3To1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundPacket1_20_5;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ClientboundPacket1_20_3;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public final class BlockItemPacketRewriter1_20_5 extends ItemRewriter<ClientboundPacket1_20_3, ServerboundPacket1_20_5, Protocol1_20_3To1_20_5>
{
    public static final String[] MOB_TAGS;
    public static final String[] ATTRIBUTE_OPERATIONS;
    private static final StructuredDataConverter DATA_CONVERTER;
    private static final GameProfile.Property[] EMPTY_PROPERTIES;
    private static final StatePropertyMatcher[] EMPTY_PROPERTY_MATCHERS;
    
    public BlockItemPacketRewriter1_20_5(final Protocol1_20_3To1_20_5 protocol) {
        super(protocol, Types.ITEM1_20_2, Types.ITEM1_20_2_ARRAY, Types1_20_5.ITEM, Types1_20_5.ITEM_ARRAY);
    }
    
    public void registerPackets() {
        final BlockRewriter<ClientboundPacket1_20_3> blockRewriter = BlockRewriter.for1_20_2((Protocol<ClientboundPacket1_20_3, ?, ?, ?>)this.protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_20_3.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_20_3.BLOCK_UPDATE);
        blockRewriter.registerSectionBlocksUpdate1_20(ClientboundPackets1_20_3.SECTION_BLOCKS_UPDATE);
        blockRewriter.registerLevelEvent(ClientboundPackets1_20_3.LEVEL_EVENT, 1010, 2001);
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.LEVEL_CHUNK_WITH_LIGHT, wrapper -> {
            final Chunk chunk = blockRewriter.handleChunk1_19(wrapper, ChunkType1_20_2::new);
            for (int i = 0; i < chunk.blockEntities().size(); ++i) {
                final BlockEntity blockEntity = chunk.blockEntities().get(i);
                if (this.isUnknownBlockEntity(blockEntity.typeId())) {
                    chunk.blockEntities();
                    i--;
                    final List<BlockEntity> list;
                    final int n;
                    list.remove(n);
                }
                else {
                    this.updateBlockEntityTag(wrapper.user(), null, blockEntity.tag());
                }
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.BLOCK_ENTITY_DATA, wrapper -> {
            wrapper.passthrough(Types.BLOCK_POSITION1_14);
            final int typeId = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            if (this.isUnknownBlockEntity(typeId)) {
                wrapper.cancel();
                return;
            }
            else {
                CompoundTag tag = wrapper.read(Types.COMPOUND_TAG);
                if (tag != null) {
                    this.updateBlockEntityTag(wrapper.user(), null, tag);
                }
                else {
                    tag = new CompoundTag();
                }
                wrapper.write(Types.COMPOUND_TAG, tag);
                return;
            }
        });
        ((ItemRewriter<ClientboundPackets1_20_3, S, T>)this).registerCooldown(ClientboundPackets1_20_3.COOLDOWN);
        ((ItemRewriter<ClientboundPackets1_20_3, S, T>)this).registerSetContent1_17_1(ClientboundPackets1_20_3.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_20_3, S, T>)this).registerSetSlot1_17_1(ClientboundPackets1_20_3.CONTAINER_SET_SLOT);
        ((ItemRewriter<C, ServerboundPackets1_20_5, T>)this).registerContainerClick1_17_1(ServerboundPackets1_20_5.CONTAINER_CLICK);
        ((ItemRewriter<ClientboundPackets1_20_3, S, T>)this).registerContainerSetData(ClientboundPackets1_20_3.CONTAINER_SET_DATA);
        ((ItemRewriter<C, ServerboundPackets1_20_5, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_20_5.SET_CREATIVE_MODE_SLOT);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_5>)this.protocol).registerServerbound(ServerboundPackets1_20_5.CONTAINER_BUTTON_CLICK, wrapper -> {
            final byte containerId = wrapper.read((Type<Integer>)Types.VAR_INT).byteValue();
            final byte buttonId = wrapper.read((Type<Integer>)Types.VAR_INT).byteValue();
            wrapper.write(Types.BYTE, containerId);
            wrapper.write(Types.BYTE, buttonId);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.UPDATE_ADVANCEMENTS, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < size; ++j) {
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.OPTIONAL_STRING);
                if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                    wrapper.passthrough(Types.TAG);
                    wrapper.passthrough(Types.TAG);
                    final Item item = this.handleNonEmptyItemToClient(wrapper.user(), wrapper.read(this.itemType()));
                    wrapper.write(this.mappedItemType(), item);
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    final int flags = wrapper.passthrough((Type<Integer>)Types.INT);
                    if ((flags & 0x1) != 0x0) {
                        wrapper.passthrough(Types.STRING);
                    }
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                }
                for (int requirements = wrapper.passthrough((Type<Integer>)Types.VAR_INT), array = 0; array < requirements; ++array) {
                    wrapper.passthrough(Types.STRING_ARRAY);
                }
                wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.LEVEL_PARTICLES, wrapper -> {
            final int particleId = wrapper.read((Type<Integer>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            final float offX = wrapper.passthrough((Type<Float>)Types.FLOAT);
            final float offY = wrapper.passthrough((Type<Float>)Types.FLOAT);
            final float offZ = wrapper.passthrough((Type<Float>)Types.FLOAT);
            final float data = wrapper.passthrough((Type<Float>)Types.FLOAT);
            final int count = wrapper.passthrough((Type<Integer>)Types.INT);
            final ParticleMappings mappings = ((Protocol1_20_3To1_20_5)this.protocol).getMappingData().getParticleMappings();
            final int mappedId = mappings.getNewId(particleId);
            final Particle particle = new Particle(mappedId);
            if (mappedId == mappings.mappedId("entity_effect")) {
                int color;
                if (data == 0.0f) {
                    color = 0;
                }
                else if (count != 0) {
                    color = ThreadLocalRandom.current().nextInt();
                }
                else {
                    final int red = Math.round(offX * 255.0f);
                    final int green = Math.round(offY * 255.0f);
                    final int blue = Math.round(offZ * 255.0f);
                    color = (red << 16 | green << 8 | blue);
                }
                particle.add(Types.INT, EntityPacketRewriter1_20_5.withAlpha(color));
            }
            else if (particleId == mappings.id("dust_color_transition")) {
                for (int k = 0; k < 7; ++k) {
                    particle.add((Type<Object>)Types.FLOAT, wrapper.read((Type<T>)Types.FLOAT));
                }
                particle.add((Type<Object>)Types.FLOAT, particle.removeArgument(3).getValue());
            }
            else if (mappings.isBlockParticle(particleId)) {
                final int blockStateId = wrapper.read((Type<Integer>)Types.VAR_INT);
                particle.add(Types.VAR_INT, ((Protocol1_20_3To1_20_5)this.protocol).getMappingData().getNewBlockStateId(blockStateId));
            }
            else if (mappings.isItemParticle(particleId)) {
                final Item item2 = this.handleNonEmptyItemToClient(wrapper.user(), wrapper.read(Types.ITEM1_20_2));
                particle.add(Types1_20_5.ITEM, item2);
            }
            else if (particleId == mappings.id("dust")) {
                for (int l = 0; l < 4; ++l) {
                    particle.add((Type<Object>)Types.FLOAT, wrapper.read((Type<T>)Types.FLOAT));
                }
            }
            else if (particleId == mappings.id("vibration")) {
                final int sourceTypeId = wrapper.read((Type<Integer>)Types.VAR_INT);
                particle.add(Types.VAR_INT, sourceTypeId);
                if (sourceTypeId == 0) {
                    particle.add(Types.BLOCK_POSITION1_14, (BlockPosition)wrapper.read((Type<T>)Types.BLOCK_POSITION1_14));
                }
                else if (sourceTypeId == 1) {
                    particle.add((Type<Object>)Types.VAR_INT, wrapper.read((Type<T>)Types.VAR_INT));
                    particle.add((Type<Object>)Types.FLOAT, wrapper.read((Type<T>)Types.FLOAT));
                }
                else {
                    ((Protocol1_20_3To1_20_5)this.protocol).getLogger().warning("Unknown vibration path position source type: " + sourceTypeId);
                }
                particle.add((Type<Object>)Types.VAR_INT, wrapper.read((Type<T>)Types.VAR_INT));
            }
            else if (particleId == mappings.id("sculk_charge")) {
                particle.add((Type<Object>)Types.FLOAT, wrapper.read((Type<T>)Types.FLOAT));
            }
            else if (particleId == mappings.id("shriek")) {
                particle.add((Type<Object>)Types.VAR_INT, wrapper.read((Type<T>)Types.VAR_INT));
            }
            wrapper.write(Types1_20_5.PARTICLE, particle);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.EXPLODE, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            for (int blocks = wrapper.passthrough((Type<Integer>)Types.VAR_INT), m = 0; m < blocks; ++m) {
                wrapper.passthrough((Type<Object>)Types.BYTE);
                wrapper.passthrough((Type<Object>)Types.BYTE);
                wrapper.passthrough((Type<Object>)Types.BYTE);
            }
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            final Particle smallExplosionParticle = wrapper.passthroughAndMap(Types1_20_3.PARTICLE, (Type<Particle>)Types1_20_5.PARTICLE);
            final Particle largeExplosionParticle = wrapper.passthroughAndMap(Types1_20_3.PARTICLE, (Type<Particle>)Types1_20_5.PARTICLE);
            ((Protocol1_20_3To1_20_5)this.protocol).getParticleRewriter().rewriteParticle(wrapper.user(), smallExplosionParticle);
            ((Protocol1_20_3To1_20_5)this.protocol).getParticleRewriter().rewriteParticle(wrapper.user(), largeExplosionParticle);
            final String sound = wrapper.read(Types.STRING);
            final Float range = wrapper.read((Type<Float>)Types.OPTIONAL_FLOAT);
            wrapper.write((Type<Holder<SoundEvent>>)Types.SOUND_EVENT, Holder.of(new SoundEvent(sound, range)));
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.MERCHANT_OFFERS, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            for (int size2 = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i2 = 0; i2 < size2; ++i2) {
                final Item input = this.handleNonEmptyItemToClient(wrapper.user(), wrapper.read(Types.ITEM1_20_2));
                wrapper.write(Types1_20_5.ITEM_COST, input);
                final Item output = this.handleNonEmptyItemToClient(wrapper.user(), wrapper.read(Types.ITEM1_20_2));
                wrapper.write(Types1_20_5.ITEM, output);
                Item secondInput = wrapper.read(Types.ITEM1_20_2);
                if (secondInput != null) {
                    secondInput = this.handleItemToClient(wrapper.user(), secondInput);
                    if (secondInput.isEmpty()) {
                        secondInput = null;
                    }
                }
                wrapper.write(Types1_20_5.OPTIONAL_ITEM_COST, secondInput);
                wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.FLOAT);
                wrapper.passthrough((Type<Object>)Types.INT);
            }
            return;
        });
        final RecipeRewriter1_20_5<ClientboundPacket1_20_3> recipeRewriter = new RecipeRewriter1_20_5<ClientboundPacket1_20_3>((Protocol<ClientboundPacket1_20_3, ?, ?, ?>)this.protocol);
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_3.UPDATE_RECIPES, wrapper -> {
            for (int size3 = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i3 = 0; i3 < size3; ++i3) {
                final String type = wrapper.read(Types.STRING);
                wrapper.passthrough(Types.STRING);
                wrapper.write(Types.VAR_INT, ((Protocol1_20_3To1_20_5)this.protocol).getMappingData().getRecipeSerializerMappings().mappedId(type));
                recipeRewriter.handleRecipeType(wrapper, type);
            }
        });
    }
    
    public Item handleNonEmptyItemToClient(final UserConnection connection, Item item) {
        item = this.handleItemToClient(connection, item);
        if (item.isEmpty()) {
            return new StructuredItem(1, 1);
        }
        return item;
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item == null) {
            return StructuredItem.empty();
        }
        final CompoundTag tag = item.tag();
        final Item structuredItem = this.toStructuredItem(connection, item);
        if (tag != null) {
            tag.putBoolean(this.nbtTagName(), true);
            structuredItem.dataContainer().set(StructuredDataKey.CUSTOM_DATA, tag);
        }
        this.appendItemDataFixComponents(connection, structuredItem);
        if (Via.getConfig().handleInvalidItemCount() && structuredItem.amount() > MaxStackSize1_20_3.getMaxStackSize(structuredItem.identifier())) {
            structuredItem.dataContainer().set(StructuredDataKey.MAX_STACK_SIZE, structuredItem.amount());
        }
        return super.handleItemToClient(connection, structuredItem);
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        if (item.isEmpty()) {
            return null;
        }
        super.handleItemToServer(connection, item);
        return this.toOldItem(connection, item, BlockItemPacketRewriter1_20_5.DATA_CONVERTER);
    }
    
    public Item toOldItem(final UserConnection connection, final Item item, final StructuredDataConverter dataConverter) {
        final StructuredDataContainer data = item.dataContainer();
        data.setIdLookup(this.protocol, true);
        final StructuredData<CompoundTag> customData = data.getNonEmptyData(StructuredDataKey.CUSTOM_DATA);
        final CompoundTag tag = (customData != null) ? customData.value() : new CompoundTag();
        final DataItem dataItem = new DataItem(item.identifier(), (byte)item.amount(), tag);
        if (!dataConverter.backupInconvertibleData() && customData != null && tag.remove(this.nbtTagName()) != null) {
            return dataItem;
        }
        for (final StructuredData<?> structuredData : data.data().values()) {
            dataConverter.writeToTag(connection, structuredData, tag);
        }
        if (tag.isEmpty()) {
            dataItem.setTag(null);
        }
        return dataItem;
    }
    
    public Item toStructuredItem(final UserConnection connection, final Item old) {
        final CompoundTag tag = old.tag();
        final StructuredItem item = new StructuredItem(old.identifier(), (byte)old.amount(), new StructuredDataContainer());
        final StructuredDataContainer data = item.dataContainer();
        data.setIdLookup(this.protocol, true);
        if (tag == null) {
            return item;
        }
        final int hideFlagsValue = tag.getInt("HideFlags");
        if ((hideFlagsValue & 0x20) != 0x0) {
            data.set(StructuredDataKey.HIDE_ADDITIONAL_TOOLTIP);
        }
        this.updateDisplay(connection, data, tag.getCompoundTag("display"), hideFlagsValue);
        final NumberTag damage = tag.getNumberTag("Damage");
        if (damage != null && damage.asInt() != 0) {
            data.set(StructuredDataKey.DAMAGE, damage.asInt());
        }
        final NumberTag repairCost = tag.getNumberTag("RepairCost");
        if (repairCost != null && repairCost.asInt() != 0) {
            data.set(StructuredDataKey.REPAIR_COST, repairCost.asInt());
        }
        final NumberTag customModelData = tag.getNumberTag("CustomModelData");
        if (customModelData != null) {
            data.set(StructuredDataKey.CUSTOM_MODEL_DATA1_20_5, customModelData.asInt());
        }
        final CompoundTag blockState = tag.getCompoundTag("BlockStateTag");
        if (blockState != null) {
            this.updateBlockState(data, blockState);
        }
        CompoundTag entityTag = tag.getCompoundTag("EntityTag");
        if (entityTag != null) {
            entityTag = entityTag.copy();
            if (entityTag.contains("variant")) {
                entityTag.putString("id", "minecraft:painting");
            }
            else if (entityTag.contains("ShowArms")) {
                entityTag.putString("id", "minecraft:armor_stand");
            }
            data.set(StructuredDataKey.ENTITY_DATA, entityTag);
        }
        final CompoundTag blockEntityTag = tag.getCompoundTag("BlockEntityTag");
        if (blockEntityTag != null) {
            final CompoundTag clonedTag = blockEntityTag.copy();
            this.updateBlockEntityTag(connection, data, clonedTag);
            if (blockEntityTag.contains("id")) {
                item.dataContainer().set(StructuredDataKey.BLOCK_ENTITY_DATA, clonedTag);
            }
        }
        final CompoundTag debugProperty = tag.getCompoundTag("DebugProperty");
        if (debugProperty != null) {
            data.set(StructuredDataKey.DEBUG_STICK_STATE, debugProperty.copy());
        }
        final NumberTag unbreakable = tag.getNumberTag("Unbreakable");
        if (unbreakable != null && unbreakable.asBoolean()) {
            data.set(StructuredDataKey.UNBREAKABLE, new Unbreakable((hideFlagsValue & 0x4) == 0x0));
        }
        final CompoundTag trimTag = tag.getCompoundTag("Trim");
        if (trimTag != null) {
            this.updateArmorTrim(connection, data, trimTag, (hideFlagsValue & 0x80) == 0x0);
        }
        final CompoundTag explosionTag = tag.getCompoundTag("Explosion");
        if (explosionTag != null) {
            data.set(StructuredDataKey.FIREWORK_EXPLOSION, this.readExplosion(explosionTag));
        }
        final ListTag<StringTag> recipesTag = tag.getListTag("Recipes", StringTag.class);
        if (recipesTag != null) {
            data.set(StructuredDataKey.RECIPES, recipesTag);
        }
        final NumberTag trackedTag = tag.getNumberTag("LodestoneTracked");
        if (trackedTag != null) {
            final CompoundTag lodestonePosTag = tag.getCompoundTag("LodestonePos");
            final String lodestoneDimension = tag.getString("LodestoneDimension");
            this.updateLodestoneTracker(trackedTag.asBoolean(), lodestonePosTag, lodestoneDimension, data);
        }
        final ListTag<CompoundTag> effectsTag = tag.getListTag("effects", CompoundTag.class);
        if (effectsTag != null) {
            this.updateEffects(effectsTag, data);
        }
        final String instrument = tag.getString("instrument");
        if (instrument != null) {
            final int id = Instruments1_20_3.keyToId(instrument);
            if (id != -1) {
                data.set(StructuredDataKey.INSTRUMENT1_20_5, Holder.of(id));
            }
        }
        final ListTag<CompoundTag> attributeModifiersTag = tag.getListTag("AttributeModifiers", CompoundTag.class);
        final boolean showAttributes = (hideFlagsValue & 0x2) == 0x0;
        if (attributeModifiersTag != null) {
            this.updateAttributes(data, attributeModifiersTag, showAttributes);
        }
        else if (!showAttributes) {
            data.set(StructuredDataKey.ATTRIBUTE_MODIFIERS1_20_5, new AttributeModifiers1_20_5(new AttributeModifiers1_20_5.AttributeModifier[0], false));
        }
        final CompoundTag fireworksTag = tag.getCompoundTag("Fireworks");
        if (fireworksTag != null) {
            final ListTag<CompoundTag> explosionsTag = fireworksTag.getListTag("Explosions", CompoundTag.class);
            this.updateFireworks(data, fireworksTag, explosionsTag);
        }
        if (old.identifier() == 1085) {
            this.updateWritableBookPages(data, tag);
        }
        else if (old.identifier() == 1086) {
            this.updateWrittenBookPages(connection, data, tag);
        }
        this.updatePotionTags(data, tag);
        this.updateMobTags(data, tag);
        this.updateItemList(connection, data, tag, "ChargedProjectiles", StructuredDataKey.CHARGED_PROJECTILES1_20_5, false);
        if (old.identifier() == 927) {
            this.updateItemList(connection, data, tag, "Items", StructuredDataKey.BUNDLE_CONTENTS1_20_5, false);
        }
        this.updateEnchantments(data, tag, "Enchantments", StructuredDataKey.ENCHANTMENTS, (hideFlagsValue & 0x1) == 0x0);
        this.updateEnchantments(data, tag, "StoredEnchantments", StructuredDataKey.STORED_ENCHANTMENTS, (hideFlagsValue & 0x20) == 0x0);
        final NumberTag mapId = tag.getNumberTag("map");
        if (mapId != null) {
            data.set(StructuredDataKey.MAP_ID, mapId.asInt());
        }
        final ListTag<CompoundTag> decorationsTag = tag.getListTag("Decorations", CompoundTag.class);
        if (decorationsTag != null) {
            this.updateMapDecorations(data, decorationsTag);
        }
        this.updateProfile(data, tag.get("SkullOwner"));
        final CompoundTag customCreativeLock = tag.getCompoundTag("CustomCreativeLock");
        if (customCreativeLock != null) {
            data.set(StructuredDataKey.CREATIVE_SLOT_LOCK);
        }
        final ListTag<StringTag> canPlaceOnTag = tag.getListTag("CanPlaceOn", StringTag.class);
        if (canPlaceOnTag != null) {
            data.set(StructuredDataKey.CAN_PLACE_ON, this.updateBlockPredicates(canPlaceOnTag, (hideFlagsValue & 0x10) == 0x0));
        }
        final ListTag<StringTag> canDestroyTag = tag.getListTag("CanDestroy", StringTag.class);
        if (canDestroyTag != null) {
            data.set(StructuredDataKey.CAN_BREAK, this.updateBlockPredicates(canDestroyTag, (hideFlagsValue & 0x8) == 0x0));
        }
        final IntTag mapScaleDirectionTag = tag.getIntTag("map_scale_direction");
        if (mapScaleDirectionTag != null) {
            data.set(StructuredDataKey.MAP_POST_PROCESSING, 1);
        }
        else {
            final NumberTag mapToLockTag = tag.getNumberTag("map_to_lock");
            if (mapToLockTag != null) {
                data.set(StructuredDataKey.MAP_POST_PROCESSING, 0);
            }
        }
        final CompoundTag backupTag = StructuredDataConverter.removeBackupTag(tag);
        if (backupTag != null) {
            this.restoreFromBackupTag(backupTag, data);
        }
        return item;
    }
    
    private void appendItemDataFixComponents(final UserConnection connection, final Item item) {
        final ProtocolVersion serverVersion = connection.getProtocolInfo().serverProtocolVersion();
        if (serverVersion.olderThanOrEqualTo(ProtocolVersion.v1_17_1) && item.identifier() == 1182) {
            item.dataContainer().set(StructuredDataKey.MAX_DAMAGE, 326);
        }
    }
    
    private int unmappedItemId(final String name) {
        return ((Protocol1_20_3To1_20_5)this.protocol).getMappingData().getFullItemMappings().id(name);
    }
    
    private int toMappedItemId(final String name) {
        final int unmappedId = this.unmappedItemId(name);
        return (unmappedId != -1) ? ((Protocol1_20_3To1_20_5)this.protocol).getMappingData().getNewItemId(unmappedId) : -1;
    }
    
    private void restoreFromBackupTag(final CompoundTag backupTag, final StructuredDataContainer data) {
        final CompoundTag instrument = backupTag.getCompoundTag("instrument");
        if (instrument != null) {
            this.restoreInstrumentFromBackup(instrument, data);
        }
        final IntArrayTag potDecorationsTag = backupTag.getIntArrayTag("pot_decorations");
        if (potDecorationsTag != null && potDecorationsTag.getValue().length == 4) {
            data.set(StructuredDataKey.POT_DECORATIONS, new PotDecorations(potDecorationsTag.getValue()));
        }
        final ByteTag enchantmentGlintOverride = backupTag.getByteTag("enchantment_glint_override");
        if (enchantmentGlintOverride != null) {
            data.set(StructuredDataKey.ENCHANTMENT_GLINT_OVERRIDE, enchantmentGlintOverride.asBoolean());
        }
        if (backupTag.contains("hide_tooltip")) {
            data.set(StructuredDataKey.HIDE_TOOLTIP);
        }
        final Tag intangibleProjectile = backupTag.get("intangible_projectile");
        if (intangibleProjectile != null) {
            data.set(StructuredDataKey.INTANGIBLE_PROJECTILE, intangibleProjectile);
        }
        final IntTag maxStackSize = backupTag.getIntTag("max_stack_size");
        if (maxStackSize != null) {
            data.set(StructuredDataKey.MAX_STACK_SIZE, MathUtil.clamp(maxStackSize.asInt(), 1, 99));
        }
        final IntTag maxDamage = backupTag.getIntTag("max_damage");
        if (maxDamage != null) {
            data.set(StructuredDataKey.MAX_DAMAGE, Math.max(maxDamage.asInt(), 1));
        }
        final IntTag rarity = backupTag.getIntTag("rarity");
        if (rarity != null) {
            data.set(StructuredDataKey.RARITY, rarity.asInt());
        }
        final CompoundTag food = backupTag.getCompoundTag("food");
        if (food != null) {
            this.restoreFoodFromBackup(food, data);
        }
        if (backupTag.contains("fire_resistant")) {
            data.set(StructuredDataKey.FIRE_RESISTANT);
        }
        final CompoundTag tool = backupTag.getCompoundTag("tool");
        if (tool != null) {
            this.restoreToolFromBackup(tool, data);
        }
        final IntTag ominousBottleAmplifier = backupTag.getIntTag("ominous_bottle_amplifier");
        if (ominousBottleAmplifier != null) {
            data.set(StructuredDataKey.OMINOUS_BOTTLE_AMPLIFIER, MathUtil.clamp(ominousBottleAmplifier.asInt(), 0, 4));
        }
        final ListTag<CompoundTag> bannerPatterns = backupTag.getListTag("banner_patterns", CompoundTag.class);
        if (bannerPatterns != null) {
            this.restoreBannerPatternsFromBackup(bannerPatterns, data);
        }
    }
    
    private void restoreInstrumentFromBackup(final CompoundTag instrument, final StructuredDataContainer data) {
        final int useDuration = instrument.getInt("use_duration");
        final float range = instrument.getFloat("range");
        final CompoundTag soundEventTag = instrument.getCompoundTag("sound_event");
        Holder<SoundEvent> soundEvent;
        if (soundEventTag != null) {
            final StringTag identifier = soundEventTag.getStringTag("identifier");
            if (identifier == null) {
                return;
            }
            soundEvent = Holder.of(new SoundEvent(identifier.getValue(), soundEventTag.contains("fixed_range") ? Float.valueOf(soundEventTag.getFloat("fixed_range")) : null));
        }
        else {
            soundEvent = Holder.of(instrument.getInt("sound_event"));
        }
        data.set((StructuredDataKey<Holder<Object>>)StructuredDataKey.INSTRUMENT1_20_5, (Holder<Object>)Holder.of(new Instrument1_20_5(soundEvent, useDuration, range)));
    }
    
    private void restoreFoodFromBackup(final CompoundTag food, final StructuredDataContainer data) {
        final int nutrition = food.getInt("nutrition");
        final float saturation = food.getFloat("saturation");
        final boolean canAlwaysEat = food.getBoolean("can_always_eat");
        final float eatSeconds = food.getFloat("eat_seconds");
        final ListTag<CompoundTag> possibleEffectsTag = food.getListTag("possible_effects", CompoundTag.class);
        if (possibleEffectsTag == null) {
            return;
        }
        final List<FoodProperties1_20_5.FoodEffect> possibleEffects = new ArrayList<FoodProperties1_20_5.FoodEffect>();
        for (final CompoundTag effect : possibleEffectsTag) {
            final CompoundTag potionEffectTag = effect.getCompoundTag("effect");
            if (potionEffectTag == null) {
                continue;
            }
            possibleEffects.add(new FoodProperties1_20_5.FoodEffect(new PotionEffect(potionEffectTag.getInt("effect"), this.readPotionEffectData(potionEffectTag)), effect.getFloat("probability")));
        }
        data.set(StructuredDataKey.FOOD1_20_5, new FoodProperties1_20_5(nutrition, saturation, canAlwaysEat, eatSeconds, null, possibleEffects.toArray(new FoodProperties1_20_5.FoodEffect[0])));
    }
    
    private void restoreToolFromBackup(final CompoundTag tool, final StructuredDataContainer data) {
        final ListTag<CompoundTag> rulesTag = tool.getListTag("rules", CompoundTag.class);
        if (rulesTag == null) {
            return;
        }
        final List<ToolRule> rules = new ArrayList<ToolRule>();
        for (final CompoundTag tag : rulesTag) {
            HolderSet blocks = null;
            final Tag value = tag.get("blocks");
            if (value instanceof final StringTag blocksTag) {
                blocks = HolderSet.of(blocksTag.getValue());
            }
            else {
                final IntArrayTag blockIds = tag.getIntArrayTag("blocks");
                if (blockIds != null) {
                    blocks = HolderSet.of(blockIds.getValue());
                }
            }
            if (blocks == null) {
                continue;
            }
            rules.add(new ToolRule(blocks, tag.contains("speed") ? Float.valueOf(tag.getFloat("speed")) : null, tag.contains("correct_for_drops") ? Boolean.valueOf(tag.getBoolean("correct_for_drops")) : null));
        }
        data.set(StructuredDataKey.TOOL, new ToolProperties(rules.toArray(new ToolRule[0]), tool.getFloat("default_mining_speed"), tool.getInt("damage_per_block")));
    }
    
    private void restoreBannerPatternsFromBackup(final ListTag<CompoundTag> bannerPatterns, final StructuredDataContainer data) {
        final List<BannerPatternLayer> patternLayer = new ArrayList<BannerPatternLayer>();
        for (final CompoundTag tag : bannerPatterns) {
            final CompoundTag patternTag = tag.getCompoundTag("pattern");
            Holder<BannerPattern> pattern;
            if (patternTag != null) {
                final String assetId = patternTag.getString("asset_id");
                final String translationKey = patternTag.getString("translation_key");
                pattern = Holder.of(new BannerPattern(assetId, translationKey));
            }
            else {
                pattern = Holder.of(tag.getInt("pattern"));
            }
            final int dyeColor = tag.getInt("dye_color");
            patternLayer.add(new BannerPatternLayer(pattern, dyeColor));
        }
        data.set(StructuredDataKey.BANNER_PATTERNS, patternLayer.toArray(new BannerPatternLayer[0]));
    }
    
    private AdventureModePredicate updateBlockPredicates(final ListTag<StringTag> tag, final boolean showInTooltip) {
        final BlockPredicate[] predicates = tag.stream().map((Function<? super StringTag, ?>)StringTag::getValue).map((Function<? super Object, ?>)this::deserializeBlockPredicate).filter(Objects::nonNull).toArray(BlockPredicate[]::new);
        return new AdventureModePredicate(predicates, showInTooltip);
    }
    
    private BlockPredicate deserializeBlockPredicate(final String rawPredicate) {
        final int propertiesStartIndex = rawPredicate.indexOf(91);
        final int tagStartIndex = rawPredicate.indexOf(123);
        int idLength = rawPredicate.length();
        if (propertiesStartIndex != -1) {
            idLength = propertiesStartIndex;
        }
        if (tagStartIndex != -1) {
            idLength = Math.min(propertiesStartIndex, tagStartIndex);
        }
        final String identifier = rawPredicate.substring(0, idLength);
        HolderSet holders;
        if (!identifier.startsWith("#")) {
            final int id = Protocol1_20_3To1_20_5.MAPPINGS.blockId(identifier);
            if (id == -1) {
                return null;
            }
            holders = HolderSet.of(new int[] { id });
        }
        else {
            holders = HolderSet.of(identifier.substring(1));
        }
        final int propertiesEndIndex = rawPredicate.indexOf(93);
        final List<StatePropertyMatcher> propertyMatchers = new ArrayList<StatePropertyMatcher>();
        if (propertiesStartIndex != -1 && propertiesEndIndex != -1) {
            for (final String property : rawPredicate.substring(propertiesStartIndex + 1, propertiesEndIndex).split(",")) {
                final int propertySplitIndex = property.indexOf(61);
                if (propertySplitIndex != -1) {
                    final String propertyId = property.substring(0, propertySplitIndex).trim();
                    final String propertyValue = property.substring(propertySplitIndex + 1).trim();
                    propertyMatchers.add(new StatePropertyMatcher(propertyId, Either.left(propertyValue)));
                }
            }
        }
        final int tagEndIndex = rawPredicate.indexOf(125);
        CompoundTag tag = null;
        if (tagStartIndex != -1 && tagEndIndex != -1) {
            try {
                tag = (CompoundTag)SerializerVersion.V1_20_3.toTag(rawPredicate.substring(tagStartIndex, tagEndIndex + 1));
            }
            catch (final Exception e) {
                if (Via.getManager().isDebug()) {
                    Protocol1_20_3To1_20_5.LOGGER.log(Level.SEVERE, "Failed to parse block predicate tag: " + rawPredicate.substring(tagStartIndex, tagEndIndex + 1), (Throwable)e);
                }
            }
        }
        return new BlockPredicate(holders, (StatePropertyMatcher[])(propertyMatchers.isEmpty() ? null : ((StatePropertyMatcher[])propertyMatchers.toArray(BlockItemPacketRewriter1_20_5.EMPTY_PROPERTY_MATCHERS))), tag);
    }
    
    private void updateAttributes(final StructuredDataContainer data, final ListTag<CompoundTag> attributeModifiersTag, final boolean showInTooltip) {
        final List<AttributeModifiers1_20_5.AttributeModifier> modifiers = new ArrayList<AttributeModifiers1_20_5.AttributeModifier>();
        for (int i = 0; i < attributeModifiersTag.size(); ++i) {
            final CompoundTag modifierTag = attributeModifiersTag.get(i);
            final String attributeName = modifierTag.getString("AttributeName");
            final String name = modifierTag.getString("Name");
            final NumberTag amountTag = modifierTag.getNumberTag("Amount");
            final IntArrayTag uuidTag = modifierTag.getIntArrayTag("UUID");
            final String slotType = modifierTag.getString("Slot", "any");
            if (name != null && attributeName != null && amountTag != null) {
                if (uuidTag != null) {
                    final int slotTypeId = EquipmentSlots1_20_5.keyToId(slotType);
                    if (slotTypeId != -1) {
                        final int operationId = modifierTag.getInt("Operation");
                        if (operationId >= 0) {
                            if (operationId <= 2) {
                                final int attributeId = Attributes1_20_5.keyToId(attributeName);
                                if (attributeId != -1) {
                                    modifiers.add(new AttributeModifiers1_20_5.AttributeModifier(attributeId, new AttributeModifiers1_20_5.ModifierData(UUIDUtil.fromIntArray(uuidTag.getValue()), name, amountTag.asDouble(), operationId), slotTypeId));
                                }
                            }
                        }
                    }
                }
            }
        }
        data.set(StructuredDataKey.ATTRIBUTE_MODIFIERS1_20_5, new AttributeModifiers1_20_5(modifiers.toArray(new AttributeModifiers1_20_5.AttributeModifier[0]), showInTooltip));
    }
    
    private PotionEffectData readPotionEffectData(final CompoundTag tag) {
        final byte amplifier = tag.getByte("amplifier");
        final int duration = tag.getInt("duration");
        final boolean ambient = tag.getBoolean("ambient");
        final boolean showParticles = tag.getBoolean("show_particles");
        final boolean showIcon = tag.getBoolean("show_icon");
        PotionEffectData hiddenEffect = null;
        final CompoundTag hiddenEffectTag = tag.getCompoundTag("hidden_effect");
        if (hiddenEffectTag != null) {
            hiddenEffect = this.readPotionEffectData(hiddenEffectTag);
        }
        return new PotionEffectData(amplifier, duration, ambient, showParticles, showIcon, hiddenEffect);
    }
    
    private void updatePotionTags(final StructuredDataContainer data, final CompoundTag tag) {
        final String potion = tag.getString("Potion");
        Integer potionId = null;
        if (potion != null) {
            final int id = Potions1_20_5.keyToId(potion);
            if (id != -1) {
                potionId = id;
            }
        }
        final NumberTag customPotionColorTag = tag.getNumberTag("CustomPotionColor");
        final ListTag<CompoundTag> customPotionEffectsTag = tag.getListTag("custom_potion_effects", CompoundTag.class);
        PotionEffect[] potionEffects = null;
        if (customPotionEffectsTag != null) {
            potionEffects = customPotionEffectsTag.stream().map(effectTag -> {
                final String identifier = effectTag.getString("id");
                if (identifier == null) {
                    return null;
                }
                else {
                    final int id2 = PotionEffects1_20_5.keyToId(identifier);
                    if (id2 == -1) {
                        return null;
                    }
                    else {
                        return new PotionEffect(id2, this.readPotionEffectData(effectTag));
                    }
                }
            }).filter(Objects::nonNull).toArray(PotionEffect[]::new);
        }
        if (potionId != null || customPotionColorTag != null || potionEffects != null) {
            data.set(StructuredDataKey.POTION_CONTENTS1_20_5, new PotionContents(potionId, (customPotionColorTag != null) ? Integer.valueOf(customPotionColorTag.asInt()) : null, (potionEffects != null) ? potionEffects : new PotionEffect[0]));
        }
    }
    
    private void updateArmorTrim(final UserConnection connection, final StructuredDataContainer data, final CompoundTag trimTag, final boolean showInTooltip) {
        final Tag materialTag = trimTag.get("material");
        final ArmorTrimStorage trimStorage = connection.get(ArmorTrimStorage.class);
        Holder<ArmorTrimMaterial> materialHolder;
        if (materialTag instanceof final StringTag materialStringTag) {
            final int id = trimStorage.trimMaterials().keyToId(materialStringTag.getValue());
            if (id == -1) {
                return;
            }
            materialHolder = Holder.of(id);
        }
        else {
            if (!(materialTag instanceof CompoundTag)) {
                return;
            }
            final CompoundTag materialCompoundTag = (CompoundTag)materialTag;
            final StringTag assetNameTag = materialCompoundTag.getStringTag("asset_name");
            final StringTag ingredientTag = materialCompoundTag.getStringTag("ingredient");
            if (assetNameTag == null || ingredientTag == null) {
                return;
            }
            final int ingredientId = StructuredDataConverter.removeItemBackupTag(materialCompoundTag, this.toMappedItemId(ingredientTag.getValue()));
            if (ingredientId == -1) {
                return;
            }
            final NumberTag itemModelIndexTag = materialCompoundTag.getNumberTag("item_model_index");
            final CompoundTag overrideArmorMaterialsTag = materialCompoundTag.getCompoundTag("override_armor_materials");
            final Tag descriptionTag = materialCompoundTag.get("description");
            final Map<String, String> overrideArmorMaterials = new Object2ObjectArrayMap<String, String>();
            if (overrideArmorMaterialsTag != null) {
                for (final Map.Entry<String, Tag> entry : overrideArmorMaterialsTag.entrySet()) {
                    final StringTag value = entry.getValue();
                    if (value instanceof StringTag) {
                        final StringTag valueTag = value;
                        overrideArmorMaterials.put(entry.getKey(), valueTag.getValue());
                    }
                }
            }
            materialHolder = Holder.of(new ArmorTrimMaterial(assetNameTag.getValue(), ingredientId, (itemModelIndexTag != null) ? itemModelIndexTag.asFloat() : 0.0f, overrideArmorMaterials, descriptionTag));
        }
        final Tag patternTag = trimTag.get("pattern");
        Holder<ArmorTrimPattern> patternHolder;
        if (patternTag instanceof final StringTag patternStringTag) {
            final int id2 = trimStorage.trimPatterns().keyToId(patternStringTag.getValue());
            if (id2 == -1) {
                return;
            }
            patternHolder = Holder.of(id2);
        }
        else {
            if (!(patternTag instanceof CompoundTag)) {
                return;
            }
            final CompoundTag patternCompoundTag = (CompoundTag)patternTag;
            final String assetId = patternCompoundTag.getString("assetId");
            final String templateItem = patternCompoundTag.getString("templateItem");
            if (assetId == null || templateItem == null) {
                return;
            }
            final int templateItemId = StructuredDataConverter.removeItemBackupTag(patternCompoundTag, this.toMappedItemId(templateItem));
            if (templateItemId == -1) {
                return;
            }
            final Tag descriptionTag2 = patternCompoundTag.get("description");
            final boolean decal = patternCompoundTag.getBoolean("decal");
            patternHolder = Holder.of(new ArmorTrimPattern(assetId, templateItemId, descriptionTag2, decal));
        }
        data.set(StructuredDataKey.TRIM1_20_5, new ArmorTrim(materialHolder, patternHolder, showInTooltip));
    }
    
    private void updateMobTags(final StructuredDataContainer data, final CompoundTag tag) {
        final CompoundTag bucketEntityData = new CompoundTag();
        for (final String mobTagKey : BlockItemPacketRewriter1_20_5.MOB_TAGS) {
            final Tag mobTag = tag.get(mobTagKey);
            if (mobTag != null) {
                bucketEntityData.put(mobTagKey, mobTag);
            }
        }
        if (!bucketEntityData.isEmpty()) {
            data.set(StructuredDataKey.BUCKET_ENTITY_DATA, bucketEntityData);
        }
    }
    
    private void updateBlockState(final StructuredDataContainer data, final CompoundTag blockState) {
        final Map<String, String> properties = new HashMap<String, String>();
        for (final Map.Entry<String, Tag> entry : blockState.entrySet()) {
            final Tag value = entry.getValue();
            if (value instanceof final StringTag valueStringTag) {
                properties.put(entry.getKey(), valueStringTag.getValue());
            }
            else {
                if (!(value instanceof IntTag)) {
                    continue;
                }
                final IntTag valueIntTag = (IntTag)value;
                properties.put(entry.getKey(), Integer.toString(valueIntTag.asInt()));
            }
        }
        data.set(StructuredDataKey.BLOCK_STATE, new BlockStateProperties(properties));
    }
    
    private void updateFireworks(final StructuredDataContainer data, final CompoundTag fireworksTag, final ListTag<CompoundTag> explosionsTag) {
        final int flightDuration = fireworksTag.getByte("Flight");
        final Fireworks fireworks = new Fireworks(flightDuration, (explosionsTag != null) ? explosionsTag.stream().limit(256L).map((Function<? super CompoundTag, ?>)this::readExplosion).toArray(FireworkExplosion[]::new) : new FireworkExplosion[0]);
        data.set(StructuredDataKey.FIREWORKS, fireworks);
    }
    
    private void updateEffects(final ListTag<CompoundTag> effects, final StructuredDataContainer data) {
        final SuspiciousStewEffect[] suspiciousStewEffects = new SuspiciousStewEffect[effects.size()];
        for (int i = 0; i < effects.size(); ++i) {
            final CompoundTag effect = effects.get(i);
            final String effectIdString = effect.getString("id", "luck");
            final int duration = effect.getInt("duration");
            final int effectId = PotionEffects1_20_5.keyToId(effectIdString);
            if (effectId != -1) {
                final SuspiciousStewEffect stewEffect = new SuspiciousStewEffect(effectId, duration);
                suspiciousStewEffects[i] = stewEffect;
            }
        }
        data.set(StructuredDataKey.SUSPICIOUS_STEW_EFFECTS, suspiciousStewEffects);
    }
    
    private void updateLodestoneTracker(final boolean tracked, final CompoundTag lodestonePosTag, final String lodestoneDimension, final StructuredDataContainer data) {
        GlobalBlockPosition position = null;
        if (lodestonePosTag != null && lodestoneDimension != null) {
            final int x = lodestonePosTag.getInt("X");
            final int y = lodestonePosTag.getInt("Y");
            final int z = lodestonePosTag.getInt("Z");
            position = new GlobalBlockPosition(lodestoneDimension, x, y, z);
        }
        data.set(StructuredDataKey.LODESTONE_TRACKER, new LodestoneTracker(position, tracked));
    }
    
    private FireworkExplosion readExplosion(final CompoundTag tag) {
        final int shape = tag.getInt("Type");
        final IntArrayTag colors = tag.getIntArrayTag("Colors");
        final IntArrayTag fadeColors = tag.getIntArrayTag("FadeColors");
        final boolean trail = tag.getBoolean("Trail");
        final boolean flicker = tag.getBoolean("Flicker");
        return new FireworkExplosion(shape, (colors != null) ? colors.getValue() : new int[0], (fadeColors != null) ? fadeColors.getValue() : new int[0], trail, flicker);
    }
    
    private void updateWritableBookPages(final StructuredDataContainer data, final CompoundTag tag) {
        final ListTag<StringTag> pagesTag = tag.getListTag("pages", StringTag.class);
        final CompoundTag filteredPagesTag = tag.getCompoundTag("filtered_pages");
        if (pagesTag == null) {
            return;
        }
        final List<FilterableString> pages = new ArrayList<FilterableString>();
        for (int i = 0; i < pagesTag.size(); ++i) {
            final StringTag page = pagesTag.get(i);
            String filtered = null;
            if (filteredPagesTag != null) {
                final StringTag filteredPage = filteredPagesTag.getStringTag(String.valueOf(i));
                if (filteredPage != null) {
                    filtered = this.limit(filteredPage.getValue(), 1024);
                }
            }
            pages.add(new FilterableString(this.limit(page.getValue(), 1024), filtered));
            if (pages.size() == 100) {
                break;
            }
        }
        data.set(StructuredDataKey.WRITABLE_BOOK_CONTENT, pages.toArray(new FilterableString[0]));
    }
    
    private void updateWrittenBookPages(final UserConnection connection, final StructuredDataContainer data, final CompoundTag tag) {
        final String title = tag.getString("title");
        final String author = tag.getString("author");
        final ListTag<StringTag> pagesTag = tag.getListTag("pages", StringTag.class);
        boolean valid = author != null && title != null && title.length() <= 32 && pagesTag != null;
        if (valid) {
            for (final StringTag page : pagesTag) {
                if (page.getValue().length() > 32767) {
                    valid = false;
                    break;
                }
            }
        }
        final List<FilterableComponent> pages = new ArrayList<FilterableComponent>();
        if (valid) {
            final CompoundTag filteredPagesTag = tag.getCompoundTag("filtered_pages");
            for (int i = 0; i < pagesTag.size(); ++i) {
                final StringTag page2 = pagesTag.get(i);
                Tag filtered = null;
                if (filteredPagesTag != null) {
                    final StringTag filteredPage = filteredPagesTag.getStringTag(String.valueOf(i));
                    if (filteredPage != null) {
                        try {
                            filtered = this.jsonToTag(connection, filteredPage);
                        }
                        catch (final Exception e) {
                            continue;
                        }
                    }
                }
                Tag parsedPage;
                try {
                    parsedPage = this.jsonToTag(connection, page2);
                }
                catch (final Exception e) {
                    continue;
                }
                pages.add(new FilterableComponent(parsedPage, filtered));
            }
        }
        else {
            final CompoundTag invalidPage = new CompoundTag();
            invalidPage.putString("text", "* Invalid book tag *");
            invalidPage.putString("color", "#AA0000");
            pages.add(new FilterableComponent(invalidPage, null));
        }
        final String filteredTitle = tag.getString("filtered_title");
        final int generation = tag.getInt("generation");
        final boolean resolved = tag.getBoolean("resolved");
        final WrittenBook writtenBook = new WrittenBook(new FilterableString(this.limit((title == null) ? "" : title, 32), this.limit(filteredTitle, 32)), (author == null) ? "" : author, MathUtil.clamp(generation, 0, 3), pages.toArray(new FilterableComponent[0]), resolved);
        data.set(StructuredDataKey.WRITTEN_BOOK_CONTENT, writtenBook);
    }
    
    private Tag jsonToTag(final UserConnection connection, final StringTag stringTag) {
        final Tag tag = ComponentUtil.jsonStringToTag(stringTag.getValue(), SerializerVersion.V1_20_3, SerializerVersion.V1_20_3);
        ((Protocol1_20_3To1_20_5)this.protocol).getComponentRewriter().processTag(connection, tag);
        return tag;
    }
    
    private void updateItemList(final UserConnection connection, final StructuredDataContainer data, final CompoundTag tag, final String key, final StructuredDataKey<Item[]> dataKey, final boolean allowEmpty) {
        final ListTag<CompoundTag> itemsTag = tag.getListTag(key, CompoundTag.class);
        if (itemsTag != null) {
            final Item[] items = itemsTag.stream().limit(256L).map(item -> this.itemFromTag(connection, item)).filter(item -> allowEmpty || !item.isEmpty()).toArray(Item[]::new);
            data.set(dataKey, items);
        }
    }
    
    private Item itemFromTag(final UserConnection connection, final CompoundTag item) {
        final String id = item.getString("id");
        if (id == null) {
            return StructuredItem.empty();
        }
        final int itemId = StructuredDataConverter.removeItemBackupTag(item, this.unmappedItemId(id));
        if (itemId == -1) {
            return StructuredItem.empty();
        }
        final byte count = item.getByte("Count", (byte)1);
        final CompoundTag tag = item.getCompoundTag("tag");
        return this.handleItemToClient(connection, new DataItem(itemId, count, tag));
    }
    
    private void updateEnchantments(final StructuredDataContainer data, final CompoundTag tag, final String key, final StructuredDataKey<Enchantments> newKey, final boolean show) {
        final ListTag<CompoundTag> enchantmentsTag = tag.getListTag(key, CompoundTag.class);
        if (enchantmentsTag == null) {
            return;
        }
        final Enchantments enchantments = new Enchantments(new Int2IntOpenHashMap(), show);
        for (final CompoundTag enchantment : enchantmentsTag) {
            String id = enchantment.getString("id");
            final NumberTag lvl = enchantment.getNumberTag("lvl");
            if (id != null) {
                if (lvl == null) {
                    continue;
                }
                if (Key.stripMinecraftNamespace(id).equals("sweeping")) {
                    id = Key.namespaced("sweeping_edge");
                }
                final int intId = Enchantments1_20_5.keyToId(id);
                if (intId == -1) {
                    continue;
                }
                enchantments.enchantments().put(intId, MathUtil.clamp(lvl.asInt(), 0, 255));
            }
        }
        data.set(newKey, enchantments);
        if (!enchantmentsTag.isEmpty() && enchantments.size() == 0) {
            data.set(StructuredDataKey.ENCHANTMENT_GLINT_OVERRIDE, true);
        }
    }
    
    private void updateProfile(final StructuredDataContainer data, final Tag skullOwnerTag) {
        if (skullOwnerTag instanceof final StringTag nameTag) {
            final String name = nameTag.getValue();
            if (this.isValidName(name)) {
                data.set(StructuredDataKey.PROFILE, new GameProfile(name, null, BlockItemPacketRewriter1_20_5.EMPTY_PROPERTIES));
            }
        }
        else if (skullOwnerTag instanceof final CompoundTag skullOwner) {
            String name = skullOwner.getString("Name", "");
            if (!this.isValidName(name)) {
                name = null;
            }
            final IntArrayTag idTag = skullOwner.getIntArrayTag("Id");
            UUID uuid = null;
            if (idTag != null) {
                uuid = UUIDUtil.fromIntArray(idTag.getValue());
            }
            final List<GameProfile.Property> properties = new ArrayList<GameProfile.Property>(1);
            final CompoundTag propertiesTag = skullOwner.getCompoundTag("Properties");
            if (propertiesTag != null) {
                this.updateProperties(propertiesTag, properties);
            }
            data.set(StructuredDataKey.PROFILE, new GameProfile(name, uuid, properties.toArray(BlockItemPacketRewriter1_20_5.EMPTY_PROPERTIES)));
        }
    }
    
    private String limit(final String s, final int length) {
        if (s == null) {
            return null;
        }
        return (s.length() > length) ? s.substring(0, length) : s;
    }
    
    private void updateBees(final StructuredDataContainer data, final ListTag<CompoundTag> beesTag) {
        final Bee[] bees = beesTag.stream().map(bee -> {
            final CompoundTag entityData = bee.getCompoundTag("EntityData");
            if (entityData == null) {
                return null;
            }
            else {
                final int ticksInHive = bee.getInt("TicksInHive");
                final int minOccupationTicks = bee.getInt("MinOccupationTicks");
                return new Bee(entityData, ticksInHive, minOccupationTicks);
            }
        }).filter(Objects::nonNull).toArray(Bee[]::new);
        data.set(StructuredDataKey.BEES, bees);
    }
    
    private void updateProperties(final CompoundTag propertiesTag, final List<GameProfile.Property> properties) {
        for (final Map.Entry<String, Tag> entry : propertiesTag.entrySet()) {
            final ListTag<?> value2 = entry.getValue();
            if (value2 instanceof ListTag) {
                final ListTag<?> listTag = value2;
                for (final Tag propertyTag : listTag) {
                    if (propertyTag instanceof final CompoundTag compoundTag) {
                        final String value = compoundTag.getString("Value", "");
                        final String signature = compoundTag.getString("Signature");
                        properties.add(new GameProfile.Property(this.limit(entry.getKey(), 64), value, this.limit(signature, 1024)));
                        if (properties.size() == 16) {
                            return;
                        }
                        continue;
                    }
                }
            }
        }
    }
    
    private void updateMapDecorations(final StructuredDataContainer data, final ListTag<CompoundTag> decorationsTag) {
        final CompoundTag updatedDecorationsTag = new CompoundTag();
        for (final CompoundTag decorationTag : decorationsTag) {
            final String id = decorationTag.getString("id", "");
            final int type = decorationTag.getInt("type");
            final double x = decorationTag.getDouble("x");
            final double z = decorationTag.getDouble("z");
            final float rotation = decorationTag.getFloat("rot");
            final CompoundTag updatedDecorationTag = new CompoundTag();
            updatedDecorationTag.putString("type", MapDecorations1_20_5.idToKey(type));
            updatedDecorationTag.putDouble("x", x);
            updatedDecorationTag.putDouble("z", z);
            updatedDecorationTag.putFloat("rotation", rotation);
            updatedDecorationsTag.put(id, updatedDecorationTag);
        }
        data.set(StructuredDataKey.MAP_DECORATIONS, updatedDecorationsTag);
    }
    
    private void updateDisplay(final UserConnection connection, final StructuredDataContainer data, final CompoundTag displayTag, final int hideFlags) {
        if (displayTag == null) {
            return;
        }
        final NumberTag mapColorTag = displayTag.getNumberTag("MapColor");
        if (mapColorTag != null) {
            data.set(StructuredDataKey.MAP_COLOR, mapColorTag.asInt());
        }
        final StringTag nameTag = displayTag.getStringTag("Name");
        if (nameTag != null) {
            try {
                final Tag convertedName = this.jsonToTag(connection, nameTag);
                data.set(StructuredDataKey.CUSTOM_NAME, convertedName);
            }
            catch (final Exception ex) {}
        }
        final ListTag<StringTag> loreTag = displayTag.getListTag("Lore", StringTag.class);
        if (loreTag != null) {
            try {
                data.set(StructuredDataKey.LORE, loreTag.stream().limit(256L).map(t -> this.jsonToTag(connection, t)).toArray(Tag[]::new));
            }
            catch (final Exception ex2) {}
        }
        final NumberTag colorTag = displayTag.getNumberTag("color");
        if (colorTag != null) {
            data.set(StructuredDataKey.DYED_COLOR, new DyedColor(colorTag.asInt(), (hideFlags & 0x40) == 0x0));
        }
    }
    
    private void addBlockEntityId(final CompoundTag tag, final String id) {
        if (!tag.contains("id")) {
            tag.putString("id", id);
        }
    }
    
    private boolean isUnknownBlockEntity(final int id) {
        return id < 0 || id > 42;
    }
    
    private void updateBlockEntityTag(final UserConnection connection, final StructuredDataContainer data, final CompoundTag tag) {
        if (tag == null) {
            return;
        }
        if (data != null) {
            final StringTag lockTag = tag.getStringTag("Lock");
            if (lockTag != null) {
                data.set(StructuredDataKey.LOCK, lockTag);
            }
            final ListTag<CompoundTag> beesTag = tag.getListTag("Bees", CompoundTag.class);
            if (beesTag != null) {
                this.updateBees(data, beesTag);
                this.addBlockEntityId(tag, "beehive");
            }
            final ListTag<StringTag> sherdsTag = tag.getListTag("sherds", StringTag.class);
            if (sherdsTag != null && sherdsTag.size() == 4) {
                final String backSherd = sherdsTag.get(0).getValue();
                final String leftSherd = sherdsTag.get(1).getValue();
                final String rightSherd = sherdsTag.get(2).getValue();
                final String frontSherd = sherdsTag.get(3).getValue();
                data.set(StructuredDataKey.POT_DECORATIONS, new PotDecorations(this.toMappedItemId(backSherd), this.toMappedItemId(leftSherd), this.toMappedItemId(rightSherd), this.toMappedItemId(frontSherd)));
                this.addBlockEntityId(tag, "decorated_pot");
            }
            final StringTag noteBlockSoundTag = tag.getStringTag("note_block_sound");
            if (noteBlockSoundTag != null) {
                data.set(StructuredDataKey.NOTE_BLOCK_SOUND, noteBlockSoundTag.getValue());
                this.addBlockEntityId(tag, "player_head");
            }
            final StringTag lootTableTag = tag.getStringTag("LootTable");
            if (lootTableTag != null) {
                final long lootTableSeed = tag.getLong("LootTableSeed");
                final CompoundTag containerLoot = new CompoundTag();
                containerLoot.putString("loot_table", lootTableTag.getValue());
                containerLoot.putLong("loot_table_seed", lootTableSeed);
                data.set(StructuredDataKey.CONTAINER_LOOT, containerLoot);
            }
            final Tag baseColorTag = tag.remove("Base");
            if (baseColorTag instanceof final NumberTag baseColorIntTag) {
                data.set(StructuredDataKey.BASE_COLOR, baseColorIntTag.asInt());
            }
            if (tag.contains("Items")) {
                this.updateItemList(connection, data, tag, "Items", StructuredDataKey.CONTAINER1_20_5, true);
                this.addBlockEntityId(tag, "shulker_box");
            }
        }
        final Tag skullOwnerTag = tag.remove("SkullOwner");
        if (skullOwnerTag instanceof final StringTag nameTag) {
            final CompoundTag profileTag = new CompoundTag();
            profileTag.putString("name", nameTag.getValue());
            tag.put("profile", profileTag);
        }
        else if (skullOwnerTag instanceof final CompoundTag skullOwnerCompoundTag) {
            this.updateSkullOwnerTag(tag, skullOwnerCompoundTag);
        }
        final ListTag<CompoundTag> patternsTag = tag.getListTag("Patterns", CompoundTag.class);
        if (patternsTag != null) {
            final BannerPatternStorage patternStorage = connection.get(BannerPatternStorage.class);
            final BannerPatternLayer[] layers = patternsTag.stream().map(patternTag -> {
                final String pattern = patternTag.getString("Pattern", "");
                final int color = patternTag.getInt("Color", -1);
                final String fullPatternIdentifier = BannerPatterns1_20_5.compactToFullId(pattern);
                if (fullPatternIdentifier == null || color == -1) {
                    return null;
                }
                else {
                    patternTag.remove("Pattern");
                    patternTag.remove("Color");
                    patternTag.putString("pattern", fullPatternIdentifier);
                    patternTag.putString("color", DyeColors.colorById(color));
                    final int id = (patternStorage != null) ? patternStorage.bannerPatterns().keyToId(fullPatternIdentifier) : BannerPatterns1_20_5.keyToId(fullPatternIdentifier);
                    Object o2 = null;
                    if (id != -1) {
                        new(com.viaversion.viaversion.api.minecraft.item.data.BannerPatternLayer.class)();
                        new BannerPatternLayer(Holder.of(id), color);
                    }
                    else {
                        o2 = null;
                    }
                    return o2;
                }
            }).filter(Objects::nonNull).toArray(BannerPatternLayer[]::new);
            tag.remove("Patterns");
            tag.put("patterns", patternsTag);
            this.addBlockEntityId(tag, "banner");
            if (data != null) {
                data.set(StructuredDataKey.BANNER_PATTERNS, layers);
            }
        }
        this.removeEmptyItem(tag, "item");
        this.removeEmptyItem(tag, "RecordItem");
        this.removeEmptyItem(tag, "Book");
    }
    
    private void removeEmptyItem(final CompoundTag tag, final String key) {
        final CompoundTag itemTag = tag.getCompoundTag(key);
        if (itemTag != null) {
            final int id = itemTag.getInt("id");
            if (id == 0) {
                tag.remove(key);
            }
        }
    }
    
    private void updateSkullOwnerTag(final CompoundTag tag, final CompoundTag skullOwnerTag) {
        final CompoundTag profileTag = new CompoundTag();
        tag.put("profile", profileTag);
        final String name = skullOwnerTag.getString("Name");
        if (name != null && this.isValidName(name)) {
            profileTag.putString("name", name);
        }
        final IntArrayTag idTag = skullOwnerTag.getIntArrayTag("Id");
        if (idTag != null) {
            profileTag.put("id", idTag);
        }
        final Tag remove = skullOwnerTag.remove("Properties");
        if (remove instanceof final CompoundTag propertiesTag) {
            final ListTag<CompoundTag> propertiesListTag = new ListTag<CompoundTag>(CompoundTag.class);
            for (final Map.Entry<String, Tag> entry : propertiesTag.entrySet()) {
                final ListTag<?> value2 = entry.getValue();
                if (value2 instanceof ListTag) {
                    final ListTag<?> entryValue = value2;
                    for (final Tag propertyTag : entryValue) {
                        if (propertyTag instanceof final CompoundTag propertyCompoundTag) {
                            final CompoundTag updatedPropertyTag = new CompoundTag();
                            final String value = propertyCompoundTag.getString("Value", "");
                            final String signature = propertyCompoundTag.getString("Signature");
                            updatedPropertyTag.putString("name", entry.getKey());
                            updatedPropertyTag.putString("value", value);
                            if (signature != null) {
                                updatedPropertyTag.putString("signature", signature);
                            }
                            propertiesListTag.add(updatedPropertyTag);
                        }
                    }
                }
            }
            profileTag.put("properties", propertiesListTag);
        }
    }
    
    private boolean isValidName(final String name) {
        if (name.length() > 16) {
            return false;
        }
        for (int i = 0, len = name.length(); i < len; ++i) {
            final char c = name.charAt(i);
            if (c < '!' || c > '~') {
                return false;
            }
        }
        return true;
    }
    
    static {
        MOB_TAGS = new String[] { "NoAI", "Silent", "NoGravity", "Glowing", "Invulnerable", "Health", "Age", "Variant", "HuntingCooldown", "BucketVariantTag" };
        ATTRIBUTE_OPERATIONS = new String[] { "add_value", "add_multiplied_base", "add_multiplied_total" };
        DATA_CONVERTER = new StructuredDataConverter(false);
        EMPTY_PROPERTIES = new GameProfile.Property[0];
        EMPTY_PROPERTY_MATCHERS = new StatePropertyMatcher[0];
    }
}
