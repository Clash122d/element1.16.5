// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.exception;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.concurrent.Callable;
import java.io.PrintWriter;
import java.io.PrintStream;

public class UncheckedException extends RuntimeException
{
    protected final Throwable cause;
    protected static final String CAUSE_DIV = "---[cause]------------------------------------------------------------------------";
    protected final boolean showCauseDetails;
    
    public UncheckedException(final Throwable t) {
        super(t.getMessage());
        this.cause = t;
        this.showCauseDetails = true;
    }
    
    public UncheckedException(final Throwable t, final boolean showCauseDetails) {
        super(t.getMessage());
        this.cause = t;
        this.showCauseDetails = showCauseDetails;
    }
    
    public UncheckedException() {
        this.cause = null;
        this.showCauseDetails = false;
    }
    
    public UncheckedException(final String message) {
        super(message);
        this.cause = null;
        this.showCauseDetails = false;
    }
    
    public UncheckedException(final String message, final Throwable t) {
        super(message, t);
        this.cause = t;
        this.showCauseDetails = true;
    }
    
    public UncheckedException(final String message, final Throwable t, final boolean showCauseDetails) {
        super(message, t);
        this.cause = t;
        this.showCauseDetails = showCauseDetails;
    }
    
    @Override
    public void printStackTrace() {
        this.printStackTrace(System.err);
    }
    
    @Override
    public void printStackTrace(final PrintStream ps) {
        synchronized (ps) {
            super.printStackTrace(ps);
            if (this.cause != null && this.showCauseDetails) {
                final Throwable rootCause = ExceptionUtil.getRootCause(this.cause);
                ps.println("---[cause]------------------------------------------------------------------------");
                rootCause.printStackTrace(ps);
            }
        }
    }
    
    @Override
    public void printStackTrace(final PrintWriter pw) {
        synchronized (pw) {
            super.printStackTrace(pw);
            if (this.cause != null && this.showCauseDetails) {
                final Throwable rootCause = ExceptionUtil.getRootCause(this.cause);
                pw.println("---[cause]------------------------------------------------------------------------");
                rootCause.printStackTrace(pw);
            }
        }
    }
    
    @Override
    public String getMessage() {
        return ExceptionUtil.buildMessage(super.getMessage(), this.cause);
    }
    
    public static <V> V callAndWrapException(final Callable<V> callable) {
        try {
            return callable.call();
        }
        catch (final IOException ioex) {
            throw new UncheckedIOException(ioex);
        }
        catch (final RuntimeException rtex) {
            throw rtex;
        }
        catch (final Exception t) {
            throw new UncheckedException(t);
        }
    }
    
    public static void runAndWrapException(final CallableVoid callable) {
        try {
            callable.call();
        }
        catch (final IOException ioex) {
            throw new UncheckedIOException(ioex);
        }
        catch (final RuntimeException rtex) {
            throw rtex;
        }
        catch (final Exception t) {
            throw new UncheckedException(t);
        }
    }
    
    public static RuntimeException wrap(final Throwable t) {
        return new UncheckedException(t);
    }
    
    public static RuntimeException wrap(final Throwable t, final String message) {
        return new UncheckedException(message, t);
    }
    
    public void rethrow() throws Throwable {
        if (this.cause == null) {
            return;
        }
        throw this.cause;
    }
    
    @Override
    public Throwable getCause() {
        return this.cause;
    }
    
    @FunctionalInterface
    public interface CallableVoid
    {
        void call() throws Exception;
    }
}
