// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import java.util.function.Function;
import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RScriptReactive
{
    Mono<Void> scriptFlush();
    
     <R> Mono<R> evalSha(final RScript.Mode p0, final String p1, final RScript.ReturnType p2, final List<Object> p3, final Object... p4);
    
     <R> Mono<R> evalSha(final String p0, final RScript.Mode p1, final String p2, final RScript.ReturnType p3, final List<Object> p4, final Object... p5);
    
     <R> Mono<R> evalSha(final RScript.Mode p0, final String p1, final RScript.ReturnType p2);
    
     <R> Mono<R> evalSha(final RScript.Mode p0, final String p1, final RScript.ReturnType p2, final Function<Collection<R>, R> p3, final Object... p4);
    
     <R> Mono<R> eval(final RScript.Mode p0, final String p1, final RScript.ReturnType p2, final List<Object> p3, final Object... p4);
    
     <R> Mono<R> eval(final RScript.Mode p0, final String p1, final RScript.ReturnType p2);
    
     <R> Mono<R> eval(final String p0, final RScript.Mode p1, final String p2, final RScript.ReturnType p3, final List<Object> p4, final Object... p5);
    
     <R> Mono<R> eval(final RScript.Mode p0, final String p1, final RScript.ReturnType p2, final Function<Collection<R>, R> p3, final Object... p4);
    
    Mono<String> scriptLoad(final String p0);
    
    Mono<List<Boolean>> scriptExists(final String... p0);
    
    Mono<Void> scriptKill();
}
