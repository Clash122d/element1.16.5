// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
final class NullCommandExecutionHandler<C> implements CommandExecutionHandler<C>
{
    static final CommandExecutionHandler<?> INSTANCE;
    
    @Override
    public void execute(final CommandContext<C> commandContext) {
    }
    
    static {
        INSTANCE = new NullCommandExecutionHandler<Object>();
    }
}
