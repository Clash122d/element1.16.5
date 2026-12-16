// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.build;

import com.comphenix.net.bytebuddy.asm.Advice;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings(value = { "NM_CLASS_NAMING_CONVENTION" }, justification = "Name is chosen to optimize for simple lookup")
class CachedReturnPlugin$Advice$float
{
    private CachedReturnPlugin$Advice$float() {
        throw new UnsupportedOperationException("This class is merely an advice template and should not be instantiated");
    }
    
    @Advice.OnMethodEnter(skipOn = Advice.OnNonDefaultValue.class)
    protected static float enter(@CachedReturnPlugin.CacheField final float cached) {
        return cached;
    }
    
    @Advice.OnMethodExit
    @SuppressFBWarnings(value = { "UC_USELESS_VOID_METHOD", "DLS_DEAD_LOCAL_STORE" }, justification = "Advice method serves as a template")
    protected static void exit(@Advice.Return(readOnly = false) float returned, @CachedReturnPlugin.CacheField float cached) {
        if (returned == 0.0f) {
            returned = cached;
        }
        else {
            cached = returned;
        }
    }
}
