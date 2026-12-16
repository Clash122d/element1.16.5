// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent.internal;

public abstract class InternalFutureFailureAccess
{
    protected InternalFutureFailureAccess() {
    }
    
    protected abstract Throwable tryInternalFastPathGetFailure();
}
