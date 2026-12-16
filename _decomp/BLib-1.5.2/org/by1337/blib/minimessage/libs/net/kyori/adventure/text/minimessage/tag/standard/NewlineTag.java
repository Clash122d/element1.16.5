// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.standard;

import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.ParsingException;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.Component;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.Tag;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.Context;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class NewlineTag
{
    private static final String BR = "br";
    private static final String NEWLINE = "newline";
    static final TagResolver RESOLVER;
    
    private NewlineTag() {
    }
    
    static Tag create(final ArgumentQueue args, final Context ctx) throws ParsingException {
        return Tag.selfClosingInserting(Component.newline());
    }
    
    @Nullable
    static Emitable claimComponent(final Component input) {
        if (Component.newline().equals(input)) {
            return emit -> emit.selfClosingTag("br");
        }
        return null;
    }
    
    static {
        RESOLVER = SerializableResolver.claimingComponent(StandardTags.names("newline", "br"), NewlineTag::create, NewlineTag::claimComponent);
    }
}
