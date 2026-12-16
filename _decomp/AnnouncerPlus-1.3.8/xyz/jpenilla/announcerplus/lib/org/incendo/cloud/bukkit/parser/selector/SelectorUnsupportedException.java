// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.selector;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;

@API(status = API.Status.STABLE, since = "2.0.0")
public final class SelectorUnsupportedException extends ParserException
{
    public SelectorUnsupportedException(final CommandContext<?> context, final Class<?> parser) {
        super(parser, context, BukkitCaptionKeys.ARGUMENT_PARSE_FAILURE_SELECTOR_UNSUPPORTED, new CaptionVariable[0]);
    }
}
