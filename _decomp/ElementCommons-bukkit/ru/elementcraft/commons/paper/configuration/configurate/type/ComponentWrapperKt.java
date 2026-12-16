// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate.type;

import net.kyori.adventure.text.Component;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.text.ComponentLike;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000\u001a
                                                   \u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003""" }, d2 = { "wrap", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "Lnet/kyori/adventure/text/ComponentLike;", "paper" })
public final class ComponentWrapperKt
{
    @NotNull
    public static final ComponentWrapper wrap(@NotNull final ComponentLike $this$wrap) {
        Intrinsics.checkNotNullParameter($this$wrap, "<this>");
        final Component component = $this$wrap.asComponent();
        Intrinsics.checkNotNullExpressionValue(component, "asComponent(...)");
        return new ComponentWrapper(component);
    }
}
