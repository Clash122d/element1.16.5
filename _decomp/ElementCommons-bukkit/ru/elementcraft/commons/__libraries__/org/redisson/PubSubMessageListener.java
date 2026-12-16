// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubListener;

public class PubSubMessageListener<V> implements RedisPubSubListener<Object>
{
    private final MessageListener<V> listener;
    private final String name;
    private final Class<V> type;
    
    public String getName() {
        return this.name;
    }
    
    public PubSubMessageListener(final Class<V> type, final MessageListener<V> listener, final String name) {
        this.type = type;
        this.listener = listener;
        this.name = name;
    }
    
    public MessageListener<V> getListener() {
        return this.listener;
    }
    
    @Override
    public void onMessage(final CharSequence channel, final Object message) {
        if (this.name.equals(channel.toString()) && this.type.isInstance(message)) {
            this.listener.onMessage(channel, (V)message);
        }
    }
    
    @Override
    public void onPatternMessage(final CharSequence pattern, final CharSequence channel, final Object message) {
        if (this.name.equals(pattern.toString()) && this.type.isInstance(message)) {
            this.listener.onMessage(channel, (V)message);
        }
    }
    
    @Override
    public void onStatus(final PubSubType type, final CharSequence channel) {
    }
}
