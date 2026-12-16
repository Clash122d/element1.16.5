// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.functions;

import blib.com.mojang.datafixers.DSL;
import blib.com.mojang.datafixers.types.families.Algebra;
import blib.com.mojang.datafixers.types.templates.RecursivePoint;
import blib.com.mojang.datafixers.TypedOptic;
import blib.com.mojang.datafixers.types.Type;
import blib.com.mojang.serialization.DynamicOps;
import java.util.function.Function;

public abstract class Functions
{
    public static <A, B, C> PointFree<Function<A, C>> comp(final PointFree<Function<B, C>> f1, final PointFree<Function<A, B>> f2) {
        if (isId(f1)) {
            return (PointFree<Function<A, C>>)f2;
        }
        if (isId(f2)) {
            return (PointFree<Function<A, C>>)f1;
        }
        if (f1 instanceof final Comp comp6) {
            final Comp<B, C> comp1 = comp6;
            if (f2 instanceof final Comp comp5) {
                final Comp<A, B> comp2 = comp5;
                final PointFree<? extends Function<?, ?>>[] functions = new PointFree[comp1.functions.length + comp2.functions.length];
                System.arraycopy(comp1.functions, 0, functions, 0, comp1.functions.length);
                System.arraycopy(comp2.functions, 0, functions, comp1.functions.length, comp2.functions.length);
                return (PointFree<Function<A, C>>)new Comp(functions);
            }
        }
        if (f1 instanceof final Comp comp7) {
            final Comp<B, C> comp3 = comp7;
            final PointFree<? extends Function<?, ?>>[] functions = new PointFree[comp3.functions.length + 1];
            System.arraycopy(comp3.functions, 0, functions, 0, comp3.functions.length);
            functions[functions.length - 1] = f2;
            return (PointFree<Function<A, C>>)new Comp(functions);
        }
        if (f2 instanceof final Comp comp8) {
            final Comp<A, B> comp4 = comp8;
            final PointFree<? extends Function<?, ?>>[] functions = new PointFree[1 + comp4.functions.length];
            functions[0] = f1;
            System.arraycopy(comp4.functions, 0, functions, 1, comp4.functions.length);
            return (PointFree<Function<A, C>>)new Comp(functions);
        }
        return (PointFree<Function<A, C>>)new Comp((PointFree<? extends Function<?, ?>>[])new PointFree[] { f1, f2 });
    }
    
    public static <A, B> PointFree<Function<A, B>> fun(final String name, final Function<DynamicOps<?>, Function<A, B>> fun, final Type<A> input, final Type<B> output) {
        return (PointFree<Function<A, B>>)new FunctionWrapper(name, (Function<DynamicOps<?>, Function<Object, Object>>)fun, (Type<Object>)input, (Type<Object>)output);
    }
    
    public static <A, B> PointFree<B> app(final PointFree<Function<A, B>> fun, final PointFree<A> arg) {
        return (PointFree<B>)new Apply((PointFree<Function<Object, Object>>)fun, (PointFree<Object>)arg);
    }
    
    public static <S, T, A, B> PointFree<Function<Function<A, B>, Function<S, T>>> profunctorTransformer(final TypedOptic<S, T, A, B> lens) {
        return (PointFree<Function<Function<A, B>, Function<S, T>>>)new ProfunctorTransformer((TypedOptic<Object, Object, Object, Object>)lens);
    }
    
    public static <A> Bang<A> bang(final Type<A> type) {
        return new Bang<A>(type);
    }
    
    public static <A> PointFree<Function<A, A>> in(final RecursivePoint.RecursivePointType<A> type) {
        return (PointFree<Function<A, A>>)new In((RecursivePoint.RecursivePointType<Object>)type);
    }
    
    public static <A> PointFree<Function<A, A>> out(final RecursivePoint.RecursivePointType<A> type) {
        return (PointFree<Function<A, A>>)new Out((RecursivePoint.RecursivePointType<Object>)type);
    }
    
    public static <A, B> PointFree<Function<A, B>> fold(final RecursivePoint.RecursivePointType<A> aType, final RecursivePoint.RecursivePointType<B> bType, final Algebra algebra, final int index) {
        return (PointFree<Function<A, B>>)new Fold((RecursivePoint.RecursivePointType<Object>)aType, (RecursivePoint.RecursivePointType<Object>)bType, algebra, index);
    }
    
    public static <A> PointFree<Function<A, A>> id(final Type<A> type) {
        return (PointFree<Function<A, A>>)new Id((Type<Function<Object, Object>>)DSL.func((Type<A>)type, (Type<A>)type));
    }
    
    public static boolean isId(final PointFree<?> function) {
        return function instanceof Id;
    }
}
