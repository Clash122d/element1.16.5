// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.extension;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate.AggregateParserBuilder;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001aG\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00012#\u0010\u0004\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¨\u0006\t" }, d2 = { "withComponent", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/aggregate/AggregateParserBuilder;", "C", "T", "builderDecorator", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/component/CommandComponent$Builder;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "cloud-kotlin-extensions" })
public final class AggregateParserBuildingExtensionsKt
{
    @NotNull
    public static final <C, T> AggregateParserBuilder<C> withComponent(@NotNull final AggregateParserBuilder<C> $this$withComponent, @NotNull final Function1<? super CommandComponent.Builder<C, T>, Unit> builderDecorator) {
        Intrinsics.checkNotNullParameter($this$withComponent, "<this>");
        Intrinsics.checkNotNullParameter(builderDecorator, "builderDecorator");
        final CommandComponent.Builder<Object, Object> builder = CommandComponent.builder();
        builderDecorator.invoke(builder);
        final AggregateParserBuilder<C> withComponent = $this$withComponent.withComponent((CommandComponent<C>)builder.build());
        Intrinsics.checkNotNullExpressionValue(withComponent, "withComponent(...)");
        return withComponent;
    }
}
