// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.PatternStatusListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubListener;

public class PubSubPatternStatusListener implements RedisPubSubListener<Object>
{
    private final PatternStatusListener listener;
    private final String name;
    
    public String getName() {
        return this.name;
    }
    
    public PubSubPatternStatusListener(final PubSubPatternStatusListener l) {
        this.listener = l.listener;
        this.name = l.name;
    }
    
    public PubSubPatternStatusListener(final PatternStatusListener listener, final String name) {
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
            if (type == PubSubType.PSUBSCRIBE) {
                this.listener.onPSubscribe(channel.toString());
            }
            else if (type == PubSubType.PUNSUBSCRIBE) {
                this.listener.onPUnsubscribe(channel.toString());
            }
        }
    }
}
