// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.functions;

import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.DSL;
import blib.com.mojang.datafixers.types.Type;
import blib.com.mojang.datafixers.util.Unit;
import java.util.function.Function;

final class Bang<A> extends PointFree<Function<A, Unit>>
{
    private final Type<A> type;
    
    Bang(final Type<A> type) {
        this.type = type;
    }
    
    @Override
    public Type<Function<A, Unit>> type() {
        return DSL.func(this.type, DSL.emptyPartType());
    }
    
    @Override
    public String toString(final int level) {
        return "!";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o instanceof Bang) {
            final Bang<?> bang = (Bang<?>)o;
            if (this.type.equals(bang.type)) {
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
    public Function<DynamicOps<?>, Function<A, Unit>> eval() {
        return (Function<DynamicOps<?>, Function<A, Unit>>)(ops -> a -> Unit.INSTANCE);
    }
}
