// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_2to1_20_3.rewriter;

import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.rewriter.RecipeRewriter1_19_4;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class RecipeRewriter1_20_3<C extends ClientboundPacketType> extends RecipeRewriter1_19_4<C>
{
    public RecipeRewriter1_20_3(final Protocol<C, ?, ?, ?> protocol) {
        super(protocol);
    }
    
    @Override
    public void handleCraftingShaped(final PacketWrapper wrapper) {
        wrapper.passthrough(Types.STRING);
        wrapper.passthrough((Type<Object>)Types.VAR_INT);
        for (int ingredients = wrapper.passthrough((Type<Integer>)Types.VAR_INT) * wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < ingredients; ++i) {
            this.handleIngredient(wrapper);
        }
        this.handleResult(wrapper);
        wrapper.passthrough((Type<Object>)Types.BOOLEAN);
    }
    
    @Override
    protected Type<Item> itemType() {
        return this.protocol.getItemRewriter().itemType();
    }
    
    @Override
    protected Type<Item[]> itemArrayType() {
        return this.protocol.getItemRewriter().itemArrayType();
    }
    
    @Override
    protected Type<Item> mappedItemType() {
        return this.protocol.getItemRewriter().mappedItemType();
    }
    
    @Override
    protected Type<Item[]> mappedItemArrayType() {
        return this.protocol.getItemRewriter().mappedItemArrayType();
    }
}
