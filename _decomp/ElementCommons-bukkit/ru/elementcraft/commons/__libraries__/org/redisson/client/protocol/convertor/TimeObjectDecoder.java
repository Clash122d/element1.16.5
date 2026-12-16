// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Time;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;

public class TimeObjectDecoder implements MultiDecoder<Time>
{
    @Override
    public Time decode(final List<Object> parts, final State state) {
        return new Time(parts.get(0).intValue(), parts.get(1).intValue());
    }
}
