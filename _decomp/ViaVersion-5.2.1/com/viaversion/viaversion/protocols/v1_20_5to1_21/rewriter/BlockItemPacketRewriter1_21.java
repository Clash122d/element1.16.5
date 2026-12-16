// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_5to1_21.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.rewriter.ItemRewriter;
import com.viaversion.viaversion.exception.InformativeException;
import java.util.function.Predicate;
import java.util.Objects;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.data.AttributeModifierMappings1_21;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.item.data.AttributeModifiers1_20_5;
import java.util.Arrays;
import com.viaversion.viaversion.api.minecraft.item.data.AttributeModifiers1_21;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataContainer;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.rewriter.RecipeRewriter1_20_3;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.storage.PlayerPositionStorage;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundPackets1_20_5;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import com.viaversion.viaversion.api.minecraft.item.data.Enchantments;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.storage.EfficiencyAttributeStorage;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_20_2;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ClientboundPackets1_20_5;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.types.version.Types1_21;
import com.viaversion.viaversion.api.type.types.version.Types1_20_5;
import java.util.List;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.Protocol1_20_5To1_21;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundPacket1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ClientboundPacket1_20_5;
import com.viaversion.viaversion.rewriter.StructuredItemRewriter;

public final class BlockItemPacketRewriter1_21 extends StructuredItemRewriter<ClientboundPacket1_20_5, ServerboundPacket1_20_5, Protocol1_20_5To1_21>
{
    private static final List<String> DISCS;
    private static final int HELMET_SLOT = 5;
    private static final int CHESTPLATE_SLOT = 6;
    private static final int LEGGINGS_SLOT = 7;
    private static final int BOOTS_SLOT = 8;
    private static final int AQUA_AFFINITY_ID = 6;
    private static final int DEPTH_STRIDER_ID = 8;
    private static final int SWIFT_SNEAK_ID = 12;
    
    public BlockItemPacketRewriter1_21(final Protocol1_20_5To1_21 protocol) {
        super(protocol, Types1_20_5.ITEM, Types1_20_5.ITEM_ARRAY, Types1_21.ITEM, Types1_21.ITEM_ARRAY, Types1_20_5.ITEM_COST, Types1_20_5.OPTIONAL_ITEM_COST, Types1_21.ITEM_COST, Types1_21.OPTIONAL_ITEM_COST);
    }
    
