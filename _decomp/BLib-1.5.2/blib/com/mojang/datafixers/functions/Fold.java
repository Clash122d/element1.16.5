// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.functions;

import com.google.common.collect.Maps;
import java.util.Objects;
import blib.com.mojang.datafixers.types.families.RecursiveTypeFamily;
import blib.com.mojang.datafixers.types.families.TypeFamily;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.datafixers.View;
import java.util.List;
import blib.com.mojang.datafixers.types.families.ListAlgebra;
import java.util.ArrayList;
import java.util.Optional;
import blib.com.mojang.datafixers.DSL;
import blib.com.mojang.datafixers.types.Type;
import blib.com.mojang.datafixers.types.families.Algebra;
import blib.com.mojang.datafixers.types.templates.RecursivePoint;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.RewriteResult;
import java.util.function.IntFunction;
import java.util.Map;
import java.util.function.Function;

final class Fold<A, B> extends PointFree<Function<A, B>>
{
    private static final Map<HmapCacheKey, IntFunction<RewriteResult<?, ?>>> HMAP_CACHE;
    private static final Map<Pair<IntFunction<RewriteResult<?, ?>>, Integer>, RewriteResult<?, ?>> HMAP_APPLY_CACHE;
    protected final RecursivePoint.RecursivePointType<A> aType;
    protected final RecursivePoint.RecursivePointType<B> bType;
    protected final Algebra algebra;
    protected final int index;
    
    public Fold(final RecursivePoint.RecursivePointType<A> aType, final RecursivePoint.RecursivePointType<B> bType, final Algebra algebra, final int index) {
        this.aType = aType;
        this.bType = bType;
        this.algebra = algebra;
        this.index = index;
    }
    
    @Override
    public Type<Function<A, B>> type() {
        return DSL.func(this.aType, this.bType);
    }
    
    @Override
    Optional<? extends PointFree<Function<A, B>>> all(final PointFreeRule rule) {
        final int familySize = this.aType.family().size();
        final List<RewriteResult<?, ?>> newAlgebra = new ArrayList<RewriteResult<?, ?>>(familySize);
        boolean changed = false;
        for (int i = 0; i < familySize; ++i) {
            final RewriteResult<?, ?> view = this.algebra.apply(i);
            final PointFree<? extends Function<?, ?>> function = view.view().function();
            final PointFree<? extends Function<?, ?>> rewrite = rule.rewriteOrNop(function);
            if (rewrite != function) {
                newAlgebra.add(cap(view, rewrite));
                changed = true;
            }
            else {
                newAlgebra.add(view);
            }
        }
        if (changed) {
            return Optional.of(new Fold(this.aType, this.bType, new ListAlgebra("Rewrite all", newAlgebra), this.index));
        }
        return Optional.empty();
    }
    
    private static <A, B> RewriteResult<A, B> cap(final RewriteResult<A, B> view, final PointFree<? extends Function<?, ?>> rewrite) {
        return RewriteResult.create(new View<A, B>((PointFree<Function<A, B>>)rewrite), view.recData());
    }
    
    private <FB> PointFree<Function<A, B>> cap(final RewriteResult<?, FB> resResult) {
        final RewriteResult<A, B> op = (RewriteResult<A, B>)this.algebra.apply(this.index);
        return Functions.comp((PointFree<Function<Object, B>>)op.view().function(), (PointFree<Function<A, Object>>)resResult.view().function());
    }
    
    @Override
    public Function<DynamicOps<?>, Function<A, B>> eval() {
        return (Function<DynamicOps<?>, Function<A, B>>)(ops -> a -> {
            final RecursiveTypeFamily family = this.aType.family();
            final RecursiveTypeFamily newFamily = this.bType.family();
            final IntFunction<RewriteResult<?, ?>> hmapped = Fold.HMAP_CACHE.computeIfAbsent(new HmapCacheKey(family, newFamily, this.algebra), key -> key.family().template().hmap(key.family(), key.family().fold(key.algebra(), key.newFamily())));
            final RewriteResult<?, ?> result = Fold.HMAP_APPLY_CACHE.computeIfAbsent(Pair.of(hmapped, this.index), key -> key.getFirst().apply(key.getSecond()));
            final PointFree<Function<A, B>> eval = this.cap(result);
            return ((Function<Object, Object>)eval.evalCached().apply(ops)).apply(a);
        });
    }
    
    @Override
    public String toString(final int level) {
        return "fold(" + this.aType + ", " + this.index + ", \n" + PointFree.indent(level + 1) + this.algebra.toString(level + 1) + "\n" + PointFree.indent(level);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Fold<?, ?> fold = (Fold<?, ?>)o;
        return Objects.equals(this.aType, fold.aType) && Objects.equals(this.bType, fold.bType) && Objects.equals(this.algebra, fold.algebra);
    }
    
    @Override
    public int hashCode() {
        int result = this.aType.hashCode();
        result = 31 * result + this.bType.hashCode();
        result = 31 * result + this.algebra.hashCode();
        return result;
    }
    
    static {
        HMAP_CACHE = Maps.newConcurrentMap();
        HMAP_APPLY_CACHE = Maps.newConcurrentMap();
    }
    
    record HmapCacheKey(RecursiveTypeFamily family, RecursiveTypeFamily newFamily, Algebra algebra) {}
}
