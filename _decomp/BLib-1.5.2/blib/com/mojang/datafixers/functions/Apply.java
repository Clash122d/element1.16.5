// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.functions;

import java.util.Objects;
import java.util.Optional;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.types.Func;
import blib.com.mojang.datafixers.types.Type;
import java.util.function.Function;

final class Apply<A, B> extends PointFree<B>
{
    protected final PointFree<Function<A, B>> func;
    protected final PointFree<A> arg;
    protected final Type<B> type;
    
    public Apply(final PointFree<Function<A, B>> func, final PointFree<A> arg) {
        this(func, arg, ((Func)func.type()).second());
    }
    
    Apply(final PointFree<Function<A, B>> func, final PointFree<A> arg, final Type<B> type) {
        this.func = func;
        this.arg = arg;
        this.type = type;
    }
    
    @Override
    public Function<DynamicOps<?>, B> eval() {
        return (Function<DynamicOps<?>, B>)(ops -> ((Function<A, Object>)this.func.evalCached().apply(ops)).apply(this.arg.evalCached().apply(ops)));
    }
    
    @Override
    public Type<B> type() {
        return this.type;
    }
    
    @Override
    public String toString(final int level) {
        return "(ap " + this.func.toString(level + 1) + "\n" + PointFree.indent(level + 1) + this.arg.toString(level + 1) + "\n" + PointFree.indent(level);
    }
    
    public Optional<? extends PointFree<B>> all(final PointFreeRule rule) {
        final PointFree<Function<A, B>> f = rule.rewriteOrNop(this.func);
        final PointFree<A> a = rule.rewriteOrNop(this.arg);
        if (f == this.func && a == this.arg) {
            return Optional.of(this);
        }
        return Optional.of(new Apply(f, a, this.type));
    }
    
    public Optional<? extends PointFree<B>> one(final PointFreeRule rule) {
        return (Optional<? extends PointFree<B>>)rule.rewrite(this.func).map(f -> new Apply(f, (PointFree<Object>)this.arg, (Type<Object>)this.type)).or(() -> rule.rewrite(this.arg).map(a -> new Apply((PointFree<Function<Object, Object>>)this.func, a, (Type<Object>)this.type)));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Apply)) {
            return false;
        }
        final Apply<?, ?> apply = (Apply<?, ?>)o;
        return Objects.equals(this.func, apply.func) && Objects.equals(this.arg, apply.arg);
    }
    
    @Override
    public int hashCode() {
        int result = this.func.hashCode();
        result = 31 * result + this.arg.hashCode();
        return result;
    }
}
