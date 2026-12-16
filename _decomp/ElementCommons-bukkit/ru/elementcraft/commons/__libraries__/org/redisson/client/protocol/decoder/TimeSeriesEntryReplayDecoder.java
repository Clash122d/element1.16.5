// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.TimeSeriesEntry;
import java.util.List;

public class TimeSeriesEntryReplayDecoder implements MultiDecoder<List<TimeSeriesEntry<Object, Object>>>
{
    private boolean reverse;
    
    public TimeSeriesEntryReplayDecoder() {
        this(false);
    }
    
    public TimeSeriesEntryReplayDecoder(final boolean reverse) {
        this.reverse = reverse;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (paramNum % 4 == 2 || paramNum % 4 == 3) {
            return LongCodec.INSTANCE.getValueDecoder();
        }
        return super.getDecoder(codec, paramNum, state, size);
    }
    
    @Override
    public List<TimeSeriesEntry<Object, Object>> decode(final List<Object> parts, final State state) {
        final List<TimeSeriesEntry<Object, Object>> result = new ArrayList<TimeSeriesEntry<Object, Object>>();
        for (int i = 0; i < parts.size(); i += 4) {
            final Long n = parts.get(i + 2);
            Object label = null;
            if (n == 3L) {
                label = parts.get(i + 1);
            }
            result.add(new TimeSeriesEntry<Object, Object>(parts.get(i + 3), parts.get(i), label));
        }
        if (this.reverse) {
            Collections.reverse(result);
        }
        return result;
    }
}
