// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.function.Predicate;
import com.mojang.brigadier.tree.CommandNode;
import java.util.Collection;
import com.destroystokyo.paper.event.brigadier.AsyncPlayerSendCommandsEvent;
import net.ess3.provider.CommandSendListenerProvider;

public class PaperCommandSendListenerProvider extends CommandSendListenerProvider
{
    public PaperCommandSendListenerProvider(final Filter commandFilter) {
        super(commandFilter);
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onAsyncCommandSend(final AsyncPlayerSendCommandsEvent<?> event) {
        if (!event.isAsynchronous() && event.hasFiredAsync()) {
            return;
        }
        final Collection<? extends CommandNode<?>> children = event.getCommandNode().getChildren();
        final Predicate<String> filter = this.filter(event.getPlayer());
        children.removeIf(node -> filter.test(node.getName()));
    }
}
