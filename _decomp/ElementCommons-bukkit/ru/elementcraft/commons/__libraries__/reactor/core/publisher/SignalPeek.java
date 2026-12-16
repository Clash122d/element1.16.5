// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

interface SignalPeek<T> extends Scannable
{
    @Nullable
    Consumer<? super Subscription> onSubscribeCall();
    
    @Nullable
    Consumer<? super T> onNextCall();
    
    @Nullable
    Consumer<? super Throwable> onErrorCall();
    
    @Nullable
    Runnable onCompleteCall();
    
    @Nullable
    Runnable onAfterTerminateCall();
    
    @Nullable
    LongConsumer onRequestCall();
    
    @Nullable
    Runnable onCancelCall();
    
    @Nullable
    default Consumer<? super T> onAfterNextCall() {
        return null;
    }
    
    @Nullable
    default Consumer<? super Context> onCurrentContextCall() {
        return null;
    }
}
