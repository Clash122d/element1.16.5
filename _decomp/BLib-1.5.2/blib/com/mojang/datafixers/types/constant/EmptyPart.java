// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.types.constant;

import blib.com.mojang.serialization.Codec;
import blib.com.mojang.datafixers.DSL;
import blib.com.mojang.datafixers.types.templates.TypeTemplate;
import java.util.Optional;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.util.Unit;
import blib.com.mojang.datafixers.types.Type;

public final class EmptyPart extends Type<Unit>
{
    @Override
    public String toString() {
        return "EmptyPart";
    }
    
    @Override
    public Optional<Unit> point(final DynamicOps<?> ops) {
        return Optional.of(Unit.INSTANCE);
    }
    
    @Override
    public boolean equals(final Object o, final boolean ignoreRecursionPoints, final boolean checkIndex) {
        return this == o;
    }
    
    @Override
    public TypeTemplate buildTemplate() {
        return DSL.constType(this);
    }
    
    @Override
    protected Codec<Unit> buildCodec() {
        return Codec.EMPTY.codec();
    }
}
