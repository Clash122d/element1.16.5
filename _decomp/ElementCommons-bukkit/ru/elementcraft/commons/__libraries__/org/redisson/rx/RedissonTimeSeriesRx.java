// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonTimeSeries;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonRxClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTimeSeries;

public class RedissonTimeSeriesRx<V, L>
{
    private final RTimeSeries<V, L> instance;
    private final RedissonRxClient redisson;
    
    public RedissonTimeSeriesRx(final RTimeSeries<V, L> instance, final RedissonRxClient redisson) {
        this.instance = instance;
        this.redisson = redisson;
    }
    
    public Publisher<V> iterator() {
        return new SetRxIterator<V>() {
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return ((RedissonTimeSeries)RedissonTimeSeriesRx.this.instance).scanIteratorAsync(((RedissonObject)RedissonTimeSeriesRx.this.instance).getRawName(), client, nextIterPos, 10);
            }
        }.create();
    }
}
