// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.Collection;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public interface RScriptRx
{
    Completable scriptFlush();
    
     <R> Maybe<R> evalSha(final RScript.Mode p0, final String p1, final RScript.ReturnType p2, final List<Object> p3, final Object... p4);
    
     <R> Maybe<R> evalSha(final String p0, final RScript.Mode p1, final String p2, final RScript.ReturnType p3, final List<Object> p4, final Object... p5);
    
     <R> Maybe<R> evalSha(final RScript.Mode p0, final String p1, final RScript.ReturnType p2);
    
     <R> Maybe<R> evalSha(final RScript.Mode p0, final String p1, final RScript.ReturnType p2, final Function<Collection<R>, R> p3, final Object... p4);
    
     <R> Maybe<R> eval(final RScript.Mode p0, final String p1, final RScript.ReturnType p2, final List<Object> p3, final Object... p4);
    
     <R> Maybe<R> eval(final RScript.Mode p0, final String p1, final RScript.ReturnType p2);
    
     <R> Maybe<R> eval(final String p0, final RScript.Mode p1, final String p2, final RScript.ReturnType p3, final List<Object> p4, final Object... p5);
    
     <R> Maybe<R> eval(final RScript.Mode p0, final String p1, final RScript.ReturnType p2, final Function<Collection<R>, R> p3, final Object... p4);
    
    Single<String> scriptLoad(final String p0);
    
    Single<List<Boolean>> scriptExists(final String... p0);
    
    Completable scriptKill();
}
