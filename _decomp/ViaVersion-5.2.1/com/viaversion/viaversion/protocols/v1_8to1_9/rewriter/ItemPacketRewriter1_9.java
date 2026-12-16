// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_8to1_9.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.util.SerializerVersion;
import java.util.Collections;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.protocols.v1_8to1_9.data.PotionIdMappings1_9;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.protocols.v1_8to1_9.data.EntityIds1_8;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.EntityTracker1_9;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.InventoryTracker;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_8;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public class ItemPacketRewriter1_9 extends ItemRewriter<ClientboundPackets1_8, ServerboundPackets1_9, Protocol1_8To1_9>
{
    public ItemPacketRewriter1_9(final Protocol1_8To1_9 protocol) {
        super(protocol, Types.ITEM1_8, Types.ITEM1_8_SHORT_ARRAY);
    }
    
    @Override
    protected void registerPackets() {
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.CONTAINER_SET_DATA, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.SHORT);
                this.handler(wrapper -> {
                    final short windowId = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                    final short property = wrapper.get((Type<Short>)Types.SHORT, 0);
                    final short value = wrapper.get((Type<Short>)Types.SHORT, 1);
                    final InventoryTracker inventoryTracker = wrapper.user().get(InventoryTracker.class);
                    if (inventoryTracker.getInventory() != null && inventoryTracker.getInventory().equalsIgnoreCase("minecraft:enchanting_table") && property > 3 && property < 7) {
                        final short level = (short)(value >> 8);
                        final short enchantID = (short)(value & 0xFF);
                        wrapper.create(wrapper.getId(), propertyPacket -> {
                            propertyPacket.write(Types.UNSIGNED_BYTE, windowId);
                            propertyPacket.write(Types.SHORT, property);
                            propertyPacket.write(Types.SHORT, enchantID);
                            return;
                        }).scheduleSend(Protocol1_8To1_9.class);
                        wrapper.set(Types.SHORT, 0, (short)(property + 3));
                        wrapper.set(Types.SHORT, 1, level);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.OPEN_SCREEN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map(Types.STRING);
                this.map(Types.STRING, Protocol1_8To1_9.STRING_TO_JSON);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.handler(wrapper -> {
                    final String inventory = wrapper.get(Types.STRING, 0);
                    final InventoryTracker inventoryTracker = wrapper.user().get(InventoryTracker.class);
                    inventoryTracker.setInventory(inventory);
                    return;
                });
                this.handler(wrapper -> {
                    final String inventory2 = wrapper.get(Types.STRING, 0);
                    if (inventory2.equals("minecraft:brewing_stand")) {
                        wrapper.set(Types.UNSIGNED_BYTE, 1, (short)(wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 1) + 1));
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.CONTAINER_SET_SLOT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map(Types.ITEM1_8);
                this.handler(wrapper -> {
                    final Item stack = wrapper.get(Types.ITEM1_8, 0);
                    final boolean showShieldWhenSwordInHand = Via.getConfig().isShowShieldWhenSwordInHand() && Via.getConfig().isShieldBlocking();
                    if (showShieldWhenSwordInHand) {
                        final InventoryTracker inventoryTracker = wrapper.user().get(InventoryTracker.class);
                        final EntityTracker1_9 entityTracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                        final short slotID = wrapper.get((Type<Short>)Types.SHORT, 0);
                        final byte windowId = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0).byteValue();
                        inventoryTracker.setItemId(windowId, slotID, (stack == null) ? 0 : stack.identifier());
                        entityTracker.syncShieldWithSword();
                    }
                    ItemPacketRewriter1_9.this.handleItemToClient(wrapper.user(), stack);
                    return;
                });
                this.handler(wrapper -> {
                    final InventoryTracker inventoryTracker2 = wrapper.user().get(InventoryTracker.class);
                    final short slotID2 = wrapper.get((Type<Short>)Types.SHORT, 0);
                    if (inventoryTracker2.getInventory() != null && inventoryTracker2.getInventory().equals("minecraft:brewing_stand") && slotID2 >= 4) {
                        wrapper.set(Types.SHORT, 0, (short)(slotID2 + 1));
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.CONTAINER_SET_CONTENT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map(Types.ITEM1_8_SHORT_ARRAY);
                this.handler(wrapper -> {
                    final Item[] stacks = wrapper.get(Types.ITEM1_8_SHORT_ARRAY, 0);
                    final Short windowId = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                    final InventoryTracker inventoryTracker = wrapper.user().get(InventoryTracker.class);
                    final EntityTracker1_9 entityTracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    final boolean showShieldWhenSwordInHand = Via.getConfig().isShowShieldWhenSwordInHand() && Via.getConfig().isShieldBlocking();
                    for (short i = 0; i < stacks.length; ++i) {
                        final Item stack = stacks[i];
                        if (showShieldWhenSwordInHand) {
                            inventoryTracker.setItemId(windowId, i, (stack == null) ? 0 : stack.identifier());
                        }
                        ItemPacketRewriter1_9.this.handleItemToClient(wrapper.user(), stack);
                    }
                    if (showShieldWhenSwordInHand) {
                        entityTracker.syncShieldWithSword();
                    }
                    return;
                });
                this.handler(wrapper -> {
                    final InventoryTracker inventoryTracker2 = wrapper.user().get(InventoryTracker.class);
                    if (inventoryTracker2.getInventory() != null && inventoryTracker2.getInventory().equals("minecraft:brewing_stand")) {
                        final Item[] oldStack = wrapper.get(Types.ITEM1_8_SHORT_ARRAY, 0);
                        final Item[] newStack = new Item[oldStack.length + 1];
                        for (int j = 0; j < newStack.length; ++j) {
                            if (j > 4) {
                                newStack[j] = oldStack[j - 1];
                            }
                            else if (j != 4) {
                                newStack[j] = oldStack[j];
                            }
                        }
                        wrapper.set(Types.ITEM1_8_SHORT_ARRAY, 0, newStack);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.CONTAINER_CLOSE, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.handler(wrapper -> {
                    final InventoryTracker inventoryTracker = wrapper.user().get(InventoryTracker.class);
                    inventoryTracker.setInventory(null);
                    inventoryTracker.resetInventory(wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0));
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_8, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_8.MAP_ITEM_DATA, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BYTE);
                this.handler(wrapper -> wrapper.write(Types.BOOLEAN, true));
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)this.protocol).registerServerbound(ServerboundPackets1_9.SET_CREATIVE_MODE_SLOT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.SHORT);
                this.map(Types.ITEM1_8);
                this.handler(wrapper -> {
                    final Item stack = wrapper.get(Types.ITEM1_8, 0);
                    final boolean showShieldWhenSwordInHand = Via.getConfig().isShowShieldWhenSwordInHand() && Via.getConfig().isShieldBlocking();
                    if (showShieldWhenSwordInHand) {
                        final InventoryTracker inventoryTracker = wrapper.user().get(InventoryTracker.class);
                        final EntityTracker1_9 entityTracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                        final short slotID = wrapper.get((Type<Short>)Types.SHORT, 0);
                        inventoryTracker.setItemId((short)0, slotID, (stack == null) ? 0 : stack.identifier());
                        entityTracker.syncShieldWithSword();
                    }
                    ItemPacketRewriter1_9.this.handleItemToServer(wrapper.user(), stack);
                    return;
                });
                this.handler(wrapper -> {
                    final short slot = wrapper.get((Type<Short>)Types.SHORT, 0);
                    final boolean throwItem = slot == 45;
                    if (throwItem) {
                        wrapper.create(ClientboundPackets1_9.CONTAINER_SET_SLOT, w -> {
                            w.write(Types.UNSIGNED_BYTE, (Short)0);
                            w.write(Types.SHORT, slot);
                            w.write(Types.ITEM1_8, null);
                            return;
                        }).send(Protocol1_8To1_9.class);
                        wrapper.set(Types.SHORT, 0, (Short)(-999));
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)this.protocol).registerServerbound(ServerboundPackets1_9.CONTAINER_CLICK, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map(Types.VAR_INT, Types.BYTE);
                this.map(Types.ITEM1_8);
                this.handler(wrapper -> {
                    final Item stack = wrapper.get(Types.ITEM1_8, 0);
                    if (Via.getConfig().isShowShieldWhenSwordInHand()) {
                        final Short windowId = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                        final byte mode = wrapper.get((Type<Byte>)Types.BYTE, 1);
                        final short hoverSlot = wrapper.get((Type<Short>)Types.SHORT, 0);
                        final byte button = wrapper.get((Type<Byte>)Types.BYTE, 0);
                        final InventoryTracker inventoryTracker = wrapper.user().get(InventoryTracker.class);
                        inventoryTracker.handleWindowClick(wrapper.user(), windowId, mode, hoverSlot, button);
                    }
                    ItemPacketRewriter1_9.this.handleItemToServer(wrapper.user(), stack);
                    return;
                });
                this.handler(wrapper -> {
                    final short windowID = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                    final short slot = wrapper.get((Type<Short>)Types.SHORT, 0);
                    boolean throwItem = slot == 45 && windowID == 0;
                    final InventoryTracker inventoryTracker2 = wrapper.user().get(InventoryTracker.class);
                    if (inventoryTracker2.getInventory() != null && inventoryTracker2.getInventory().equals("minecraft:brewing_stand")) {
                        if (slot == 4) {
                            throwItem = true;
                        }
                        if (slot > 4) {
                            wrapper.set(Types.SHORT, 0, (short)(slot - 1));
                        }
                    }
                    if (throwItem) {
                        wrapper.create(ClientboundPackets1_9.CONTAINER_SET_SLOT, w -> {
                            w.write(Types.UNSIGNED_BYTE, windowID);
                            w.write(Types.SHORT, slot);
                            w.write(Types.ITEM1_8, null);
                            return;
                        }).scheduleSend(Protocol1_8To1_9.class);
                        wrapper.set(Types.BYTE, 0, (Byte)0);
                        wrapper.set(Types.BYTE, 1, (Byte)0);
                        wrapper.set(Types.SHORT, 0, (Short)(-999));
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)this.protocol).registerServerbound(ServerboundPackets1_9.CONTAINER_CLOSE, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.handler(wrapper -> {
                    final InventoryTracker inventoryTracker = wrapper.user().get(InventoryTracker.class);
                    inventoryTracker.setInventory(null);
                    inventoryTracker.resetInventory(wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0));
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9>)this.protocol).registerServerbound(ServerboundPackets1_9.SET_CARRIED_ITEM, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.SHORT);
                this.handler(wrapper -> {
                    final boolean showShieldWhenSwordInHand = Via.getConfig().isShowShieldWhenSwordInHand() && Via.getConfig().isShieldBlocking();
                    final EntityTracker1_9 entityTracker = wrapper.user().getEntityTracker(Protocol1_8To1_9.class);
                    if (entityTracker.isBlocking()) {
                        entityTracker.setBlocking(false);
                        if (!showShieldWhenSwordInHand) {
                            entityTracker.setSecondHand(null);
                        }
                    }
                    if (showShieldWhenSwordInHand) {
                        entityTracker.setHeldItemSlot(wrapper.get((Type<Short>)Types.SHORT, 0));
                        entityTracker.syncShieldWithSword();
                    }
                });
            }
        });
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        if (item.identifier() == 383 && item.data() != 0) {
            CompoundTag tag = item.tag();
            if (tag == null) {
                tag = new CompoundTag();
            }
            final CompoundTag entityTag = new CompoundTag();
            final String entityName = EntityIds1_8.ENTITY_ID_TO_NAME.get((int)item.data());
            if (entityName != null) {
                final StringTag id = new StringTag(entityName);
                entityTag.put("id", id);
                tag.put("EntityTag", entityTag);
            }
            item.setTag(tag);
            item.setData((short)0);
        }
        if (item.identifier() == 373) {
            CompoundTag tag = item.tag();
            if (tag == null) {
                tag = new CompoundTag();
            }
            if (item.data() >= 16384) {
                item.setIdentifier(438);
                item.setData((short)(item.data() - 8192));
            }
            final String name = PotionIdMappings1_9.potionNameFromDamage(item.data());
            final StringTag potion = new StringTag(Key.namespaced(name));
            tag.put("Potion", potion);
            item.setTag(tag);
            item.setData((short)0);
        }
        if (item.identifier() == 387) {
            CompoundTag tag = item.tag();
            if (tag == null) {
                tag = new CompoundTag();
            }
            ListTag<StringTag> pages = tag.getListTag("pages", StringTag.class);
            tag.put(this.nbtTagName("pages"), (pages == null) ? new ListTag<StringTag>(StringTag.class) : pages.copy());
            if (pages == null) {
                pages = new ListTag<StringTag>(Collections.singletonList(new StringTag(ComponentUtil.emptyJsonComponent().toString())));
                tag.put("pages", pages);
            }
            else {
                for (int i = 0; i < pages.size(); ++i) {
                    final StringTag page = pages.get(i);
                    page.setValue(ComponentUtil.convertJsonOrEmpty(page.getValue(), SerializerVersion.V1_8, SerializerVersion.V1_9).toString());
                }
            }
            item.setTag(tag);
        }
        return item;
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        if (item.identifier() == 383 && item.data() == 0) {
            final CompoundTag tag = item.tag();
            int data = 0;
            if (tag != null && tag.getCompoundTag("EntityTag") != null) {
                final CompoundTag entityTag = tag.getCompoundTag("EntityTag");
                final StringTag id = entityTag.getStringTag("id");
                if (id != null && EntityIds1_8.ENTITY_NAME_TO_ID.containsKey(id.getValue())) {
                    data = EntityIds1_8.ENTITY_NAME_TO_ID.get(id.getValue());
                }
                tag.remove("EntityTag");
            }
            item.setTag(tag);
            item.setData((short)data);
        }
        if (item.identifier() == 373) {
            final CompoundTag tag = item.tag();
            int data = 0;
            if (tag != null && tag.getStringTag("Potion") != null) {
                final StringTag potion = tag.getStringTag("Potion");
                final String potionName = Key.stripMinecraftNamespace(potion.getValue());
                if (PotionIdMappings1_9.POTION_NAME_TO_ID.containsKey(potionName)) {
                    data = PotionIdMappings1_9.POTION_NAME_TO_ID.get(potionName);
                }
                tag.remove("Potion");
            }
            item.setTag(tag);
            item.setData((short)data);
        }
        if (item.identifier() == 438) {
            final CompoundTag tag = item.tag();
            int data = 0;
            item.setIdentifier(373);
            if (tag != null && tag.getStringTag("Potion") != null) {
                final StringTag potion = tag.getStringTag("Potion");
                final String potionName = Key.stripMinecraftNamespace(potion.getValue());
                if (PotionIdMappings1_9.POTION_NAME_TO_ID.containsKey(potionName)) {
                    data = PotionIdMappings1_9.POTION_NAME_TO_ID.get(potionName) + 8192;
                }
                tag.remove("Potion");
            }
            item.setTag(tag);
            item.setData((short)data);
        }
        if (item.identifier() == 387) {
            final CompoundTag tag = item.tag();
            if (tag != null) {
                final ListTag<StringTag> backup = tag.removeUnchecked(this.nbtTagName("pages"));
                if (backup != null) {
                    if (!backup.isEmpty()) {
                        tag.put("pages", backup);
                    }
                    else {
                        tag.remove("pages");
                        if (tag.isEmpty()) {
                            item.setTag(null);
                        }
                    }
                }
                else {
                    final ListTag<StringTag> pages = tag.getListTag("pages", StringTag.class);
                    if (pages != null) {
                        for (int i = 0; i < pages.size(); ++i) {
                            final StringTag page = pages.get(i);
                            page.setValue(ComponentUtil.convertJsonOrEmpty(page.getValue(), SerializerVersion.V1_9, SerializerVersion.V1_8).toString());
                        }
                    }
                }
            }
        }
        boolean newItem = item.identifier() >= 198 && item.identifier() <= 212;
        newItem |= (item.identifier() == 397 && item.data() == 5);
        newItem |= (item.identifier() >= 432 && item.identifier() <= 448);
        if (newItem) {
            item.setIdentifier(1);
            item.setData((short)0);
        }
        return item;
    }
}
