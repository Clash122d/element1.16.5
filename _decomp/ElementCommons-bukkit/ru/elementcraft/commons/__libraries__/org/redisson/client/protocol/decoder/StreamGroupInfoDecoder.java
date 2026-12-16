// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.StreamIdConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamGroup;

public class StreamGroupInfoDecoder implements MultiDecoder<StreamGroup>
{
    @Override
    public StreamGroup decode(final List<Object> parts, final State state) {
        if (parts.size() == 8) {
            return new StreamGroup(parts.get(1), parts.get(3).intValue(), parts.get(5).intValue(), StreamIdConvertor.INSTANCE.convert(parts.get(7)));
        }
        return new StreamGroup(parts.get(1), parts.get(3).intValue(), parts.get(5).intValue(), StreamIdConvertor.INSTANCE.convert(parts.get(7)), Optional.ofNullable(parts.get(9)).orElse(0L).intValue(), Optional.ofNullable(parts.get(11)).orElse(0L).intValue());
    }
}
