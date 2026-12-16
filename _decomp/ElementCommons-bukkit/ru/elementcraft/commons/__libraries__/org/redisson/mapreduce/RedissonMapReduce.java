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
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RMapper;

public class RedissonMapReduce<KIn, VIn, KOut, VOut> extends MapReduceExecutor<RMapper<KIn, VIn, KOut, VOut>, VIn, KOut, VOut> implements RMapReduce<KIn, VIn, KOut, VOut>
{
    public RedissonMapReduce(final RObject object, final RedissonClient redisson, final CommandAsyncExecutor commandExecutor) {
        super(object, redisson, commandExecutor);
    }
    
    @Override
    public RMapReduce<KIn, VIn, KOut, VOut> timeout(final long timeout, final TimeUnit unit) {
        this.timeout = unit.toMillis(timeout);
        return this;
    }
    
    @Override
    public RMapReduce<KIn, VIn, KOut, VOut> mapper(final RMapper<KIn, VIn, KOut, VOut> mapper) {
        this.check(mapper);
        this.mapper = (KIn)mapper;
        return this;
    }
    
    @Override
    public RMapReduce<KIn, VIn, KOut, VOut> reducer(final RReducer<KOut, VOut> reducer) {
        this.check(reducer);
        this.reducer = reducer;
        return this;
    }
    
    @Override
    protected Callable<Object> createTask(final String resultMapName, final RCollator<KOut, VOut, Object> collator) {
        final MapperTask<KIn, VIn, KOut, VOut> mapperTask = new MapperTask<KIn, VIn, KOut, VOut>((RMapper<KIn, VIn, KOut, VOut>)this.mapper, this.objectClass, this.objectCodec.getClass());
        return new CoordinatorTask<Object, Object>(mapperTask, this.reducer, this.objectName, resultMapName, this.objectCodec.getClass(), this.objectClass, collator, this.timeout, System.currentTimeMillis());
    }
}
