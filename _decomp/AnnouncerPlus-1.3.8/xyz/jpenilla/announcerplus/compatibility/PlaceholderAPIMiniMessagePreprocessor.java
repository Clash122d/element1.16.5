// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.compatibility;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import java.util.regex.Matcher;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.regex.Pattern;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.MiniMessage;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J,\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00072\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011" }, d2 = { "Lxyz/jpenilla/announcerplus/compatibility/PlaceholderAPIMiniMessagePreprocessor;", "", "miniMessage", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/minimessage/MiniMessage;", "<init>", "(Lnet/kyori/adventure/text/minimessage/MiniMessage;)V", "process", "", "player", "Lorg/bukkit/entity/Player;", "input", "one", "two", "pattern", "Ljava/util/regex/Pattern;", "placeholderResolver", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "AnnouncerPlus" })
public final class PlaceholderAPIMiniMessagePreprocessor
{
    @NotNull
    private final MiniMessage miniMessage;
    
    public PlaceholderAPIMiniMessagePreprocessor(@NotNull final MiniMessage miniMessage) {
        Intrinsics.checkNotNullParameter(miniMessage, "miniMessage");
        this.miniMessage = miniMessage;
    }
    
    @NotNull
    public final String process(@NotNull final Player player, @NotNull final String input) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(input, "input");
        final Pattern placeholderPattern = PlaceholderAPI.getPlaceholderPattern();
        Intrinsics.checkNotNullExpressionValue(placeholderPattern, "getPlaceholderPattern(...)");
        return this.process(placeholderPattern, input, PlaceholderAPIMiniMessagePreprocessor::process$lambda$0);
    }
    
    @NotNull
    public final String process(@NotNull final Player one, @NotNull final Player two, @NotNull final String input) {
        Intrinsics.checkNotNullParameter(one, "one");
        Intrinsics.checkNotNullParameter(two, "two");
        Intrinsics.checkNotNullParameter(input, "input");
        final Pattern placeholderPattern = PlaceholderAPI.getPlaceholderPattern();
        Intrinsics.checkNotNullExpressionValue(placeholderPattern, "getPlaceholderPattern(...)");
        return this.process(placeholderPattern, input, PlaceholderAPIMiniMessagePreprocessor::process$lambda$1);
    }
    
    private final String process(final Pattern pattern, final String input, final Function1<? super String, String> placeholderResolver) {
        final Matcher matcher = pattern.matcher(input);
        final StringBuffer buffer = new StringBuffer();
        while (matcher.find()) {
            final String match = matcher.group();
            Intrinsics.checkNotNull(match);
            final String replaced = placeholderResolver.invoke(match);
            if (Intrinsics.areEqual(match, replaced) || !StringsKt__StringsKt.contains$default(replaced, '§', false, 2, null)) {
                matcher.appendReplacement(buffer, Matcher.quoteReplacement(replaced));
            }
            else {
                matcher.appendReplacement(buffer, Matcher.quoteReplacement(((ComponentSerializer<Component, O, String>)this.miniMessage).serialize(LegacyComponentSerializer.legacySection().deserialize(replaced))));
            }
        }
        matcher.appendTail(buffer);
        final String string = buffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    private static final String process$lambda$0(final Player $player, final String it) {
        Intrinsics.checkNotNullParameter($player, "$player");
        Intrinsics.checkNotNullParameter(it, "it");
        final String setPlaceholders = PlaceholderAPI.setPlaceholders($player, it);
        Intrinsics.checkNotNullExpressionValue(setPlaceholders, "setPlaceholders(...)");
        return setPlaceholders;
    }
    
    private static final String process$lambda$1(final Player $one, final Player $two, final String it) {
        Intrinsics.checkNotNullParameter($one, "$one");
        Intrinsics.checkNotNullParameter($two, "$two");
        Intrinsics.checkNotNullParameter(it, "it");
        final String setPlaceholders = PlaceholderAPI.setPlaceholders($one, PlaceholderAPI.setRelationalPlaceholders($one, $two, it));
        Intrinsics.checkNotNullExpressionValue(setPlaceholders, "setPlaceholders(...)");
        return setPlaceholders;
    }
}
