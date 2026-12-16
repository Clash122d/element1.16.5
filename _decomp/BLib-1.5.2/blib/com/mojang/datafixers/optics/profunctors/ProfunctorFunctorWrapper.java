// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics.profunctors;

import blib.com.mojang.datafixers.FunctionType;
import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.Functor;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.datafixers.kinds.App2;
import blib.com.mojang.datafixers.kinds.K1;
import blib.com.mojang.datafixers.kinds.K2;

public class ProfunctorFunctorWrapper<P extends K2, F extends K1, G extends K1, A, B> implements App2<Mu<P, F, G>, A, B>
{
    private final App2<P, App<F, A>, App<G, B>> value;
    
    public static <P extends K2, F extends K1, G extends K1, A, B> ProfunctorFunctorWrapper<P, F, G, A, B> unbox(final App2<Mu<P, F, G>, A, B> box) {
        return (ProfunctorFunctorWrapper)box;
    }
    
    public ProfunctorFunctorWrapper(final App2<P, App<F, A>, App<G, B>> value) {
        this.value = value;
    }
    
    public App2<P, App<F, A>, App<G, B>> value() {
        return this.value;
    }
    
    public static final class Mu<P extends K2, F extends K1, G extends K1> implements K2
    {
    }
    
    public static final class Instance<P extends K2, F extends K1, G extends K1> implements Profunctor<ProfunctorFunctorWrapper.Mu<P, F, G>, Mu>, App<Mu, ProfunctorFunctorWrapper.Mu<P, F, G>>
    {
        private final Profunctor<P, ? extends Profunctor.Mu> profunctor;
        private final Functor<F, ?> fFunctor;
        private final Functor<G, ?> gFunctor;
        
        public Instance(final App<? extends Profunctor.Mu, P> proof, final Functor<F, ?> fFunctor, final Functor<G, ?> gFunctor) {
            this.profunctor = Profunctor.unbox(proof);
            this.fFunctor = fFunctor;
            this.gFunctor = gFunctor;
        }
        
        @Override
        public <A, B, C, D> FunctionType<App2<ProfunctorFunctorWrapper.Mu<P, F, G>, A, B>, App2<ProfunctorFunctorWrapper.Mu<P, F, G>, C, D>> dimap(final Function<C, A> g, final Function<B, D> h) {
            return (FunctionType<App2<ProfunctorFunctorWrapper.Mu<P, F, G>, A, B>, App2<ProfunctorFunctorWrapper.Mu<P, F, G>, C, D>>)(input -> {
                final App2<P, App<F, A>, App<G, B>> value = (App2<P, App<F, A>, App<G, B>>)ProfunctorFunctorWrapper.unbox((App2<ProfunctorFunctorWrapper.Mu<P, F, G>, Object, Object>)input).value();
                final App2<P, App<F, Object>, App<G, Object>> newValue = this.profunctor.dimap(value, c -> this.fFunctor.map((Function<? super Object, ?>)g, (App<F, Object>)c), b -> this.gFunctor.map((Function<? super Object, ?>)h, (App<G, Object>)b));
                return new ProfunctorFunctorWrapper((App2<K2, App<K1, Object>, App<K1, Object>>)newValue);
            });
        }
        
        public static final class Mu implements Profunctor.Mu
        {
        }
    }
}
