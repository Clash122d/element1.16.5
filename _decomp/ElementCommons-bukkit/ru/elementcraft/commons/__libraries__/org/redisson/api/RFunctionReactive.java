// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RFunctionReactive
{
    Mono<Void> delete(final String p0);
    
    Mono<byte[]> dump();
    
    Mono<Void> flush();
    
    Mono<Void> kill();
    
    Mono<List<FunctionLibrary>> list();
    
    Mono<List<FunctionLibrary>> list(final String p0);
    
    Mono<Void> load(final String p0, final String p1);
    
    Mono<Void> loadAndReplace(final String p0, final String p1);
    
    Mono<Void> restore(final byte[] p0);
    
    Mono<Void> restoreAndReplace(final byte[] p0);
    
    Mono<Void> restoreAfterFlush(final byte[] p0);
    
    Mono<FunctionStats> stats();
    
     <R> Mono<R> call(final String p0, final FunctionMode p1, final String p2, final FunctionResult p3, final List<Object> p4, final Object... p5);
    
     <R> Mono<R> call(final FunctionMode p0, final String p1, final FunctionResult p2, final List<Object> p3, final Object... p4);
    
     <R> Mono<R> call(final FunctionMode p0, final String p1, final FunctionResult p2);
}
