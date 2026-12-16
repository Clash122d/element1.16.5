// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.internal;

import java.lang.invoke.MethodHandles;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.Keep;

@Keep
class LookupTester
{
    @Keep
    static final MethodHandles.Lookup LOOKUP;
    
    private LookupTester() {
    }
    
    static {
        LOOKUP = MethodHandles.lookup();
    }
    
    @Keep
    interface Hidden
    {
        default Hidden method() {
            return null;
        }
    }
}
