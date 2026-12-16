// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.context;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.Module;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.org.koin.core.KoinApplication;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J \u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH&J%\u0010\r\u001a\u00020\u000e2\u001b\u0010\u0010\u001a\u0017\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0011j\u0002`\u0012¢\u0006\u0002\b\u0013H&J\b\u0010\u0014\u001a\u00020\u0006H&J\u0016\u0010\u0015\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH&¨\u0006\u0016" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/context/KoinContext;", "", "get", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;", "getOrNull", "loadKoinModules", "", "modules", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;", "createEagerInstances", "", "module", "startKoin", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/KoinApplication;", "koinApplication", "appDeclaration", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/org/koin/dsl/KoinAppDeclaration;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "stopKoin", "unloadKoinModules", "koin-core" })
public interface KoinContext
{
    @NotNull
    Koin get();
    
    @Nullable
    Koin getOrNull();
    
    void stopKoin();
    
    @NotNull
    KoinApplication startKoin(@NotNull final KoinApplication p0);
    
    @NotNull
    KoinApplication startKoin(@NotNull final Function1<? super KoinApplication, Unit> p0);
    
    void loadKoinModules(@NotNull final Module p0, final boolean p1);
    
    void loadKoinModules(@NotNull final List<Module> p0, final boolean p1);
    
    void unloadKoinModules(@NotNull final Module p0);
    
    void unloadKoinModules(@NotNull final List<Module> p0);
    
    @Metadata(mv = { 1, 9, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
    }
}
