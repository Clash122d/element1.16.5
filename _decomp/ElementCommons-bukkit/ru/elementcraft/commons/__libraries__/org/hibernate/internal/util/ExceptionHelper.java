// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

public final class ExceptionHelper
{
    private ExceptionHelper() {
    }
    
    public static void doThrow(final Throwable e) {
        doThrow0(e);
    }
    
    public static Throwable getRootCause(final Throwable error) {
        Throwable toProcess;
        for (toProcess = error; toProcess.getCause() != null; toProcess = toProcess.getCause()) {}
        return toProcess;
    }
    
    public static <T extends Throwable> T combine(final T throwable, final T otherThrowable) {
        T toThrow = throwable;
        if (otherThrowable != null) {
            if (toThrow != null) {
                toThrow.addSuppressed(otherThrowable);
            }
            else {
                toThrow = otherThrowable;
            }
        }
        return toThrow;
    }
    
    private static <T extends Throwable> void doThrow0(final Throwable e) throws T, Throwable {
        throw e;
    }
}
