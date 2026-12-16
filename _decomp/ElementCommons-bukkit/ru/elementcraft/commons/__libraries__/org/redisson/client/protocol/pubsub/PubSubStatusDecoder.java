// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub;

import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;

public class PubSubStatusDecoder implements MultiDecoder<Object>
{
    @Override
    public PubSubStatusMessage decode(final List<Object> parts, final State state) {
        final PubSubType type = PubSubType.valueOf(parts.get(0).toString().toUpperCase(Locale.ENGLISH));
        final ChannelName name = new ChannelName(parts.get(1));
        return new PubSubStatusMessage(type, name);
    }
}
