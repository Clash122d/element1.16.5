// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_16_1to1_16_2.rewriter;

import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.Protocol1_16_1To1_16_2;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.packet.ServerboundPackets1_16_2;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.packet.ClientboundPackets1_16;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public class ItemPacketRewriter1_16_2 extends ItemRewriter<ClientboundPackets1_16, ServerboundPackets1_16_2, Protocol1_16_1To1_16_2>
{
    public ItemPacketRewriter1_16_2(final Protocol1_16_1To1_16_2 protocol) {
        super(protocol, Types.ITEM1_13_2, Types.ITEM1_13_2_SHORT_ARRAY);
    }
    
    public void registerPackets() {
        ((ItemRewriter<ClientboundPackets1_16, S, T>)this).registerCooldown(ClientboundPackets1_16.COOLDOWN);
        ((ItemRewriter<ClientboundPackets1_16, S, T>)this).registerSetContent(ClientboundPackets1_16.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_16, S, T>)this).registerMerchantOffers(ClientboundPackets1_16.MERCHANT_OFFERS);
        ((ItemRewriter<ClientboundPackets1_16, S, T>)this).registerSetSlot(ClientboundPackets1_16.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_16, S, T>)this).registerSetEquipment(ClientboundPackets1_16.SET_EQUIPMENT);
        ((ItemRewriter<ClientboundPackets1_16, S, T>)this).registerAdvancements(ClientboundPackets1_16.UPDATE_ADVANCEMENTS);
        ((AbstractProtocol<ClientboundPackets1_16, CM, SM, SU>)this.protocol).registerClientbound(ClientboundPackets1_16.RECIPE, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.write(Types.BOOLEAN, false);
            wrapper.write(Types.BOOLEAN, false);
            wrapper.write(Types.BOOLEAN, false);
            wrapper.write(Types.BOOLEAN, false);
            return;
        });
        new RecipeRewriter<ClientboundPackets1_16>((Protocol<ClientboundPackets1_16, ?, ?, ?>)this.protocol).register(ClientboundPackets1_16.UPDATE_RECIPES);
        ((ItemRewriter<C, ServerboundPackets1_16_2, T>)this).registerContainerClick(ServerboundPackets1_16_2.CONTAINER_CLICK);
        ((ItemRewriter<C, ServerboundPackets1_16_2, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_16_2.SET_CREATIVE_MODE_SLOT);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_16_2>)this.protocol).registerServerbound(ServerboundPackets1_16_2.EDIT_BOOK, wrapper -> this.handleItemToServer(wrapper.user(), wrapper.passthrough(Types.ITEM1_13_2)));
    }
}
