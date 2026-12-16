// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api;

@Deprecated
public class UserDoesNotExistException extends TranslatableException
{
    public UserDoesNotExistException(final String name) {
        super("userDoesNotExist", new Object[] { name });
    }
}
