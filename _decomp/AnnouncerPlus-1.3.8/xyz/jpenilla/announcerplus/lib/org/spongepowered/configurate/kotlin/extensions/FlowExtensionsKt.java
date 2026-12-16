// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.kotlin.extensions;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScopeKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.reactive.Publisher;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.Flow;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006" }, d2 = { "asPublisher", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/reactive/Publisher;", "V", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extra-kotlin" })
public final class FlowExtensionsKt
{
    @Nullable
    public static final <V> Object asPublisher(@NotNull final Flow<? extends V> $this$asPublisher, @NotNull final Continuation<? super Publisher<V>> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)new FlowExtensionsKt$asPublisher.FlowExtensionsKt$asPublisher$2((Flow)$this$asPublisher, (Continuation)null), (Continuation<? super Object>)$completion);
    }
}
