// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce;

import java.util.concurrent.TimeUnit;

public interface RCollectionMapReduce<VIn, KOut, VOut> extends RMapReduceExecutor<VIn, KOut, VOut>
{
    RCollectionMapReduce<VIn, KOut, VOut> timeout(final long p0, final TimeUnit p1);
    
    RCollectionMapReduce<VIn, KOut, VOut> mapper(final RCollectionMapper<VIn, KOut, VOut> p0);
    
    RCollectionMapReduce<VIn, KOut, VOut> reducer(final RReducer<KOut, VOut> p0);
}
