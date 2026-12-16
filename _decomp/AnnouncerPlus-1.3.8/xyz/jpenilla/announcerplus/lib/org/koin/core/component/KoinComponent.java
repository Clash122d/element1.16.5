// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.component;

import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;", "", "getKoin", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;", "koin-core" })
public interface KoinComponent
{
    @NotNull
    Koin getKoin();
    
    @Metadata(mv = { 1, 9, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
        @NotNull
        public static Koin getKoin(@NotNull final KoinComponent $this) {
            return KoinPlatformTools.INSTANCE.defaultContext().get();
        }
    }
}
