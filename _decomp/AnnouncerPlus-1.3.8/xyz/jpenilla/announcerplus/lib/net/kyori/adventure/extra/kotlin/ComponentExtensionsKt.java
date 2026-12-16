// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.extra.kotlin;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.JoinConfiguration;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 3 }, bv = { 1, 0, 3 }, k = 2, xi = 48, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0003\u001a!\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u001a\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002¨\u0006\n" }, d2 = { "join", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;", "", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/ComponentLike;", "config", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/JoinConfiguration;", "([Lnet/kyori/adventure/text/ComponentLike;Lnet/kyori/adventure/text/JoinConfiguration;)Lnet/kyori/adventure/text/Component;", "", "plus", "that", "adventure-extra-kotlin" })
public final class ComponentExtensionsKt
{
    @NotNull
    public static final Component plus(@NotNull final Component $this$plus, @NotNull final ComponentLike that) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(that, "that");
        final Component append = $this$plus.append(that);
        Intrinsics.checkNotNullExpressionValue(append, "this.append(that)");
        return append;
    }
    
    @NotNull
    public static final Component join(@NotNull final ComponentLike[] $this$join, @NotNull final JoinConfiguration config) {
        Intrinsics.checkNotNullParameter($this$join, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        return join(ArraysKt___ArraysKt.toList($this$join), config);
    }
    
    @NotNull
    public static final Component join(@NotNull final Iterable<? extends ComponentLike> $this$join, @NotNull final JoinConfiguration config) {
        Intrinsics.checkNotNullParameter($this$join, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        final Component join = Component.join(config, $this$join);
        Intrinsics.checkNotNullExpressionValue(join, "join(config, this)");
        return join;
    }
}
