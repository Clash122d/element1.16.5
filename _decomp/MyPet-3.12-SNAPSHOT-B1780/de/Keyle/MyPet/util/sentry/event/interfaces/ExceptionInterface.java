// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.interfaces;

import java.util.Deque;

public class ExceptionInterface implements SentryInterface
{
    public static final String EXCEPTION_INTERFACE = "sentry.interfaces.Exception";
    private final Deque<SentryException> exceptions;
    
    public ExceptionInterface(final Throwable throwable) {
        this(SentryException.extractExceptionQueue(throwable));
    }
    
    public ExceptionInterface(final Deque<SentryException> exceptions) {
        this.exceptions = exceptions;
    }
    
    @Override
    public String getInterfaceName() {
        return "sentry.interfaces.Exception";
    }
    
    public Deque<SentryException> getExceptions() {
        return this.exceptions;
    }
    
    @Override
    public String toString() {
        return "ExceptionInterface{exceptions=" + this.exceptions + '}';
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ExceptionInterface that = (ExceptionInterface)o;
        return this.exceptions.equals(that.exceptions);
    }
    
    @Override
    public int hashCode() {
        return this.exceptions.hashCode();
    }
}
