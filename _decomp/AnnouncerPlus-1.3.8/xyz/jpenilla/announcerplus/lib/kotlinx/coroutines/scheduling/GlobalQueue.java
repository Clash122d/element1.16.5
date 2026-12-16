// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduling;

import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeTaskQueue;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeTaskQueue;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/Task;", "()V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class GlobalQueue extends LockFreeTaskQueue<Task>
{
    public GlobalQueue() {
        super(false);
    }
}
