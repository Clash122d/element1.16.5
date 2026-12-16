// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;

public interface RFunction extends RFunctionAsync
{
    void delete(final String p0);
    
    byte[] dump();
    
    void flush();
    
    void kill();
    
    List<FunctionLibrary> list();
    
    List<FunctionLibrary> list(final String p0);
    
    void load(final String p0, final String p1);
    
    void loadAndReplace(final String p0, final String p1);
    
    void restore(final byte[] p0);
    
    void restoreAndReplace(final byte[] p0);
    
    void restoreAfterFlush(final byte[] p0);
    
    FunctionStats stats();
    
     <R> R call(final String p0, final FunctionMode p1, final String p2, final FunctionResult p3, final List<Object> p4, final Object... p5);
    
     <R> R call(final FunctionMode p0, final String p1, final FunctionResult p2, final List<Object> p3, final Object... p4);
    
     <R> R call(final FunctionMode p0, final String p1, final FunctionResult p2);
}
