// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_11_1to1_12.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_11_1to1_12.provider.InventoryQuickMoveProvider;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_11_1to1_12.Protocol1_11_1To1_12;
import com.viaversion.viaversion.protocols.v1_11_1to1_12.packet.ServerboundPackets1_12;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.packet.ClientboundPackets1_9_3;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public class ItemPacketRewriter1_12 extends ItemRewriter<ClientboundPackets1_9_3, ServerboundPackets1_12, Protocol1_11_1To1_12>
{
    public ItemPacketRewriter1_12(final Protocol1_11_1To1_12 protocol) {
        super(protocol, Types.ITEM1_8, Types.ITEM1_8_SHORT_ARRAY);
    }
    
    public void registerPackets() {
        ((ItemRewriter<ClientboundPackets1_9_3, S, T>)this).registerSetSlot(ClientboundPackets1_9_3.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_9_3, S, T>)this).registerSetContent(ClientboundPackets1_9_3.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_9_3, S, T>)this).registerSetEquippedItem(ClientboundPackets1_9_3.SET_EQUIPPED_ITEM);
        ((ItemRewriter<ClientboundPackets1_9_3, S, T>)this).registerCustomPayloadTradeList(ClientboundPackets1_9_3.CUSTOM_PAYLOAD);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_12>)this.protocol).registerServerbound(ServerboundPackets1_12.CONTAINER_CLICK, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.SHORT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.ITEM1_8);
                this.handler(wrapper -> {
                    final Item item = wrapper.get(Types.ITEM1_8, 0);
                    if (!Via.getConfig().is1_12QuickMoveActionFix()) {
                        ItemPacketRewriter1_12.this.handleItemToServer(wrapper.user(), item);
                    }
                    else {
                        final byte button = wrapper.get((Type<Byte>)Types.BYTE, 0);
                        final int mode = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                        if (mode == 1 && button == 0 && item == null) {
                            final short windowId = wrapper.get((Type<Short>)Types.UNSIGNED_BYTE, 0);
                            final short slotId = wrapper.get((Type<Short>)Types.SHORT, 0);
                            final short actionId = wrapper.get((Type<Short>)Types.SHORT, 1);
                            final InventoryQuickMoveProvider provider = Via.getManager().getProviders().get(InventoryQuickMoveProvider.class);
                            final boolean succeed = provider.registerQuickMoveAction(windowId, slotId, actionId, wrapper.user());
                            if (succeed) {
                                wrapper.cancel();
                            }
                        }
                        else {
                            ItemPacketRewriter1_12.this.handleItemToServer(wrapper.user(), item);
                        }
                    }
                });
            }
        });
        ((ItemRewriter<C, ServerboundPackets1_12, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_12.SET_CREATIVE_MODE_SLOT);
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        if (item.identifier() == 355) {
            item.setData((short)0);
        }
        boolean newItem = item.identifier() >= 235 && item.identifier() <= 252;
        newItem |= (item.identifier() == 453);
        if (newItem) {
            item.setIdentifier(1);
            item.setData((short)0);
        }
        return item;
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        if (item.identifier() == 355) {
            item.setData((short)14);
        }
        return item;
    }
}
