// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud;

import java.util.List;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@FunctionalInterface
public interface CommandFactory<C>
{
    List<Command<? extends C>> createCommands(final CommandManager<C> commandManager);
}
