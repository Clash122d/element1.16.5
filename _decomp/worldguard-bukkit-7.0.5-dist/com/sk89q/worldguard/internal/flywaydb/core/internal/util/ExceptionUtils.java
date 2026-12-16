// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util;

public class ExceptionUtils
{
    private ExceptionUtils() {
    }
    
    public static Throwable getRootCause(final Throwable throwable) {
        if (throwable == null) {
            return null;
        }
        Throwable cause;
        Throwable rootCause;
        for (cause = throwable; (rootCause = cause.getCause()) != null; cause = rootCause) {}
        return cause;
    }
}
