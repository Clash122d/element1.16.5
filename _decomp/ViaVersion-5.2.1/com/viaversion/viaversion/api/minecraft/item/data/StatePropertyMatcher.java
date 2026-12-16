// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.types.ArrayType;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.util.Either;

record StatePropertyMatcher(String name, Either<String, RangedMatcher> matcher) {
    public static final Type<StatePropertyMatcher> TYPE;
    public static final Type<StatePropertyMatcher[]> ARRAY_TYPE;
    
    static {
        TYPE = new Type<StatePropertyMatcher>() {
            @Override
            public StatePropertyMatcher read(final ByteBuf buffer) {
                final String name = Types.STRING.read(buffer);
                if (buffer.readBoolean()) {
                    final String value = Types.STRING.read(buffer);
                    return new StatePropertyMatcher(name, Either.left(value));
                }
                final String minValue = Types.OPTIONAL_STRING.read(buffer);
                final String maxValue = Types.OPTIONAL_STRING.read(buffer);
                return new StatePropertyMatcher(name, Either.right(new RangedMatcher(minValue, maxValue)));
            }
            
            @Override
            public void write(final ByteBuf buffer, final StatePropertyMatcher value) {
                Types.STRING.write(buffer, value.name);
                if (value.matcher.isLeft()) {
                    buffer.writeBoolean(true);
                    Types.STRING.write(buffer, value.matcher.left());
                }
                else {
                    buffer.writeBoolean(false);
                    Types.OPTIONAL_STRING.write(buffer, value.matcher.right().minValue());
                    Types.OPTIONAL_STRING.write(buffer, value.matcher.right().maxValue());
                }
            }
        };
        ARRAY_TYPE = new ArrayType((Type<Object>)StatePropertyMatcher.TYPE);
    }
    
    record RangedMatcher(String minValue, String maxValue) {}
}
