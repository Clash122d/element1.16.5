// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public enum MaybeToPublisher implements Function<MaybeSource<Object>, Publisher<Object>>
{
    INSTANCE;
    
    public static <T> Function<MaybeSource<T>, Publisher<T>> instance() {
        return (Function<MaybeSource<T>, Publisher<T>>)MaybeToPublisher.INSTANCE;
    }
    
    @Override
    public Publisher<Object> apply(final MaybeSource<Object> t) {
        return new MaybeToFlowable<Object>(t);
    }
}
