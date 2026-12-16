// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public class UncheckedTimeoutException extends RuntimeException
{
    private static final long serialVersionUID = 0L;
    
    public UncheckedTimeoutException() {
    }
    
    public UncheckedTimeoutException(@CheckForNull final String message) {
        super(message);
    }
    
    public UncheckedTimeoutException(@CheckForNull final Throwable cause) {
        super(cause);
    }
    
    public UncheckedTimeoutException(@CheckForNull final String message, @CheckForNull final Throwable cause) {
        super(message, cause);
    }
}
