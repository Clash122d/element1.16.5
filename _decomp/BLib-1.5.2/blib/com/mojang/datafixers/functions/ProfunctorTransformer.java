// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.functions;

import java.util.Objects;
import blib.com.mojang.datafixers.kinds.App2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.kinds.K1;
import blib.com.mojang.datafixers.optics.Optic;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.DSL;
import blib.com.mojang.datafixers.types.Type;
import blib.com.mojang.datafixers.TypedOptic;
import java.util.function.Function;

final class ProfunctorTransformer<S, T, A, B> extends PointFree<Function<Function<A, B>, Function<S, T>>>
{
    protected final TypedOptic<S, T, A, B> optic;
    
    public ProfunctorTransformer(final TypedOptic<S, T, A, B> optic) {
        this.optic = optic;
    }
    
    public <S2, T2> ProfunctorTransformer<S2, T2, A, B> castOuterUnchecked(final Type<S2> sType, final Type<T2> tType) {
        return new ProfunctorTransformer<S2, T2, A, B>(this.optic.castOuterUnchecked(sType, tType));
    }
    
    @Override
    public Type<Function<Function<A, B>, Function<S, T>>> type() {
        return DSL.func(DSL.func(this.optic.aType(), this.optic.bType()), DSL.func(this.optic.sType(), this.optic.tType()));
    }
    
    @Override
    public String toString(final int level) {
        return "Optic[" + this.optic;
    }
    
    @Override
    public Function<DynamicOps<?>, Function<Function<A, B>, Function<S, T>>> eval() {
        final Function<App2<FunctionType.Mu, A, B>, App2<FunctionType.Mu, S, T>> func = this.optic.upCast(FunctionType.Instance.Mu.TYPE_TOKEN).orElseThrow().eval((App<? extends K1, FunctionType.Mu>)FunctionType.Instance.INSTANCE);
        final Function<Function<A, B>, Function<S, T>> unwrappedFunction = (Function<Function<A, B>, Function<S, T>>)(input -> FunctionType.unbox(func.apply(FunctionType.create((Function<? super Object, ?>)input))));
        return (Function<DynamicOps<?>, Function<Function<A, B>, Function<S, T>>>)(ops -> unwrappedFunction);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ProfunctorTransformer<?, ?, ?, ?> that = (ProfunctorTransformer<?, ?, ?, ?>)o;
        return Objects.equals(this.optic, that.optic);
    }
    
    @Override
    public int hashCode() {
        return this.optic.hashCode();
    }
}
