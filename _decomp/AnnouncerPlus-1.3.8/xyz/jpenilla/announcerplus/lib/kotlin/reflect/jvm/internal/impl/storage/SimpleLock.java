// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.concurrent.locks.Lock;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public interface SimpleLock
{
    @NotNull
    public static final Companion Companion = SimpleLock.Companion.$$INSTANCE;
    
    void lock();
    
    void unlock();
    
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        
        private Companion() {
        }
        
        @NotNull
        public final DefaultSimpleLock simpleLock(@Nullable final Runnable checkCancelled, @Nullable final Function1<? super InterruptedException, Unit> interruptedExceptionHandler) {
            return (checkCancelled != null && interruptedExceptionHandler != null) ? new CancellableSimpleLock(checkCancelled, interruptedExceptionHandler) : new DefaultSimpleLock(null, 1, null);
        }
        
        static {
            $$INSTANCE = new Companion();
        }
    }
}
