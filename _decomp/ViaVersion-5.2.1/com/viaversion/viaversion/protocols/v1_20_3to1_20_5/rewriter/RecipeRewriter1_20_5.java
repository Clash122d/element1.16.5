// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.rewriter;

import com.viaversion.viaversion.api.minecraft.item.StructuredItem;
import java.util.List;
import java.util.ArrayList;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.rewriter.RecipeRewriter1_20_3;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

final class RecipeRewriter1_20_5<C extends ClientboundPacketType> extends RecipeRewriter1_20_3<C>
{
    public RecipeRewriter1_20_5(final Protocol<C, ?, ?, ?> protocol) {
        super(protocol);
    }
    
    @Override
    protected void handleIngredient(final PacketWrapper wrapper) {
        final Item[] items = wrapper.read(this.itemArrayType());
        final List<Item> newItems = new ArrayList<Item>(items.length);
        for (final Item item : items) {
            if (item != null) {
                if (!item.isEmpty()) {
                    newItems.add(this.rewrite(wrapper.user(), item));
                }
            }
        }
        wrapper.write(this.mappedItemArrayType(), newItems.toArray(new Item[0]));
    }
    
    @Override
    protected void handleResult(final PacketWrapper wrapper) {
        Item result = this.rewrite(wrapper.user(), wrapper.read(this.itemType()));
        if (result == null || result.isEmpty()) {
            result = new StructuredItem(1, 1);
        }
        wrapper.write(this.mappedItemType(), result);
    }
}
