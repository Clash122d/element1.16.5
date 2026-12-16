// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.functions;

import blib.com.mojang.serialization.DynamicOps;
import java.util.Objects;
import blib.com.mojang.datafixers.DSL;
import blib.com.mojang.datafixers.types.Type;
import blib.com.mojang.datafixers.types.templates.RecursivePoint;
import java.util.function.Function;

final class Out<A> extends PointFree<Function<A, A>>
{
    private final RecursivePoint.RecursivePointType<A> type;
    
    public Out(final RecursivePoint.RecursivePointType<A> type) {
        this.type = type;
    }
    
    @Override
    public Type<Function<A, A>> type() {
        return DSL.func(this.type, this.type.unfold());
    }
    
    @Override
    public String toString(final int level) {
        return "Out[" + this.type;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return this == obj || (obj instanceof Out && Objects.equals(this.type, ((Out)obj).type));
    }
    
    @Override
    public int hashCode() {
        return this.type.hashCode();
    }
    
    @Override
    public Function<DynamicOps<?>, Function<A, A>> eval() {
        return (Function<DynamicOps<?>, Function<A, A>>)(ops -> Function.identity());
    }
}
