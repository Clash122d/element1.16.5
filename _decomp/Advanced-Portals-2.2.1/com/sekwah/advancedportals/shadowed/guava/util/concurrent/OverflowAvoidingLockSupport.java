// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import java.util.concurrent.locks.LockSupport;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
final class OverflowAvoidingLockSupport
{
    static final long MAX_NANOSECONDS_THRESHOLD = 2147483647999999999L;
    
    private OverflowAvoidingLockSupport() {
    }
    
    static void parkNanos(@CheckForNull final Object blocker, final long nanos) {
        LockSupport.parkNanos(blocker, Math.min(nanos, 2147483647999999999L));
    }
}
