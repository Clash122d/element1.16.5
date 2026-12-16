// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import java.util.concurrent.CompletableFuture;

public class SubscribeListener extends BaseRedisPubSubListener
{
    private final CompletableFuture<Void> promise;
    private final ChannelName name;
    private final PubSubType type;
    
    public SubscribeListener(final ChannelName name, final PubSubType type) {
        this.promise = new CompletableFuture<Void>();
        this.name = name;
        this.type = type;
    }
    
    @Override
    public void onStatus(final PubSubType type, final CharSequence channel) {
        if (this.name.equals(channel) && this.type.equals(type)) {
            this.promise.complete(null);
        }
    }
    
    public CompletableFuture<Void> getSuccessFuture() {
        return this.promise;
    }
}
