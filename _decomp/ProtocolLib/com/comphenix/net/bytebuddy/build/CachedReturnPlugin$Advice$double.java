// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.build;

import com.comphenix.net.bytebuddy.asm.Advice;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings(value = { "NM_CLASS_NAMING_CONVENTION" }, justification = "Name is chosen to optimize for simple lookup")
class CachedReturnPlugin$Advice$double
{
    private CachedReturnPlugin$Advice$double() {
        throw new UnsupportedOperationException("This class is merely an advice template and should not be instantiated");
    }
    
    @Advice.OnMethodEnter(skipOn = Advice.OnNonDefaultValue.class)
    protected static double enter(@CachedReturnPlugin.CacheField final double cached) {
        return cached;
    }
    
    @Advice.OnMethodExit
    @SuppressFBWarnings(value = { "UC_USELESS_VOID_METHOD", "DLS_DEAD_LOCAL_STORE" }, justification = "Advice method serves as a template")
    protected static void exit(@Advice.Return(readOnly = false) double returned, @CachedReturnPlugin.CacheField double cached) {
        if (returned == 0.0) {
            returned = cached;
        }
        else {
            cached = returned;
        }
    }
}
