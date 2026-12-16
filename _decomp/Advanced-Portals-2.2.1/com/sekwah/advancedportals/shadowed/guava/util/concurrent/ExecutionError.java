// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public class ExecutionError extends Error
{
    private static final long serialVersionUID = 0L;
    
    @Deprecated
    protected ExecutionError() {
    }
    
    @Deprecated
    protected ExecutionError(@CheckForNull final String message) {
        super(message);
    }
    
    public ExecutionError(@CheckForNull final String message, @CheckForNull final Error cause) {
        super(message, cause);
    }
    
    public ExecutionError(@CheckForNull final Error cause) {
        super(cause);
    }
}
