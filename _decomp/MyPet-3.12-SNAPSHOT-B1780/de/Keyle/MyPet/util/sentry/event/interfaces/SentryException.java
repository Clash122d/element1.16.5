// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.interfaces;

import java.util.Set;
import java.util.HashSet;
import java.util.ArrayDeque;
import java.util.Deque;
import de.Keyle.MyPet.util.sentry.jvmti.FrameCache;
import java.io.Serializable;

public final class SentryException implements Serializable
{
    public static final String DEFAULT_PACKAGE_NAME = "(default)";
    private final String exceptionMessage;
    private final String exceptionClassName;
    private final String exceptionPackageName;
    private final StackTraceInterface stackTraceInterface;
    private final ExceptionMechanism exceptionMechanism;
    
    public SentryException(final Throwable throwable, final StackTraceElement[] childExceptionStackTrace) {
        this(throwable, childExceptionStackTrace, null);
    }
    
    public SentryException(final Throwable throwable, final StackTraceElement[] childExceptionStackTrace, final ExceptionMechanism exceptionMechanism) {
        final Package exceptionPackage = throwable.getClass().getPackage();
        final String fullClassName = throwable.getClass().getName();
        this.exceptionMessage = throwable.getMessage();
        this.exceptionClassName = ((exceptionPackage != null) ? fullClassName.replace(exceptionPackage.getName() + ".", "") : fullClassName);
        this.exceptionPackageName = ((exceptionPackage != null) ? exceptionPackage.getName() : null);
        this.stackTraceInterface = new StackTraceInterface(throwable.getStackTrace(), childExceptionStackTrace, FrameCache.get(throwable));
        this.exceptionMechanism = exceptionMechanism;
    }
    
    public SentryException(final String exceptionMessage, final String exceptionClassName, final String exceptionPackageName, final StackTraceInterface stackTraceInterface) {
        this(exceptionMessage, exceptionClassName, exceptionPackageName, stackTraceInterface, null);
    }
    
    public SentryException(final String exceptionMessage, final String exceptionClassName, final String exceptionPackageName, final StackTraceInterface stackTraceInterface, final ExceptionMechanism exceptionMechanism) {
        this.exceptionMessage = exceptionMessage;
        this.exceptionClassName = exceptionClassName;
        this.exceptionPackageName = exceptionPackageName;
        this.stackTraceInterface = stackTraceInterface;
        this.exceptionMechanism = exceptionMechanism;
    }
    
    public static Deque<SentryException> extractExceptionQueue(Throwable throwable) {
        final Deque<SentryException> exceptions = new ArrayDeque<SentryException>();
        final Set<Throwable> circularityDetector = new HashSet<Throwable>();
        StackTraceElement[] childExceptionStackTrace = new StackTraceElement[0];
        ExceptionMechanism exceptionMechanism = null;
        while (throwable != null && circularityDetector.add(throwable)) {
            if (throwable instanceof ExceptionMechanismThrowable) {
                final ExceptionMechanismThrowable exceptionMechanismThrowable = (ExceptionMechanismThrowable)throwable;
                exceptionMechanism = exceptionMechanismThrowable.getExceptionMechanism();
                throwable = exceptionMechanismThrowable.getThrowable();
            }
            else {
                exceptionMechanism = null;
            }
            exceptions.add(new SentryException(throwable, childExceptionStackTrace, exceptionMechanism));
            childExceptionStackTrace = throwable.getStackTrace();
            throwable = throwable.getCause();
        }
        return exceptions;
    }
    
    public String getExceptionMessage() {
        return this.exceptionMessage;
    }
    
    public String getExceptionClassName() {
        return this.exceptionClassName;
    }
    
    public String getExceptionPackageName() {
        return (this.exceptionPackageName != null) ? this.exceptionPackageName : "(default)";
    }
    
    public StackTraceInterface getStackTraceInterface() {
        return this.stackTraceInterface;
    }
    
    public ExceptionMechanism getExceptionMechanism() {
        return this.exceptionMechanism;
    }
    
    @Override
    public String toString() {
        return "SentryException{exceptionMessage='" + this.exceptionMessage + '\'' + ", exceptionClassName='" + this.exceptionClassName + '\'' + ", exceptionPackageName='" + this.exceptionPackageName + '\'' + ", exceptionMechanism='" + this.exceptionMechanism + '\'' + ", stackTraceInterface=" + this.stackTraceInterface + '}';
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SentryException that = (SentryException)o;
        if (!this.exceptionClassName.equals(that.exceptionClassName)) {
            return false;
        }
        Label_0078: {
            if (this.exceptionMessage != null) {
                if (this.exceptionMessage.equals(that.exceptionMessage)) {
                    break Label_0078;
                }
            }
            else if (that.exceptionMessage == null) {
                break Label_0078;
            }
            return false;
        }
        Label_0111: {
            if (this.exceptionPackageName != null) {
                if (this.exceptionPackageName.equals(that.exceptionPackageName)) {
                    break Label_0111;
                }
            }
            else if (that.exceptionPackageName == null) {
                break Label_0111;
            }
            return false;
        }
        if (this.exceptionMechanism != null) {
            if (this.exceptionMechanism.equals(that.exceptionMechanism)) {
                return this.stackTraceInterface.equals(that.stackTraceInterface);
            }
        }
        else if (that.exceptionMechanism == null) {
            return this.stackTraceInterface.equals(that.stackTraceInterface);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.exceptionMessage != null) ? this.exceptionMessage.hashCode() : 0;
        result = 31 * result + this.exceptionClassName.hashCode();
        result = 31 * result + ((this.exceptionPackageName != null) ? this.exceptionPackageName.hashCode() : 0);
        return result;
    }
}
