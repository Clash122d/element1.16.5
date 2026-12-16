// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import java.util.function.Supplier;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.Objects;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.kinds.K1;
import blib.com.mojang.datafixers.FunctionType;
import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.optics.profunctors.TraversalP;
import blib.com.mojang.datafixers.optics.profunctors.GetterP;
import blib.com.mojang.datafixers.optics.profunctors.AffineP;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.optics.profunctors.Cocartesian;
import blib.com.mojang.datafixers.optics.profunctors.Cartesian;
import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.App2;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.optics.profunctors.Profunctor;

public abstract class Optics
{
    public static <S, T, A, B> Adapter<S, T, A, B> toAdapter(final Optic<? super Profunctor.Mu, S, T, A, B> optic) {
        final Function<App2<Adapter.Mu<A, B>, A, B>, App2<Adapter.Mu<A, B>, S, T>> eval = optic.eval(new Adapter.Instance<A, B>());
        return Adapter.unbox(eval.apply((App2<Adapter.Mu<A, B>, A, B>)adapter(Function.identity(), Function.identity())));
    }
    
    public static <S, T, A, B> Lens<S, T, A, B> toLens(final Optic<? super Cartesian.Mu, S, T, A, B> optic) {
        final Function<App2<Lens.Mu<A, B>, A, B>, App2<Lens.Mu<A, B>, S, T>> eval = optic.eval(new Lens.Instance<A, B>());
        return Lens.unbox(eval.apply((App2<Lens.Mu<A, B>, A, B>)lens(Function.identity(), (b, a) -> b)));
    }
    
    public static <S, T, A, B> Prism<S, T, A, B> toPrism(final Optic<? super Cocartesian.Mu, S, T, A, B> optic) {
        final Function<App2<Prism.Mu<A, B>, A, B>, App2<Prism.Mu<A, B>, S, T>> eval = optic.eval(new Prism.Instance<A, B>());
        return Prism.unbox(eval.apply((App2<Prism.Mu<A, B>, A, B>)prism(Either::right, Function.identity())));
    }
    
    public static <S, T, A, B> Affine<S, T, A, B> toAffine(final Optic<? super AffineP.Mu, S, T, A, B> optic) {
        final Function<App2<Affine.Mu<A, B>, A, B>, App2<Affine.Mu<A, B>, S, T>> eval = optic.eval(new Affine.Instance<A, B>());
        return Affine.unbox(eval.apply((App2<Affine.Mu<A, B>, A, B>)affine(Either::right, (b, a) -> b)));
    }
    
    public static <S, T, A, B> Getter<S, T, A, B> toGetter(final Optic<? super GetterP.Mu, S, T, A, B> optic) {
        final Function<App2<Getter.Mu<A, B>, A, B>, App2<Getter.Mu<A, B>, S, T>> eval = optic.eval(new Getter.Instance<A, B>());
        return Getter.unbox(eval.apply((App2<Getter.Mu<A, B>, A, B>)getter(Function.identity())));
    }
    
    public static <S, T, A, B> Traversal<S, T, A, B> toTraversal(final Optic<? super TraversalP.Mu, S, T, A, B> optic) {
        final Function<App2<Traversal.Mu<A, B>, A, B>, App2<Traversal.Mu<A, B>, S, T>> eval = optic.eval(new Traversal.Instance<A, B>());
        return Traversal.unbox(eval.apply(new Traversal<A, B, A, B>() {
            @Override
            public <F extends K1> FunctionType<A, App<F, B>> wander(final Applicative<F, ?> applicative, final FunctionType<A, App<F, B>> input) {
                return input;
            }
        }));
    }
    
    static <S, T, A, B, F> Lens<S, T, Pair<F, A>, B> merge(final Lens<S, ?, F, ?> getter, final Lens<S, T, A, B> lens) {
        final Function<Object, Pair<Object, Object>> view = s -> Pair.of(getter.view(s), lens.view(s));
        Objects.requireNonNull(lens);
        return lens((Function<S, Pair<F, A>>)view, lens::update);
    }
    
    public static <S, T> Adapter<S, T, S, T> id() {
        return (Adapter<S, T, S, T>)IdAdapter.INSTANCE;
    }
    
