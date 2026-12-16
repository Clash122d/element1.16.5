// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record WrittenBook(FilterableString title, String author, int generation, FilterableComponent[] pages, boolean resolved) {
    public static final Type<WrittenBook> TYPE;
    
    static {
        TYPE = new Type<WrittenBook>() {
            @Override
            public WrittenBook read(final ByteBuf buffer) {
                final FilterableString title = FilterableString.TYPE.read(buffer);
                final String author = Types.STRING.read(buffer);
                final int generation = Types.VAR_INT.readPrimitive(buffer);
                final FilterableComponent[] pages = FilterableComponent.ARRAY_TYPE.read(buffer);
                final boolean resolved = buffer.readBoolean();
                return new WrittenBook(title, author, generation, pages, resolved);
            }
            
            @Override
            public void write(final ByteBuf buffer, final WrittenBook value) {
                FilterableString.TYPE.write(buffer, value.title);
                Types.STRING.write(buffer, value.author);
                Types.VAR_INT.writePrimitive(buffer, value.generation);
                FilterableComponent.ARRAY_TYPE.write(buffer, value.pages);
                buffer.writeBoolean(value.resolved);
            }
        };
    }
}
