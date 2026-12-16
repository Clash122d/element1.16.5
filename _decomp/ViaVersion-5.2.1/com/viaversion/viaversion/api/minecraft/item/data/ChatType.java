// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.nbt.tag.Tag;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.types.misc.HolderType;

record ChatType(ChatTypeDecoration chatDecoration, ChatTypeDecoration narrationDecoration) {
    public static final HolderType<ChatType> TYPE;
    
    static {
        TYPE = new HolderType<ChatType>() {
            @Override
            public ChatType readDirect(final ByteBuf buffer) {
                final ChatTypeDecoration chatDecoration = ChatTypeDecoration.TYPE.read(buffer);
                final ChatTypeDecoration narrationDecoration = ChatTypeDecoration.TYPE.read(buffer);
                return new ChatType(chatDecoration, narrationDecoration);
            }
            
            @Override
            public void writeDirect(final ByteBuf buffer, final ChatType value) {
                ChatTypeDecoration.TYPE.write(buffer, value.chatDecoration());
                ChatTypeDecoration.TYPE.write(buffer, value.narrationDecoration());
            }
        };
    }
    
    record ChatTypeDecoration(String translationKey, int[] parameters, Tag style) {
        public static final Type<ChatTypeDecoration> TYPE;
        
        static {
            TYPE = new Type<ChatTypeDecoration>() {
                @Override
                public ChatTypeDecoration read(final ByteBuf buffer) {
                    final String translationKey = Types.STRING.read(buffer);
                    final int[] parameters = Types.INT_ARRAY_PRIMITIVE.read(buffer);
                    final Tag style = Types.TAG.read(buffer);
                    return new ChatTypeDecoration(translationKey, parameters, style);
                }
                
                @Override
                public void write(final ByteBuf buffer, final ChatTypeDecoration value) {
                    Types.STRING.write(buffer, value.translationKey());
                    Types.INT_ARRAY_PRIMITIVE.write(buffer, value.parameters());
                    Types.TAG.write(buffer, value.style());
                }
            };
        }
    }
}
