// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.extra.kotlin;

import java.util.function.Consumer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.Style;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 3 }, bv = { 1, 0, 3 }, k = 2, xi = 48, d1 = { "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¨\u0006\u0007" }, d2 = { "style", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/Style;", "builder", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/Style$Builder;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "adventure-extra-kotlin" })
public final class StyleDSLKt
{
    @NotNull
    public static final Style style(@NotNull final Function1<? super Style.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final Style style = Style.style((Consumer<Style.Builder>)new StyleDSLKt$sam$java_util_function_Consumer.StyleDSLKt$sam$java_util_function_Consumer$0((Function1)builder));
        Intrinsics.checkNotNullExpressionValue(style, "style(builder)");
        return style;
    }
}
