// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.List;
import java.lang.ref.WeakReference;
import java.io.PrintWriter;
import java.security.AccessController;
import java.text.SimpleDateFormat;
import java.text.DateFormat;

public class SecurityManagerCallStack implements CallStack
{
    private final String messageFormat;
    private final DateFormat dateFormat;
    private final PrivateSecurityManager securityManager;
    private volatile Snapshot snapshot;
    
    public SecurityManagerCallStack(final String messageFormat, final boolean useTimestamp) {
        this.messageFormat = messageFormat;
        this.dateFormat = (useTimestamp ? new SimpleDateFormat(messageFormat) : null);
        this.securityManager = AccessController.doPrivileged(() -> new PrivateSecurityManager());
    }
    
    @Override
    public void clear() {
        this.snapshot = null;
    }
    
    @Override
    public void fillInStackTrace() {
        this.snapshot = new Snapshot(this.securityManager.getCallStack());
    }
    
    @Override
    public boolean printStackTrace(final PrintWriter writer) {
        final Snapshot snapshotRef = this.snapshot;
        if (snapshotRef == null) {
            return false;
        }
        String message;
        if (this.dateFormat == null) {
            message = this.messageFormat;
        }
        else {
            synchronized (this.dateFormat) {
                message = this.dateFormat.format(snapshotRef.timestampMillis);
            }
        }
        writer.println(message);
        snapshotRef.stack.forEach(reference -> writer.println(reference.get()));
        return true;
    }
    
    private static class PrivateSecurityManager extends SecurityManager
    {
        private List<WeakReference<Class<?>>> getCallStack() {
            final Stream<WeakReference<Class<?>>> map = Stream.of(this.getClassContext()).map((Function<? super Class<?>, ? extends WeakReference<Class<?>>>)WeakReference::new);
            return map.collect((Collector<? super WeakReference<Class<?>>, ?, List<WeakReference<Class<?>>>>)Collectors.toList());
        }
    }
    
    private static class Snapshot
    {
        private final long timestampMillis;
        private final List<WeakReference<Class<?>>> stack;
        
        private Snapshot(final List<WeakReference<Class<?>>> stack) {
            this.timestampMillis = System.currentTimeMillis();
            this.stack = stack;
        }
    }
}
