// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.base;

import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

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
