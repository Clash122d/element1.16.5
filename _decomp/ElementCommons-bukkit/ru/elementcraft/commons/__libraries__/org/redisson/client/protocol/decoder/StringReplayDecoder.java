// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.io.IOException;
import io.netty.util.CharsetUtil;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;

public class StringReplayDecoder implements Decoder<String>
{
    @Override
    public String decode(final ByteBuf buf, final State state) {
        final String status = buf.readBytes(buf.bytesBefore((byte)13)).toString(CharsetUtil.UTF_8);
        buf.skipBytes(2);
        return status;
    }
}
