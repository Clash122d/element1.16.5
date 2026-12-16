// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor;

import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class AcceptingCommandPreprocessor<C> implements CommandPreprocessor<C>
{
    public static final String PROCESSED_INDICATOR_KEY = "__COMMAND_PRE_PROCESSED__";
    
    @Override
    public void accept(final CommandPreprocessingContext<C> context) {
        context.commandContext().store("__COMMAND_PRE_PROCESSED__", "true");
    }
}
