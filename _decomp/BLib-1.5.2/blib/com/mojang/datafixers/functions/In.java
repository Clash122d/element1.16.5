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

final class In<A> extends PointFree<Function<A, A>>
{
    protected final RecursivePoint.RecursivePointType<A> type;
    
    public In(final RecursivePoint.RecursivePointType<A> type) {
        this.type = type;
    }
    
    @Override
    public Type<Function<A, A>> type() {
        return DSL.func(this.type.unfold(), this.type);
    }
    
    @Override
    public String toString(final int level) {
        return "In[" + this.type;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return this == obj || (obj instanceof In && Objects.equals(this.type, ((In)obj).type));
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
