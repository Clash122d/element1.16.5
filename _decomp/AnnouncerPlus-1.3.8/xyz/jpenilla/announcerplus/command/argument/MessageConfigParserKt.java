// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command.argument;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import xyz.jpenilla.announcerplus.config.message.MessageConfig;
import xyz.jpenilla.announcerplus.command.Commander;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004" }, d2 = { "messageConfigParser", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ParserDescriptor;", "Lxyz/jpenilla/announcerplus/command/Commander;", "Lxyz/jpenilla/announcerplus/config/message/MessageConfig;", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nMessageConfigParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageConfigParser.kt\nxyz/jpenilla/announcerplus/command/argument/MessageConfigParserKt\n+ 2 ParserDescriptorExtensions.kt\norg/incendo/cloud/kotlin/extension/ParserDescriptorExtensionsKt\n*L\n1#1,69:1\n47#2:70\n39#2:71\n*S KotlinDebug\n*F\n+ 1 MessageConfigParser.kt\nxyz/jpenilla/announcerplus/command/argument/MessageConfigParserKt\n*L\n42#1:70\n42#1:71\n*E\n" })
public final class MessageConfigParserKt
{
    @NotNull
    public static final ParserDescriptor<Commander, MessageConfig> messageConfigParser() {
        final ArgumentParser parser$iv = new MessageConfigParser();
        final int $i$f$parserDescriptor = 0;
        final ArgumentParser $this$asDescriptor$iv$iv = parser$iv;
        final int $i$f$asDescriptor = 0;
        final ParserDescriptor<Object, MessageConfig> of = (ParserDescriptor<Object, MessageConfig>)ParserDescriptor.of((ArgumentParser<Commander, MessageConfig>)$this$asDescriptor$iv$iv, MessageConfig.class);
        Intrinsics.checkNotNullExpressionValue(of, "of(...)");
        return (ParserDescriptor<Commander, MessageConfig>)of;
    }
}
