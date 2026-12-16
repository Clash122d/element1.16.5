// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;

public class StreamIdDecoder implements Decoder<Object>
{
    @Override
    public Object decode(final ByteBuf buf, final State state) throws IOException {
        final String id = StringCodec.INSTANCE.getValueDecoder().decode(buf, state);
        final String[] parts = id.toString().split("-");
        if (parts.length == 1) {
            return null;
        }
        return new StreamMessageId(Long.valueOf(parts[0]), Long.valueOf(parts[1]));
    }
}
