// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.standard;

import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.serializer.SerializableResolver;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.serializer.StyleClaim;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.format.Style;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.serializer.TokenEmitter;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.ParsingException;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.Tag;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.Context;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.resolver.TagResolver;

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
