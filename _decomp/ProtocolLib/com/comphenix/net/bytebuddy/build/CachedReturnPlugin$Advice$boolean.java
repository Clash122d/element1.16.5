// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.build;

import com.comphenix.net.bytebuddy.asm.Advice;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings(value = { "NM_CLASS_NAMING_CONVENTION" }, justification = "Name is chosen to optimize for simple lookup")
class CachedReturnPlugin$Advice$boolean
{
    private CachedReturnPlugin$Advice$boolean() {
        throw new UnsupportedOperationException("This class is merely an advice template and should not be instantiated");
    }
    
    @Advice.OnMethodEnter(skipOn = Advice.OnNonDefaultValue.class)
    protected static boolean enter(@CachedReturnPlugin.CacheField final boolean cached) {
        return cached;
    }
    
    @Advice.OnMethodExit
    @SuppressFBWarnings(value = { "UC_USELESS_VOID_METHOD", "IP_PARAMETER_IS_DEAD_BUT_OVERWRITTEN" }, justification = "Advice method serves as a template")
    protected static void exit(@Advice.Return(readOnly = false) boolean returned, @CachedReturnPlugin.CacheField boolean cached) {
        if (returned) {
            cached = true;
        }
        else {
            returned = true;
        }
    }
}
