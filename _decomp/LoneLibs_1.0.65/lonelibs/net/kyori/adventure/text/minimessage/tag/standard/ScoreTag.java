// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.minimessage.tag.standard;

import lonelibs.net.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import lonelibs.net.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import lonelibs.org.jetbrains.annotations.Nullable;
import lonelibs.net.kyori.adventure.text.ScoreComponent;
import lonelibs.net.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import lonelibs.net.kyori.adventure.text.minimessage.ParsingException;
import lonelibs.net.kyori.adventure.text.Component;
import lonelibs.net.kyori.adventure.text.minimessage.tag.Tag;
import lonelibs.net.kyori.adventure.text.minimessage.Context;
import lonelibs.net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import lonelibs.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class ScoreTag
{
    public static final String SCORE = "score";
    static final TagResolver RESOLVER;
    
    private ScoreTag() {
    }
    
    static Tag create(final ArgumentQueue args, final Context ctx) throws ParsingException {
        final String name = args.popOr("A scoreboard member name is required").value();
        final String objective = args.popOr("An objective name is required").value();
        return Tag.inserting(Component.score(name, objective));
    }
    
    @Nullable
    static Emitable emit(final Component component) {
        if (!(component instanceof ScoreComponent)) {
            return null;
        }
        final ScoreComponent score = (ScoreComponent)component;
        return emit -> emit.tag("score").argument(score.name()).argument(score.objective());
    }
    
    static {
        RESOLVER = SerializableResolver.claimingComponent("score", ScoreTag::create, ScoreTag::emit);
    }
}
