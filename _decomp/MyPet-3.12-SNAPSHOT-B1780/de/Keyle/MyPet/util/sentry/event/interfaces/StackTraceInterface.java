// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.interfaces;

import java.util.Arrays;
import de.Keyle.MyPet.util.sentry.jvmti.Frame;

public class StackTraceInterface implements SentryInterface
{
    public static final String STACKTRACE_INTERFACE = "sentry.interfaces.Stacktrace";
    private final SentryStackTraceElement[] stackTrace;
    private final int framesCommonWithEnclosing;
    
    public StackTraceInterface(final StackTraceElement[] stackTrace) {
        this(stackTrace, new StackTraceElement[0], null);
    }
    
    public StackTraceInterface(final StackTraceElement[] stackTrace, final StackTraceElement[] enclosingStackTrace) {
        this(stackTrace, enclosingStackTrace, null);
    }
    
    public StackTraceInterface(final StackTraceElement[] stackTrace, final StackTraceElement[] enclosingStackTrace, final Frame[] cachedFrames) {
        this.stackTrace = SentryStackTraceElement.fromStackTraceElements(stackTrace, cachedFrames);
        int m = stackTrace.length - 1;
        for (int n = enclosingStackTrace.length - 1; m >= 0 && n >= 0 && stackTrace[m].equals(enclosingStackTrace[n]); --m, --n) {}
        this.framesCommonWithEnclosing = stackTrace.length - 1 - m;
    }
    
    public StackTraceInterface(final SentryStackTraceElement[] stackTrace) {
        this.stackTrace = Arrays.copyOf(stackTrace, stackTrace.length);
        this.framesCommonWithEnclosing = 0;
    }
    
    @Override
    public String getInterfaceName() {
        return "sentry.interfaces.Stacktrace";
    }
    
    public SentryStackTraceElement[] getStackTrace() {
        return Arrays.copyOf(this.stackTrace, this.stackTrace.length);
    }
    
    public int getFramesCommonWithEnclosing() {
        return this.framesCommonWithEnclosing;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StackTraceInterface that = (StackTraceInterface)o;
        return Arrays.equals(this.stackTrace, that.stackTrace);
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.stackTrace);
    }
    
    @Override
    public String toString() {
        return "StackTraceInterface{stackTrace=" + Arrays.toString(this.stackTrace) + '}';
    }
}
