// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import org.apiguardian.api.API;

@FunctionalInterface
@API(status = API.Status.STABLE)
public interface CommandRegistrationHandler<C>
{
    default <C> CommandRegistrationHandler<C> nullCommandRegistrationHandler() {
        return new NullCommandRegistrationHandler<C>();
    }
    
    boolean registerCommand(final Command<C> command);
    
    @API(status = API.Status.STABLE)
    default void unregisterRootCommand(final CommandComponent<C> rootCommand) {
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public static final class NullCommandRegistrationHandler<C> implements CommandRegistrationHandler<C>
    {
        private NullCommandRegistrationHandler() {
        }
        
        @Override
        public boolean registerCommand(final Command<C> command) {
            return true;
        }
        
        @Override
        public void unregisterRootCommand(final CommandComponent<C> rootCommand) {
        }
    }
}
