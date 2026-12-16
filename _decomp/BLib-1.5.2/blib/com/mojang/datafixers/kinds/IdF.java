// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.kinds;

import java.util.function.BiFunction;
import java.util.function.Function;

public final class IdF<A> implements App<Mu, A>
{
    protected final A value;
    
    IdF(final A value) {
        this.value = value;
    }
    
    public A value() {
        return this.value;
    }
    
    public static <A> A get(final App<Mu, A> box) {
        return (A)((IdF)box).value;
    }
    
    public static <A> IdF<A> create(final A a) {
        return new IdF<A>(a);
    }
    
    public static final class Mu implements K1
    {
    }
    
    public enum Instance implements Functor<IdF.Mu, Mu>, Applicative<IdF.Mu, Mu>
    {
        INSTANCE;
        
        @Override
        public <T, R> App<IdF.Mu, R> map(final Function<? super T, ? extends R> func, final App<IdF.Mu, T> ts) {
            final IdF<T> idF = (IdF)ts;
            return new IdF<R>((R)func.apply(idF.value));
        }
        
        @Override
        public <A> App<IdF.Mu, A> point(final A a) {
            return IdF.create(a);
        }
        
        @Override
        public <A, R> Function<App<IdF.Mu, A>, App<IdF.Mu, R>> lift1(final App<IdF.Mu, Function<A, R>> function) {
            return (Function<App<IdF.Mu, A>, App<IdF.Mu, R>>)(a -> IdF.create((Object)IdF.get((App<IdF.Mu, Function<Object, A>>)function).apply(IdF.get((App<IdF.Mu, Object>)a))));
        }
        
        @Override
        public <A, B, R> BiFunction<App<IdF.Mu, A>, App<IdF.Mu, B>, App<IdF.Mu, R>> lift2(final App<IdF.Mu, BiFunction<A, B, R>> function) {
            return (BiFunction<App<IdF.Mu, A>, App<IdF.Mu, B>, App<IdF.Mu, R>>)((a, b) -> IdF.create((Object)IdF.get((App<IdF.Mu, BiFunction<Object, Object, A>>)function).apply(IdF.get((App<IdF.Mu, Object>)a), IdF.get((App<IdF.Mu, Object>)b))));
        }
        
        public static final class Mu implements Functor.Mu, Applicative.Mu
        {
        }
    }
}
