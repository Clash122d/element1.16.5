// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag.standard;

import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.format.Style;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.internal.serializer.QuotingOverride;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.ParsingException;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.event.ClickEvent;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag.Tag;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.Context;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class ClickTag
{
    private static final String CLICK = "click";
    static final TagResolver RESOLVER;
    
    private ClickTag() {
    }
    
    static Tag create(final ArgumentQueue args, final Context ctx) throws ParsingException {
        final String actionName = args.popOr(() -> "A click tag requires an action of one of " + ClickEvent.Action.NAMES.keys()).lowerValue();
        final ClickEvent.Action action = ClickEvent.Action.NAMES.value(actionName);
        if (action == null) {
            throw ctx.newException("Unknown click event action '" + actionName + "'", args);
        }
        final String value = args.popOr("Click event actions require a value").value();
        return Tag.styling(ClickEvent.clickEvent(action, value));
    }
    
    static {
        RESOLVER = SerializableResolver.claimingStyle("click", ClickTag::create, StyleClaim.claim("click", Style::clickEvent, (event, emitter) -> emitter.tag("click").argument(ClickEvent.Action.NAMES.key(event.action())).argument(event.value(), QuotingOverride.QUOTED)));
    }
}
