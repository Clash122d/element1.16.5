// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.functions;

import java.util.Objects;
import blib.com.mojang.datafixers.DSL;
import blib.com.mojang.datafixers.types.Type;
import blib.com.mojang.serialization.DynamicOps;
import java.util.function.Function;

final class FunctionWrapper<A, B> extends PointFree<Function<A, B>>
{
    private final String name;
    protected final Function<DynamicOps<?>, Function<A, B>> fun;
    private final Type<Function<A, B>> type;
    
    FunctionWrapper(final String name, final Function<DynamicOps<?>, Function<A, B>> fun, final Type<A> input, final Type<B> output) {
        this.name = name;
        this.fun = fun;
        this.type = DSL.func(input, output);
    }
    
    @Override
    public Type<Function<A, B>> type() {
        return this.type;
    }
    
    @Override
    public String toString(final int level) {
        return "fun[" + this.name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FunctionWrapper<?, ?> that = (FunctionWrapper<?, ?>)o;
        return Objects.equals(this.fun, that.fun) && Objects.equals(this.type, that.type);
    }
    
    @Override
    public int hashCode() {
        return this.fun.hashCode();
    }
    
    @Override
    public Function<DynamicOps<?>, Function<A, B>> eval() {
        return this.fun;
    }
}
