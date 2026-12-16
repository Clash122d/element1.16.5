// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_2to1_20_3.rewriter;

import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.libs.gson.JsonElement;
import java.util.logging.Level;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.util.SerializerVersion;
import java.util.Iterator;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.type.types.version.Types1_20_3;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.rewriter.RecipeRewriter1_20_2;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.data.ParticleMappings;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ServerboundPackets1_20_3;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_20_2;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ClientboundPackets1_20_2;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.Protocol1_20_2To1_20_3;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ServerboundPacket1_20_3;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ClientboundPacket1_20_2;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public final class BlockItemPacketRewriter1_20_3 extends ItemRewriter<ClientboundPacket1_20_2, ServerboundPacket1_20_3, Protocol1_20_2To1_20_3>
{
    public BlockItemPacketRewriter1_20_3(final Protocol1_20_2To1_20_3 protocol) {
        super(protocol, Types.ITEM1_20_2, Types.ITEM1_20_2_ARRAY);
    }
    
    public void registerPackets() {
        final BlockRewriter<ClientboundPacket1_20_2> blockRewriter = BlockRewriter.for1_20_2((Protocol<ClientboundPacket1_20_2, ?, ?, ?>)this.protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_20_2.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_20_2.BLOCK_UPDATE);
        blockRewriter.registerSectionBlocksUpdate1_20(ClientboundPackets1_20_2.SECTION_BLOCKS_UPDATE);
        blockRewriter.registerLevelEvent(ClientboundPackets1_20_2.LEVEL_EVENT, 1010, 2001);
        blockRewriter.registerLevelChunk1_19(ClientboundPackets1_20_2.LEVEL_CHUNK_WITH_LIGHT, ChunkType1_20_2::new);
        blockRewriter.registerBlockEntityData(ClientboundPackets1_20_2.BLOCK_ENTITY_DATA);
        ((ItemRewriter<ClientboundPackets1_20_2, S, T>)this).registerCooldown(ClientboundPackets1_20_2.COOLDOWN);
        ((ItemRewriter<ClientboundPackets1_20_2, S, T>)this).registerSetContent1_17_1(ClientboundPackets1_20_2.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_20_2, S, T>)this).registerSetSlot1_17_1(ClientboundPackets1_20_2.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_20_2, S, T>)this).registerSetEquipment(ClientboundPackets1_20_2.SET_EQUIPMENT);
        ((ItemRewriter<C, ServerboundPackets1_20_3, T>)this).registerContainerClick1_17_1(ServerboundPackets1_20_3.CONTAINER_CLICK);
        ((ItemRewriter<ClientboundPackets1_20_2, S, T>)this).registerMerchantOffers1_19(ClientboundPackets1_20_2.MERCHANT_OFFERS);
        ((ItemRewriter<C, ServerboundPackets1_20_3, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_20_3.SET_CREATIVE_MODE_SLOT);
        ((ItemRewriter<ClientboundPackets1_20_2, S, T>)this).registerContainerSetData(ClientboundPackets1_20_2.CONTAINER_SET_DATA);
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_2.LEVEL_PARTICLES, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.DOUBLE);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final int id = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    final ParticleMappings particleMappings = ((Protocol1_20_2To1_20_3)BlockItemPacketRewriter1_20_3.this.protocol).getMappingData().getParticleMappings();
                    if (id == particleMappings.id("vibration")) {
                        final String resourceLocation = Key.stripMinecraftNamespace(wrapper.read(Types.STRING));
                        wrapper.write(Types.VAR_INT, resourceLocation.equals("block") ? 0 : 1);
                    }
                    return;
                });
                this.handler(((Protocol1_20_2To1_20_3)BlockItemPacketRewriter1_20_3.this.protocol).getParticleRewriter().levelParticlesHandler1_13(Types.VAR_INT));
            }
        });
        ((RecipeRewriter<ClientboundPackets1_20_2>)new RecipeRewriter1_20_2<ClientboundPacket1_20_2>(this.protocol) {
            @Override
            public void handleCraftingShaped(final PacketWrapper wrapper) {
                final int width = wrapper.read((Type<Integer>)Types.VAR_INT);
                final int height = wrapper.read((Type<Integer>)Types.VAR_INT);
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough((Type<Object>)Types.VAR_INT);
                wrapper.write(Types.VAR_INT, width);
                wrapper.write(Types.VAR_INT, height);
                for (int ingredients = height * width, i = 0; i < ingredients; ++i) {
                    this.handleIngredient(wrapper);
                }
                this.rewrite(wrapper.user(), wrapper.passthrough(this.itemType()));
                wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            }
        }).register(ClientboundPackets1_20_2.UPDATE_RECIPES);
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_2.EXPLODE, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.DOUBLE);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            for (int blocks = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < blocks; ++i) {
                wrapper.passthrough((Type<Object>)Types.BYTE);
                wrapper.passthrough((Type<Object>)Types.BYTE);
                wrapper.passthrough((Type<Object>)Types.BYTE);
            }
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.passthrough((Type<Object>)Types.FLOAT);
            wrapper.write(Types.VAR_INT, 1);
            wrapper.write(Types1_20_3.PARTICLE, new Particle(((Protocol1_20_2To1_20_3)this.protocol).getMappingData().getParticleMappings().mappedId("explosion")));
            wrapper.write(Types1_20_3.PARTICLE, new Particle(((Protocol1_20_2To1_20_3)this.protocol).getMappingData().getParticleMappings().mappedId("explosion_emitter")));
            wrapper.write(Types.STRING, "minecraft:entity.generic.explode");
            wrapper.write((Type<Object>)Types.OPTIONAL_FLOAT, null);
        });
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        final CompoundTag tag = item.tag();
        if (tag != null && item.identifier() == 1047) {
            final ListTag<StringTag> pages = tag.getListTag("pages", StringTag.class);
            if (pages != null) {
                for (final StringTag pageTag : pages) {
                    this.updatePageTag(pageTag);
                }
            }
            final CompoundTag filteredPages = tag.getCompoundTag("filtered_pages");
            if (filteredPages != null) {
                for (final String string : filteredPages.keySet()) {
                    this.updatePageTag(filteredPages.getStringTag(string));
                }
            }
        }
        return super.handleItemToClient(connection, item);
    }
    
    private void updatePageTag(final StringTag pageTag) {
        try {
            final JsonElement updatedComponent = ComponentUtil.convertJson(pageTag.getValue(), SerializerVersion.V1_19_4, SerializerVersion.V1_20_3);
            pageTag.setValue(updatedComponent.toString());
        }
        catch (final Exception e) {
            if (!Via.getConfig().isSuppressConversionWarnings()) {
                ((Protocol1_20_2To1_20_3)this.protocol).getLogger().log(Level.SEVERE, "Error during book conversion: " + pageTag.getValue(), (Throwable)e);
            }
        }
    }
}
