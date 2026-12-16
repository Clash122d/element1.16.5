// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.extra.kotlin;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TranslatableComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.StorageNBTComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.SelectorComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ScoreComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.KeybindComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.EntityNBTComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import java.util.function.Consumer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.BlockNBTComponent;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 3 }, bv = { 1, 0, 3 }, k = 2, xi = 48, d1 = { "\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\u0007\u001a\u00020\b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\n\u001a\u00020\u000b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\r\u001a\u00020\u000e2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\u0010\u001a\u00020\u00112\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\u0013\u001a\u00020\u00142\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\u0016\u001a\u00020\u00172\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a\u001f\u0010\u0019\u001a\u00020\u001a2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¨\u0006\u001c" }, d2 = { "blockNBT", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/BlockNBTComponent;", "builder", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/BlockNBTComponent$Builder;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "entityNBT", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/EntityNBTComponent;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/EntityNBTComponent$Builder;", "keybind", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/KeybindComponent;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/KeybindComponent$Builder;", "score", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/ScoreComponent;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/ScoreComponent$Builder;", "selector", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/SelectorComponent;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/SelectorComponent$Builder;", "storageNBT", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/StorageNBTComponent;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/StorageNBTComponent$Builder;", "text", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TextComponent;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TextComponent$Builder;", "translatable", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TranslatableComponent;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TranslatableComponent$Builder;", "adventure-extra-kotlin" })
public final class ComponentDSLKt
{
    @NotNull
    public static final BlockNBTComponent blockNBT(@NotNull final Function1<? super BlockNBTComponent.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final BlockNBTComponent blockNBT = Component.blockNBT((Consumer<? super BlockNBTComponent.Builder>)new ComponentDSLKt$sam$java_util_function_Consumer.ComponentDSLKt$sam$java_util_function_Consumer$0((Function1)builder));
        Intrinsics.checkNotNullExpressionValue(blockNBT, "blockNBT(builder)");
        return blockNBT;
    }
    
    @NotNull
    public static final EntityNBTComponent entityNBT(@NotNull final Function1<? super EntityNBTComponent.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final EntityNBTComponent entityNBT = Component.entityNBT((Consumer<? super EntityNBTComponent.Builder>)new ComponentDSLKt$sam$java_util_function_Consumer.ComponentDSLKt$sam$java_util_function_Consumer$0((Function1)builder));
        Intrinsics.checkNotNullExpressionValue(entityNBT, "entityNBT(builder)");
        return entityNBT;
    }
    
    @NotNull
    public static final KeybindComponent keybind(@NotNull final Function1<? super KeybindComponent.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final KeybindComponent keybind = Component.keybind((Consumer<? super KeybindComponent.Builder>)new ComponentDSLKt$sam$java_util_function_Consumer.ComponentDSLKt$sam$java_util_function_Consumer$0((Function1)builder));
        Intrinsics.checkNotNullExpressionValue(keybind, "keybind(builder)");
        return keybind;
    }
    
    @NotNull
    public static final ScoreComponent score(@NotNull final Function1<? super ScoreComponent.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final ScoreComponent score = Component.score((Consumer<? super ScoreComponent.Builder>)new ComponentDSLKt$sam$java_util_function_Consumer.ComponentDSLKt$sam$java_util_function_Consumer$0((Function1)builder));
        Intrinsics.checkNotNullExpressionValue(score, "score(builder)");
        return score;
    }
    
    @NotNull
    public static final SelectorComponent selector(@NotNull final Function1<? super SelectorComponent.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final SelectorComponent selector = Component.selector((Consumer<? super SelectorComponent.Builder>)new ComponentDSLKt$sam$java_util_function_Consumer.ComponentDSLKt$sam$java_util_function_Consumer$0((Function1)builder));
        Intrinsics.checkNotNullExpressionValue(selector, "selector(builder)");
        return selector;
    }
    
    @NotNull
    public static final StorageNBTComponent storageNBT(@NotNull final Function1<? super StorageNBTComponent.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final StorageNBTComponent storageNBT = Component.storageNBT((Consumer<? super StorageNBTComponent.Builder>)new ComponentDSLKt$sam$java_util_function_Consumer.ComponentDSLKt$sam$java_util_function_Consumer$0((Function1)builder));
        Intrinsics.checkNotNullExpressionValue(storageNBT, "storageNBT(builder)");
        return storageNBT;
    }
    
    @NotNull
    public static final TextComponent text(@NotNull final Function1<? super TextComponent.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final TextComponent text = Component.text((Consumer<? super TextComponent.Builder>)new ComponentDSLKt$sam$java_util_function_Consumer.ComponentDSLKt$sam$java_util_function_Consumer$0((Function1)builder));
        Intrinsics.checkNotNullExpressionValue(text, "text(builder)");
        return text;
    }
    
    @NotNull
    public static final TranslatableComponent translatable(@NotNull final Function1<? super TranslatableComponent.Builder, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final TranslatableComponent translatable = Component.translatable((Consumer<? super TranslatableComponent.Builder>)new ComponentDSLKt$sam$java_util_function_Consumer.ComponentDSLKt$sam$java_util_function_Consumer$0((Function1)builder));
        Intrinsics.checkNotNullExpressionValue(translatable, "translatable(builder)");
        return translatable;
    }
}
