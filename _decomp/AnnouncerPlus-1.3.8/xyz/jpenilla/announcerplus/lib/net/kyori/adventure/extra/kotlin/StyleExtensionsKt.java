// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.extra.kotlin;

import org.jetbrains.annotations.Contract;
import java.util.function.Consumer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.Style;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 3 }, bv = { 1, 0, 3 }, k = 2, xi = 48, d1 = { "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a%\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0007¨\u0006\u0007" }, d2 = { "edit", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/Style;", "consumer", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/Style$Builder;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "adventure-extra-kotlin" })
public final class StyleExtensionsKt
{
    @Contract("_ -> new")
    @NotNull
    public static final Style edit(@NotNull final Style $this$edit, @NotNull final Function1<? super Style.Builder, Unit> consumer) {
        Intrinsics.checkNotNullParameter($this$edit, "<this>");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        final Style edit = $this$edit.edit((Consumer<Style.Builder>)new StyleExtensionsKt$sam$java_util_function_Consumer.StyleExtensionsKt$sam$java_util_function_Consumer$0((Function1)consumer));
        Intrinsics.checkNotNullExpressionValue(edit, "edit(consumer)");
        return edit;
    }
}
