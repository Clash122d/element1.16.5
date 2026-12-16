// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import java.util.function.Function;
import java.util.List;

public interface RScriptAsync
{
    RFuture<Void> scriptFlushAsync();
    
     <R> RFuture<R> evalShaAsync(final RScript.Mode p0, final String p1, final RScript.ReturnType p2, final List<Object> p3, final Object... p4);
    
     <R> RFuture<R> evalShaAsync(final RScript.Mode p0, final String p1, final RScript.ReturnType p2, final Function<Collection<R>, R> p3, final Object... p4);
    
     <R> RFuture<R> evalShaAsync(final String p0, final RScript.Mode p1, final String p2, final RScript.ReturnType p3, final List<Object> p4, final Object... p5);
    
     <R> RFuture<R> evalShaAsync(final RScript.Mode p0, final String p1, final RScript.ReturnType p2);
    
     <R> RFuture<R> evalAsync(final RScript.Mode p0, final String p1, final RScript.ReturnType p2, final List<Object> p3, final Object... p4);
    
     <R> RFuture<R> evalAsync(final RScript.Mode p0, final String p1, final RScript.ReturnType p2, final Function<Collection<R>, R> p3, final Object... p4);
    
     <R> RFuture<R> evalAsync(final String p0, final RScript.Mode p1, final String p2, final RScript.ReturnType p3, final List<Object> p4, final Object... p5);
    
     <R> RFuture<R> evalAsync(final RScript.Mode p0, final String p1, final RScript.ReturnType p2);
    
    RFuture<String> scriptLoadAsync(final String p0);
    
    RFuture<String> scriptLoadAsync(final String p0, final String p1);
    
    RFuture<List<Boolean>> scriptExistsAsync(final String... p0);
    
    RFuture<List<Boolean>> scriptExistsAsync(final String p0, final String... p1);
    
    RFuture<Void> scriptKillAsync();
}
