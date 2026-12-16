// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduling;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.SystemPropsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineDispatcher;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/DefaultScheduler;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/ExperimentalCoroutineDispatcher;", "()V", "IO", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;", "getIO", "()Lkotlinx/coroutines/CoroutineDispatcher;", "close", "", "toDebugString", "", "toString", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class DefaultScheduler extends ExperimentalCoroutineDispatcher
{
    @NotNull
    private static final CoroutineDispatcher IO;
    public static final DefaultScheduler INSTANCE;
    
    @NotNull
    public final CoroutineDispatcher getIO() {
        return DefaultScheduler.IO;
    }
    
    @Override
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Dispatchers.Default";
    }
    
    @InternalCoroutinesApi
    @NotNull
    public final String toDebugString() {
        return super.toString();
    }
    
    private DefaultScheduler() {
        super(0, 0, null, 7, null);
    }
    
    static {
        IO = new LimitingDispatcher(INSTANCE = new DefaultScheduler(), SystemPropsKt.systemProp$default("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.io.parallelism", RangesKt___RangesKt.coerceAtLeast(64, SystemPropsKt.getAVAILABLE_PROCESSORS()), 0, 0, 12, null), "Dispatchers.IO", 1);
    }
}
