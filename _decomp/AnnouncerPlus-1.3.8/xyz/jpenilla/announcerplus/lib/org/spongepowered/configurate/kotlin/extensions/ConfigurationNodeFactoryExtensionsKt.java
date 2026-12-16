// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.kotlin.extensions;

import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationOptions;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNodeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000&\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0086\u0002¢\u0006\u0002\u0010\u0006\u001aB\u0010\u0007\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\b0\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f¢\u0006\u0002\u0010\r¨\u0006\u000e" }, d2 = { "invoke", "N", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNodeFactory;", "options", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationOptions;", "(Lorg/spongepowered/configurate/ConfigurationNodeFactory;Lorg/spongepowered/configurate/ConfigurationOptions;)Lorg/spongepowered/configurate/ConfigurationNode;", "node", "T", "init", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lorg/spongepowered/configurate/ConfigurationNodeFactory;Lorg/spongepowered/configurate/ConfigurationOptions;Lkotlin/jvm/functions/Function1;)Lorg/spongepowered/configurate/ConfigurationNode;", "extra-kotlin" })
public final class ConfigurationNodeFactoryExtensionsKt
{
    @NotNull
    public static final <N extends ConfigurationNode> N invoke(@NotNull final ConfigurationNodeFactory<N> $this$invoke, @NotNull final ConfigurationOptions options) {
        Intrinsics.checkNotNullParameter($this$invoke, "$this$invoke");
        Intrinsics.checkNotNullParameter(options, "options");
        final ConfigurationNode node = $this$invoke.createNode(options);
        Intrinsics.checkNotNullExpressionValue(node, "createNode(options)");
        return (N)node;
    }
    
    @NotNull
    public static final <T extends ConfigurationNode> T node(@NotNull final ConfigurationNodeFactory<T> $this$node, @NotNull final ConfigurationOptions options, @NotNull final Function1<? super T, Unit> init) {
        Intrinsics.checkNotNullParameter($this$node, "$this$node");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(init, "init");
        final ConfigurationNode node;
        final ConfigurationNode ret = node = $this$node.createNode(options);
        Intrinsics.checkNotNullExpressionValue(node, "ret");
        init.invoke((Object)node);
        return (T)ret;
    }
}
