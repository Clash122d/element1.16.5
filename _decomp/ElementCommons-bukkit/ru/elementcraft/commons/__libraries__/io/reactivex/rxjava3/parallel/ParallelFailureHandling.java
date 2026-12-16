// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;

public enum ParallelFailureHandling implements BiFunction<Long, Throwable, ParallelFailureHandling>
{
    STOP, 
    ERROR, 
    SKIP, 
    RETRY;
    
    @Override
    public ParallelFailureHandling apply(final Long t1, final Throwable t2) {
        return this;
    }
}
