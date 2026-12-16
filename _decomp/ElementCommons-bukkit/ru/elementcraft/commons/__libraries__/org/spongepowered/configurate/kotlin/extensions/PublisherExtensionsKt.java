// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.kotlin.extensions;

import kotlinx.coroutines.flow.FlowKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.ProducerScope;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive.Publisher;
import kotlin.Metadata;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004¨\u0006\u0005" }, d2 = { "asFlow", "Lkotlinx/coroutines/flow/Flow;", "V", "", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/reactive/Publisher;", "extra-kotlin" })
public final class PublisherExtensionsKt
{
    @NotNull
    public static final <V> Flow<V> asFlow(@NotNull final Publisher<V> $this$asFlow) {
        Intrinsics.checkNotNullParameter($this$asFlow, "$this$asFlow");
        return FlowKt.callbackFlow((Function2<? super ProducerScope<? super V>, ? super Continuation<? super Unit>, ?>)new PublisherExtensionsKt$asFlow.PublisherExtensionsKt$asFlow$1((Publisher)$this$asFlow, (Continuation)null));
    }
}
