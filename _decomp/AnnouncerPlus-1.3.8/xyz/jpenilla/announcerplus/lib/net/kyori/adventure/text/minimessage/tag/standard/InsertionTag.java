// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.tag.standard;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.Style;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.ParsingException;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.tag.Tag;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.Context;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class InsertionTag
{
    private static final String INSERTION = "insert";
    static final TagResolver RESOLVER;
    
    private InsertionTag() {
    }
    
    static Tag create(final ArgumentQueue args, final Context ctx) throws ParsingException {
        final String insertion = args.popOr("A value is required to produce an insertion component").value();
        return Tag.styling(b -> b.insertion(insertion));
    }
    
    static void emit(final String insertion, final TokenEmitter emitter) {
        emitter.tag("insert").argument(insertion);
    }
    
    static {
        RESOLVER = SerializableResolver.claimingStyle("insert", InsertionTag::create, StyleClaim.claim("insert", Style::insertion, InsertionTag::emit));
    }
}
