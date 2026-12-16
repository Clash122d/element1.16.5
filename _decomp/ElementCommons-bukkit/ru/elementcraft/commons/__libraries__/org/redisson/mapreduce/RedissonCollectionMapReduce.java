// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.mapreduce;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RReducer;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapper;

public class RedissonCollectionMapReduce<VIn, KOut, VOut> extends MapReduceExecutor<RCollectionMapper<VIn, KOut, VOut>, VIn, KOut, VOut> implements RCollectionMapReduce<VIn, KOut, VOut>
{
    public RedissonCollectionMapReduce(final RObject object, final RedissonClient redisson, final CommandAsyncExecutor commandExecutor) {
        super(object, redisson, commandExecutor);
    }
    
    @Override
    public RCollectionMapReduce<VIn, KOut, VOut> timeout(final long timeout, final TimeUnit unit) {
        this.timeout = unit.toMillis(timeout);
        return this;
    }
    
    @Override
    public RCollectionMapReduce<VIn, KOut, VOut> mapper(final RCollectionMapper<VIn, KOut, VOut> mapper) {
        this.check(mapper);
        this.mapper = (M)mapper;
        return this;
    }
    
    @Override
    public RCollectionMapReduce<VIn, KOut, VOut> reducer(final RReducer<KOut, VOut> reducer) {
        this.check(reducer);
        this.reducer = (RReducer<KOut, VOut>)reducer;
        return this;
    }
    
    @Override
    protected Callable<Object> createTask(final String resultMapName, final RCollator<KOut, VOut, Object> collator) {
        final CollectionMapperTask<VIn, KOut, VOut> mapperTask = new CollectionMapperTask<VIn, KOut, VOut>((RCollectionMapper<VIn, KOut, VOut>)this.mapper, this.objectClass, this.objectCodec.getClass());
        return new CoordinatorTask<Object, Object>(mapperTask, this.reducer, this.objectName, resultMapName, this.objectCodec.getClass(), this.objectClass, collator, this.timeout, System.currentTimeMillis());
    }
}
