// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.mapreduce;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollector;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Injector;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RMapper;

public class MapperTask<KIn, VIn, KOut, VOut> extends BaseMapperTask<KOut, VOut>
{
    private static final long serialVersionUID = 2441161019495880394L;
    protected RMapper<KIn, VIn, KOut, VOut> mapper;
    
    public MapperTask() {
    }
    
    public MapperTask(final RMapper<KIn, VIn, KOut, VOut> mapper, final Class<?> objectClass, final Class<?> objectCodecClass) {
        super(objectClass, objectCodecClass);
        this.mapper = mapper;
    }
    
    @Override
    public void run() {
        Codec codec;
        try {
            codec = (Codec)this.objectCodecClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Exception e) {
            throw new IllegalStateException(e);
        }
        Injector.inject(this.mapper, this.redisson);
        final RCollector<KOut, VOut> collector = new Collector<KOut, VOut>(codec, this.redisson, this.collectorMapName, this.workersAmount, this.timeout);
        for (final String objectName : this.objectNames) {
            RMap<KIn, VIn> map = null;
            if (RMapCache.class.isAssignableFrom(this.objectClass)) {
                map = (RMap<KIn, VIn>)this.redisson.getMapCache(objectName, codec);
            }
            else {
                map = this.redisson.getMap(objectName, codec);
            }
            for (final Map.Entry<KIn, VIn> entry : map.entrySet()) {
                if (Thread.currentThread().isInterrupted()) {
                    return;
                }
                this.mapper.map(entry.getKey(), entry.getValue(), collector);
            }
        }
    }
}
