// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.exception;

import java.lang.reflect.UndeclaredThrowableException;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import java.util.Iterator;
import java.sql.SQLException;
import java.util.Collection;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.jodd.io.IOUtil;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;

public class ExceptionUtil
{
    public static StackTraceElement[] getCurrentStackTrace() {
        final StackTraceElement[] ste = new Exception().getStackTrace();
        if (ste.length > 1) {
            final StackTraceElement[] result = new StackTraceElement[ste.length - 1];
            System.arraycopy(ste, 1, result, 0, ste.length - 1);
            return result;
        }
        return ste;
    }
    
    public static StackTraceElement[] getStackTrace(final Throwable t, final String[] allow, final String[] deny) {
        StackTraceElement[] st = t.getStackTrace();
        final ArrayList<StackTraceElement> result = new ArrayList<StackTraceElement>(st.length);
        for (final StackTraceElement element : st) {
            final String className = element.getClassName();
            Label_0166: {
                if (allow != null) {
                    boolean validElemenet = false;
                    for (final String filter : allow) {
                        if (className.contains(filter)) {
                            validElemenet = true;
                            break;
                        }
                    }
                    if (!validElemenet) {
                        break Label_0166;
                    }
                }
                if (deny != null) {
                    for (final String filter2 : deny) {
                        if (className.contains(filter2)) {
                            break Label_0166;
                        }
                    }
                }
                result.add(element);
            }
        }
        st = new StackTraceElement[result.size()];
        return result.toArray(st);
    }
    
    public static StackTraceElement[][] getStackTraceChain(Throwable t, final String[] allow, final String[] deny) {
        final ArrayList<StackTraceElement[]> result = new ArrayList<StackTraceElement[]>();
        while (t != null) {
            final StackTraceElement[] stack = getStackTrace(t, allow, deny);
            result.add(stack);
            t = t.getCause();
        }
        final StackTraceElement[][] allStacks = new StackTraceElement[result.size()][];
        for (int i = 0; i < allStacks.length; ++i) {
            allStacks[i] = result.get(i);
        }
        return allStacks;
    }
    
    public static Throwable[] getExceptionChain(Throwable throwable) {
        final ArrayList<Throwable> list = new ArrayList<Throwable>();
        list.add(throwable);
        while ((throwable = throwable.getCause()) != null) {
            list.add(throwable);
        }
        final Throwable[] result = new Throwable[list.size()];
        return list.toArray(result);
    }
    
    public static String exceptionStackTraceToString(final Throwable t) {
        final StringWriter sw = new StringWriter();
        final PrintWriter pw = new PrintWriter(sw, true);
        t.printStackTrace(pw);
        IOUtil.close(pw);
        IOUtil.close(sw);
        return sw.toString();
    }
    
    public static String exceptionChainToString(Throwable t) {
        final StringWriter sw = new StringWriter();
        final PrintWriter pw = new PrintWriter(sw, true);
        while (t != null) {
            t.printStackTrace(pw);
            t = t.getCause();
        }
        IOUtil.close(pw);
        IOUtil.close(sw);
        return sw.toString();
    }
    
    public static String buildMessage(final String message, Throwable cause) {
        if (cause != null) {
            cause = getRootCause(cause);
            final StringBuilder buf = new StringBuilder();
            if (message != null) {
                buf.append(message).append("; ");
            }
            buf.append("<--- ").append(cause);
            return buf.toString();
        }
        return message;
    }
    
    public static Throwable getRootCause(final Throwable throwable) {
        Throwable cause = throwable.getCause();
        if (cause == null) {
            return throwable;
        }
        Throwable t = throwable;
        for (int i = 0; i < 1000; ++i) {
            cause = t.getCause();
            if (cause == null) {
                return t;
            }
            t = cause;
        }
        return throwable;
    }
    
    public static <T extends Throwable> T findCause(Throwable throwable, final Class<T> cause) {
        while (throwable != null) {
            if (throwable.getClass().equals(cause)) {
                return (T)throwable;
            }
            throwable = throwable.getCause();
        }
        return null;
    }
    
    public static SQLException rollupSqlExceptions(final Collection<SQLException> exceptions) {
        SQLException parent = null;
        for (final SQLException exception : exceptions) {
            if (parent != null) {
                exception.setNextException(parent);
            }
            parent = exception;
        }
        return parent;
    }
    
    public static void throwRuntimeException(final Throwable throwable) {
        throw wrapToRuntimeException(throwable);
    }
    
    public static String message(final Throwable throwable) {
        String message = throwable.getMessage();
        if (StringUtil.isBlank(message)) {
            message = throwable.toString();
        }
        return message;
    }
    
    public static RuntimeException wrapToRuntimeException(final Throwable throwable) {
        if (throwable instanceof RuntimeException) {
            return (RuntimeException)throwable;
        }
        return new RuntimeException(throwable);
    }
    
    public static Exception wrapToException(final Throwable throwable) {
        if (throwable instanceof Exception) {
            return (Exception)throwable;
        }
        return new RuntimeException(throwable);
    }
    
    public static Throwable unwrapThrowable(final Throwable wrappedThrowable) {
        Throwable unwrapped = wrappedThrowable;
        while (true) {
            if (unwrapped instanceof InvocationTargetException) {
                unwrapped = ((InvocationTargetException)unwrapped).getTargetException();
            }
            else {
                if (!(unwrapped instanceof UndeclaredThrowableException)) {
                    break;
                }
                unwrapped = ((UndeclaredThrowableException)unwrapped).getUndeclaredThrowable();
            }
        }
        return unwrapped;
    }
}
