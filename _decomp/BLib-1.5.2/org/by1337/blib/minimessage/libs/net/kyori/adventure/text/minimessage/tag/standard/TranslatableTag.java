// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.standard;

import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.TranslationArgument;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.TranslatableComponent;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.ParsingException;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.ComponentLike;
import java.util.List;
import java.util.Collections;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.Component;
import java.util.ArrayList;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.Tag;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.Context;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class TranslatableTag
{
    private static final String TR = "tr";
    private static final String TRANSLATE = "translate";
    private static final String LANG = "lang";
    static final TagResolver RESOLVER;
    
    private TranslatableTag() {
    }
    
    static Tag create(final ArgumentQueue args, final Context ctx) throws ParsingException {
        final String key = args.popOr("A translation key is required").value();
        List<Component> with;
        if (args.hasNext()) {
            with = new ArrayList<Component>();
            while (args.hasNext()) {
                with.add(ctx.deserialize(args.pop().value()));
            }
        }
        else {
            with = Collections.emptyList();
        }
        return Tag.inserting(Component.translatable(key, with));
    }
    
    @Nullable
    static Emitable claim(final Component input) {
        if (!(input instanceof TranslatableComponent) || ((TranslatableComponent)input).fallback() != null) {
            return null;
        }
        final TranslatableComponent tr = (TranslatableComponent)input;
        return emit -> {
            emit.tag("lang");
            emit.argument(tr.key());
            tr.arguments().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final TranslationArgument with = iterator.next();
                emit.argument(with.asComponent());
            }
        };
    }
    
    static {
        RESOLVER = SerializableResolver.claimingComponent(StandardTags.names("lang", "translate", "tr"), TranslatableTag::create, TranslatableTag::claim);
    }
}
