// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.exception.UncheckedException;

public class UncheckedTimeoutException extends UncheckedException
{
    private static final long serialVersionUID = 1L;
    
    public UncheckedTimeoutException(final Throwable cause) {
        super(cause);
    }
}
