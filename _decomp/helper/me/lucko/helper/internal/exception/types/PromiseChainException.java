// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.internal.exception.types;

import me.lucko.helper.internal.exception.InternalException;

public class PromiseChainException extends InternalException
{
    public PromiseChainException(final Throwable cause) {
        super("promise chain", cause);
    }
}
