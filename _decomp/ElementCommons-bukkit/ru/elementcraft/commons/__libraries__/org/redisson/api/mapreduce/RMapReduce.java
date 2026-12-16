// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce;

import java.util.concurrent.TimeUnit;

public interface RMapReduce<KIn, VIn, KOut, VOut> extends RMapReduceExecutor<VIn, KOut, VOut>
{
    RMapReduce<KIn, VIn, KOut, VOut> timeout(final long p0, final TimeUnit p1);
    
    RMapReduce<KIn, VIn, KOut, VOut> mapper(final RMapper<KIn, VIn, KOut, VOut> p0);
    
    RMapReduce<KIn, VIn, KOut, VOut> reducer(final RReducer<KOut, VOut> p0);
}
