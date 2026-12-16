// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import java.util.function.Function;
import java.util.function.Predicate;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

public abstract class CommandSendListenerProvider implements Provider, Listener
{
    private final Filter commandFilter;
    
    protected CommandSendListenerProvider(final Filter commandFilter) {
        this.commandFilter = commandFilter;
    }
    
    protected final Predicate<String> filter(final Player player) {
        return this.commandFilter.apply(player);
    }
    
    public interface Filter extends Function<Player, Predicate<String>>
    {
    }
}
