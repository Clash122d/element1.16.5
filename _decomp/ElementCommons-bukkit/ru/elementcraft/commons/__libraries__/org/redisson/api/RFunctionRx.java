// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public interface RFunctionRx
{
    Completable delete(final String p0);
    
    Single<byte[]> dump();
    
    Completable flush();
    
    Completable kill();
    
    Single<List<FunctionLibrary>> list();
    
    Single<List<FunctionLibrary>> list(final String p0);
    
    Completable load(final String p0, final String p1);
    
    Completable loadAndReplace(final String p0, final String p1);
    
    Completable restore(final byte[] p0);
    
    Completable restoreAndReplace(final byte[] p0);
    
    Completable restoreAfterFlush(final byte[] p0);
    
    Single<FunctionStats> stats();
    
     <R> Maybe<R> call(final String p0, final FunctionMode p1, final String p2, final FunctionResult p3, final List<Object> p4, final Object... p5);
    
     <R> Maybe<R> call(final FunctionMode p0, final String p1, final FunctionResult p2, final List<Object> p3, final Object... p4);
    
     <R> Maybe<R> call(final FunctionMode p0, final String p1, final FunctionResult p2);
}
