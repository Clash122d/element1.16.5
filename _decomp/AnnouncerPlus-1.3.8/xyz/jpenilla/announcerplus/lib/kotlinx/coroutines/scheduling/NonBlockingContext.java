// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduling;

import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/NonBlockingContext;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/TaskContext;", "()V", "taskMode", "", "getTaskMode", "()I", "afterTask", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class NonBlockingContext implements TaskContext
{
    private static final int taskMode;
    public static final NonBlockingContext INSTANCE;
    
    @Override
    public int getTaskMode() {
        return NonBlockingContext.taskMode;
    }
    
    @Override
    public void afterTask() {
    }
    
    private NonBlockingContext() {
    }
    
    static {
        INSTANCE = new NonBlockingContext();
    }
}
