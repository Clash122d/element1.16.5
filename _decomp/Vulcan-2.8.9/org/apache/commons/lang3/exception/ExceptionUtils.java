// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.exception;

import java.util.Objects;
import java.io.PrintStream;
import java.lang.reflect.UndeclaredThrowableException;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.StringTokenizer;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.ClassUtils;
import org.apache.commons.lang3.ArrayUtils;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;

public class ExceptionUtils
{
    private static final int NOT_FOUND = -1;
    private static final String[] CAUSE_METHOD_NAMES;
    static final String WRAPPED_MARKER = " [wrapped] ";
    
    @Deprecated
    public static Throwable getCause(final Throwable t) {
        return getCause(t, null);
    }
    
    @Deprecated
    public static Throwable getCause(final Throwable t, String[] cause_METHOD_NAMES) {
        if (t == null) {
            return null;
        }
        if (cause_METHOD_NAMES == null) {
            final Throwable cause = t.getCause();
            if (cause != null) {
                return cause;
            }
            cause_METHOD_NAMES = ExceptionUtils.CAUSE_METHOD_NAMES;
        }
        for (final String s : cause_METHOD_NAMES) {
            if (s != null) {
                final Throwable causeUsingMethodName = getCauseUsingMethodName(t, s);
                if (causeUsingMethodName != null) {
                    return causeUsingMethodName;
                }
            }
        }
        return null;
    }
    
    private static Throwable getCauseUsingMethodName(final Throwable obj, final String name) {
        Method method = null;
        try {
            method = obj.getClass().getMethod(name, (Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException | SecurityException ex) {}
        if (method != null && Throwable.class.isAssignableFrom(method.getReturnType())) {
            try {
                return (Throwable)method.invoke(obj, new Object[0]);
            }
            catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException ex2) {}
        }
        return null;
    }
    
    @Deprecated
    public static String[] getDefaultCauseMethodNames() {
        return ArrayUtils.clone(ExceptionUtils.CAUSE_METHOD_NAMES);
    }
    
    public static String getMessage(final Throwable t) {
        if (t == null) {
            return "";
        }
        return ClassUtils.getShortClassName(t, null) + ": " + StringUtils.defaultString(t.getMessage());
    }
    
    public static Throwable getRootCause(final Throwable t) {
        final List<Throwable> throwableList = getThrowableList(t);
        return throwableList.isEmpty() ? null : ((Throwable)throwableList.get(throwableList.size() - 1));
    }
    
    public static String getRootCauseMessage(final Throwable t) {
        final Throwable rootCause = getRootCause(t);
        return getMessage((rootCause == null) ? t : rootCause);
    }
    
    public static String[] getRootCauseStackTrace(final Throwable t) {
        if (t == null) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        final Throwable[] throwables = getThrowables(t);
        final int length = throwables.length;
        final ArrayList list = new ArrayList();
        List<String> list2 = getStackFrameList(throwables[length - 1]);
        int n = length;
        while (--n >= 0) {
            final List<String> list3 = list2;
            if (n != 0) {
                list2 = getStackFrameList(throwables[n - 1]);
                removeCommonFrames(list3, list2);
            }
            if (n == length - 1) {
                list.add(throwables[n].toString());
            }
            else {
                list.add(" [wrapped] " + throwables[n].toString());
            }
            list.addAll(list3);
        }
        return (String[])list.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
    }
    
    static List<String> getStackFrameList(final Throwable t) {
        final StringTokenizer stringTokenizer = new StringTokenizer(getStackTrace(t), System.lineSeparator());
        final ArrayList list = new ArrayList();
        boolean b = false;
        while (stringTokenizer.hasMoreTokens()) {
            final String nextToken = stringTokenizer.nextToken();
            final int index = nextToken.indexOf("at");
            if (index != -1 && nextToken.substring(0, index).trim().isEmpty()) {
                b = true;
                list.add(nextToken);
            }
            else {
                if (b) {
                    break;
                }
                continue;
            }
        }
        return list;
    }
    
    static String[] getStackFrames(final String str) {
        final StringTokenizer stringTokenizer = new StringTokenizer(str, System.lineSeparator());
        final ArrayList list = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            list.add(stringTokenizer.nextToken());
        }
        return (String[])list.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
    }
    
    public static String[] getStackFrames(final Throwable t) {
        if (t == null) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        return getStackFrames(getStackTrace(t));
    }
    
    public static String getStackTrace(final Throwable t) {
        final StringWriter out = new StringWriter();
        t.printStackTrace(new PrintWriter(out, true));
        return out.getBuffer().toString();
    }
    
    public static int getThrowableCount(final Throwable t) {
        return getThrowableList(t).size();
    }
    
    public static List<Throwable> getThrowableList(Throwable cause) {
        ArrayList list;
        for (list = new ArrayList(); cause != null && !list.contains(cause); cause = cause.getCause()) {
            list.add(cause);
        }
        return list;
    }
    
    public static Throwable[] getThrowables(final Throwable t) {
        return getThrowableList(t).toArray(ArrayUtils.EMPTY_THROWABLE_ARRAY);
    }
    
