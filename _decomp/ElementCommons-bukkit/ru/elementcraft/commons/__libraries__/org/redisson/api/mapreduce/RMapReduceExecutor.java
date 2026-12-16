// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Map;

public interface RMapReduceExecutor<VIn, KOut, VOut>
{
    Map<KOut, VOut> execute();
    
    RFuture<Map<KOut, VOut>> executeAsync();
    
    void execute(final String p0);
    
    RFuture<Void> executeAsync(final String p0);
    
     <R> R execute(final RCollator<KOut, VOut, R> p0);
    
     <R> RFuture<R> executeAsync(final RCollator<KOut, VOut, R> p0);
}
