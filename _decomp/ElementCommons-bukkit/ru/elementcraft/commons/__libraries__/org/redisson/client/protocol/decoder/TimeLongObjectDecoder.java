// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class TimeLongObjectDecoder implements MultiDecoder<Long>
{
    private final TimeUnit timeUnit;
    
    public TimeLongObjectDecoder() {
        this(null);
    }
    
    public TimeLongObjectDecoder(final TimeUnit timeUnit) {
        this.timeUnit = timeUnit;
    }
    
    @Override
    public Long decode(final List<Object> parts, final State state) {
        final long time = parts.get(0) * 1000L + parts.get(1) / 1000L;
        if (this.timeUnit != null) {
            return this.timeUnit.convert(time, TimeUnit.MILLISECONDS);
        }
        return time;
    }
}
