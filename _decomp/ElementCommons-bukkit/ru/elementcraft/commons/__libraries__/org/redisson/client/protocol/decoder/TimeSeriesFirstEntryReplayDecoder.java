// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.api.TimeSeriesEntry;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class TimeSeriesFirstEntryReplayDecoder implements MultiDecoder<Object>
{
    private final TimeSeriesEntryReplayDecoder decoder;
    
    public TimeSeriesFirstEntryReplayDecoder() {
        this.decoder = new TimeSeriesEntryReplayDecoder();
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return this.decoder.getDecoder(codec, paramNum, state, size);
    }
    
    @Override
    public Object decode(final List<Object> parts, final State state) {
        final List<TimeSeriesEntry<Object, Object>> list = this.decoder.decode(parts, state);
        if (!list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }
}
