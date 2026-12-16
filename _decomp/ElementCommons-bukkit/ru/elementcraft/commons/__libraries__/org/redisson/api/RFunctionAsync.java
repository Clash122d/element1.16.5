// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;

public interface RFunctionAsync
{
    RFuture<Void> deleteAsync(final String p0);
    
    RFuture<byte[]> dumpAsync();
    
    RFuture<Void> flushAsync();
    
    RFuture<Void> killAsync();
    
    RFuture<List<FunctionLibrary>> listAsync();
    
    RFuture<List<FunctionLibrary>> listAsync(final String p0);
    
    RFuture<Void> loadAsync(final String p0, final String p1);
    
    RFuture<Void> loadAndReplaceAsync(final String p0, final String p1);
    
    RFuture<Void> restoreAsync(final byte[] p0);
    
    RFuture<Void> restoreAndReplaceAsync(final byte[] p0);
    
    RFuture<Void> restoreAfterFlushAsync(final byte[] p0);
    
    RFuture<FunctionStats> statsAsync();
    
     <R> RFuture<R> callAsync(final String p0, final FunctionMode p1, final String p2, final FunctionResult p3, final List<Object> p4, final Object... p5);
    
     <R> RFuture<R> callAsync(final FunctionMode p0, final String p1, final FunctionResult p2, final List<Object> p3, final Object... p4);
    
     <R> RFuture<R> callAsync(final FunctionMode p0, final String p1, final FunctionResult p2);
}
