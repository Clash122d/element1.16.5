// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bean;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.meta.CommandMeta;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.CommandExecutionHandler;

@API(status = API.Status.STABLE)
public abstract class CommandBean<C> implements CommandExecutionHandler<C>, CommandFactory<C>
{
    protected CommandBean() {
    }
    
    @Override
    public List<Command<? extends C>> createCommands(final CommandManager<C> commandManager) {
        final Command.Builder<C> builder = commandManager.commandBuilder(this.properties().name(), this.properties().aliases(), this.meta()).handler(this);
        return Collections.singletonList(this.configure(builder).build());
    }
    
    protected CommandMeta meta() {
        return CommandMeta.builder().build();
    }
    
    protected abstract CommandProperties properties();
    
    protected abstract Command.Builder<? extends C> configure(final Command.Builder<C> builder);
    
    @Override
    public void execute(final CommandContext<C> commandContext) {
    }
}
