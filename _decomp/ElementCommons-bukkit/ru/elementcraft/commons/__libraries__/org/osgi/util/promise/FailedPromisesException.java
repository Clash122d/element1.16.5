// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.util.promise;

import java.util.Collections;
import java.util.Collection;

public class FailedPromisesException extends RuntimeException
{
    private static final long serialVersionUID = 1L;
    private final Collection<Promise<?>> failed;
    
    public FailedPromisesException(final Collection<Promise<?>> failed, final Throwable cause) {
        super(cause);
        this.failed = Collections.unmodifiableCollection((Collection<? extends Promise<?>>)failed);
    }
    
    public Collection<Promise<?>> getFailedPromises() {
        return this.failed;
    }
}
