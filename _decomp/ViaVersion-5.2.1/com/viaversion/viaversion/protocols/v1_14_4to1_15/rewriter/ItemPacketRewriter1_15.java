// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_14_4to1_15.rewriter;

import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.Protocol1_14_4To1_15;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ServerboundPackets1_14;
import com.viaversion.viaversion.protocols.v1_14_3to1_14_4.packet.ClientboundPackets1_14_4;
import com.viaversion.viaversion.rewriter.ItemRewriter;

public class ItemPacketRewriter1_15 extends ItemRewriter<ClientboundPackets1_14_4, ServerboundPackets1_14, Protocol1_14_4To1_15>
{
    public ItemPacketRewriter1_15(final Protocol1_14_4To1_15 protocol) {
        super(protocol, Types.ITEM1_13_2, Types.ITEM1_13_2_SHORT_ARRAY);
    }
    
    public void registerPackets() {
        ((ItemRewriter<ClientboundPackets1_14_4, S, T>)this).registerCooldown(ClientboundPackets1_14_4.COOLDOWN);
        ((ItemRewriter<ClientboundPackets1_14_4, S, T>)this).registerSetContent(ClientboundPackets1_14_4.CONTAINER_SET_CONTENT);
        ((ItemRewriter<ClientboundPackets1_14_4, S, T>)this).registerMerchantOffers(ClientboundPackets1_14_4.MERCHANT_OFFERS);
        ((ItemRewriter<ClientboundPackets1_14_4, S, T>)this).registerSetSlot(ClientboundPackets1_14_4.CONTAINER_SET_SLOT);
        ((ItemRewriter<ClientboundPackets1_14_4, S, T>)this).registerSetEquippedItem(ClientboundPackets1_14_4.SET_EQUIPPED_ITEM);
        ((ItemRewriter<ClientboundPackets1_14_4, S, T>)this).registerAdvancements(ClientboundPackets1_14_4.UPDATE_ADVANCEMENTS);
        new RecipeRewriter<ClientboundPackets1_14_4>((Protocol<ClientboundPackets1_14_4, ?, ?, ?>)this.protocol).register(ClientboundPackets1_14_4.UPDATE_RECIPES);
        ((ItemRewriter<C, ServerboundPackets1_14, T>)this).registerContainerClick(ServerboundPackets1_14.CONTAINER_CLICK);
        ((ItemRewriter<C, ServerboundPackets1_14, T>)this).registerSetCreativeModeSlot(ServerboundPackets1_14.SET_CREATIVE_MODE_SLOT);
    }
}
