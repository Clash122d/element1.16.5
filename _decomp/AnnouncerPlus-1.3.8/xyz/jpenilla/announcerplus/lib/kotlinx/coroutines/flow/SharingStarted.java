// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00e6\u0080\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¨\u0006\t" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharingStarted;", "", "command", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharingCommand;", "subscriptionCount", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlow;", "", "Companion", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public interface SharingStarted
{
    public static final Companion Companion = SharingStarted.Companion.$$INSTANCE;
    
    @NotNull
    Flow<SharingCommand> command(@NotNull final StateFlow<Integer> p0);
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharingStarted$Companion;", "", "()V", "Eagerly", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharingStarted;", "getEagerly", "()Lkotlinx/coroutines/flow/SharingStarted;", "Lazily", "getLazily", "WhileSubscribed", "stopTimeoutMillis", "", "replayExpirationMillis", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public static final class Companion
    {
        @NotNull
        private static final SharingStarted Eagerly;
        @NotNull
        private static final SharingStarted Lazily;
        static final /* synthetic */ Companion $$INSTANCE;
        
        @NotNull
        public final SharingStarted getEagerly() {
            return Companion.Eagerly;
        }
        
        @NotNull
        public final SharingStarted getLazily() {
            return Companion.Lazily;
        }
        
        @NotNull
        public final SharingStarted WhileSubscribed(final long stopTimeoutMillis, final long replayExpirationMillis) {
            return new StartedWhileSubscribed(stopTimeoutMillis, replayExpirationMillis);
        }
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
            Eagerly = new StartedEagerly();
            Lazily = new StartedLazily();
        }
    }
}
