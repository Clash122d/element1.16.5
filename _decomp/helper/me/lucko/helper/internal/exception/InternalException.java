// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.internal.exception;

public abstract class InternalException extends RuntimeException
{
    protected InternalException(final String what, final Throwable cause) {
        super("Exception occurred in a helper " + what, cause);
    }
}
