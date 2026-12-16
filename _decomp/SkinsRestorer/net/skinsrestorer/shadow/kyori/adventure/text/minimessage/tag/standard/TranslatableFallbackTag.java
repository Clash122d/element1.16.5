// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.standard;

import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.Iterator;
import net.skinsrestorer.shadow.kyori.adventure.text.TranslationArgument;
import net.skinsrestorer.shadow.kyori.adventure.text.TranslatableComponent;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.ParsingException;
import net.skinsrestorer.shadow.kyori.adventure.text.ComponentLike;
import java.util.List;
import net.skinsrestorer.shadow.kyori.adventure.text.format.StyleBuilderApplicable;
import java.util.Collections;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import java.util.ArrayList;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.Tag;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.Context;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class TranslatableFallbackTag
{
    private static final String TR_OR = "tr_or";
    private static final String TRANSLATE_OR = "translate_or";
    private static final String LANG_OR = "lang_or";
    static final TagResolver RESOLVER;
    
    private TranslatableFallbackTag() {
    }
    
    static Tag create(final ArgumentQueue args, final Context ctx) throws ParsingException {
        final String key = args.popOr("A translation key is required").value();
        final String fallback = args.popOr("A fallback messages is required").value();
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
        return Tag.inserting(Component.translatable(key, fallback, with, new StyleBuilderApplicable[0]));
    }
    
    @Nullable
    static Emitable claim(final Component input) {
        if (!(input instanceof TranslatableComponent) || ((TranslatableComponent)input).fallback() == null) {
            return null;
        }
        final TranslatableComponent tr = (TranslatableComponent)input;
        return emit -> {
            emit.tag("lang_or");
            emit.argument(tr.key());
            emit.argument(tr.fallback());
            tr.arguments().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final TranslationArgument with = iterator.next();
                emit.argument(with.asComponent());
            }
        };
    }
    
    static {
        RESOLVER = SerializableResolver.claimingComponent(StandardTags.names("lang_or", "translate_or", "tr_or"), TranslatableFallbackTag::create, TranslatableFallbackTag::claim);
    }
}
