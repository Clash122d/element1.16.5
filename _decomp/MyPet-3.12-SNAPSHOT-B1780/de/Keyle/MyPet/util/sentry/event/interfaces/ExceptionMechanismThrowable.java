// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.interfaces;

public final class ExceptionMechanismThrowable extends Throwable
{
    private final ExceptionMechanism exceptionMechanism;
    private final Throwable throwable;
    
    public ExceptionMechanismThrowable(final ExceptionMechanism mechanism, final Throwable throwable) {
        this.exceptionMechanism = mechanism;
        this.throwable = throwable;
    }
    
    public ExceptionMechanism getExceptionMechanism() {
        return this.exceptionMechanism;
    }
    
    public Throwable getThrowable() {
        return this.throwable;
    }
}
