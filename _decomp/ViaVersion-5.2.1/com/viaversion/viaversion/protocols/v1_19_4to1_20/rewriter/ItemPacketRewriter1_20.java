// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_19_4to1_20.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.rewriter.RecipeRewriter1_19_4;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.BlockChangeRecord;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.minecraft.blockentity.BlockEntity;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_18;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_19_4to1_20.Protocol1_19_4To1_20;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.packet.ServerboundPackets1_19_4;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.packet.ClientboundPackets1_19_4;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public final class ItemPacketRewriter1_20 extends ItemRewriter<ClientboundPackets1_19_4, ServerboundPackets1_19_4, Protocol1_19_4To1_20>
{
    public ItemPacketRewriter1_20(final Protocol1_19_4To1_20 protocol) {
        super(protocol, Types.ITEM1_13_2, Types.ITEM1_13_2_ARRAY);
    }
    
    public void registerPackets() {
        final BlockRewriter<ClientboundPackets1_19_4> blockRewriter = BlockRewriter.for1_14((Protocol<ClientboundPackets1_19_4, ?, ?, ?>)this.protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_19_4.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_19_4.BLOCK_UPDATE);
        blockRewriter.registerLevelEvent(ClientboundPackets1_19_4.LEVEL_EVENT, 1010, 2001);
        blockRewriter.registerBlockEntityData(ClientboundPackets1_19_4.BLOCK_ENTITY_DATA, this::handleBlockEntity);
        ((ItemRewriter<ClientboundPackets1_19_4, S, T>)this).registerOpenScreen(ClientboundPackets1_19_4.OPEN_SCREEN);
        ((ItemRewriter<ClientboundPackets1_19_4, S, T>)this).registerCooldown(ClientboundPackets1_19_4.COOLDOWN);
        ((ItemRewriter<ClientboundPackets1_19_4, S, T>)this).registerSetContent1_17_1(ClientboundPackets1_19_4.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_19_4, S, T>)this).registerSetSlot1_17_1(ClientboundPackets1_19_4.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_19_4, S, T>)this).registerSetEquipment(ClientboundPackets1_19_4.SET_EQUIPMENT);
        ((ItemRewriter<C, ServerboundPackets1_19_4, T>)this).registerContainerClick1_17_1(ServerboundPackets1_19_4.CONTAINER_CLICK);
        ((ItemRewriter<ClientboundPackets1_19_4, S, T>)this).registerMerchantOffers1_19(ClientboundPackets1_19_4.MERCHANT_OFFERS);
        ((ItemRewriter<C, ServerboundPackets1_19_4, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_19_4.SET_CREATIVE_MODE_SLOT);
        ((ItemRewriter<ClientboundPackets1_19_4, S, T>)this).registerContainerSetData(ClientboundPackets1_19_4.CONTAINER_SET_DATA);
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.UPDATE_ADVANCEMENTS, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.OPTIONAL_STRING);
                if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                    wrapper.passthrough(Types.COMPONENT);
                    wrapper.passthrough(Types.COMPONENT);
                    this.handleItemToClient(wrapper.user(), wrapper.passthrough(Types.ITEM1_13_2));
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    final int flags = wrapper.passthrough((Type<Integer>)Types.INT);
                    if ((flags & 0x1) != 0x0) {
                        wrapper.passthrough(Types.STRING);
                    }
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                }
                wrapper.passthrough(Types.STRING_ARRAY);
                for (int requirements = wrapper.passthrough((Type<Integer>)Types.VAR_INT), array = 0; array < requirements; ++array) {
                    wrapper.passthrough(Types.STRING_ARRAY);
                }
                wrapper.write(Types.BOOLEAN, false);
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.OPEN_SIGN_EDITOR, wrapper -> {
            wrapper.passthrough(Types.BLOCK_POSITION1_14);
            wrapper.write(Types.BOOLEAN, true);
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19_4>)this.protocol).registerServerbound(ServerboundPackets1_19_4.SIGN_UPDATE, wrapper -> {
            wrapper.passthrough(Types.BLOCK_POSITION1_14);
            final boolean frontText = wrapper.read((Type<Boolean>)Types.BOOLEAN);
            if (!frontText) {
                wrapper.cancel();
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.LEVEL_CHUNK_WITH_LIGHT, new PacketHandlers() {
            @Override
            protected void register() {
                this.handler(blockRewriter.chunkHandler1_19(ChunkType1_18::new, (user, blockEntity) -> ItemPacketRewriter1_20.this.handleBlockEntity(blockEntity)));
                this.read(Types.BOOLEAN);
            }
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.LIGHT_UPDATE, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.read((Type<Object>)Types.BOOLEAN);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.SECTION_BLOCKS_UPDATE, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.LONG);
                this.read(Types.BOOLEAN);
                this.handler(wrapper -> {
                    final BlockChangeRecord[] array = wrapper.passthrough(Types.VAR_LONG_BLOCK_CHANGE_ARRAY);
                    int i = 0;
                    for (int length = array.length; i < length; ++i) {
                        final BlockChangeRecord record = array[i];
                        record.setBlockId(((Protocol1_19_4To1_20)ItemPacketRewriter1_20.this.protocol).getMappingData().getNewBlockStateId(record.getBlockId()));
                    }
                });
            }
        });
        final RecipeRewriter<ClientboundPackets1_19_4> recipeRewriter = new RecipeRewriter1_19_4<ClientboundPackets1_19_4>((Protocol<ClientboundPackets1_19_4, ?, ?, ?>)this.protocol);
        ((AbstractProtocol<ClientboundPackets1_19_4, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_19_4.UPDATE_RECIPES, wrapper -> {
            int newSize;
            for (int size2 = newSize = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < size2; ++j) {
                final String type = wrapper.read(Types.STRING);
                final String cutType = Key.stripMinecraftNamespace(type);
                if (cutType.equals("smithing")) {
                    --newSize;
                    wrapper.read(Types.STRING);
                    wrapper.read(Types.ITEM1_13_2_ARRAY);
                    wrapper.read(Types.ITEM1_13_2_ARRAY);
                    wrapper.read(Types.ITEM1_13_2);
                }
                else {
                    wrapper.write(Types.STRING, type);
                    wrapper.passthrough(Types.STRING);
                    recipeRewriter.handleRecipeType(wrapper, cutType);
                }
            }
            wrapper.set(Types.VAR_INT, 0, newSize);
        });
    }
    
    private void handleBlockEntity(final BlockEntity blockEntity) {
        if (blockEntity.typeId() != 7 && blockEntity.typeId() != 8) {
            return;
        }
        final CompoundTag tag = blockEntity.tag();
        final CompoundTag frontText = new CompoundTag();
        tag.put("front_text", frontText);
        final ListTag<StringTag> messages = new ListTag<StringTag>(StringTag.class);
        for (int i = 1; i < 5; ++i) {
            final Tag text = tag.remove("Text" + i);
            messages.add((text instanceof StringTag) ? ((StringTag)text) : new StringTag(ComponentUtil.emptyJsonComponentString()));
        }
        frontText.put("messages", messages);
        final ListTag<StringTag> filteredMessages = new ListTag<StringTag>(StringTag.class);
        for (int j = 1; j < 5; ++j) {
            final Tag text2 = tag.remove("FilteredText" + j);
            filteredMessages.add((text2 instanceof StringTag) ? ((StringTag)text2) : messages.get(j - 1));
        }
        if (!filteredMessages.equals(messages)) {
            frontText.put("filtered_messages", filteredMessages);
        }
        final Tag color = tag.remove("Color");
        if (color != null) {
            frontText.put("color", color);
        }
        final Tag glowing = tag.remove("GlowingText");
        if (glowing != null) {
            frontText.put("has_glowing_text", glowing);
        }
    }
}
