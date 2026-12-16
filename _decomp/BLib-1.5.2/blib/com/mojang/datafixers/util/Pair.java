// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.util;

import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.kinds.CartesianLike;
import blib.com.mojang.datafixers.kinds.Traversable;
import blib.com.mojang.datafixers.kinds.K1;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.stream.Collector;
import java.util.function.Function;
import java.util.Objects;
import blib.com.mojang.datafixers.kinds.App;

public class Pair<F, S> implements App<Mu<S>, F>
{
    private final F first;
    private final S second;
    
    public static <F, S> Pair<F, S> unbox(final App<Mu<S>, F> box) {
        return (Pair)box;
    }
    
    public Pair(final F first, final S second) {
        this.first = first;
        this.second = second;
    }
    
    public F getFirst() {
        return this.first;
    }
    
    public S getSecond() {
        return this.second;
    }
    
    public Pair<S, F> swap() {
        return of(this.second, this.first);
    }
    
    @Override
    public String toString() {
        return "(" + this.first + ", " + this.second;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        final Pair<?, ?> other = (Pair<?, ?>)obj;
        return Objects.equals(this.first, other.first) && Objects.equals(this.second, other.second);
    }
    
    @Override
    public int hashCode() {
        return com.google.common.base.Objects.hashCode(new Object[] { this.first, this.second });
    }
    
    public <F2> Pair<F2, S> mapFirst(final Function<? super F, ? extends F2> function) {
        return of((F2)function.apply(this.first), this.second);
    }
    
    public <S2> Pair<F, S2> mapSecond(final Function<? super S, ? extends S2> function) {
        return of(this.first, (S2)function.apply(this.second));
    }
    
    public static <F, S> Pair<F, S> of(final F first, final S second) {
        return new Pair<F, S>(first, second);
    }
    
    public static <F, S> Collector<Pair<F, S>, ?, Map<F, S>> toMap() {
        return Collectors.toMap((Function<? super Pair<F, S>, ? extends F>)Pair::getFirst, (Function<? super Pair<F, S>, ? extends S>)Pair::getSecond);
    }
    
    public static final class Mu<S> implements K1
    {
    }
    
    public static final class Instance<S2> implements Traversable<Pair.Mu<S2>, Mu<S2>>, CartesianLike<Pair.Mu<S2>, S2, Mu<S2>>
    {
        @Override
        public <T, R> App<Pair.Mu<S2>, R> map(final Function<? super T, ? extends R> func, final App<Pair.Mu<S2>, T> ts) {
            return (App<Pair.Mu<S2>, R>)Pair.unbox(ts).mapFirst((Function<? super T, ?>)func);
        }
        
        @Override
        public <F extends K1, A, B> App<F, App<Pair.Mu<S2>, B>> traverse(final Applicative<F, ?> applicative, final Function<A, App<F, B>> function, final App<Pair.Mu<S2>, A> input) {
            final Pair<A, S2> pair = Pair.unbox(input);
            return applicative.ap(b -> Pair.of(b, (Object)pair.second), (App<F, Object>)function.apply(pair.first));
        }
        
        @Override
        public <A> App<Pair.Mu<S2>, A> to(final App<Pair.Mu<S2>, A> input) {
            return input;
        }
        
        @Override
        public <A> App<Pair.Mu<S2>, A> from(final App<Pair.Mu<S2>, A> input) {
            return input;
        }
        
        public static final class Mu<S2> implements Traversable.Mu, CartesianLike.Mu
        {
        }
    }
}
