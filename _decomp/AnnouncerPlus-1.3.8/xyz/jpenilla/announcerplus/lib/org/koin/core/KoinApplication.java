// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.org.koin.core.logger.Logger;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTimeTools;
import xyz.jpenilla.announcerplus.lib.org.koin.core.logger.Level;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.Module;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.KoinApplicationDslMarker;

@KoinApplicationDslMarker
@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\tJ\u0016\u0010\r\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012J\u001f\u0010\u000e\u001a\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0013\"\u00020\u0010¢\u0006\u0002\u0010\u0014J\u0014\u0010\u000e\u001a\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0010J\u0010\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u0017J\u001a\u0010\u0018\u001a\u00020\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001aJ\u001b\u0010\u001c\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0000¢\u0006\u0002\b\u001dJ\u0015\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u001dR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006 " }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/KoinApplication;", "", "()V", "allowOverride", "", "koin", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;", "getKoin", "()Lorg/koin/core/Koin;", "", "override", "close", "createEagerInstances", "loadModules", "modules", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;", "logger", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Logger;", "", "([Lorg/koin/core/module/Module;)Lorg/koin/core/KoinApplication;", "printLogger", "level", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Level;", "properties", "values", "", "", "unloadModules", "unloadModules$koin_core", "module", "Companion", "koin-core" })
@SourceDebugExtension({ "SMAP\nKoinApplication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KoinApplication.kt\norg/koin/core/KoinApplication\n+ 2 Measure.kt\norg/koin/core/time/MeasureKt\n*L\n1#1,139:1\n33#2:140\n47#2,4:141\n*S KotlinDebug\n*F\n+ 1 KoinApplication.kt\norg/koin/core/KoinApplication\n*L\n61#1:140\n61#1:141,4\n*E\n" })
public final class KoinApplication
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Koin koin;
    private boolean allowOverride;
    
    private KoinApplication() {
        this.koin = new Koin();
        this.allowOverride = true;
    }
    
    @NotNull
    public final Koin getKoin() {
        return this.koin;
    }
    
    @NotNull
    public final KoinApplication modules(@NotNull final Module modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        return this.modules(CollectionsKt__CollectionsJVMKt.listOf(modules));
    }
    
    @NotNull
    public final KoinApplication modules(@NotNull final Module... modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        return this.modules(ArraysKt___ArraysKt.toList(modules));
    }
    
    @NotNull
    public final KoinApplication modules(@NotNull final List<Module> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        if (this.koin.getLogger().isAt(Level.INFO)) {
            final int $i$f$measureDuration = 0;
            final int $i$f$measureTimedValue = 0;
            final long start$iv$iv = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
            final int n = 0;
            this.loadModules(modules);
            final Object value$iv$iv = Unit.INSTANCE;
            final long stop$iv$iv = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
            final double duration = new Pair<Object, Number>((A)value$iv$iv, (stop$iv$iv - start$iv$iv) / 1000000.0).getSecond().doubleValue();
            final int count = this.koin.getInstanceRegistry().size();
            this.koin.getLogger().display(Level.INFO, "Started " + count + " definitions in " + duration + " ms");
        }
        else {
            this.loadModules(modules);
        }
        return this;
    }
    
    public final void createEagerInstances() {
        this.koin.createEagerInstances();
    }
    
    public final void allowOverride(final boolean override) {
        this.allowOverride = override;
    }
    
    private final void loadModules(final List<Module> modules) {
        this.koin.loadModules(modules, this.allowOverride, false);
    }
    
    @NotNull
    public final KoinApplication properties(@NotNull final Map<String, ?> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.koin.getPropertyRegistry().saveProperties(values);
        return this;
    }
    
    @NotNull
    public final KoinApplication logger(@NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.koin.setupLogger(logger);
        return this;
    }
    
    @NotNull
    public final KoinApplication printLogger(@NotNull final Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.koin.setupLogger(KoinPlatformTools.INSTANCE.defaultLogger(level));
        return this;
    }
    
    public final void close() {
        this.koin.close();
    }
    
    public final void unloadModules$koin_core(@NotNull final List<Module> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        this.koin.unloadModules(modules);
    }
    
    public final void unloadModules$koin_core(@NotNull final Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        this.koin.unloadModules(CollectionsKt__CollectionsJVMKt.listOf(module));
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/KoinApplication$Companion;", "", "()V", "init", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/KoinApplication;", "koin-core" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final KoinApplication init() {
            final KoinApplication app = new KoinApplication(null);
            return app;
        }
    }
}
