// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Processor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public abstract class FlowableProcessor<T> extends Flowable<T> implements Processor<T, T>, FlowableSubscriber<T>
{
    @CheckReturnValue
    public abstract boolean hasSubscribers();
    
    @CheckReturnValue
    public abstract boolean hasThrowable();
    
    @CheckReturnValue
    public abstract boolean hasComplete();
    
    @CheckReturnValue
    @Nullable
    public abstract Throwable getThrowable();
    
    @CheckReturnValue
    @NonNull
    public final FlowableProcessor<T> toSerialized() {
        if (this instanceof SerializedProcessor) {
            return this;
        }
        return new SerializedProcessor<T>(this);
    }
}
