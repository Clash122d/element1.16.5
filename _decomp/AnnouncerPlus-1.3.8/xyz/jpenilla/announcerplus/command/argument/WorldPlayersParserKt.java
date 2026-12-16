// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command.argument;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import xyz.jpenilla.announcerplus.command.Commander;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004" }, d2 = { "worldPlayersParser", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ParserDescriptor;", "Lxyz/jpenilla/announcerplus/command/Commander;", "Lxyz/jpenilla/announcerplus/command/argument/WorldPlayers;", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nWorldPlayersParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorldPlayersParser.kt\nxyz/jpenilla/announcerplus/command/argument/WorldPlayersParserKt\n+ 2 ParserDescriptorExtensions.kt\norg/incendo/cloud/kotlin/extension/ParserDescriptorExtensionsKt\n*L\n1#1,64:1\n47#2:65\n39#2:66\n*S KotlinDebug\n*F\n+ 1 WorldPlayersParser.kt\nxyz/jpenilla/announcerplus/command/argument/WorldPlayersParserKt\n*L\n40#1:65\n40#1:66\n*E\n" })
public final class WorldPlayersParserKt
{
    @NotNull
    public static final ParserDescriptor<Commander, WorldPlayers> worldPlayersParser() {
        final ArgumentParser parser$iv = new WorldPlayersParser();
        final int $i$f$parserDescriptor = 0;
        final ArgumentParser $this$asDescriptor$iv$iv = parser$iv;
        final int $i$f$asDescriptor = 0;
        final ParserDescriptor<Object, WorldPlayers> of = (ParserDescriptor<Object, WorldPlayers>)ParserDescriptor.of((ArgumentParser<Commander, WorldPlayers>)$this$asDescriptor$iv$iv, WorldPlayers.class);
        Intrinsics.checkNotNullExpressionValue(of, "of(...)");
        return (ParserDescriptor<Commander, WorldPlayers>)of;
    }
}
