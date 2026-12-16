// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_16_4to1_17.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.packet.ServerboundPackets1_16_2;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ClientboundPackets1_17;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.Protocol1_16_4To1_17;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ServerboundPackets1_17;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.packet.ClientboundPackets1_16_2;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public final class ItemPacketRewriter1_17 extends ItemRewriter<ClientboundPackets1_16_2, ServerboundPackets1_17, Protocol1_16_4To1_17>
{
    public ItemPacketRewriter1_17(final Protocol1_16_4To1_17 protocol) {
        super(protocol, Types.ITEM1_13_2, Types.ITEM1_13_2_SHORT_ARRAY);
    }
    
    public void registerPackets() {
        ((ItemRewriter<ClientboundPackets1_16_2, S, T>)this).registerCooldown(ClientboundPackets1_16_2.COOLDOWN);
        ((ItemRewriter<ClientboundPackets1_16_2, S, T>)this).registerSetContent(ClientboundPackets1_16_2.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_16_2, S, T>)this).registerMerchantOffers(ClientboundPackets1_16_2.MERCHANT_OFFERS);
        ((ItemRewriter<ClientboundPackets1_16_2, S, T>)this).registerSetSlot(ClientboundPackets1_16_2.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_16_2, S, T>)this).registerAdvancements(ClientboundPackets1_16_2.UPDATE_ADVANCEMENTS);
        ((ItemRewriter<ClientboundPackets1_16_2, S, T>)this).registerSetEquipment(ClientboundPackets1_16_2.SET_EQUIPMENT);
        new RecipeRewriter<ClientboundPackets1_16_2>((Protocol<ClientboundPackets1_16_2, ?, ?, ?>)this.protocol).register(ClientboundPackets1_16_2.UPDATE_RECIPES);
        ((ItemRewriter<C, ServerboundPackets1_17, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_17.SET_CREATIVE_MODE_SLOT);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_17>)this.protocol).registerServerbound(ServerboundPackets1_17.EDIT_BOOK, wrapper -> this.handleItemToServer(wrapper.user(), wrapper.passthrough(Types.ITEM1_13_2)));
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_17>)this.protocol).registerServerbound(ServerboundPackets1_17.CONTAINER_CLICK, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.BYTE);
                this.handler(wrapper -> wrapper.write(Types.SHORT, (Short)0));
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    for (int length = wrapper.read((Type<Integer>)Types.VAR_INT), i = 0; i < length; ++i) {
                        wrapper.read((Type<Object>)Types.SHORT);
                        wrapper.read(Types.ITEM1_13_2);
                    }
                    Item item = wrapper.read(Types.ITEM1_13_2);
                    final int action = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (action == 5 || action == 1) {
                        item = null;
                    }
                    else {
                        ItemPacketRewriter1_17.this.handleItemToServer(wrapper.user(), item);
                    }
                    wrapper.write(Types.ITEM1_13_2, item);
                });
            }
        });
        ((Protocol<ClientboundPackets1_16_2, ClientboundPackets1_17, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_16_2.CONTAINER_ACK, null, wrapper -> {
            final short inventoryId = wrapper.read((Type<Short>)Types.UNSIGNED_BYTE);
            final short confirmationId = wrapper.read((Type<Short>)Types.SHORT);
            final boolean accepted = wrapper.read((Type<Boolean>)Types.BOOLEAN);
            if (!accepted) {
                final int id = 0x40000000 | inventoryId << 16 | (confirmationId & 0xFFFF);
                final PacketWrapper pingPacket = wrapper.create(ClientboundPackets1_17.PING);
                pingPacket.write(Types.INT, id);
                pingPacket.send(Protocol1_16_4To1_17.class);
            }
            wrapper.cancel();
            return;
        });
        ((Protocol<CU, CM, ServerboundPackets1_16_2, ServerboundPackets1_17>)this.protocol).registerServerbound(ServerboundPackets1_17.PONG, null, wrapper -> {
            final int id2 = wrapper.read((Type<Integer>)Types.INT);
            if ((id2 & 0x40000000) != 0x0) {
                final short inventoryId2 = (short)(id2 >> 16 & 0xFF);
                final short confirmationId2 = (short)(id2 & 0xFFFF);
                final PacketWrapper packet = wrapper.create(ServerboundPackets1_16_2.CONTAINER_ACK);
                packet.write(Types.UNSIGNED_BYTE, inventoryId2);
                packet.write(Types.SHORT, confirmationId2);
                packet.write(Types.BOOLEAN, true);
                packet.sendToServer(Protocol1_16_4To1_17.class);
            }
            wrapper.cancel();
        });
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        CompoundTag tag = item.tag();
        if (item.identifier() == 733) {
            if (tag == null) {
                item.setTag(tag = new CompoundTag());
            }
            if (tag.getNumberTag("map") == null) {
                tag.put("map", new IntTag(0));
            }
        }
        item.setIdentifier(((Protocol1_16_4To1_17)this.protocol).getMappingData().getNewItemId(item.identifier()));
        return item;
    }
}
