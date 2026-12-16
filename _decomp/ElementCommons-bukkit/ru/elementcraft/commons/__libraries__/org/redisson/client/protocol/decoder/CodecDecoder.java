// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class CodecDecoder implements MultiDecoder<Object>
{
    @Override
    public Object decode(final List<Object> parts, final State state) {
        return parts;
    }
}
