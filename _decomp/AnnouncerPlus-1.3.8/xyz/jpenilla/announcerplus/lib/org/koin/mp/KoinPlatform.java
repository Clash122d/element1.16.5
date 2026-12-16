// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.mp;

import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import xyz.jpenilla.announcerplus.lib.org.koin.core.context.DefaultContextExtKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.koin.core.KoinApplication;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.koin.core.logger.Level;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.Module;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u0006¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/mp/KoinPlatform;", "", "()V", "getKoin", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;", "startKoin", "", "modules", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;", "level", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Level;", "stopKoin", "koin-core" })
public final class KoinPlatform
{
    @NotNull
    public static final KoinPlatform INSTANCE;
    
    private KoinPlatform() {
    }
    
    public final void startKoin(@NotNull final List<Module> modules, @NotNull final Level level) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(level, "level");
        DefaultContextExtKt.startKoin((Function1<? super KoinApplication, Unit>)new KoinPlatform$startKoin.KoinPlatform$startKoin$1(level, (List)modules));
    }
    
    public final void stopKoin() {
        DefaultContextExtKt.stopKoin();
    }
    
    @NotNull
    public final Koin getKoin() {
        return KoinPlatformTools.INSTANCE.defaultContext().get();
    }
    
    static {
        INSTANCE = new KoinPlatform();
    }
}
