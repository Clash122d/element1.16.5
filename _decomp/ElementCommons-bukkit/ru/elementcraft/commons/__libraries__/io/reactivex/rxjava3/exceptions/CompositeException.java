// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions;

import java.io.PrintWriter;
import java.io.PrintStream;
import java.util.Map;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Arrays;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.List;

public final class CompositeException extends RuntimeException
{
    private static final long serialVersionUID = 3026362227162912146L;
    private final List<Throwable> exceptions;
    private final String message;
    private Throwable cause;
    
    public CompositeException(@NonNull final Throwable... exceptions) {
        this((exceptions == null) ? Collections.singletonList(new NullPointerException("exceptions was null")) : Arrays.asList((NullPointerException[])exceptions));
    }
    
    public CompositeException(@NonNull final Iterable<? extends Throwable> errors) {
        final Set<Throwable> deDupedExceptions = new LinkedHashSet<Throwable>();
        if (errors != null) {
            for (final Throwable ex : errors) {
                if (ex instanceof CompositeException) {
                    deDupedExceptions.addAll(((CompositeException)ex).getExceptions());
                }
                else if (ex != null) {
                    deDupedExceptions.add(ex);
                }
                else {
                    deDupedExceptions.add(new NullPointerException("Throwable was null!"));
                }
            }
        }
        else {
            deDupedExceptions.add(new NullPointerException("errors was null"));
        }
        if (deDupedExceptions.isEmpty()) {
            throw new IllegalArgumentException("errors is empty");
        }
        final List<Throwable> localExceptions = new ArrayList<Throwable>(deDupedExceptions);
        this.exceptions = Collections.unmodifiableList((List<? extends Throwable>)localExceptions);
        this.message = this.exceptions.size() + " exceptions occurred. ";
    }
    
    @NonNull
    public List<Throwable> getExceptions() {
        return this.exceptions;
    }
    
    @NonNull
    @Override
    public String getMessage() {
        return this.message;
    }
    
    @NonNull
    @Override
    public synchronized Throwable getCause() {
        if (this.cause == null) {
            final String separator = System.getProperty("line.separator");
            if (this.exceptions.size() > 1) {
                final Map<Throwable, Boolean> seenCauses = new IdentityHashMap<Throwable, Boolean>();
                final StringBuilder aggregateMessage = new StringBuilder();
                aggregateMessage.append("Multiple exceptions (").append(this.exceptions.size()).append(")").append(separator);
                for (Throwable inner : this.exceptions) {
                    int depth = 0;
                    while (inner != null) {
                        for (int i = 0; i < depth; ++i) {
                            aggregateMessage.append("  ");
                        }
                        aggregateMessage.append("|-- ");
                        aggregateMessage.append(inner.getClass().getCanonicalName()).append(": ");
                        final String innerMessage = inner.getMessage();
                        if (innerMessage != null && innerMessage.contains(separator)) {
                            aggregateMessage.append(separator);
                            for (final String line : innerMessage.split(separator)) {
                                for (int j = 0; j < depth + 2; ++j) {
                                    aggregateMessage.append("  ");
                                }
                                aggregateMessage.append(line).append(separator);
                            }
                        }
                        else {
                            aggregateMessage.append(innerMessage);
                            aggregateMessage.append(separator);
                        }
                        for (int k = 0; k < depth + 2; ++k) {
                            aggregateMessage.append("  ");
                        }
                        final StackTraceElement[] st = inner.getStackTrace();
                        if (st.length > 0) {
                            aggregateMessage.append("at ").append(st[0]).append(separator);
                        }
                        if (!seenCauses.containsKey(inner)) {
                            seenCauses.put(inner, true);
                            inner = inner.getCause();
                            ++depth;
                        }
                        else {
                            inner = inner.getCause();
                            if (inner != null) {
                                for (int l = 0; l < depth + 2; ++l) {
                                    aggregateMessage.append("  ");
                                }
                                aggregateMessage.append("|-- ");
                                aggregateMessage.append("(cause not expanded again) ");
                                aggregateMessage.append(inner.getClass().getCanonicalName()).append(": ");
                                aggregateMessage.append(inner.getMessage());
                                aggregateMessage.append(separator);
                                break;
                            }
                            break;
                        }
                    }
                }
                this.cause = new ExceptionOverview(aggregateMessage.toString().trim());
            }
            else {
                this.cause = this.exceptions.get(0);
            }
        }
        return this.cause;
    }
    
    @Override
    public void printStackTrace() {
        this.printStackTrace(System.err);
    }
    
    @Override
    public void printStackTrace(final PrintStream s) {
        this.printStackTrace(new WrappedPrintStream(s));
    }
    
    @Override
    public void printStackTrace(final PrintWriter s) {
        this.printStackTrace(new WrappedPrintWriter(s));
    }
    
    private void printStackTrace(final PrintStreamOrWriter output) {
        output.append(this).append("\n");
        for (final StackTraceElement myStackElement : this.getStackTrace()) {
            output.append("\tat ").append(myStackElement).append("\n");
        }
        int i = 1;
        for (final Throwable ex : this.exceptions) {
            output.append("  ComposedException ").append(i).append(" :\n");
            this.appendStackTrace(output, ex, "\t");
            ++i;
        }
        output.append("\n");
    }
    
    private void appendStackTrace(final PrintStreamOrWriter output, final Throwable ex, final String prefix) {
        output.append(prefix).append(ex).append('\n');
        for (final StackTraceElement stackElement : ex.getStackTrace()) {
            output.append("\t\tat ").append(stackElement).append('\n');
        }
        if (ex.getCause() != null) {
            output.append("\tCaused by: ");
            this.appendStackTrace(output, ex.getCause(), "");
        }
    }
    
    public int size() {
        return this.exceptions.size();
    }
    
    abstract static class PrintStreamOrWriter
    {
        abstract PrintStreamOrWriter append(final Object o);
    }
    
    static final class WrappedPrintStream extends PrintStreamOrWriter
    {
        private final PrintStream printStream;
        
        WrappedPrintStream(final PrintStream printStream) {
            this.printStream = printStream;
        }
        
        @Override
        WrappedPrintStream append(final Object o) {
            this.printStream.print(o);
            return this;
        }
    }
    
    static final class WrappedPrintWriter extends PrintStreamOrWriter
    {
        private final PrintWriter printWriter;
        
        WrappedPrintWriter(final PrintWriter printWriter) {
            this.printWriter = printWriter;
        }
        
        @Override
        WrappedPrintWriter append(final Object o) {
            this.printWriter.print(o);
            return this;
        }
    }
    
    static final class ExceptionOverview extends RuntimeException
    {
        private static final long serialVersionUID = 3875212506787802066L;
        
        ExceptionOverview(final String message) {
            super(message);
        }
        
        @Override
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }
}
