// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.extra.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.JoinConfiguration;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 3 }, bv = { 1, 0, 3 }, k = 2, xi = 48, d1 = { "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¨\u0006\u0007" }, d2 = { "joinConfiguration", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/JoinConfiguration;", "builder", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/JoinConfiguration$Builder;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "adventure-extra-kotlin" })
public final class JoinConfigurationDSLKt
{
    @NotNull
    public static final JoinConfiguration joinConfiguration(@NotNull final Function1<? super JoinConfiguration.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final JoinConfiguration.Builder builder2 = JoinConfiguration.builder();
        Intrinsics.checkNotNullExpressionValue(builder2, "builder()");
        final JoinConfiguration.Builder builder3 = builder2;
        builder.invoke(builder3);
        final JoinConfiguration build = builder3.build();
        Intrinsics.checkNotNullExpressionValue(build, "builder().also(builder).build()");
        return build;
    }
}
