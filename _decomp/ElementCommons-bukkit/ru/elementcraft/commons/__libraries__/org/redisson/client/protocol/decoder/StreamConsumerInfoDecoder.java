// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamConsumer;

public class StreamConsumerInfoDecoder implements MultiDecoder<StreamConsumer>
{
    @Override
    public StreamConsumer decode(final List<Object> parts, final State state) {
        if (parts.size() > 6) {
            return new StreamConsumer(parts.get(1), parts.get(3).intValue(), parts.get(5), parts.get(7));
        }
        return new StreamConsumer(parts.get(1), parts.get(3).intValue(), parts.get(5), -1L);
    }
}
