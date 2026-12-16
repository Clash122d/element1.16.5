// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.standard;

import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.format.Style;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.QuotingOverride;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.ParsingException;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.format.StyleBuilderApplicable;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.event.ClickEvent;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.Tag;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.Context;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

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
