// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21_2to1_21_4.rewriter;

import com.viaversion.viaversion.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.item.data.Consumable1_21_2;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataContainer;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.viaversion.api.minecraft.item.data.CustomModelData1_21_4;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.rewriter.RecipeDisplayRewriter;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ServerboundPacket1_21_2;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.provider.PickItemProvider;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.packet.ServerboundPackets1_21_4;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_20_2;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPackets1_21_2;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.types.version.Types1_21_4;
import com.viaversion.viaversion.api.type.types.version.Types1_21_2;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.Protocol1_21_2To1_21_4;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.packet.ServerboundPacket1_21_4;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPacket1_21_2;
import com.viaversion.viaversion.rewriter.StructuredItemRewriter;

public final class BlockItemPacketRewriter1_21_4 extends StructuredItemRewriter<ClientboundPacket1_21_2, ServerboundPacket1_21_4, Protocol1_21_2To1_21_4>
{
    public BlockItemPacketRewriter1_21_4(final Protocol1_21_2To1_21_4 protocol) {
        super(protocol, Types1_21_2.ITEM, Types1_21_2.ITEM_ARRAY, Types1_21_4.ITEM, Types1_21_4.ITEM_ARRAY, Types1_21_2.ITEM_COST, Types1_21_2.OPTIONAL_ITEM_COST, Types1_21_4.ITEM_COST, Types1_21_4.OPTIONAL_ITEM_COST);
    }
    
