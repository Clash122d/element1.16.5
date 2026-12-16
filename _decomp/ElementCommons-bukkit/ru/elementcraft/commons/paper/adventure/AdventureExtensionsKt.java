// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.adventure;

import net.kyori.adventure.text.serializer.ComponentSerializer;
import net.kyori.adventure.text.TextReplacementConfig;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationFormats;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import kotlin.time.Duration;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.DurationFormat;
import java.time.temporal.ChronoUnit;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { """
                                                   \u0000@
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u0011
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003\u001a+\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00070\u0006"\u00020\u0007¢\u0006\u0002\u0010\b\u001a\u0012\u0010	\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001a\u0010
                                                   \u001a\u00020\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004\u001a\u001a\u0010
                                                   \u001a\u00020\f*\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\f\u001a
                                                   \u0010\u000f\u001a\u00020\u0004*\u00020\f\u001a-\u0010\u0010\u001a\u00020\u0007*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019""" }, d2 = { "sendMessage", "", "Lorg/bukkit/command/CommandSender;", "message", "", "tagResolvers", "", "Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;", "(Lorg/bukkit/command/CommandSender;Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)V", "sendChatMiniMessage", "replace", "Lnet/kyori/adventure/text/Component;", "Lnet/kyori/adventure/text/ComponentLike;", "what", "with", "legacy", "toPlaceholder", "Lkotlin/time/Duration;", "key", "truncateTo", "Ljava/time/temporal/ChronoUnit;", "format", "Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/format/DurationFormat;", "toPlaceholder-rnQQ1Ag", "(JLjava/lang/String;Ljava/time/temporal/ChronoUnit;Lio/github/blackbaroness/durationserializer/format/DurationFormat;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;", "paper" })
public final class AdventureExtensionsKt
{
    public static final void sendMessage(@NotNull final CommandSender $this$sendMessage, @NotNull final String message, @NotNull final TagResolver... tagResolvers) {
        Intrinsics.checkNotNullParameter($this$sendMessage, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tagResolvers, "tagResolvers");
        $this$sendMessage.sendMessage(ExtensionsKt.parseMiniMessage$default(message, Arrays.copyOf(tagResolvers, tagResolvers.length), null, 2, null));
    }
    
    public static final void sendChatMiniMessage(@NotNull final CommandSender $this$sendChatMiniMessage, @NotNull final String message) {
        Intrinsics.checkNotNullParameter($this$sendChatMiniMessage, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        $this$sendChatMiniMessage.sendMessage(((ComponentSerializer<I, Component, String>)MiniMessage.miniMessage()).deserialize(message));
    }
    
    @NotNull
    public static final Component replace(@NotNull final ComponentLike $this$replace, @NotNull final String what, @NotNull final String with) {
        Intrinsics.checkNotNullParameter($this$replace, "<this>");
        Intrinsics.checkNotNullParameter(what, "what");
        Intrinsics.checkNotNullParameter(with, "with");
        final Component replaceText = $this$replace.asComponent().replaceText(AdventureExtensionsKt::replace$lambda$0);
        Intrinsics.checkNotNullExpressionValue(replaceText, "replaceText(...)");
        return replaceText;
    }
    
    @NotNull
    public static final ComponentLike replace(@NotNull final ComponentLike $this$replace, @NotNull final String what, @NotNull final ComponentLike with) {
        Intrinsics.checkNotNullParameter($this$replace, "<this>");
        Intrinsics.checkNotNullParameter(what, "what");
        Intrinsics.checkNotNullParameter(with, "with");
        final Component replaceText = $this$replace.asComponent().replaceText(AdventureExtensionsKt::replace$lambda$1);
        Intrinsics.checkNotNullExpressionValue(replaceText, "replaceText(...)");
        return replaceText;
    }
    
    @NotNull
    public static final String legacy(@NotNull final ComponentLike $this$legacy) {
        Intrinsics.checkNotNullParameter($this$legacy, "<this>");
        final String serialize = LegacyComponentSerializer.legacySection().serialize($this$legacy.asComponent());
        Intrinsics.checkNotNullExpressionValue(serialize, "serialize(...)");
        return serialize;
    }
    
    @NotNull
    public static final TagResolver toPlaceholder-rnQQ1Ag(final long $this$toPlaceholder, @NotNull final String key, @NotNull final ChronoUnit truncateTo, @NotNull final DurationFormat format) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(truncateTo, "truncateTo");
        Intrinsics.checkNotNullParameter(format, "format");
        final java.time.Duration ofSeconds = java.time.Duration.ofSeconds(Duration.getInWholeSeconds-impl($this$toPlaceholder), Duration.getNanosecondsComponent-impl($this$toPlaceholder));
        Intrinsics.checkNotNullExpressionValue(ofSeconds, "toComponents-impl(...)");
        final TagResolver.Single unparsed = Placeholder.unparsed(key, ru.elementcraft.commons.universal.ExtensionsKt.format(ru.elementcraft.commons.universal.ExtensionsKt.truncate$default(ofSeconds, truncateTo, false, 2, null), format));
        Intrinsics.checkNotNullExpressionValue(unparsed, "unparsed(...)");
        return unparsed;
    }
    
    private static final void replace$lambda$0(final String $what, final String $with, final TextReplacementConfig.Builder builder) {
        builder.matchLiteral($what).replacement($with);
    }
    
    private static final void replace$lambda$1(final String $what, final ComponentLike $with, final TextReplacementConfig.Builder builder) {
        builder.matchLiteral($what).replacement($with);
    }
}
