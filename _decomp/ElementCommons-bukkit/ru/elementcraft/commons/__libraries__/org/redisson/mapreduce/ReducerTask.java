// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.mapreduce;

import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Injector;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RReducer;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RInject;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import java.io.Serializable;

public class ReducerTask<KOut, VOut> implements Runnable, Serializable
{
    private static final long serialVersionUID = 3556632668150314703L;
    @RInject
    private RedissonClient redisson;
    private String name;
    private String resultMapName;
    private RReducer<KOut, VOut> reducer;
    private Class<?> codecClass;
    private Codec codec;
    private long timeout;
    
    public ReducerTask() {
    }
    
    public ReducerTask(final String name, final RReducer<KOut, VOut> reducer, final Class<?> codecClass, final String resultMapName, final long timeout) {
        this.name = name;
        this.reducer = reducer;
        this.resultMapName = resultMapName;
        this.codecClass = codecClass;
        this.timeout = timeout;
    }
    
    @Override
    public void run() {
        try {
            this.codec = (Codec)this.codecClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Exception e) {
            throw new IllegalArgumentException(e);
        }
        Injector.inject(this.reducer, this.redisson);
        final RMap<KOut, VOut> map = this.redisson.getMap(this.resultMapName);
        final RListMultimap<KOut, VOut> multimap = this.redisson.getListMultimap(this.name, this.codec);
        for (final KOut key : multimap.keySet()) {
            if (Thread.currentThread().isInterrupted()) {
                break;
            }
            final List<VOut> values = multimap.get(key);
            final VOut out = this.reducer.reduce(key, values.iterator());
            map.put(key, out);
        }
        if (this.timeout > 0L) {
            map.expire(Duration.ofMillis(this.timeout));
        }
        multimap.delete();
    }
}
