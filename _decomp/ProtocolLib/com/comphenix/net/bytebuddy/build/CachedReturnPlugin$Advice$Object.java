// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.build;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import com.comphenix.net.bytebuddy.implementation.bytecode.assign.Assigner;
import com.comphenix.net.bytebuddy.asm.Advice;

class CachedReturnPlugin$Advice$Object
{
    private CachedReturnPlugin$Advice$Object() {
        throw new UnsupportedOperationException("This class is merely an advice template and should not be instantiated");
    }
    
    @Advice.OnMethodEnter(skipOn = Advice.OnNonDefaultValue.class)
    protected static Object enter(@CachedReturnPlugin.CacheField final Object cached) {
        return cached;
    }
    
    @Advice.OnMethodExit
    @SuppressFBWarnings(value = { "UC_USELESS_VOID_METHOD", "DLS_DEAD_LOCAL_STORE" }, justification = "Advice method serves as a template")
    protected static void exit(@Advice.Return(readOnly = false, typing = Assigner.Typing.DYNAMIC) Object returned, @CachedReturnPlugin.CacheField Object cached) {
        if (returned == null) {
            returned = cached;
        }
        else {
            cached = returned;
        }
    }
}
