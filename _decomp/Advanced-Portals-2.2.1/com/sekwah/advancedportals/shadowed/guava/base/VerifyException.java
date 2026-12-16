// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.base;

import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public class VerifyException extends RuntimeException
{
    public VerifyException() {
    }
    
    public VerifyException(@CheckForNull final String message) {
        super(message);
    }
    
    public VerifyException(@CheckForNull final Throwable cause) {
        super(cause);
    }
    
    public VerifyException(@CheckForNull final String message, @CheckForNull final Throwable cause) {
        super(message, cause);
    }
}
