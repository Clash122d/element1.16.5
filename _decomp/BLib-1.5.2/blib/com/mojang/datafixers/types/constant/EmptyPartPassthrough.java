// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.types.constant;

import blib.com.mojang.serialization.Codec;
import blib.com.mojang.datafixers.DSL;
import blib.com.mojang.datafixers.types.templates.TypeTemplate;
import java.util.Optional;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.serialization.Dynamic;
import blib.com.mojang.datafixers.types.Type;

public final class EmptyPartPassthrough extends Type<Dynamic<?>>
{
    @Override
    public String toString() {
        return "EmptyPartPassthrough";
    }
    
    @Override
    public Optional<Dynamic<?>> point(final DynamicOps<?> ops) {
        return Optional.of((Dynamic<?>)new Dynamic<Object>(ops));
    }
    
    @Override
    public boolean equals(final Object o, final boolean ignoreRecursionPoints, final boolean checkIndex) {
        return this == o;
    }
    
    @Override
    public TypeTemplate buildTemplate() {
        return DSL.constType(this);
    }
    
    public Codec<Dynamic<?>> buildCodec() {
        return Codec.PASSTHROUGH;
    }
}
