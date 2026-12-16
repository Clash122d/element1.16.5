// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.extension;

import java.util.Iterator;
import java.util.Collection;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.org.koin.core.annotation.KoinInternalApi;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011J\"\u0010\u0012\u001a\u0002H\u0013\"\n\b\u0000\u0010\u0013\u0018\u0001*\u00020\n2\u0006\u0010\u0014\u001a\u00020\tH\u0086\b¢\u0006\u0002\u0010\u0015J$\u0010\u0016\u001a\u0004\u0018\u0001H\u0013\"\n\b\u0000\u0010\u0013\u0018\u0001*\u00020\n2\u0006\u0010\u0014\u001a\u00020\tH\u0086\b¢\u0006\u0002\u0010\u0015J%\u0010\u0017\u001a\u00020\u0011\"\b\b\u0000\u0010\u0013*\u00020\n2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0018\u001a\u0002H\u0013¢\u0006\u0002\u0010\u0019R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R8\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000b8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/extension/ExtensionManager;", "", "_koin", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;", "(Lorg/koin/core/Koin;)V", "get_koin$koin_core", "()Lorg/koin/core/Koin;", "extensions", "Ljava/util/HashMap;", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/extension/KoinExtension;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/HashMap;", "getExtensions$annotations", "()V", "getExtensions", "()Ljava/util/HashMap;", "close", "", "getExtension", "T", "id", "(Ljava/lang/String;)Lorg/koin/core/extension/KoinExtension;", "getExtensionOrNull", "registerExtension", "extension", "(Ljava/lang/String;Lorg/koin/core/extension/KoinExtension;)V", "koin-core" })
@KoinInternalApi
@SourceDebugExtension({ "SMAP\nExtensionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionManager.kt\norg/koin/core/extension/ExtensionManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n36#1:48\n1855#2,2:49\n*S KotlinDebug\n*F\n+ 1 ExtensionManager.kt\norg/koin/core/extension/ExtensionManager\n*L\n34#1:48\n44#1:49,2\n*E\n" })
public final class ExtensionManager
{
    @NotNull
    private final Koin _koin;
    @NotNull
    private final HashMap<String, KoinExtension> extensions;
    
    public ExtensionManager(@NotNull final Koin _koin) {
        Intrinsics.checkNotNullParameter(_koin, "_koin");
        this._koin = _koin;
        this.extensions = new HashMap<String, KoinExtension>();
    }
    
    @NotNull
    public final Koin get_koin$koin_core() {
        return this._koin;
    }
    
    @NotNull
    public final HashMap<String, KoinExtension> getExtensions() {
        return this.extensions;
    }
    
    public final <T extends KoinExtension> void registerExtension(@NotNull final String id, @NotNull final T extension) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(extension, "extension");
        this.extensions.put(id, extension);
        extension.onRegister(this._koin);
    }
    
    public final void close() {
        final Collection<KoinExtension> values = this.extensions.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        final Iterable $this$forEach$iv = values;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final KoinExtension it = (KoinExtension)element$iv;
            final int n = 0;
            it.onClose();
        }
    }
}
