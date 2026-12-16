// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent.internal;

public abstract class InternalFutureFailureAccess
{
    protected InternalFutureFailureAccess() {
    }
    
    protected abstract Throwable tryInternalFastPathGetFailure();
}
