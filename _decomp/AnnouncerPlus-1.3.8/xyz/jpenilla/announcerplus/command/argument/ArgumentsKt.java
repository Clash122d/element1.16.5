// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command.argument;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.EnumParser;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.IntegerParser;
import xyz.jpenilla.announcerplus.command.Commander;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0010\n\u0000\u001a'\u0010\u0000\u001a#\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u00040\u0001¢\u0006\u0002\b\u0005\u001a'\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00070\u0001\"\u0010\b\u0000\u0010\u0007\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00070\bH\u0086\b¨\u0006\t" }, d2 = { "positiveInteger", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ParserDescriptor;", "Lxyz/jpenilla/announcerplus/command/Commander;", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "", "Lorg/checkerframework/checker/nullness/qual/NonNull;", "enum", "E", "", "AnnouncerPlus" })
public final class ArgumentsKt
{
    @NotNull
    public static final ParserDescriptor<Commander, Integer> positiveInteger() {
        final ParserDescriptor<Object, Integer> integerParser = (ParserDescriptor<Object, Integer>)IntegerParser.integerParser(1);
        Intrinsics.checkNotNullExpressionValue(integerParser, "integerParser(...)");
        return (ParserDescriptor<Commander, Integer>)integerParser;
    }
}
