// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.standard;

import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.format.Style;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.ParsingException;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.Tag;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.Context;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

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
