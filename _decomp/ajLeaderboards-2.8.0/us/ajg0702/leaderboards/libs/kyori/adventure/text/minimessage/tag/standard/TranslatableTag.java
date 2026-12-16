// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag.standard;

import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.TranslatableComponent;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.ParsingException;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.ComponentLike;
import java.util.List;
import java.util.Collections;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.Component;
import java.util.ArrayList;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag.Tag;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.Context;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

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
            tr.args().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Component with = iterator.next();
                emit.argument(with);
            }
        };
    }
    
    static {
        RESOLVER = SerializableResolver.claimingComponent(StandardTags.names("lang", "translate", "tr"), TranslatableTag::create, TranslatableTag::claim);
    }
}
