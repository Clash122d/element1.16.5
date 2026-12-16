// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_13to1_13_1.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_13to1_13_1.Protocol1_13To1_13_1;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ServerboundPackets1_13;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public class ItemPacketRewriter1_13_1 extends ItemRewriter<ClientboundPackets1_13, ServerboundPackets1_13, Protocol1_13To1_13_1>
{
    public ItemPacketRewriter1_13_1(final Protocol1_13To1_13_1 protocol) {
        super(protocol, Types.ITEM1_13, Types.ITEM1_13_SHORT_ARRAY);
    }
    
    public void registerPackets() {
        ((ItemRewriter<ClientboundPackets1_13, S, T>)this).registerSetSlot(ClientboundPackets1_13.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_13, S, T>)this).registerSetContent(ClientboundPackets1_13.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_13, S, T>)this).registerAdvancements(ClientboundPackets1_13.UPDATE_ADVANCEMENTS);
        ((ItemRewriter<ClientboundPackets1_13, S, T>)this).registerCooldown(ClientboundPackets1_13.COOLDOWN);
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_13.CUSTOM_PAYLOAD, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handlerSoftFail(wrapper -> {
                    final String channel = Key.namespaced(wrapper.get(Types.STRING, 0));
                    if (channel.equals("minecraft:trader_list")) {
                        wrapper.passthrough((Type<Object>)Types.INT);
                        for (int size = wrapper.passthrough((Type<Short>)Types.UNSIGNED_BYTE), i = 0; i < size; ++i) {
                            ItemPacketRewriter1_13_1.this.handleItemToClient(wrapper.user(), wrapper.passthrough(Types.ITEM1_13));
                            ItemPacketRewriter1_13_1.this.handleItemToClient(wrapper.user(), wrapper.passthrough(Types.ITEM1_13));
                            final boolean secondItem = wrapper.passthrough((Type<Boolean>)Types.BOOLEAN);
                            if (secondItem) {
                                ItemPacketRewriter1_13_1.this.handleItemToClient(wrapper.user(), wrapper.passthrough(Types.ITEM1_13));
                            }
                            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                            wrapper.passthrough((Type<Object>)Types.INT);
                            wrapper.passthrough((Type<Object>)Types.INT);
                        }
                    }
                });
            }
        });
        ((ItemRewriter<ClientboundPackets1_13, S, T>)this).registerSetEquippedItem(ClientboundPackets1_13.SET_EQUIPPED_ITEM);
        final RecipeRewriter<ClientboundPackets1_13> recipeRewriter = new RecipeRewriter<ClientboundPackets1_13>(this.protocol) {
            @Override
            protected Type<Item> itemType() {
                return Types.ITEM1_13;
            }
            
            @Override
            protected Type<Item[]> itemArrayType() {
                return Types.ITEM1_13_ARRAY;
            }
        };
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_13.UPDATE_RECIPES, wrapper -> {
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                wrapper.passthrough(Types.STRING);
                final String type = Key.stripMinecraftNamespace(wrapper.passthrough(Types.STRING));
                recipeRewriter.handleRecipeType(wrapper, type);
            }
            return;
        });
        ((ItemRewriter<C, ServerboundPackets1_13, T>)this).registerContainerClick(ServerboundPackets1_13.CONTAINER_CLICK);
        ((ItemRewriter<C, ServerboundPackets1_13, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_13.SET_CREATIVE_MODE_SLOT);
    }
}
