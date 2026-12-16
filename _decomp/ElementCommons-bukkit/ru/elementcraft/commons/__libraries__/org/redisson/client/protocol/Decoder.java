// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;

public interface Decoder<R>
{
    R decode(final ByteBuf p0, final State p1) throws IOException;
}
