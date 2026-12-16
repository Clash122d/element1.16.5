// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_10to1_11.rewriter;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.protocols.v1_10to1_11.data.EntityMappings1_11;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_10to1_11.Protocol1_10To1_11;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.packet.ServerboundPackets1_9_3;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.packet.ClientboundPackets1_9_3;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public class ItemPacketRewriter1_11 extends ItemRewriter<ClientboundPackets1_9_3, ServerboundPackets1_9_3, Protocol1_10To1_11>
{
    public ItemPacketRewriter1_11(final Protocol1_10To1_11 protocol) {
        super(protocol, Types.ITEM1_8, Types.ITEM1_8_SHORT_ARRAY);
    }
    
    public void registerPackets() {
        ((ItemRewriter<ClientboundPackets1_9_3, S, T>)this).registerSetSlot(ClientboundPackets1_9_3.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_9_3, S, T>)this).registerSetContent(ClientboundPackets1_9_3.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_9_3, S, T>)this).registerSetEquippedItem(ClientboundPackets1_9_3.SET_EQUIPPED_ITEM);
        ((ItemRewriter<ClientboundPackets1_9_3, S, T>)this).registerCustomPayloadTradeList(ClientboundPackets1_9_3.CUSTOM_PAYLOAD);
        ((ItemRewriter<C, ServerboundPackets1_9_3, T>)this).registerContainerClick(ServerboundPackets1_9_3.CONTAINER_CLICK);
        ((ItemRewriter<C, ServerboundPackets1_9_3, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_9_3.SET_CREATIVE_MODE_SLOT);
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item != null && item.amount() <= 0) {
            CompoundTag tag = item.tag();
            if (tag == null) {
                item.setTag(tag = new CompoundTag());
            }
            tag.putByte(this.nbtTagName(), (byte)item.amount());
            item.setAmount(1);
        }
        EntityMappings1_11.toClientItem(item);
        if (item == null || item.tag() == null) {
            return item;
        }
        CompoundTag tag = item.tag();
        final ListTag enchTag = tag.getListTag("ench");
        if (enchTag != null && enchTag.isEmpty()) {
            tag.putBoolean(this.nbtTagName("clearEnch"), true);
            final CompoundTag dummyTag = new CompoundTag();
            dummyTag.putShort("id", (short)32767);
            enchTag.add(dummyTag);
        }
        return item;
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        final CompoundTag tag = item.tag();
        if (tag != null) {
            if (tag.contains(this.nbtTagName())) {
                item.setAmount(tag.removeUnchecked(this.nbtTagName()).asByte());
                if (tag.isEmpty()) {
                    item.setTag(null);
                }
            }
            if (tag.remove(this.nbtTagName("clearEnch")) != null) {
                tag.put("ench", new ListTag<Object>());
            }
        }
        EntityMappings1_11.toServerItem(item);
        boolean newItem = item.identifier() >= 218 && item.identifier() <= 234;
        newItem |= (item.identifier() == 449 || item.identifier() == 450);
        if (newItem) {
            item.setIdentifier(1);
            item.setData((short)0);
        }
        return item;
    }
}
