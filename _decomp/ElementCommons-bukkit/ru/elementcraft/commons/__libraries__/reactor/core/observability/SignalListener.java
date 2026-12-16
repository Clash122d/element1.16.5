// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.observability;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.SignalType;

public interface SignalListener<T>
{
    void doFirst() throws Throwable;
    
    void doFinally(final SignalType p0) throws Throwable;
    
    void doOnSubscription() throws Throwable;
    
    void doOnFusion(final int p0) throws Throwable;
    
    void doOnRequest(final long p0) throws Throwable;
    
    void doOnCancel() throws Throwable;
    
    void doOnNext(final T p0) throws Throwable;
    
    void doOnComplete() throws Throwable;
    
    void doOnError(final Throwable p0) throws Throwable;
    
    void doAfterComplete() throws Throwable;
    
    void doAfterError(final Throwable p0) throws Throwable;
    
    void doOnMalformedOnNext(final T p0) throws Throwable;
    
    void doOnMalformedOnError(final Throwable p0) throws Throwable;
    
    void doOnMalformedOnComplete() throws Throwable;
    
    void handleListenerError(final Throwable p0);
    
    default Context addToContext(final Context originalContext) {
        return originalContext;
    }
}
