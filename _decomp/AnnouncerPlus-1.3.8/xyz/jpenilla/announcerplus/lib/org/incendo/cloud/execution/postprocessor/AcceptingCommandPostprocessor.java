// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.postprocessor;

import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class AcceptingCommandPostprocessor<C> implements CommandPostprocessor<C>
{
    public static final String PROCESSED_INDICATOR_KEY = "__COMMAND_POST_PROCESSED__";
    
    @Override
    public void accept(final CommandPostprocessingContext<C> context) {
        context.commandContext().store("__COMMAND_POST_PROCESSED__", "true");
    }
}
