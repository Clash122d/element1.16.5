// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.util;

import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.StringQualifier;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.ClickEvent;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.extra.kotlin.ComponentDSLKt;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.HoverEventSource;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.NamedTextColor;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextDecoration;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/util/Constants;", "", "<init>", "()V", "DATA_PATH", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;", "getDATA_PATH", "()Lorg/koin/core/qualifier/Qualifier;", "CONFIG_COMMENT_SOUNDS_RANDOM", "", "CHAT_PREFIX", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;", "getCHAT_PREFIX", "()Lnet/kyori/adventure/text/Component;", "AnnouncerPlus" })
public final class Constants
{
    @NotNull
    public static final Constants INSTANCE;
    @NotNull
    private static final Qualifier DATA_PATH;
    @NotNull
    public static final String CONFIG_COMMENT_SOUNDS_RANDOM = "Should a random join sound be chosen(true) or should all of them play(false)";
    @NotNull
    private static final Component CHAT_PREFIX;
    
    private Constants() {
    }
    
    @NotNull
    public final Qualifier getDATA_PATH() {
        return Constants.DATA_PATH;
    }
    
    @NotNull
    public final Component getCHAT_PREFIX() {
        return Constants.CHAT_PREFIX;
    }
    
    private static final Unit CHAT_PREFIX$lambda$1$lambda$0(final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.append(Component.text("Announcer", TextColor.color(4713286)));
        $this$text.append(Component.text("Plus", TextColor.color(2946443), TextDecoration.ITALIC));
        $this$text.append(Component.newline());
        $this$text.append(Component.text("  Click for help", NamedTextColor.GRAY, TextDecoration.ITALIC));
        return Unit.INSTANCE;
    }
    
    private static final Unit CHAT_PREFIX$lambda$1(final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.append(Component.text("[", NamedTextColor.WHITE));
        $this$text.append(Component.text("A", TextColor.color(4713286)));
        $this$text.append(Component.text("P", TextColor.color(2946443)));
        $this$text.append(Component.text("]", NamedTextColor.WHITE));
        $this$text.append(Component.space());
        $this$text.hoverEvent((HoverEventSource<?>)ComponentDSLKt.text(Constants::CHAT_PREFIX$lambda$1$lambda$0));
        $this$text.clickEvent(ClickEvent.runCommand("/announcerplus help"));
        return Unit.INSTANCE;
    }
    
    static {
        INSTANCE = new Constants();
        DATA_PATH = new StringQualifier("data-path");
        CHAT_PREFIX = ComponentDSLKt.text(Constants::CHAT_PREFIX$lambda$1);
    }
}
