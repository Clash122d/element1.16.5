// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StatusListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubListener;

public class PubSubStatusListener implements RedisPubSubListener<Object>
{
    private final StatusListener listener;
    private final String name;
    
    public PubSubStatusListener(final StatusListener listener, final String name) {
        this.listener = listener;
        this.name = name;
    }
    
    @Override
    public void onMessage(final CharSequence channel, final Object message) {
    }
    
    @Override
    public void onPatternMessage(final CharSequence pattern, final CharSequence channel, final Object message) {
    }
    
    @Override
    public void onStatus(final PubSubType type, final CharSequence channel) {
        if (channel.toString().equals(this.name)) {
            if (type == PubSubType.SUBSCRIBE || type == PubSubType.SSUBSCRIBE || type == PubSubType.PSUBSCRIBE) {
                this.listener.onSubscribe(channel.toString());
            }
            else if (type == PubSubType.UNSUBSCRIBE || type == PubSubType.SUNSUBSCRIBE || type == PubSubType.PUNSUBSCRIBE) {
                this.listener.onUnsubscribe(channel.toString());
            }
        }
    }
    
    public String getName() {
        return this.name;
    }
    
    public StatusListener getListener() {
        return this.listener;
    }
}
