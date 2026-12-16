// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.optics;

import java.util.Objects;
import java.util.function.Function;
import blib.com.mojang.datafixers.kinds.Functor;
import blib.com.mojang.datafixers.kinds.K1;
import blib.com.mojang.datafixers.kinds.App;

interface PStore<I, J, X> extends App<Mu<I, J>, X>
{
    default <I, J, X> PStore<I, J, X> unbox(final App<Mu<I, J>, X> box) {
        return (PStore)box;
    }
    
    X peek(final J p0);
    
    I pos();
    
    public static final class Mu<I, J> implements K1
    {
    }
    
    public static final class Instance<I, J> implements Functor<PStore.Mu<I, J>, Mu<I, J>>
    {
        @Override
        public <T, R> App<PStore.Mu<I, J>, R> map(final Function<? super T, ? extends R> func, final App<PStore.Mu<I, J>, T> ts) {
            final PStore<I, J, T> unbox;
            final PStore<I, J, T> input = unbox = PStore.unbox(ts);
            Objects.requireNonNull(unbox);
            final Function<Object, ? extends R> compose = func.compose((Function<? super Object, ? extends T>)unbox::peek);
            Objects.requireNonNull(compose);
            final Function<Object, Object> peek = compose::apply;
            final PStore<I, J, T> obj = input;
            Objects.requireNonNull(obj);
            return (App<PStore.Mu<I, J>, R>)Optics.pStore(peek, obj::pos);
        }
        
        public static final class Mu<I, J> implements Functor.Mu
        {
        }
    }
}
