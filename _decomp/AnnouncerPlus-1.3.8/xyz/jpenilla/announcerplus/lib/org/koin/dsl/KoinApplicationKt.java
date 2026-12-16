// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.dsl;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.KoinApplicationDslMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.koin.core.KoinApplication;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a5\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032!\b\u0002\u0010\u0004\u001a\u001b\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0002\b\bH\u0007\u001a)\u0010\u0000\u001a\u00020\u00012\u001f\u0010\u0004\u001a\u001b\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007¢\u0006\u0002\b\bH\u0007*,\u0010\t\"\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\b2\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\b¨\u0006\n" }, d2 = { "koinApplication", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/KoinApplication;", "createEagerInstances", "", "appDeclaration", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/dsl/KoinAppDeclaration;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "KoinAppDeclaration", "koin-core" })
public final class KoinApplicationKt
{
    @KoinApplicationDslMarker
    @NotNull
    public static final KoinApplication koinApplication(final boolean createEagerInstances, @Nullable final Function1<? super KoinApplication, Unit> appDeclaration) {
        final KoinApplication koinApplication = KoinApplication.Companion.init();
        if (appDeclaration != null) {
            appDeclaration.invoke(koinApplication);
        }
        if (createEagerInstances) {
            koinApplication.createEagerInstances();
        }
        return koinApplication;
    }
    
    @KoinApplicationDslMarker
    @NotNull
    public static final KoinApplication koinApplication(@Nullable final Function1<? super KoinApplication, Unit> appDeclaration) {
        return koinApplication(true, appDeclaration);
    }
    
    @KoinApplicationDslMarker
    @NotNull
    public static final KoinApplication koinApplication(final boolean createEagerInstances) {
        return koinApplication(createEagerInstances, null);
    }
}
