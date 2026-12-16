// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Collections;
import java.util.HashSet;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Set;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.PhantomReference;

public class CloseWatcher extends PhantomReference<Object>
{
    private static final ReferenceQueue<Object> queue;
    private static final Set<CloseWatcher> refs;
    private String openStackTrace;
    private AutoCloseable closeable;
    
    public CloseWatcher(final Object referent, final ReferenceQueue<Object> q, final AutoCloseable closeable) {
        super(referent, q);
        this.closeable = closeable;
    }
    
    public static CloseWatcher pollUnclosed() {
        while (true) {
            final CloseWatcher closeWatcher = (CloseWatcher)CloseWatcher.queue.poll();
            if (closeWatcher == null) {
                return null;
            }
            if (CloseWatcher.refs != null) {
                CloseWatcher.refs.remove(closeWatcher);
            }
            if (closeWatcher.closeable != null) {
                return closeWatcher;
            }
        }
    }
    
    public static CloseWatcher register(final Object o, final AutoCloseable autoCloseable, final boolean b) {
        final CloseWatcher closeWatcher = new CloseWatcher(o, CloseWatcher.queue, autoCloseable);
        if (b) {
            final Exception ex = new Exception("Open Stack Trace");
            final StringWriter out = new StringWriter();
            ex.printStackTrace(new PrintWriter(out));
            closeWatcher.openStackTrace = out.toString();
        }
        CloseWatcher.refs.add(closeWatcher);
        return closeWatcher;
    }
    
    public static void unregister(final CloseWatcher closeWatcher) {
        closeWatcher.closeable = null;
        CloseWatcher.refs.remove(closeWatcher);
    }
    
    public String getOpenStackTrace() {
        return this.openStackTrace;
    }
    
    public AutoCloseable getCloseable() {
        return this.closeable;
    }
    
    static {
        queue = new ReferenceQueue<Object>();
        refs = Collections.synchronizedSet(new HashSet<CloseWatcher>());
    }
}
