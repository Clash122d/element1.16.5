// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public class UncheckedExecutionException extends RuntimeException
{
    private static final long serialVersionUID = 0L;
    
    @Deprecated
    protected UncheckedExecutionException() {
    }
    
    @Deprecated
    protected UncheckedExecutionException(@CheckForNull final String message) {
        super(message);
    }
    
    public UncheckedExecutionException(@CheckForNull final String message, @CheckForNull final Throwable cause) {
        super(message, cause);
    }
    
    public UncheckedExecutionException(@CheckForNull final Throwable cause) {
        super(cause);
    }
}