    public static boolean isId(final Optic<?, ?, ?, ?, ?> optic) {
        return optic == IdAdapter.INSTANCE;
    }
    
    public static <S, T, A, B> Adapter<S, T, A, B> adapter(final Function<S, A> from, final Function<B, T> to) {
        return new Adapter<S, T, A, B>() {
            @Override
            public A from(final S s) {
                return from.apply(s);
            }
            
            @Override
            public T to(final B b) {
                return to.apply(b);
            }
        };
    }
    
    public static <S, T, A, B> Lens<S, T, A, B> lens(final Function<S, A> view, final BiFunction<B, S, T> update) {
        return new Lens<S, T, A, B>() {
            @Override
            public A view(final S s) {
                return view.apply(s);
            }
            
            @Override
            public T update(final B b, final S s) {
                return update.apply(b, s);
            }
        };
    }
    
    public static <S, T, A, B> Prism<S, T, A, B> prism(final Function<S, Either<T, A>> match, final Function<B, T> build) {
        return new Prism<S, T, A, B>() {
            @Override
            public Either<T, A> match(final S s) {
                return match.apply(s);
            }
            
            @Override
            public T build(final B b) {
                return build.apply(b);
            }
        };
    }
    
    public static <S, T, A, B> Affine<S, T, A, B> affine(final Function<S, Either<T, A>> preview, final BiFunction<B, S, T> build) {
        return new Affine<S, T, A, B>() {
            @Override
            public Either<T, A> preview(final S s) {
                return preview.apply(s);
            }
            
            @Override
            public T set(final B b, final S s) {
                return build.apply(b, s);
            }
        };
    }
    
    public static <S, T, A, B> Getter<S, T, A, B> getter(final Function<S, A> get) {
        Objects.requireNonNull(get);
        return get::apply;
    }
    
    public static <R, A, B> Forget<R, A, B> forget(final Function<A, R> function) {
        Objects.requireNonNull(function);
        return function::apply;
    }
    
    public static <R, A, B> ForgetOpt<R, A, B> forgetOpt(final Function<A, Optional<R>> function) {
        Objects.requireNonNull(function);
        return function::apply;
    }
    
    public static <R, A, B> ForgetE<R, A, B> forgetE(final Function<A, Either<B, R>> function) {
        Objects.requireNonNull(function);
        return function::apply;
    }
    
    public static <R, A, B> ReForget<R, A, B> reForget(final Function<R, B> function) {
        Objects.requireNonNull(function);
        return function::apply;
    }
    
    public static <S, T, A, B> Grate<S, T, A, B> grate(final FunctionType<FunctionType<FunctionType<S, A>, B>, T> grate) {
        Objects.requireNonNull(grate);
        return grate::apply;
    }
    
    public static <R, A, B> ReForgetEP<R, A, B> reForgetEP(final String name, final Function<Either<A, Pair<A, R>>, B> function) {
        return new ReForgetEP<R, A, B>() {
            @Override
            public B run(final Either<A, Pair<A, R>> e) {
                return function.apply(e);
            }
            
            @Override
            public String toString() {
                return "ReForgetEP_" + name;
            }
        };
    }
    
    public static <R, A, B> ReForgetE<R, A, B> reForgetE(final String name, final Function<Either<A, R>, B> function) {
        return new ReForgetE<R, A, B>() {
            @Override
            public B run(final Either<A, R> t) {
                return function.apply(t);
            }
            
            @Override
            public String toString() {
                return "ReForgetE_" + name;
            }
        };
    }
    
    public static <R, A, B> ReForgetP<R, A, B> reForgetP(final String name, final BiFunction<A, R, B> function) {
        return new ReForgetP<R, A, B>() {
            @Override
            public B run(final A a, final R r) {
                return function.apply(a, r);
            }
            
            @Override
            public String toString() {
                return "ReForgetP_" + name;
            }
        };
    }
    
    public static <R, A, B> ReForgetC<R, A, B> reForgetC(final String name, final Either<Function<R, B>, BiFunction<A, R, B>> either) {
        return new ReForgetC<R, A, B>() {
            @Override
            public Either<Function<R, B>, BiFunction<A, R, B>> impl() {
                return either;
            }
            
            @Override
            public String toString() {
                return "ReForgetC_" + name;
            }
        };
    }
    
