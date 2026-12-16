// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;

public class BaseRedisPubSubListener implements RedisPubSubListener<Object>
{
    @Override
    public void onStatus(final PubSubType type, final CharSequence channel) {
    }
    
    @Override
    public void onMessage(final CharSequence channel, final Object message) {
    }
    
    @Override
    public void onPatternMessage(final CharSequence pattern, final CharSequence channel, final Object message) {
    }
}