    public void registerPackets() {
        final BlockRewriter<ClientboundPacket1_20_5> blockRewriter = BlockRewriter.for1_20_2((Protocol<ClientboundPacket1_20_5, ?, ?, ?>)this.protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_20_5.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_20_5.BLOCK_UPDATE);
        blockRewriter.registerSectionBlocksUpdate1_20(ClientboundPackets1_20_5.SECTION_BLOCKS_UPDATE);
        blockRewriter.registerLevelChunk1_19(ClientboundPackets1_20_5.LEVEL_CHUNK_WITH_LIGHT, ChunkType1_20_2::new);
        blockRewriter.registerBlockEntityData(ClientboundPackets1_20_5.BLOCK_ENTITY_DATA);
        ((ItemRewriter<ClientboundPackets1_20_5, S, T>)this).registerCooldown(ClientboundPackets1_20_5.COOLDOWN);
        ((ItemRewriter<ClientboundPackets1_20_5, S, T>)this).registerSetContent1_17_1(ClientboundPackets1_20_5.CONTAINER_SET_CONTENT);
        ((AbstractProtocol<ClientboundPackets1_20_5, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_5.CONTAINER_SET_SLOT, wrapper -> {
            final short containerId = wrapper.passthrough((Type<Short>)Types.UNSIGNED_BYTE);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            final short slotId = wrapper.passthrough((Type<Short>)Types.SHORT);
            final Item item = this.handleItemToClient(wrapper.user(), wrapper.read(this.itemType()));
            wrapper.write(this.mappedItemType(), item);
            if (containerId != 0 || slotId > 8 || slotId < 5 || slotId == 6) {
                return;
            }
            else {
                final EfficiencyAttributeStorage storage = wrapper.user().get(EfficiencyAttributeStorage.class);
                final Enchantments enchants = item.dataContainer().get(StructuredDataKey.ENCHANTMENTS);
                final EfficiencyAttributeStorage.ActiveEnchants active = storage.activeEnchants();
                switch (slotId) {
                    case 5: {
                        active.aquaAffinity((enchants == null) ? 0 : enchants.getLevel(6));
                        break;
                    }
                    case 7: {
                        active.swiftSneak((enchants == null) ? 0 : enchants.getLevel(12));
                        break;
                    }
                    case 8: {
                        active.depthStrider((enchants == null) ? 0 : enchants.getLevel(8));
                        break;
                    }
                    default: {
                        break;
                    }
                }
                final EfficiencyAttributeStorage.ActiveEnchants activeEnchants;
                final EfficiencyAttributeStorage.ActiveEnchants active2 = activeEnchants;
                storage.setEnchants(-1, wrapper.user(), active2);
                return;
            }
        });
        ((ItemRewriter<ClientboundPackets1_20_5, S, T>)this).registerAdvancements1_20_3(ClientboundPackets1_20_5.UPDATE_ADVANCEMENTS);
        ((ItemRewriter<ClientboundPackets1_20_5, S, T>)this).registerSetEquipment(ClientboundPackets1_20_5.SET_EQUIPMENT);
        ((ItemRewriter<C, ServerboundPackets1_20_5, T>)this).registerContainerClick1_17_1(ServerboundPackets1_20_5.CONTAINER_CLICK);
        ((ItemRewriter<ClientboundPackets1_20_5, S, T>)this).registerMerchantOffers1_20_5(ClientboundPackets1_20_5.MERCHANT_OFFERS);
        ((ItemRewriter<C, ServerboundPackets1_20_5, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_20_5.SET_CREATIVE_MODE_SLOT);
        ((AbstractProtocol<ClientboundPackets1_20_5, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_5.HORSE_SCREEN_OPEN, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.UNSIGNED_BYTE);
            final int size = wrapper.read((Type<Integer>)Types.VAR_INT);
            wrapper.write(Types.VAR_INT, Math.max(0, (size - 1) / 3));
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_5, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_20_5.LEVEL_EVENT, wrapper -> {
            final int id = wrapper.passthrough((Type<Integer>)Types.INT);
            wrapper.passthrough(Types.BLOCK_POSITION1_14);
            final int data = wrapper.read((Type<Integer>)Types.INT);
            if (id == 1010) {
                final int jukeboxSong = this.itemToJubeboxSong(data);
                if (jukeboxSong == -1) {
                    wrapper.cancel();
                }
                else {
                    wrapper.write(Types.INT, jukeboxSong);
                }
            }
            else if (id == 2001) {
                wrapper.write(Types.INT, ((Protocol1_20_5To1_21)this.protocol).getMappingData().getNewBlockStateId(data));
            }
            else {
                wrapper.write(Types.INT, data);
            }
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_5>)this.protocol).registerServerbound(ServerboundPackets1_20_5.USE_ITEM, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            final float yaw = wrapper.read((Type<Float>)Types.FLOAT);
            final float pitch = wrapper.read((Type<Float>)Types.FLOAT);
            if (!Via.getConfig().fix1_21PlacementRotation()) {
                return;
            }
            else {
                final PlayerPositionStorage storage2 = wrapper.user().get(PlayerPositionStorage.class);
                final PacketWrapper playerRotation = wrapper.create(ServerboundPackets1_20_5.MOVE_PLAYER_POS_ROT);
                playerRotation.write(Types.DOUBLE, storage2.x());
                playerRotation.write(Types.DOUBLE, storage2.y());
                playerRotation.write(Types.DOUBLE, storage2.z());
                playerRotation.write(Types.FLOAT, yaw);
                playerRotation.write(Types.FLOAT, pitch);
                playerRotation.write(Types.BOOLEAN, storage2.onGround());
                playerRotation.sendToServer(Protocol1_20_5To1_21.class);
                wrapper.sendToServer(Protocol1_20_5To1_21.class);
                wrapper.cancel();
                return;
            }
        });
        new RecipeRewriter1_20_3<ClientboundPackets1_20_5>((Protocol<ClientboundPackets1_20_5, ?, ?, ?>)this.protocol).register1_20_5(ClientboundPackets1_20_5.UPDATE_RECIPES);
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item.isEmpty()) {
            return item;
        }
        super.handleItemToClient(connection, item);
        updateItemData(item);
        final StructuredDataContainer data = item.dataContainer();
        if (data.has(StructuredDataKey.RARITY)) {
            return item;
        }
        if (item.identifier() == 1188 || item.identifier() == 1200) {
            data.set(StructuredDataKey.RARITY, 0);
            this.saveTag(this.createCustomTag(item), new ByteTag(true), "rarity");
        }
        return item;
    }
    