    public void registerPackets() {
        final BlockRewriter<ClientboundPacket1_21_2> blockRewriter = BlockRewriter.for1_20_2((Protocol<ClientboundPacket1_21_2, ?, ?, ?>)this.protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_21_2.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_21_2.BLOCK_UPDATE);
        blockRewriter.registerSectionBlocksUpdate1_20(ClientboundPackets1_21_2.SECTION_BLOCKS_UPDATE);
        blockRewriter.registerLevelEvent1_21(ClientboundPackets1_21_2.LEVEL_EVENT, 2001);
        blockRewriter.registerLevelChunk1_19(ClientboundPackets1_21_2.LEVEL_CHUNK_WITH_LIGHT, ChunkType1_20_2::new);
        blockRewriter.registerBlockEntityData(ClientboundPackets1_21_2.BLOCK_ENTITY_DATA);
        ((AbstractProtocol<ClientboundPackets1_21_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21_2.SET_HELD_SLOT, wrapper -> {
            final byte slot = wrapper.read((Type<Byte>)Types.BYTE);
            wrapper.write(Types.VAR_INT, (int)slot);
            return;
        });
        ((Protocol<CU, CM, ServerboundPacket1_21_2, ServerboundPackets1_21_4>)this.protocol).registerServerbound(ServerboundPackets1_21_4.PICK_ITEM_FROM_BLOCK, null, wrapper -> {
            final BlockPosition blockPosition = wrapper.read(Types.BLOCK_POSITION1_14);
            final boolean includeData = wrapper.read((Type<Boolean>)Types.BOOLEAN);
            Via.getManager().getProviders().get(PickItemProvider.class).pickItemFromBlock(wrapper.user(), blockPosition, includeData);
            wrapper.cancel();
            return;
        });
        ((Protocol<CU, CM, ServerboundPacket1_21_2, ServerboundPackets1_21_4>)this.protocol).registerServerbound(ServerboundPackets1_21_4.PICK_ITEM_FROM_ENTITY, null, wrapper -> {
            final int entityId = wrapper.read((Type<Integer>)Types.VAR_INT);
            final boolean includeData2 = wrapper.read((Type<Boolean>)Types.BOOLEAN);
            Via.getManager().getProviders().get(PickItemProvider.class).pickItemFromEntity(wrapper.user(), entityId, includeData2);
            wrapper.cancel();
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21_2, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_21_2.SET_CURSOR_ITEM, x$0 -> rec$.passthroughClientboundItem(x$0));
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerSetPlayerInventory(ClientboundPackets1_21_2.SET_PLAYER_INVENTORY);
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerCooldown1_21_2(ClientboundPackets1_21_2.COOLDOWN);
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerSetContent1_21_2(ClientboundPackets1_21_2.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerSetSlot1_21_2(ClientboundPackets1_21_2.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerAdvancements1_20_3(ClientboundPackets1_21_2.UPDATE_ADVANCEMENTS);
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerSetEquipment(ClientboundPackets1_21_2.SET_EQUIPMENT);
        ((ItemRewriter<C, ServerboundPackets1_21_4, T>)this).registerContainerClick1_21_2(ServerboundPackets1_21_4.CONTAINER_CLICK);
        ((ItemRewriter<ClientboundPackets1_21_2, S, T>)this).registerMerchantOffers1_20_5(ClientboundPackets1_21_2.MERCHANT_OFFERS);
        ((ItemRewriter<C, ServerboundPackets1_21_4, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_21_4.SET_CREATIVE_MODE_SLOT);
        final RecipeDisplayRewriter<ClientboundPacket1_21_2> recipeRewriter = new RecipeDisplayRewriter<ClientboundPacket1_21_2>((Protocol<ClientboundPacket1_21_2, ?, ?, ?>)this.protocol);
        recipeRewriter.registerUpdateRecipes(ClientboundPackets1_21_2.UPDATE_RECIPES);
        recipeRewriter.registerRecipeBookAdd(ClientboundPackets1_21_2.RECIPE_BOOK_ADD);
        recipeRewriter.registerPlaceGhostRecipe(ClientboundPackets1_21_2.PLACE_GHOST_RECIPE);
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        super.handleItemToClient(connection, item);
        final StructuredDataContainer dataContainer = item.dataContainer();
        final Integer modelData = dataContainer.get(StructuredDataKey.CUSTOM_MODEL_DATA1_20_5);
        if (modelData != null) {
            dataContainer.set(StructuredDataKey.CUSTOM_MODEL_DATA1_21_4, new CustomModelData1_21_4(new float[] { modelData }, new boolean[0], new String[0], new int[0]));
            this.saveTag(this.createCustomTag(item), new IntTag(modelData), "custom_model_data");
        }
        updateItemData(item);
        this.appendItemDataFixComponents(connection, item);
        return item;
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        super.handleItemToServer(connection, item);
        final StructuredDataContainer dataContainer = item.dataContainer();
        final CompoundTag customData = dataContainer.get(StructuredDataKey.CUSTOM_DATA);
        if (customData != null) {
            final Tag remove = customData.remove(this.nbtTagName("custom_model_data"));
            if (remove instanceof final IntTag customModelData) {
                dataContainer.set(StructuredDataKey.CUSTOM_MODEL_DATA1_20_5, customModelData.asInt());
                this.removeCustomTag(dataContainer, customData);
            }
        }
        downgradeItemData(item);
        return item;
    }
    
    private void appendItemDataFixComponents(final UserConnection connection, final Item item) {
        final ProtocolVersion serverVersion = connection.getProtocolInfo().serverProtocolVersion();
        if (serverVersion.olderThanOrEqualTo(ProtocolVersion.v1_8) && (item.identifier() == 849 || item.identifier() == 854 || item.identifier() == 859 || item.identifier() == 864 || item.identifier() == 869)) {
            item.dataContainer().set(StructuredDataKey.CONSUMABLE1_21_2, new Consumable1_21_2(3600.0f, 3, Holder.of(0), false, new Consumable1_21_2.ConsumeEffect[0]));
        }
    }
    
    public static void updateItemData(final Item item) {
        final StructuredDataContainer dataContainer = item.dataContainer();
        dataContainer.replaceKey(StructuredDataKey.CHARGED_PROJECTILES1_21_2, StructuredDataKey.CHARGED_PROJECTILES1_21_4);
        dataContainer.replaceKey(StructuredDataKey.BUNDLE_CONTENTS1_21_2, StructuredDataKey.BUNDLE_CONTENTS1_21_4);
        dataContainer.replaceKey(StructuredDataKey.CONTAINER1_21_2, StructuredDataKey.CONTAINER1_21_4);
        dataContainer.replaceKey(StructuredDataKey.USE_REMAINDER1_21_2, StructuredDataKey.USE_REMAINDER1_21_4);
        dataContainer.replaceKey(StructuredDataKey.TRIM1_21_2, StructuredDataKey.TRIM1_21_4);
        dataContainer.remove(StructuredDataKey.CUSTOM_MODEL_DATA1_20_5);
    }
    
    public static void downgradeItemData(final Item item) {
        final StructuredDataContainer dataContainer = item.dataContainer();
        dataContainer.replaceKey(StructuredDataKey.CHARGED_PROJECTILES1_21_4, StructuredDataKey.CHARGED_PROJECTILES1_21_2);
        dataContainer.replaceKey(StructuredDataKey.BUNDLE_CONTENTS1_21_4, StructuredDataKey.BUNDLE_CONTENTS1_21_2);
        dataContainer.replaceKey(StructuredDataKey.CONTAINER1_21_4, StructuredDataKey.CONTAINER1_21_2);
        dataContainer.replaceKey(StructuredDataKey.USE_REMAINDER1_21_4, StructuredDataKey.USE_REMAINDER1_21_2);
        dataContainer.replaceKey(StructuredDataKey.TRIM1_21_4, StructuredDataKey.TRIM1_21_2);
        dataContainer.remove(StructuredDataKey.CUSTOM_MODEL_DATA1_21_4);
    }
}
