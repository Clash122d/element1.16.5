// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.concurrency;

import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0018
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0002
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0007""" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/concurrency/ThreadRef;", "", "()V", "threadRef", "", "same", "", "stately-concurrency" })
public final class ThreadRef
{
    private final long threadRef;
    
    public ThreadRef() {
        this.threadRef = Thread.currentThread().getId();
    }
    
    public final boolean same() {
        return this.threadRef == Thread.currentThread().getId();
    }
}
