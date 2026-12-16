// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers;

import blib.com.mojang.datafixers.kinds.K2;
import blib.com.mojang.serialization.DynamicOps;
import java.util.Optional;
import blib.com.mojang.datafixers.functions.PointFreeRule;
import blib.com.mojang.datafixers.types.Func;
import blib.com.mojang.datafixers.functions.Functions;
import blib.com.mojang.datafixers.types.Type;
import java.util.function.Function;
import blib.com.mojang.datafixers.functions.PointFree;
import blib.com.mojang.datafixers.kinds.App2;

record View<A, B>(PointFree<Function<A, B>> function) implements App2<Mu, A, B> {
    static <A, B> View<A, B> unbox(final App2<Mu, A, B> box) {
        return (View)box;
    }
    
    public static <A> View<A, A> nopView(final Type<A> type) {
        return new View<A, A>(Functions.id(type));
    }
    
    public Type<A> type() {
        return ((Func)this.funcType()).first();
    }
    
    public Type<B> newType() {
        return ((Func)this.funcType()).second();
    }
    
    public Type<Function<A, B>> funcType() {
        return this.function.type();
    }
    
    @Override
    public String toString() {
        return "View[" + this.function + "," + this.newType();
    }
    
    public Optional<? extends View<A, B>> rewrite(final PointFreeRule rule) {
        return rule.rewrite(this.function()).map((Function<? super PointFree<Function<A, B>>, ? extends View<A, B>>)View::new);
    }
    
    public View<A, B> rewriteOrNop(final PointFreeRule rule) {
        return DataFixUtils.orElse(this.rewrite(rule), this);
    }
    
    public <C> View<A, C> flatMap(final Function<Type<B>, View<B, C>> function) {
        final View<B, C> instance = function.apply(this.newType());
        return new View<A, C>((PointFree<Function<A, C>>)Functions.comp((PointFree<Function<C, B>>)instance.function(), this.function()));
    }
    
    public static <A, B> View<A, B> create(final PointFree<Function<A, B>> function) {
        return new View<A, B>(function);
    }
    
    public static <A, B> View<A, B> create(final String name, final Type<A> type, final Type<B> newType, final Function<DynamicOps<?>, Function<A, B>> function) {
        return new View<A, B>((PointFree<Function<A, B>>)Functions.fun(name, (Function<DynamicOps<?>, Function<A, B>>)function, (Type<A>)type, (Type<B>)newType));
    }
    
    public <C> View<C, B> compose(final View<C, A> that) {
        if (this.isNop()) {
            return new View<C, B>((PointFree<Function<C, B>>)that.function());
        }
        if (that.isNop()) {
            return new View<C, B>(this.function());
        }
        return new View<C, B>((PointFree<Function<C, B>>)Functions.comp(this.function(), (PointFree<Function<A, C>>)that.function()));
    }
    
    public boolean isNop() {
        return Functions.isId(this.function());
    }
    
    static final class Mu implements K2
    {
    }
}
