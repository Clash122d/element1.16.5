// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StatusListener;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.List;

public interface RTopicRx
{
    List<String> getChannelNames();
    
    Single<Long> publish(final Object p0);
    
    Single<Integer> addListener(final StatusListener p0);
    
     <M> Single<Integer> addListener(final Class<M> p0, final MessageListener<M> p1);
    
    Completable removeListener(final Integer... p0);
    
    Completable removeListener(final MessageListener<?> p0);
    
     <M> Flowable<M> getMessages(final Class<M> p0);
    
    Single<Long> countSubscribers();
    
    Completable removeAllListeners();
}
