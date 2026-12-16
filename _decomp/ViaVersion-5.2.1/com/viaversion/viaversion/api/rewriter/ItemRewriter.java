// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.rewriter;

import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.Protocol;

public interface ItemRewriter<T extends Protocol<?, ?, ?, ?>> extends Rewriter<T>
{
    Item handleItemToClient(final UserConnection p0, final Item p1);
    
    Item handleItemToServer(final UserConnection p0, final Item p1);
    
    default Type<Item> itemType() {
        return null;
    }
    
    default Type<Item[]> itemArrayType() {
        return null;
    }
    
    default Type<Item> mappedItemType() {
        return this.itemType();
    }
    
    default Type<Item[]> mappedItemArrayType() {
        return this.itemArrayType();
    }
    
    default String nbtTagName() {
        return "VV|" + this.protocol().getClass().getSimpleName();
    }
    
    default String nbtTagName(final String nbt) {
        return this.nbtTagName() + "|" + nbt;
    }
}
