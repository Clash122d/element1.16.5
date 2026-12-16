// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.PatternMessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubListener;

public class PubSubPatternMessageListener<V> implements RedisPubSubListener<V>
{
    private final PatternMessageListener<V> listener;
    private final String name;
    private final Class<V> type;
    
    public String getName() {
        return this.name;
    }
    
    public PubSubPatternMessageListener(final Class<V> type, final PatternMessageListener<V> listener, final String name) {
        this.listener = listener;
        this.name = name;
        this.type = type;
    }
    
    public PatternMessageListener<V> getListener() {
        return this.listener;
    }
    
    @Override
    public void onMessage(final CharSequence channel, final V message) {
    }
    
    @Override
    public void onPatternMessage(final CharSequence pattern, final CharSequence channel, final V message) {
        if (this.name.equals(pattern.toString()) && this.type.isInstance(message)) {
            this.listener.onMessage(pattern, channel, message);
        }
    }
    
    @Override
    public void onStatus(final PubSubType type, final CharSequence channel) {
    }
}
