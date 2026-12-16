// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.template;

import com.viaversion.viaversion.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.rewriter.RecipeDisplayRewriter;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.packet.ServerboundPackets1_21_4;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_20_2;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPackets1_21_2;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.types.version.Types1_21_4;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.packet.ServerboundPacket1_21_4;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPacket1_21_2;
import com.viaversion.viaversion.rewriter.StructuredItemRewriter;

final class BlockItemPacketRewriter1_99 extends StructuredItemRewriter<ClientboundPacket1_21_2, ServerboundPacket1_21_4, Protocol1_99To_98>
{
    public BlockItemPacketRewriter1_99(final Protocol1_99To_98 protocol) {
        super(protocol, Types1_21_4.ITEM, Types1_21_4.ITEM_ARRAY);
    }
    
    public void registerPackets() {
        final BlockRewriter<ClientboundPacket1_21_2> blockRewriter = BlockRewriter.for1_20_2((Protocol<ClientboundPacket1_21_2, ?, ?, ?>)this.protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_21_2.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_21_2.BLOCK_UPDATE);
        blockRewriter.registerSectionBlocksUpdate1_20(ClientboundPackets1_21_2.SECTION_BLOCKS_UPDATE);
        blockRewriter.registerLevelEvent1_21(ClientboundPackets1_21_2.LEVEL_EVENT, 2001);
        blockRewriter.registerLevelChunk1_19(ClientboundPackets1_21_2.LEVEL_CHUNK_WITH_LIGHT, ChunkType1_20_2::new);
        blockRewriter.registerBlockEntityData(ClientboundPackets1_21_2.BLOCK_ENTITY_DATA);
        ((AbstractProtocol<ClientboundPackets1_21_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21_2.SET_CURSOR_ITEM, x$0 -> rec$.passthroughClientboundItem(x$0));
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerSetPlayerInventory(ClientboundPackets1_21_2.SET_PLAYER_INVENTORY);
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerCooldown1_21_2(ClientboundPackets1_21_2.COOLDOWN);
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerSetContent1_21_2(ClientboundPackets1_21_2.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerSetSlot1_21_2(ClientboundPackets1_21_2.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerAdvancements1_20_3(ClientboundPackets1_21_2.UPDATE_ADVANCEMENTS);
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerSetEquipment(ClientboundPackets1_21_2.SET_EQUIPMENT);
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerMerchantOffers1_20_5(ClientboundPackets1_21_2.MERCHANT_OFFERS);
        ((ItemRewriter<C, ServerboundPackets1_21_4, T>)this).registerContainerClick1_21_2(ServerboundPackets1_21_4.CONTAINER_CLICK);
        ((ItemRewriter<C, ServerboundPackets1_21_4, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_21_4.SET_CREATIVE_MODE_SLOT);
        final RecipeDisplayRewriter<ClientboundPacket1_21_2> recipeRewriter = new RecipeDisplayRewriter<ClientboundPacket1_21_2>((Protocol<ClientboundPacket1_21_2, ?, ?, ?>)this.protocol);
        recipeRewriter.registerUpdateRecipes(ClientboundPackets1_21_2.UPDATE_RECIPES);
        recipeRewriter.registerRecipeBookAdd(ClientboundPackets1_21_2.RECIPE_BOOK_ADD);
        recipeRewriter.registerPlaceGhostRecipe(ClientboundPackets1_21_2.PLACE_GHOST_RECIPE);
    }
}
