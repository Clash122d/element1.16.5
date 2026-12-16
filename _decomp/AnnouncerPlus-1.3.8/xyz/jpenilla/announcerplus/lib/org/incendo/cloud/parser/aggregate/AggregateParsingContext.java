// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate;

import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.MutableCloudKeyContainer;

@API(status = API.Status.STABLE)
public interface AggregateParsingContext<C> extends MutableCloudKeyContainer
{
    default <C> AggregateParsingContext<C> argumentContext(final AggregateParser<C, ?> parser) {
        return new AggregateParsingContextImpl<C>(parser);
    }
}