    public static void updateItemData(final Item item) {
        final StructuredDataContainer dataContainer = item.dataContainer();
        dataContainer.replaceKey(StructuredDataKey.FOOD1_20_5, StructuredDataKey.FOOD1_21);
        dataContainer.replaceKey(StructuredDataKey.CONTAINER1_20_5, StructuredDataKey.CONTAINER1_21);
        dataContainer.replaceKey(StructuredDataKey.CHARGED_PROJECTILES1_20_5, StructuredDataKey.CHARGED_PROJECTILES1_21);
        dataContainer.replaceKey(StructuredDataKey.BUNDLE_CONTENTS1_20_5, StructuredDataKey.BUNDLE_CONTENTS1_21);
        dataContainer.replace(StructuredDataKey.ATTRIBUTE_MODIFIERS1_20_5, StructuredDataKey.ATTRIBUTE_MODIFIERS1_21, attributeModifiers -> {
            final AttributeModifiers1_21.AttributeModifier[] modifiers = Arrays.stream(attributeModifiers.modifiers()).map(modifier -> {
                final int mappedAttributeId = Protocol1_20_5To1_21.MAPPINGS.getNewAttributeId(modifier.attribute());
                final AttributeModifiers1_20_5.ModifierData modData = modifier.modifier();
                final AttributeModifiers1_21.ModifierData updatedModData = new AttributeModifiers1_21.ModifierData(Protocol1_20_5To1_21.mapAttributeUUID(modData.uuid(), modData.name()), modData.amount(), modData.operation());
                return new AttributeModifiers1_21.AttributeModifier(mappedAttributeId, updatedModData, modifier.slotType());
            }).toArray(AttributeModifiers1_21.AttributeModifier[]::new);
            return new AttributeModifiers1_21(modifiers, attributeModifiers.showInTooltip());
        });
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        if (item.isEmpty()) {
            return item;
        }
        super.handleItemToServer(connection, item);
        downgradeItemData(item);
        final StructuredDataContainer data = item.dataContainer();
        final CompoundTag customData = data.get(StructuredDataKey.CUSTOM_DATA);
        if (customData == null) {
            return item;
        }
        if (customData.remove(this.nbtTagName("rarity")) != null) {
            data.remove(StructuredDataKey.RARITY);
            this.removeCustomTag(data, customData);
        }
        return item;
    }
    
    public static void downgradeItemData(final Item item) {
        final StructuredDataContainer dataContainer = item.dataContainer();
        dataContainer.replaceKey(StructuredDataKey.FOOD1_21, StructuredDataKey.FOOD1_20_5);
        dataContainer.replaceKey(StructuredDataKey.CONTAINER1_21, StructuredDataKey.CONTAINER1_20_5);
        dataContainer.replaceKey(StructuredDataKey.CHARGED_PROJECTILES1_21, StructuredDataKey.CHARGED_PROJECTILES1_20_5);
        dataContainer.replaceKey(StructuredDataKey.BUNDLE_CONTENTS1_21, StructuredDataKey.BUNDLE_CONTENTS1_20_5);
        dataContainer.remove(StructuredDataKey.JUKEBOX_PLAYABLE);
        dataContainer.replace(StructuredDataKey.ATTRIBUTE_MODIFIERS1_21, StructuredDataKey.ATTRIBUTE_MODIFIERS1_20_5, attributeModifiers -> {
            final AttributeModifiers1_20_5.AttributeModifier[] modifiers = Arrays.stream(attributeModifiers.modifiers()).map(modifier -> {
                final int mappedAttributeId = Protocol1_20_5To1_21.MAPPINGS.getAttributeMappings().inverse().getNewId(modifier.attribute());
                if (mappedAttributeId == -1) {
                    return null;
                }
                else {
                    final AttributeModifiers1_21.ModifierData modData = modifier.modifier();
                    final String name = AttributeModifierMappings1_21.idToName(modData.id());
                    new AttributeModifiers1_20_5.ModifierData(Protocol1_20_5To1_21.mapAttributeId(modData.id()), (name != null) ? name : modData.id(), modData.amount(), modData.operation());
                    final AttributeModifiers1_20_5.ModifierData modifierData;
                    final AttributeModifiers1_20_5.ModifierData updatedModData = modifierData;
                    return new AttributeModifiers1_20_5.AttributeModifier(mappedAttributeId, updatedModData, modifier.slotType());
                }
            }).filter(Objects::nonNull).toArray(AttributeModifiers1_20_5.AttributeModifier[]::new);
            return new AttributeModifiers1_20_5(modifiers, attributeModifiers.showInTooltip());
        });
    }
    
    private int itemToJubeboxSong(final int id) {
        String identifier = Protocol1_20_5To1_21.MAPPINGS.getFullItemMappings().identifier(id);
        if (!identifier.contains("music_disc_")) {
            return -1;
        }
        identifier = identifier.substring("minecraft:music_disc_".length());
        return BlockItemPacketRewriter1_21.DISCS.indexOf(identifier);
    }
    
    static {
        DISCS = List.of(new String[] { "11", "13", "5", "blocks", "cat", "chirp", "far", "mall", "mellohi", "otherside", "pigstep", "relic", "stal", "strad", "wait", "ward" });
    }
}
