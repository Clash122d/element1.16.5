// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

public class TooManyRequestsException extends ConnectionException
{
    public TooManyRequestsException(final String message, final Throwable cause, final Long recommendedLockdownTime, final Integer responseCode) {
        super(message, cause, recommendedLockdownTime, responseCode);
    }
}
