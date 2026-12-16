// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.kotlin;

import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.AttributedConfigurationNode;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.CommentedConfigurationNode;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.util.CheckedConsumer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.BasicConfigurationNode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationOptions;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001ad\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u0005\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f¢\u0006\u0002\u0010\r\u001a)\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f\u001a)\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f¨\u0006\u0012" }, d2 = { "attributed", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/AttributedConfigurationNode;", "nodeName", "", "attributes", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;", "options", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationOptions;", "init", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Ljava/lang/String;[Lkotlin/Pair;Lorg/spongepowered/configurate/ConfigurationOptions;Lkotlin/jvm/functions/Function1;)Lorg/spongepowered/configurate/AttributedConfigurationNode;", "commented", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;", "node", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/BasicConfigurationNode;", "extra-kotlin" })
public final class BuildersKt
{
    @NotNull
    public static final BasicConfigurationNode node(@NotNull final ConfigurationOptions options, @NotNull final Function1<? super BasicConfigurationNode, Unit> init) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(init, "init");
        final BasicConfigurationNode root = BasicConfigurationNode.root(options, (CheckedConsumer<? super BasicConfigurationNode, Exception>)new BuildersKt$sam$org_spongepowered_configurate_util_CheckedConsumer$0(init));
        Intrinsics.checkNotNullExpressionValue(root, "BasicConfigurationNode.r\u2026Exception>(options, init)");
        return root;
    }
    
    @NotNull
    public static final CommentedConfigurationNode commented(@NotNull final ConfigurationOptions options, @NotNull final Function1<? super CommentedConfigurationNode, Unit> init) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(init, "init");
        final CommentedConfigurationNode root = CommentedConfigurationNode.root(options, (CheckedConsumer<? super CommentedConfigurationNode, Exception>)new BuildersKt$sam$org_spongepowered_configurate_util_CheckedConsumer$0(init));
        Intrinsics.checkNotNullExpressionValue(root, "CommentedConfigurationNo\u2026Exception>(options, init)");
        return root;
    }
    
    @NotNull
    public static final AttributedConfigurationNode attributed(@NotNull final String nodeName, @NotNull final Pair<String, String>[] attributes, @NotNull final ConfigurationOptions options, @NotNull final Function1<? super AttributedConfigurationNode, Unit> init) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(init, "init");
        final AttributedConfigurationNode node = AttributedConfigurationNode.root(nodeName, options);
        node.attributes(MapsKt__MapsKt.mapOf((Pair<? extends String, ? extends String>[])Arrays.copyOf((Pair<? extends K, ? extends V>[])attributes, ((Pair<? extends K, ? extends V>[])attributes).length)));
        final AttributedConfigurationNode value = node;
        Intrinsics.checkNotNullExpressionValue(value, "node");
        init.invoke(value);
        return node;
    }
}
