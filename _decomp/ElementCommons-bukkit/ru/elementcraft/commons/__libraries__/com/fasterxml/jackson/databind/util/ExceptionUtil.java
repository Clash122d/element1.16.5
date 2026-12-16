// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util;

import java.io.IOException;

public class ExceptionUtil
{
    private ExceptionUtil() {
    }
    
    public static void rethrowIfFatal(final Throwable throwable) throws Error, RuntimeException {
        if (!isFatal(throwable)) {
            return;
        }
        if (throwable instanceof Error) {
            throw (Error)throwable;
        }
        if (throwable instanceof RuntimeException) {
            throw (RuntimeException)throwable;
        }
        throw new RuntimeException(throwable);
    }
    
    private static boolean isFatal(final Throwable throwable) {
        return throwable instanceof VirtualMachineError || throwable instanceof ThreadDeath || throwable instanceof InterruptedException || throwable instanceof ClassCircularityError || throwable instanceof ClassFormatError || throwable instanceof IncompatibleClassChangeError || throwable instanceof BootstrapMethodError || throwable instanceof VerifyError;
    }
    
    public static <T> T throwSneaky(final IOException e) {
        _sneaky(e);
        return null;
    }
    
    private static <E extends Throwable> void _sneaky(final Throwable e) throws E, Throwable {
        throw e;
    }
}