    public static <I, J, X> PStore<I, J, X> pStore(final Function<J, X> peek, final Supplier<I> pos) {
        return new PStore<I, J, X>() {
            @Override
            public X peek(final J j) {
                return peek.apply(j);
            }
            
            @Override
            public I pos() {
                return pos.get();
            }
        };
    }
    
    public static <A, B> Function<A, B> getFunc(final App2<FunctionType.Mu, A, B> box) {
        return FunctionType.unbox(box);
    }
    
    public static <F, G, F2> Proj1<F, G, F2> proj1() {
        return (Proj1<F, G, F2>)Proj1.INSTANCE;
    }
    
    public static boolean isProj1(final Optic<?, ?, ?, ?, ?> optic) {
        return optic == Proj1.INSTANCE;
    }
    
    public static <F, G, G2> Proj2<F, G, G2> proj2() {
        return (Proj2<F, G, G2>)Proj2.INSTANCE;
    }
    
    public static boolean isProj2(final Optic<?, ?, ?, ?, ?> optic) {
        return optic == Proj2.INSTANCE;
    }
    
    public static <F, G, F2> Inj1<F, G, F2> inj1() {
        return (Inj1<F, G, F2>)Inj1.INSTANCE;
    }
    
    public static boolean isInj1(final Optic<?, ?, ?, ?, ?> optic) {
        return optic == Inj1.INSTANCE;
    }
    
    public static <F, G, G2> Inj2<F, G, G2> inj2() {
        return (Inj2<F, G, G2>)Inj2.INSTANCE;
    }
    
    public static boolean isInj2(final Optic<?, ?, ?, ?, ?> optic) {
        return optic == Inj2.INSTANCE;
    }
    
    public static <F, G, F2, G2, A, B> Lens<Either<F, G>, Either<F2, G2>, A, B> eitherLens(final Lens<F, F2, A, B> fLens, final Lens<G, G2, A, B> gLens) {
        return (Lens<Either<F, G>, Either<F2, G2>, A, B>)lens(either -> {
            Objects.requireNonNull(fLens);
            fLens::view;
            Objects.requireNonNull(gLens);
            final Function function;
            return either.map(function, gLens::view);
        }, (b, either) -> either.mapBoth(f -> fLens.update(b, f), g -> gLens.update(b, g)));
    }
    
    public static <F, G, F2, G2, A, B> Affine<Either<F, G>, Either<F2, G2>, A, B> eitherAffine(final Affine<F, F2, A, B> fAffine, final Affine<G, G2, A, B> gAffine) {
        return affine(either -> either.map(f -> fAffine.preview(f).mapLeft((Function<? super Object, ?>)Either::left), g -> gAffine.preview(g).mapLeft((Function<? super Object, ?>)Either::right)), (b, either) -> either.mapBoth(f -> fAffine.set(b, f), g -> gAffine.set(b, g)));
    }
    
    public static <F, G, F2, G2, A, B> Traversal<Either<F, G>, Either<F2, G2>, A, B> eitherTraversal(final Traversal<F, F2, A, B> fOptic, final Traversal<G, G2, A, B> gOptic) {
        return new Traversal<Either<F, G>, Either<F2, G2>, A, B>() {
            @Override
            public <FT extends K1> FunctionType<Either<F, G>, App<FT, Either<F2, G2>>> wander(final Applicative<FT, ?> applicative, final FunctionType<A, App<FT, B>> input) {
                return (FunctionType<Either<F, G>, App<FT, Either<F2, G2>>>)(e -> {
                    final Object val$fOptic = fOptic;
                    final Object val$gOptic = gOptic;
                    return (App<?, ?>)e.map(l -> applicative.ap(Either::left, (App<K1, Object>)fOptic.wander(applicative, input).apply(l)), r -> applicative.ap(Either::right, (App<K1, Object>)gOptic.wander(applicative, input).apply(r)));
                });
            }
        };
    }
    
    public static <A, B> ListTraversal<A, B> listTraversal() {
        return (ListTraversal<A, B>)ListTraversal.INSTANCE;
    }
}
