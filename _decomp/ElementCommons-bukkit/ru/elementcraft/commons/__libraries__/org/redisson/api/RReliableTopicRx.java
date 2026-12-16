// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RReliableTopicRx extends RExpirableRx
{
    Single<Long> size();
    
    Single<Long> publish(final Object p0);
    
     <M> Single<String> addListener(final Class<M> p0, final MessageListener<M> p1);
    
    Completable removeListener(final String... p0);
    
    Completable removeAllListeners();
    
    Single<Integer> countSubscribers();
    
     <M> Flowable<M> getMessages(final Class<M> p0);
}
