// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.util;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentBuilder;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.nbt.BinaryTag;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.nbt.ListBinaryTag;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.nbt.CompoundBinaryTag;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.util.HSVLike;
import xyz.jpenilla.announcerplus.lib.kotlin.random.Random;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.MiniMessage;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000p\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b\u001a\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\r\u001a\u000e\u0010\u000e\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0003\u001a\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u001f\u0010\u0015\u001a\u00020\u00162\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\u0002\b\u001a\u001a%\u0010\u001b\u001a\u00020\u001c2\u001d\u0010\u0017\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\u0002\b\u001a\u001a\u001f\u0010\u001b\u001a\u00020\u001c2\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001e0 \"\u00020\u001e¢\u0006\u0002\u0010!\u001a\u001f\u0010\"\u001a\u00020#2\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0 \"\u00020\r¢\u0006\u0002\u0010%\"\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006&" }, d2 = { "dispatchCommandAsConsole", "", "command", "", "addDefaultPermission", "", "permission", "default", "Lorg/bukkit/permissions/PermissionDefault;", "failure", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ArgumentParseResult;", "R", "message", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/ComponentLike;", "miniMessage", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/minimessage/MiniMessage;", "getMiniMessage", "()Lnet/kyori/adventure/text/minimessage/MiniMessage;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;", "randomColor", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;", "compoundBinaryTag", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/nbt/CompoundBinaryTag;", "builder", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/nbt/CompoundBinaryTag$Builder;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "listBinaryTag", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/nbt/ListBinaryTag;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/nbt/ListBinaryTag$Builder;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/nbt/BinaryTag;", "tags", "", "([Lnet/kyori/adventure/nbt/BinaryTag;)Lnet/kyori/adventure/nbt/ListBinaryTag;", "ofChildren", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TextComponent;", "children", "([Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/TextComponent;", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nfunctions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 functions.kt\nxyz/jpenilla/announcerplus/util/FunctionsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,82:1\n13346#2,2:83\n*S KotlinDebug\n*F\n+ 1 functions.kt\nxyz/jpenilla/announcerplus/util/FunctionsKt\n*L\n76#1:83,2\n*E\n" })
public final class FunctionsKt
{
    @NotNull
    private static final MiniMessage miniMessage;
    
    public static final boolean dispatchCommandAsConsole(@NotNull final String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command);
    }
    
    public static final void addDefaultPermission(@NotNull final String permission, @NotNull final PermissionDefault default) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(default, "default");
        final Permission permission2 = Bukkit.getPluginManager().getPermission(permission);
        if (permission2 != null) {
            final Permission $this$addDefaultPermission_u24lambda_u240 = permission2;
            final int n = 0;
            Bukkit.getPluginManager().removePermission($this$addDefaultPermission_u24lambda_u240);
        }
        Bukkit.getPluginManager().addPermission(new Permission(permission, default));
    }
    
    @NotNull
    public static final <R> ArgumentParseResult<R> failure(@NotNull final ComponentLike message) {
        Intrinsics.checkNotNullParameter(message, "message");
        final ArgumentParseResult<Object> failure = (ArgumentParseResult<Object>)ArgumentParseResult.failure(new ComponentException(message));
        Intrinsics.checkNotNullExpressionValue(failure, "failure(...)");
        return (ArgumentParseResult<R>)failure;
    }
    
    @NotNull
    public static final MiniMessage getMiniMessage() {
        return FunctionsKt.miniMessage;
    }
    
    @NotNull
    public static final Component miniMessage(@NotNull final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Component deserialize = ((ComponentSerializer<I, Component, String>)FunctionsKt.miniMessage).deserialize(message);
        Intrinsics.checkNotNullExpressionValue(deserialize, "deserialize(...)");
        return deserialize;
    }
    
    @NotNull
    public static final TextColor randomColor() {
        final TextColor color = TextColor.color(HSVLike.hsvLike(Random.Default.nextFloat(), (float)Random.Default.nextDouble(0.5, 1.0), (float)Random.Default.nextDouble(0.5, 1.0)));
        Intrinsics.checkNotNullExpressionValue(color, "color(...)");
        return color;
    }
    
    @NotNull
    public static final CompoundBinaryTag compoundBinaryTag(@NotNull final Function1<? super CompoundBinaryTag.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final CompoundBinaryTag.Builder builder2 = CompoundBinaryTag.builder();
        builder.invoke(builder2);
        final CompoundBinaryTag build = builder2.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }
    
    @NotNull
    public static final ListBinaryTag listBinaryTag(@NotNull final Function1<? super ListBinaryTag.Builder<BinaryTag>, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final ListBinaryTag.Builder<BinaryTag> builder2 = ListBinaryTag.builder();
        builder.invoke(builder2);
        final ListBinaryTag build = builder2.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }
    
    @NotNull
    public static final ListBinaryTag listBinaryTag(@NotNull final BinaryTag... tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        return listBinaryTag(FunctionsKt::listBinaryTag$lambda$1);
    }
    
    @NotNull
    public static final TextComponent ofChildren(@NotNull final ComponentLike... children) {
        Intrinsics.checkNotNullParameter(children, "children");
        if (children.length == 0) {
            final TextComponent empty = Component.empty();
            Intrinsics.checkNotNullExpressionValue(empty, "empty(...)");
            return empty;
        }
        final TextComponent build = ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append((ComponentLike[])Arrays.copyOf(children, children.length))).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }
    
    private static final Unit listBinaryTag$lambda$1(final BinaryTag[] $tags, final ListBinaryTag.Builder $this$listBinaryTag) {
        Intrinsics.checkNotNullParameter($tags, "$tags");
        Intrinsics.checkNotNullParameter($this$listBinaryTag, "$this$listBinaryTag");
        final Object[] $this$forEach$iv = $tags;
        final int $i$f$forEach = 0;
        for (int i = 0; i < $this$forEach$iv.length; ++i) {
            final BinaryTag p0;
            final Object element$iv = p0 = (BinaryTag)$this$forEach$iv[i];
            final int n = 0;
            $this$listBinaryTag.add(p0);
        }
        return Unit.INSTANCE;
    }
    
    static {
        final MiniMessage miniMessage2 = MiniMessage.miniMessage();
        Intrinsics.checkNotNullExpressionValue(miniMessage2, "miniMessage(...)");
        miniMessage = miniMessage2;
    }
}
