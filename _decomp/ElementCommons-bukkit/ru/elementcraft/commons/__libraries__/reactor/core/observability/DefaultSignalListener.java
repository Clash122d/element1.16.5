// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.observability;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.SignalType;

public abstract class DefaultSignalListener<T> implements SignalListener<T>
{
    int fusionMode;
    
    public DefaultSignalListener() {
        this.fusionMode = 0;
    }
    
    @Override
    public void doFirst() throws Throwable {
    }
    
    @Override
    public void doFinally(final SignalType terminationType) throws Throwable {
    }
    
    @Override
    public void doOnSubscription() throws Throwable {
    }
    
    @Override
    public void doOnFusion(final int negotiatedFusion) throws Throwable {
        this.fusionMode = negotiatedFusion;
    }
    
    protected int getFusionMode() {
        return this.fusionMode;
    }
    
    @Override
    public void doOnRequest(final long requested) throws Throwable {
    }
    
    @Override
    public void doOnCancel() throws Throwable {
    }
    
    @Override
    public void doOnNext(final T value) throws Throwable {
    }
    
    @Override
    public void doOnComplete() throws Throwable {
    }
    
    @Override
    public void doOnError(final Throwable error) throws Throwable {
    }
    
    @Override
    public void doAfterComplete() throws Throwable {
    }
    
    @Override
    public void doAfterError(final Throwable error) throws Throwable {
    }
    
    @Override
    public void doOnMalformedOnNext(final T value) throws Throwable {
    }
    
    @Override
    public void doOnMalformedOnComplete() throws Throwable {
    }
    
    @Override
    public void doOnMalformedOnError(final Throwable error) throws Throwable {
    }
    
    @Override
    public void handleListenerError(final Throwable listenerError) {
    }
}
