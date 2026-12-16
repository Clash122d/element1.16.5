// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.pubsub;

import ru.elementcraft.commons.__libraries__.org.redisson.client.BaseRedisPubSubListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.AsyncSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.org.redisson.PubSubEntry;

abstract class PublishSubscribe<E extends PubSubEntry<E>>
{
    private final ConcurrentMap<String, E> entries;
    private final PublishSubscribeService service;
    
    PublishSubscribe(final PublishSubscribeService service) {
        this.entries = new ConcurrentHashMap<String, E>();
        this.service = service;
    }
    
    public void unsubscribe(final E entry, final String entryName, final String channelName) {
        final ChannelName cn = new ChannelName(channelName);
        final AsyncSemaphore semaphore = this.service.getSemaphore(cn);
        semaphore.acquire().thenAccept(c -> {
            if (entry.release() == 0) {
                this.entries.remove(entryName);
                this.service.unsubscribeLocked(cn).whenComplete((r, e) -> semaphore.release());
            }
            else {
                semaphore.release();
            }
        });
    }
    
    public void timeout(final CompletableFuture<?> promise) {
        this.service.timeout(promise);
    }
    
    public void timeout(final CompletableFuture<?> promise, final long timeout) {
        this.service.timeout(promise, timeout);
    }
    
    public CompletableFuture<E> subscribe(final String entryName, final String channelName) {
        final AsyncSemaphore semaphore = this.service.getSemaphore(new ChannelName(channelName));
        final CompletableFuture<E> newPromise = new CompletableFuture<E>();
        semaphore.acquire().thenAccept(c -> {
            if (newPromise.isDone()) {
                semaphore.release();
                return;
            }
            else {
                final E entry = this.entries.get(entryName);
                if (entry != null) {
                    entry.acquire();
                    semaphore.release();
                    entry.getPromise().whenComplete((r, e) -> {
                        if (e != null) {
                            newPromise.completeExceptionally(e);
                        }
                        else {
                            newPromise.complete(r);
                        }
                    });
                    return;
                }
                else {
                    final E value = this.createEntry(newPromise);
                    value.acquire();
                    final E oldValue = this.entries.putIfAbsent(entryName, value);
                    if (oldValue != null) {
                        oldValue.acquire();
                        semaphore.release();
                        oldValue.getPromise().whenComplete((r, e) -> {
                            if (e != null) {
                                newPromise.completeExceptionally(e);
                            }
                            else {
                                newPromise.complete(r);
                            }
                        });
                        return;
                    }
                    else {
                        final RedisPubSubListener<Object> listener = this.createListener(channelName, value);
                        final CompletableFuture<PubSubConnectionEntry> s = this.service.subscribeNoTimeout(LongCodec.INSTANCE, channelName, semaphore, listener);
                        newPromise.whenComplete((r, e) -> {
                            if (e != null) {
                                s.completeExceptionally(e);
                            }
                            return;
                        });
                        s.whenComplete((r, e) -> {
                            if (e != null) {
                                this.entries.remove(entryName);
                                value.getPromise().completeExceptionally(e);
                            }
                            else if (!value.getPromise().complete(value) && value.getPromise().isCompletedExceptionally()) {
                                this.entries.remove(entryName);
                            }
                        });
                        return;
                    }
                }
            }
        });
        return newPromise;
    }
    
    protected abstract E createEntry(final CompletableFuture<E> p0);
    
    protected abstract void onMessage(final E p0, final Long p1);
    
    private RedisPubSubListener<Object> createListener(final String channelName, final E value) {
        final RedisPubSubListener<Object> listener = new BaseRedisPubSubListener() {
            @Override
            public void onMessage(final CharSequence channel, final Object message) {
                if (!channelName.equals(channel.toString())) {
                    return;
                }
                PublishSubscribe.this.onMessage(value, (Long)message);
            }
        };
        return listener;
    }
}