    public static boolean hasCause(Throwable cause, final Class<? extends Throwable> clazz) {
        if (cause instanceof UndeclaredThrowableException) {
            cause = cause.getCause();
        }
        return clazz.isInstance(cause);
    }
    
    private static int indexOf(final Throwable t, final Class<? extends Throwable> clazz, int n, final boolean b) {
        if (t == null || clazz == null) {
            return -1;
        }
        if (n < 0) {
            n = 0;
        }
        final Throwable[] throwables = getThrowables(t);
        if (n >= throwables.length) {
            return -1;
        }
        if (b) {
            for (int i = n; i < throwables.length; ++i) {
                if (clazz.isAssignableFrom(throwables[i].getClass())) {
                    return i;
                }
            }
        }
        else {
            for (int j = n; j < throwables.length; ++j) {
                if (clazz.equals(throwables[j].getClass())) {
                    return j;
                }
            }
        }
        return -1;
    }
    
    public static int indexOfThrowable(final Throwable t, final Class<? extends Throwable> clazz) {
        return indexOf(t, clazz, 0, false);
    }
    
    public static int indexOfThrowable(final Throwable t, final Class<? extends Throwable> clazz, final int n) {
        return indexOf(t, clazz, n, false);
    }
    
    public static int indexOfType(final Throwable t, final Class<? extends Throwable> clazz) {
        return indexOf(t, clazz, 0, true);
    }
    
    public static int indexOfType(final Throwable t, final Class<? extends Throwable> clazz, final int n) {
        return indexOf(t, clazz, n, true);
    }
    
    public static void printRootCauseStackTrace(final Throwable t) {
        printRootCauseStackTrace(t, System.err);
    }
    
    public static void printRootCauseStackTrace(final Throwable t, final PrintStream obj) {
        if (t == null) {
            return;
        }
        Objects.requireNonNull(obj, "printStream");
        final String[] rootCauseStackTrace = getRootCauseStackTrace(t);
        for (int length = rootCauseStackTrace.length, i = 0; i < length; ++i) {
            obj.println(rootCauseStackTrace[i]);
        }
        obj.flush();
    }
    
    public static void printRootCauseStackTrace(final Throwable t, final PrintWriter obj) {
        if (t == null) {
            return;
        }
        Objects.requireNonNull(obj, "printWriter");
        final String[] rootCauseStackTrace = getRootCauseStackTrace(t);
        for (int length = rootCauseStackTrace.length, i = 0; i < length; ++i) {
            obj.println(rootCauseStackTrace[i]);
        }
        obj.flush();
    }
    
    public static void removeCommonFrames(final List<String> list, final List<String> list2) {
        if (list == null || list2 == null) {
            throw new IllegalArgumentException("The List must not be null");
        }
        for (int n = list.size() - 1, n2 = list2.size() - 1; n >= 0 && n2 >= 0; --n, --n2) {
            if (list.get(n).equals(list2.get(n2))) {
                list.remove(n);
            }
        }
    }
    
    public static <R> R rethrow(final Throwable t) {
        return (R)typeErasure(t);
    }
    
    private static <T extends Throwable> T throwableOf(final Throwable t, final Class<T> clazz, int n, final boolean b) {
        if (t == null || clazz == null) {
            return null;
        }
        if (n < 0) {
            n = 0;
        }
        final Throwable[] throwables = getThrowables(t);
        if (n >= throwables.length) {
            return null;
        }
        if (b) {
            for (int i = n; i < throwables.length; ++i) {
                if (clazz.isAssignableFrom(throwables[i].getClass())) {
                    return (T)clazz.cast(throwables[i]);
                }
            }
        }
        else {
            for (int j = n; j < throwables.length; ++j) {
                if (clazz.equals(throwables[j].getClass())) {
                    return (T)clazz.cast(throwables[j]);
                }
            }
        }
        return null;
    }
    
    public static <T extends Throwable> T throwableOfThrowable(final Throwable t, final Class<T> clazz) {
        return throwableOf(t, clazz, 0, false);
    }
    
    public static <T extends Throwable> T throwableOfThrowable(final Throwable t, final Class<T> clazz, final int n) {
        return throwableOf(t, clazz, n, false);
    }
    
    public static <T extends Throwable> T throwableOfType(final Throwable t, final Class<T> clazz) {
        return throwableOf(t, clazz, 0, true);
    }
    
    public static <T extends Throwable> T throwableOfType(final Throwable t, final Class<T> clazz, final int n) {
        return throwableOf(t, clazz, n, true);
    }
    
    private static <R, T extends Throwable> R typeErasure(final Throwable t) throws T {
        throw t;
    }
    
    public static <R> R wrapAndThrow(final Throwable undeclaredThrowable) {
        if (undeclaredThrowable instanceof RuntimeException) {
            throw (RuntimeException)undeclaredThrowable;
        }
        if (undeclaredThrowable instanceof Error) {
            throw (Error)undeclaredThrowable;
        }
        throw new UndeclaredThrowableException(undeclaredThrowable);
    }
    
    static {
        CAUSE_METHOD_NAMES = new String[] { "getCause", "getNextException", "getTargetException", "getException", "getSourceException", "getRootCause", "getCausedByException", "getNested", "getLinkedException", "getNestedException", "getLinkedCause", "getThrowable" };
    }
}
