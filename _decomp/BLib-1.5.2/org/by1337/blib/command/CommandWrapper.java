// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command;

import org.bukkit.event.EventHandler;
import org.by1337.blib.hook.papi.PapiEscaper;
import com.destroystokyo.paper.event.brigadier.AsyncPlayerSendSuggestionsEvent;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.BLib;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import org.bukkit.plugin.Plugin;
import java.util.Set;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Listener;
import org.bukkit.command.defaults.BukkitCommand;

public class CommandWrapper extends BukkitCommand implements Listener
{
    private final Command<CommandSender> command;
    private final Set<String> allPossibleNames;
    private final Plugin plugin;
    private final boolean async;
    
    public CommandWrapper(final Command<CommandSender> command, final Plugin plugin) {
        super(command.getCommand());
        this.setAliases((List)command.getAliases().stream().toList());
        this.command = command;
        this.plugin = plugin;
        (this.allPossibleNames = new HashSet<String>()).addAll(command.getAliases());
        this.allPossibleNames.add(command.getCommand());
        this.async = command.allowAsync();
    }
    
    public void register() {
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, this.plugin);
        BLib.getApi().getBukkitCommandRegister().register(this);
    }
    
    public void unregister() {
        this.close();
    }
    
    public boolean execute(@NotNull final CommandSender sender, @NotNull final String commandLabel, @NotNull final String[] args) {
        try {
            this.command.process(sender, args);
            return true;
        }
        catch (final CommandException e) {
            BLib.getApi().getMessage().sendMsg(sender, e.getLocalizedMessage());
            return false;
        }
    }
    
    @NotNull
    public List<String> tabComplete(@NotNull final CommandSender sender, @NotNull final String alias, @NotNull final String[] args) throws IllegalArgumentException {
        return this.command.tabComplete(sender, args);
    }
    
    @EventHandler
    public void on(final AsyncPlayerSendSuggestionsEvent event) {
        if (event.isAsynchronous() && !this.async) {
            return;
        }
        final String input = PapiEscaper.escape(event.getBuffer());
        final StringReader reader = new StringReader(input);
        if (reader.hasNext() && reader.next() == '/') {
            final String cmd = reader.readToSpace();
            reader.pop();
            if (this.allPossibleNames.contains(cmd)) {
                event.setSuggestions(this.command.tabComplete((CommandSender)event.getPlayer(), reader));
            }
        }
    }
    
    public void close() {
        BLib.getApi().getBukkitCommandRegister().unregister(this);
        AsyncPlayerSendSuggestionsEvent.getHandlerList().unregister((Listener)this);
    }
}
