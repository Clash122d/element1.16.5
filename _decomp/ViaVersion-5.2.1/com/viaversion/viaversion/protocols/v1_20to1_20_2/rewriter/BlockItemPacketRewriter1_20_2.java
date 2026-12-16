// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20to1_20_2.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.data.PotionEffects1_20_2;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.Iterator;
import com.viaversion.viaversion.api.minecraft.chunks.DataPalette;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.rewriter.RecipeRewriter1_19_4;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.minecraft.blockentity.BlockEntity;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_20_2;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_18;
import com.viaversion.viaversion.util.MathUtil;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.ChunkPosition;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.Protocol1_20To1_20_2;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ServerboundPackets1_20_2;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.packet.ClientboundPackets1_19_4;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public final class BlockItemPacketRewriter1_20_2 extends ItemRewriter<ClientboundPackets1_19_4, ServerboundPackets1_20_2, Protocol1_20To1_20_2>
{
    public BlockItemPacketRewriter1_20_2(final Protocol1_20To1_20_2 protocol) {
        super(protocol, Types.ITEM1_13_2, Types.ITEM1_13_2_ARRAY, Types.ITEM1_20_2, Types.ITEM1_20_2_ARRAY);
    }
    
    public void registerPackets() {
        final BlockRewriter<ClientboundPackets1_19_4> blockRewriter = BlockRewriter.for1_14((Protocol<ClientboundPackets1_19_4, ?, ?, ?>)this.protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_19_4.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_19_4.BLOCK_UPDATE);
        blockRewriter.registerSectionBlocksUpdate1_20(ClientboundPackets1_19_4.SECTION_BLOCKS_UPDATE);
        blockRewriter.registerLevelEvent(ClientboundPackets1_19_4.LEVEL_EVENT, 1010, 2001);
        ((ItemRewriter<ClientboundPackets1_19_4, S, T>)this).registerSetContent1_17_1(ClientboundPackets1_19_4.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_19_4, S, T>)this).registerSetSlot1_17_1(ClientboundPackets1_19_4.CONTAINER_SET_SLOT);
        ((ItemRewriter<C, ServerboundPackets1_20_2, T>)this).registerContainerClick1_17_1(ServerboundPackets1_20_2.CONTAINER_CLICK);
        ((ItemRewriter<ClientboundPackets1_19_4, S, T>)this).registerMerchantOffers1_19(ClientboundPackets1_19_4.MERCHANT_OFFERS);
        ((ItemRewriter<C, ServerboundPackets1_20_2, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_20_2.SET_CREATIVE_MODE_SLOT);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_2>)this.protocol).registerServerbound(ServerboundPackets1_20_2.SET_BEACON, wrapper -> {
            if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                wrapper.write(Types.VAR_INT, wrapper.read((Type<Integer>)Types.VAR_INT) + 1);
            }
            if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                wrapper.write(Types.VAR_INT, wrapper.read((Type<Integer>)Types.VAR_INT) + 1);
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.FORGET_LEVEL_CHUNK, wrapper -> {
            final int x = wrapper.read((Type<Integer>)Types.INT);
            final int z = wrapper.read((Type<Integer>)Types.INT);
            wrapper.write(Types.CHUNK_POSITION, new ChunkPosition(x, z));
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.TAG_QUERY, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.write(Types.COMPOUND_TAG, (CompoundTag)wrapper.read((Type<T>)Types.NAMED_COMPOUND_TAG));
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.BLOCK_ENTITY_DATA, wrapper -> {
            wrapper.passthrough(Types.BLOCK_POSITION1_14);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.write(Types.COMPOUND_TAG, this.handleBlockEntity(wrapper.read(Types.NAMED_COMPOUND_TAG)));
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.LEVEL_CHUNK_WITH_LIGHT, wrapper -> {
            final EntityTracker tracker = ((Protocol1_20To1_20_2)this.protocol).getEntityRewriter().tracker(wrapper.user());
            final Type<Chunk> chunkType = new ChunkType1_18(tracker.currentWorldSectionHeight(), MathUtil.ceilLog2(((Protocol1_20To1_20_2)this.protocol).getMappingData().getBlockStateMappings().size()), MathUtil.ceilLog2(tracker.biomesSent()));
            final Chunk chunk = wrapper.read(chunkType);
            final Type<Chunk> newChunkType = new ChunkType1_20_2(tracker.currentWorldSectionHeight(), MathUtil.ceilLog2(((Protocol1_20To1_20_2)this.protocol).getMappingData().getBlockStateMappings().mappedSize()), MathUtil.ceilLog2(tracker.biomesSent()));
            wrapper.write(newChunkType, chunk);
            chunk.getSections();
            final ChunkSection[] array;
            int j = 0;
            for (int length = array.length; j < length; ++j) {
                final ChunkSection section = array[j];
                final DataPalette blockPalette = section.palette(PaletteType.BLOCKS);
                for (int i = 0; i < blockPalette.size(); ++i) {
                    final int id = blockPalette.idByIndex(i);
                    blockPalette.setIdByIndex(i, ((Protocol1_20To1_20_2)this.protocol).getMappingData().getNewBlockStateId(id));
                }
            }
            chunk.blockEntities().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final BlockEntity blockEntity = iterator.next();
                this.handleBlockEntity(blockEntity.tag());
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.UPDATE_ADVANCEMENTS, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), k = 0; k < size; ++k) {
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.OPTIONAL_STRING);
                if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                    wrapper.passthrough(Types.COMPONENT);
                    wrapper.passthrough(Types.COMPONENT);
                    wrapper.write(Types.ITEM1_20_2, this.handleItemToClient(wrapper.user(), wrapper.read(Types.ITEM1_13_2)));
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    final int flags = wrapper.passthrough((Type<Integer>)Types.INT);
                    if ((flags & 0x1) != 0x0) {
                        wrapper.passthrough(Types.STRING);
                    }
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                }
                wrapper.read(Types.STRING_ARRAY);
                for (int requirements = wrapper.passthrough((Type<Integer>)Types.VAR_INT), array2 = 0; array2 < requirements; ++array2) {
                    wrapper.passthrough(Types.STRING_ARRAY);
                }
                wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.SET_EQUIPMENT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    byte slot;
                    do {
                        slot = wrapper.passthrough((Type<Byte>)Types.BYTE);
                        wrapper.write(Types.ITEM1_20_2, BlockItemPacketRewriter1_20_2.this.handleItemToClient(wrapper.user(), wrapper.read(Types.ITEM1_13_2)));
                    } while ((slot & 0xFFFFFF80) != 0x0);
                });
            }
        });
        new RecipeRewriter1_19_4<ClientboundPackets1_19_4>(this.protocol) {
            @Override
            protected Type<Item> mappedItemType() {
                return BlockItemPacketRewriter1_20_2.this.mappedItemType();
            }
            
            @Override
            protected Type<Item[]> mappedItemArrayType() {
                return BlockItemPacketRewriter1_20_2.this.mappedItemArrayType();
            }
        }.register(ClientboundPackets1_19_4.UPDATE_RECIPES);
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        if (item.tag() != null) {
            to1_20_2Effects(item);
        }
        return super.handleItemToClient(connection, item);
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        if (item.tag() != null) {
            to1_20_1Effects(item);
        }
        return super.handleItemToServer(connection, item);
    }
    
    public static void to1_20_2Effects(final Item item) {
        final Tag customPotionEffectsTag = item.tag().remove("CustomPotionEffects");
        if (customPotionEffectsTag instanceof ListTag) {
            final ListTag<?> effectsTag = (ListTag<?>)customPotionEffectsTag;
            item.tag().put("custom_potion_effects", customPotionEffectsTag);
            for (final Tag tag : effectsTag) {
                if (tag instanceof final CompoundTag effectTag) {
                    final Tag idTag = effectTag.remove("Id");
                    if (idTag instanceof final NumberTag numberTag) {
                        final String key = PotionEffects1_20_2.idToKey(numberTag.asInt() - 1);
                        if (key != null) {
                            effectTag.put("id", new StringTag(key));
                        }
                    }
                    renameTag(effectTag, "Amplifier", "amplifier");
                    renameTag(effectTag, "Duration", "duration");
                    renameTag(effectTag, "Ambient", "ambient");
                    renameTag(effectTag, "ShowParticles", "show_particles");
                    renameTag(effectTag, "ShowIcon", "show_icon");
                    renameTag(effectTag, "HiddenEffect", "hidden_effect");
                    renameTag(effectTag, "FactorCalculationData", "factor_calculation_data");
                }
            }
        }
    }
    
    public static void to1_20_1Effects(final Item item) {
        final Tag customPotionEffectsTag = item.tag().remove("custom_potion_effects");
        if (customPotionEffectsTag instanceof ListTag) {
            final ListTag<?> effectsTag = (ListTag<?>)customPotionEffectsTag;
            item.tag().put("CustomPotionEffects", effectsTag);
            for (final Tag tag : effectsTag) {
                if (tag instanceof final CompoundTag effectTag) {
                    final Tag remove = effectTag.remove("id");
                    if (remove instanceof final StringTag idTag) {
                        final int id = PotionEffects1_20_2.keyToId(idTag.getValue());
                        effectTag.putInt("Id", id + 1);
                    }
                    renameTag(effectTag, "amplifier", "Amplifier");
                    renameTag(effectTag, "duration", "Duration");
                    renameTag(effectTag, "ambient", "Ambient");
                    renameTag(effectTag, "show_particles", "ShowParticles");
                    renameTag(effectTag, "show_icon", "ShowIcon");
                    renameTag(effectTag, "hidden_effect", "HiddenEffect");
                    renameTag(effectTag, "factor_calculation_data", "FactorCalculationData");
                }
            }
        }
    }
    
    private static void renameTag(final CompoundTag tag, final String entryName, final String toEntryName) {
        final Tag entry = tag.remove(entryName);
        if (entry != null) {
            tag.put(toEntryName, entry);
        }
    }
    
    private CompoundTag handleBlockEntity(final CompoundTag tag) {
        if (tag == null) {
            return null;
        }
        final Tag primaryEffect = tag.remove("Primary");
        if (primaryEffect instanceof NumberTag && ((NumberTag)primaryEffect).asInt() != 0) {
            tag.put("primary_effect", new StringTag(PotionEffects1_20_2.idToKeyOrLuck(((NumberTag)primaryEffect).asInt() - 1)));
        }
        final Tag secondaryEffect = tag.remove("Secondary");
        if (secondaryEffect instanceof NumberTag && ((NumberTag)secondaryEffect).asInt() != 0) {
            tag.put("secondary_effect", new StringTag(PotionEffects1_20_2.idToKeyOrLuck(((NumberTag)secondaryEffect).asInt() - 1)));
        }
        return tag;
    }
}
