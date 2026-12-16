// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin;

import xyz.jpenilla.announcerplus.lib.org.koin.core.registry.PropertyRegistryExtKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.KoinApplication;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005" }, d2 = { "environmentProperties", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/KoinApplication;", "fileProperties", "fileName", "", "koin-core" })
public final class KoinApplicationExtKt
{
    @NotNull
    public static final KoinApplication fileProperties(@NotNull final KoinApplication $this$fileProperties, @NotNull final String fileName) {
        Intrinsics.checkNotNullParameter($this$fileProperties, "<this>");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        PropertyRegistryExtKt.loadPropertiesFromFile($this$fileProperties.getKoin().getPropertyRegistry(), fileName);
        return $this$fileProperties;
    }
    
    @NotNull
    public static final KoinApplication environmentProperties(@NotNull final KoinApplication $this$environmentProperties) {
        Intrinsics.checkNotNullParameter($this$environmentProperties, "<this>");
        PropertyRegistryExtKt.loadEnvironmentProperties($this$environmentProperties.getKoin().getPropertyRegistry());
        return $this$environmentProperties;
    }
}
