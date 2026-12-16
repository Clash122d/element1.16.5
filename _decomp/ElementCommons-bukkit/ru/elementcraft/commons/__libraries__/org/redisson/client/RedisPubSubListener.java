// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;

public interface RedisPubSubListener<V> extends MessageListener<V>
{
    default void onStatus(final PubSubType type, final CharSequence channel) {
    }
    
    default void onPatternMessage(final CharSequence pattern, final CharSequence channel, final V message) {
    }
}
