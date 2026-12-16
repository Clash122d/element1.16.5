// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers;

import com.google.common.reflect.TypeToken;
import blib.com.mojang.datafixers.kinds.Functor;
import blib.com.mojang.datafixers.optics.Procompose;
import java.util.function.Supplier;
import blib.com.mojang.datafixers.util.Either;
import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.kinds.IdF;
import blib.com.mojang.datafixers.optics.Wander;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.datafixers.optics.Optics;
import blib.com.mojang.datafixers.optics.profunctors.Monoidal;
import blib.com.mojang.datafixers.optics.profunctors.Mapping;
import blib.com.mojang.datafixers.optics.profunctors.MonoidProfunctor;
import blib.com.mojang.datafixers.optics.profunctors.TraversalP;
import blib.com.mojang.datafixers.kinds.Representable;
import blib.com.mojang.datafixers.kinds.K1;
import blib.com.mojang.datafixers.kinds.K2;
import javax.annotation.Nonnull;
import java.util.Objects;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.kinds.App2;
import java.util.function.Function;

public interface FunctionType<A, B> extends Function<A, B>, App2<Mu, A, B>, App<ReaderMu<A>, B>
{
    default <A, B> FunctionType<A, B> create(final Function<? super A, ? extends B> function) {
        Objects.requireNonNull(function);
        return function::apply;
    }
    
    default <A, B> Function<A, B> unbox(final App2<Mu, A, B> box) {
        return (FunctionType)box;
    }
    
    default <A, B> Function<A, B> unbox(final App<ReaderMu<A>, B> box) {
        return (FunctionType)box;
    }
    
    @Nonnull
    B apply(@Nonnull final A p0);
    
    public static final class Mu implements K2
    {
    }
    
    public static final class ReaderMu<A> implements K1
    {
    }
    
    public static final class ReaderInstance<R> implements Representable<ReaderMu<R>, R, Mu<R>>
    {
        @Override
        public <T, R2> App<ReaderMu<R>, R2> map(final Function<? super T, ? extends R2> func, final App<ReaderMu<R>, T> ts) {
            return (App<ReaderMu<R>, R2>)FunctionType.create((Function<? super Object, ?>)func.compose(FunctionType.unbox((App<ReaderMu<? super V>, ? extends T>)ts)));
        }
        
        @Override
        public <B> App<ReaderMu<R>, B> to(final App<ReaderMu<R>, B> input) {
            return input;
        }
        
        @Override
        public <B> App<ReaderMu<R>, B> from(final App<ReaderMu<R>, B> input) {
            return input;
        }
        
        public static final class Mu<A> implements Representable.Mu
        {
        }
    }
    
    public enum Instance implements TraversalP<FunctionType.Mu, Mu>, MonoidProfunctor<FunctionType.Mu, Mu>, Mapping<FunctionType.Mu, Mu>, Monoidal<FunctionType.Mu, Mu>, App<Mu, FunctionType.Mu>
    {
        INSTANCE;
        
