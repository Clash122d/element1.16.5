// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_15_2to1_16.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.data.AttributeMappings1_16;
import com.viaversion.viaversion.util.Key;
import com.viaversion.nbt.tag.NumberTag;
import java.util.Iterator;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.viaversion.util.UUIDUtil;
import java.util.UUID;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.api.type.types.ShortType;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.storage.InventoryTracker1_16;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.packet.ClientboundPackets1_16;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.Protocol1_15_2To1_16;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.packet.ServerboundPackets1_16;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.packet.ClientboundPackets1_15;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public class ItemPacketRewriter1_16 extends ItemRewriter<ClientboundPackets1_15, ServerboundPackets1_16, Protocol1_15_2To1_16>
{
    public ItemPacketRewriter1_16(final Protocol1_15_2To1_16 protocol) {
        super(protocol, Types.ITEM1_13_2, Types.ITEM1_13_2_SHORT_ARRAY);
    }
    
    public void registerPackets() {
        final PacketHandler cursorRemapper = wrapper -> {
            final PacketWrapper clearPacket = wrapper.create(ClientboundPackets1_16.CONTAINER_SET_SLOT);
            clearPacket.write(Types.UNSIGNED_BYTE, (Short)(-1));
            clearPacket.write(Types.SHORT, (Short)(-1));
            clearPacket.write(Types.ITEM1_13_2, null);
            clearPacket.send(Protocol1_15_2To1_16.class);
            return;
        };
        ((AbstractProtocol<ClientboundPackets1_15, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_15.OPEN_SCREEN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.COMPONENT);
                this.handler(cursorRemapper);
                this.handler(wrapper -> {
                    final InventoryTracker1_16 inventoryTracker = wrapper.user().get(InventoryTracker1_16.class);
                    int windowType = wrapper.get((Type<Integer>)Types.VAR_INT, 1);
                    if (windowType >= 20) {
                        wrapper.set(Types.VAR_INT, 1, ++windowType);
                    }
                    inventoryTracker.setInventoryOpen(true);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_15, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_15.CONTAINER_CLOSE, new PacketHandlers() {
            public void register() {
                this.handler(cursorRemapper);
                this.handler(wrapper -> {
                    final InventoryTracker1_16 inventoryTracker = wrapper.user().get(InventoryTracker1_16.class);
                    inventoryTracker.setInventoryOpen(false);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_15, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_15.CONTAINER_SET_DATA, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.handler(wrapper -> {
                    final short property = wrapper.get((Type<Short>)Types.SHORT, 0);
                    if (property >= 4 && property <= 6) {
                        final short enchantmentId = wrapper.get((Type<Short>)Types.SHORT, 1);
                        if (enchantmentId >= 11) {
                            final ShortType short1 = Types.SHORT;
                            final short enchantmentId2 = (short)(enchantmentId + 1);
                            final int n;
                            wrapper.set(short1, n, enchantmentId2);
                        }
                    }
                });
            }
        });
        ((ItemRewriter<ClientboundPackets1_15, S, T>)this).registerCooldown(ClientboundPackets1_15.COOLDOWN);
        ((ItemRewriter<ClientboundPackets1_15, S, T>)this).registerSetContent(ClientboundPackets1_15.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_15, S, T>)this).registerMerchantOffers(ClientboundPackets1_15.MERCHANT_OFFERS);
        ((ItemRewriter<ClientboundPackets1_15, S, T>)this).registerSetSlot(ClientboundPackets1_15.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_15, S, T>)this).registerAdvancements(ClientboundPackets1_15.UPDATE_ADVANCEMENTS);
        ((Protocol<ClientboundPackets1_15, ClientboundPackets1_16, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_15.SET_EQUIPPED_ITEM, ClientboundPackets1_16.SET_EQUIPMENT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int slot = wrapper.read((Type<Integer>)Types.VAR_INT);
                    wrapper.write(Types.BYTE, (byte)slot);
                    ItemPacketRewriter1_16.this.handleItemToClient(wrapper.user(), wrapper.passthrough(Types.ITEM1_13_2));
                });
            }
        });
        new RecipeRewriter<ClientboundPackets1_15>((Protocol<ClientboundPackets1_15, ?, ?, ?>)this.protocol).register(ClientboundPackets1_15.UPDATE_RECIPES);
        ((ItemRewriter<C, ServerboundPackets1_16, T>)this).registerContainerClick(ServerboundPackets1_16.CONTAINER_CLICK);
        ((ItemRewriter<C, ServerboundPackets1_16, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_16.SET_CREATIVE_MODE_SLOT);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_16>)this.protocol).registerServerbound(ServerboundPackets1_16.CONTAINER_CLOSE, wrapper -> {
            final InventoryTracker1_16 inventoryTracker = wrapper.user().get(InventoryTracker1_16.class);
            inventoryTracker.setInventoryOpen(false);
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_16>)this.protocol).registerServerbound(ServerboundPackets1_16.EDIT_BOOK, wrapper -> this.handleItemToServer(wrapper.user(), wrapper.passthrough(Types.ITEM1_13_2)));
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        final CompoundTag tag = item.tag();
        if (item.identifier() == 771 && tag != null) {
            final CompoundTag ownerTag = tag.getCompoundTag("SkullOwner");
            if (ownerTag != null) {
                final StringTag idTag = ownerTag.getStringTag("Id");
                if (idTag != null) {
                    final UUID id = UUID.fromString(idTag.getValue());
                    ownerTag.put("Id", new IntArrayTag(UUIDUtil.toIntArray(id)));
                }
            }
        }
        else if (item.identifier() == 759 && tag != null) {
            final ListTag<StringTag> pages = tag.getListTag("pages", StringTag.class);
            if (pages != null) {
                for (final StringTag pageTag : pages) {
                    pageTag.setValue(((Protocol1_15_2To1_16)this.protocol).getComponentRewriter().processText(connection, pageTag.getValue()).toString());
                }
            }
        }
        oldToNewAttributes(item);
        item.setIdentifier(Protocol1_15_2To1_16.MAPPINGS.getNewItemId(item.identifier()));
        return item;
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        item.setIdentifier(Protocol1_15_2To1_16.MAPPINGS.getOldItemId(item.identifier()));
        if (item.identifier() == 771 && item.tag() != null) {
            final CompoundTag tag = item.tag();
            final CompoundTag ownerTag = tag.getCompoundTag("SkullOwner");
            if (ownerTag != null) {
                final IntArrayTag idTag = ownerTag.getIntArrayTag("Id");
                if (idTag != null) {
                    final UUID id = UUIDUtil.fromIntArray(idTag.getValue());
                    ownerTag.putString("Id", id.toString());
                }
            }
        }
        newToOldAttributes(item);
        return item;
    }
    
    public static void oldToNewAttributes(final Item item) {
        if (item.tag() == null) {
            return;
        }
        final ListTag<CompoundTag> attributes = item.tag().getListTag("AttributeModifiers", CompoundTag.class);
        if (attributes == null) {
            return;
        }
        for (final CompoundTag attribute : attributes) {
            rewriteAttributeName(attribute, "AttributeName", false);
            rewriteAttributeName(attribute, "Name", false);
            final NumberTag leastTag = attribute.getNumberTag("UUIDLeast");
            final NumberTag mostTag = attribute.getNumberTag("UUIDMost");
            if (leastTag != null && mostTag != null) {
                final int[] uuidIntArray = UUIDUtil.toIntArray(mostTag.asLong(), leastTag.asLong());
                attribute.put("UUID", new IntArrayTag(uuidIntArray));
                attribute.remove("UUIDLeast");
                attribute.remove("UUIDMost");
            }
        }
    }
    
    public static void newToOldAttributes(final Item item) {
        if (item.tag() == null) {
            return;
        }
        final ListTag<CompoundTag> attributes = item.tag().getListTag("AttributeModifiers", CompoundTag.class);
        if (attributes == null) {
            return;
        }
        for (final CompoundTag attribute : attributes) {
            rewriteAttributeName(attribute, "AttributeName", true);
            rewriteAttributeName(attribute, "Name", true);
            final IntArrayTag uuidTag = attribute.getIntArrayTag("UUID");
            if (uuidTag != null && uuidTag.getValue().length == 4) {
                final UUID uuid = UUIDUtil.fromIntArray(uuidTag.getValue());
                attribute.putLong("UUIDLeast", uuid.getLeastSignificantBits());
                attribute.putLong("UUIDMost", uuid.getMostSignificantBits());
                attribute.remove("UUID");
            }
        }
    }
    
    public static void rewriteAttributeName(final CompoundTag compoundTag, final String entryName, final boolean inverse) {
        final StringTag attributeNameTag = compoundTag.getStringTag(entryName);
        if (attributeNameTag == null) {
            return;
        }
        String attributeName = attributeNameTag.getValue();
        if (inverse) {
            attributeName = Key.namespaced(attributeName);
        }
        final String mappedAttribute = (String)(inverse ? AttributeMappings1_16.attributeIdentifierMappings().inverse() : AttributeMappings1_16.attributeIdentifierMappings()).get((Object)attributeName);
        if (mappedAttribute == null) {
            return;
        }
        attributeNameTag.setValue(mappedAttribute);
    }
}
