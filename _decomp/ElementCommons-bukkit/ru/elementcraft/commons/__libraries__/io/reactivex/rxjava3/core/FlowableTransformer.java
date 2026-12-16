// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

@FunctionalInterface
public interface FlowableTransformer<Upstream, Downstream>
{
    @NonNull
    Publisher<Downstream> apply(@NonNull final Flowable<Upstream> upstream);
}
