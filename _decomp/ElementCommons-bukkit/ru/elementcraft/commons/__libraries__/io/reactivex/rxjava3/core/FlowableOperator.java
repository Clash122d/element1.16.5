// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;

@FunctionalInterface
public interface FlowableOperator<Downstream, Upstream>
{
    @NonNull
    Subscriber<? super Upstream> apply(@NonNull final Subscriber<? super Downstream> subscriber) throws Throwable;
}
