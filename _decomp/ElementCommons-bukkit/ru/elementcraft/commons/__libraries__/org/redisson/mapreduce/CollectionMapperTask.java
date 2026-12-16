// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.mapreduce;

import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollector;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Injector;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapper;

public class CollectionMapperTask<VIn, KOut, VOut> extends BaseMapperTask<KOut, VOut>
{
    private static final long serialVersionUID = -2634049426877164580L;
    RCollectionMapper<VIn, KOut, VOut> mapper;
    
    public CollectionMapperTask() {
    }
    
    public CollectionMapperTask(final RCollectionMapper<VIn, KOut, VOut> mapper, final Class<?> objectClass, final Class<?> objectCodecClass) {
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
        for (final String objectName : this.objectNames) {
            Iterable<VIn> collection = null;
            if (RSetCache.class.isAssignableFrom(this.objectClass)) {
                collection = (Iterable<VIn>)this.redisson.getSetCache(objectName, codec);
            }
            else if (RSet.class.isAssignableFrom(this.objectClass)) {
                collection = (Iterable<VIn>)this.redisson.getSet(objectName, codec);
            }
            else if (RSortedSet.class.isAssignableFrom(this.objectClass)) {
                collection = (Iterable<VIn>)this.redisson.getSortedSet(objectName, codec);
            }
            else if (RScoredSortedSet.class.isAssignableFrom(this.objectClass)) {
                collection = (Iterable<VIn>)this.redisson.getScoredSortedSet(objectName, codec);
            }
            else if (RLexSortedSet.class.isAssignableFrom(this.objectClass)) {
                collection = (Iterable<VIn>)this.redisson.getLexSortedSet(objectName);
            }
            else {
                if (!RList.class.isAssignableFrom(this.objectClass)) {
                    throw new IllegalStateException("Unable to work with " + this.objectClass);
                }
                collection = (Iterable<VIn>)this.redisson.getList(objectName, codec);
            }
            final RCollector<KOut, VOut> collector = new Collector<KOut, VOut>(codec, this.redisson, this.collectorMapName, this.workersAmount, this.timeout);
            for (final VIn value : collection) {
                if (Thread.currentThread().isInterrupted()) {
                    return;
                }
                this.mapper.map(value, collector);
            }
        }
    }
}
