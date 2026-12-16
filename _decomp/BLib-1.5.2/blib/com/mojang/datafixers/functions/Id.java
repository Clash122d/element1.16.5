// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.functions;

import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.types.Type;
import java.util.function.Function;

final class Id<A> extends PointFree<Function<A, A>>
{
    private final Type<Function<A, A>> type;
    
    Id(final Type<Function<A, A>> type) {
        this.type = type;
    }
    
    @Override
    public Type<Function<A, A>> type() {
        return this.type;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof Id) {
            final Id<?> id = (Id<?>)obj;
            if (this.type.equals(id.type)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.type.hashCode();
    }
    
    @Override
    public String toString(final int level) {
        return "id";
    }
    
    @Override
    public Function<DynamicOps<?>, Function<A, A>> eval() {
        return (Function<DynamicOps<?>, Function<A, A>>)(ops -> Function.identity());
    }
}