        @Override
        public <A, B, C, D> FunctionType<App2<FunctionType.Mu, A, B>, App2<FunctionType.Mu, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<FunctionType.Mu, A, B>, App2<FunctionType.Mu, C, D>>)(f -> FunctionType.create((Function<? super Object, ?>)h.compose(Optics.getFunc((App2<FunctionType.Mu, ? super V, ? extends T>)f)).compose(g)));
        }
        
        @Override
        public <A, B, C> App2<FunctionType.Mu, Pair<A, C>, Pair<B, C>> first(final App2<FunctionType.Mu, A, B> input) {
            return (App2<FunctionType.Mu, Pair<A, C>, Pair<B, C>>)FunctionType.create(p -> Pair.of((Object)Optics.getFunc((App2<FunctionType.Mu, Object, F>)input).apply(p.getFirst()), p.getSecond()));
        }
        
        @Override
        public <A, B, C> App2<FunctionType.Mu, Pair<C, A>, Pair<C, B>> second(final App2<FunctionType.Mu, A, B> input) {
            return (App2<FunctionType.Mu, Pair<C, A>, Pair<C, B>>)FunctionType.create(p -> Pair.of(p.getFirst(), (Object)Optics.getFunc((App2<FunctionType.Mu, Object, S>)input).apply(p.getSecond())));
        }
        
        @Override
        public <S, T, A, B> App2<FunctionType.Mu, S, T> wander(final Wander<S, T, A, B> wander, final App2<FunctionType.Mu, A, B> input) {
            return (App2<FunctionType.Mu, S, T>)FunctionType.create(s -> IdF.get((App<IdF.Mu, Object>)wander.wander(IdF.Instance.INSTANCE, a -> IdF.create((Object)Optics.getFunc((App2<FunctionType.Mu, Object, A>)input).apply(a))).apply(s)));
        }
        
        @Override
        public <A, B, C> App2<FunctionType.Mu, Either<A, C>, Either<B, C>> left(final App2<FunctionType.Mu, A, B> input) {
            return (App2<FunctionType.Mu, Either<A, C>, Either<B, C>>)FunctionType.create(either -> either.mapLeft(Optics.getFunc((App2<FunctionType.Mu, ? super L, ? extends T>)input)));
        }
        
        @Override
        public <A, B, C> App2<FunctionType.Mu, Either<C, A>, Either<C, B>> right(final App2<FunctionType.Mu, A, B> input) {
            return (App2<FunctionType.Mu, Either<C, A>, Either<C, B>>)FunctionType.create(either -> either.mapRight(Optics.getFunc((App2<FunctionType.Mu, ? super R, ? extends T>)input)));
        }
        
        @Override
        public <A, B, C, D> App2<FunctionType.Mu, Pair<A, C>, Pair<B, D>> par(final App2<FunctionType.Mu, A, B> first, final Supplier<App2<FunctionType.Mu, C, D>> second) {
            return (App2<FunctionType.Mu, Pair<A, C>, Pair<B, D>>)FunctionType.create(pair -> Pair.of((Object)Optics.getFunc((App2<FunctionType.Mu, Object, F>)first).apply(pair.getFirst()), (Object)Optics.getFunc((App2<FunctionType.Mu, Object, S>)second.get()).apply(pair.getSecond())));
        }
        
        @Override
        public App2<FunctionType.Mu, Void, Void> empty() {
            return (App2<FunctionType.Mu, Void, Void>)FunctionType.create((Function<? super Object, ?>)Function.identity());
        }
        
        @Override
        public <A, B> App2<FunctionType.Mu, A, B> zero(final App2<FunctionType.Mu, A, B> func) {
            return func;
        }
        
        @Override
        public <A, B> App2<FunctionType.Mu, A, B> plus(final App2<Procompose.Mu<FunctionType.Mu, FunctionType.Mu>, A, B> input) {
            final Procompose<FunctionType.Mu, FunctionType.Mu, A, B, ?> cmp = Procompose.unbox(input);
            return this.cap(cmp);
        }
        
        private <A, B, C> App2<FunctionType.Mu, A, B> cap(final Procompose<FunctionType.Mu, FunctionType.Mu, A, B, C> cmp) {
            return (App2<FunctionType.Mu, A, B>)FunctionType.create((Function<? super Object, ?>)Optics.getFunc(cmp.second()).compose(Optics.getFunc((App2<FunctionType.Mu, ? super V, ? extends C>)cmp.first().get())));
        }
        
        @Override
        public <A, B, F extends K1> App2<FunctionType.Mu, App<F, A>, App<F, B>> mapping(final Functor<F, ?> functor, final App2<FunctionType.Mu, A, B> input) {
            return (App2<FunctionType.Mu, App<F, A>, App<F, B>>)FunctionType.create(fa -> functor.map(Optics.getFunc((App2<FunctionType.Mu, ? super T, ? extends R>)input), fa));
        }
        
        public static final class Mu implements TraversalP.Mu, MonoidProfunctor.Mu, Mapping.Mu, Monoidal.Mu
        {
            public static final TypeToken<Mu> TYPE_TOKEN;
            
            static {
                TYPE_TOKEN = new TypeToken<Mu>() {};
            }
        }
    }
}
