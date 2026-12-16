// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.ess3.provider.KnownCommandsProvider;
import java.util.Iterator;
import org.bukkit.command.PluginIdentifiableCommand;
import java.util.logging.Level;
import java.util.ArrayList;
import java.util.Locale;
import org.bukkit.plugin.Plugin;
import java.util.HashMap;
import org.bukkit.command.Command;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

public class AlternativeCommandsHandler
{
    private final transient Map<String, List<WeakReference<Command>>> altCommands;
    private final transient Map<String, String> disabledList;
    private final transient IEssentials ess;
    
    public AlternativeCommandsHandler(final IEssentials ess) {
        this.altCommands = new HashMap<String, List<WeakReference<Command>>>();
        this.disabledList = new HashMap<String, String>();
        this.ess = ess;
        for (final Plugin plugin : ess.getServer().getPluginManager().getPlugins()) {
            if (plugin.isEnabled()) {
                this.addPlugin(plugin);
            }
        }
    }
    
    public final void addPlugin(final Plugin plugin) {
        if (plugin.getDescription().getMain().contains("com.earth2me.essentials") || plugin.getDescription().getMain().contains("net.essentialsx")) {
            return;
        }
        for (final Map.Entry<String, Command> entry : this.getPluginCommands(plugin)) {
            final String[] commandSplit = entry.getKey().split(":", 2);
            final String commandName = (commandSplit.length > 1) ? commandSplit[1] : entry.getKey();
            final Command command = entry.getValue();
            final List<WeakReference<Command>> pluginCommands = this.altCommands.computeIfAbsent(commandName.toLowerCase(Locale.ENGLISH), k -> new ArrayList());
            boolean found = false;
            final Iterator<WeakReference<Command>> pluginCmdIterator = pluginCommands.iterator();
            while (pluginCmdIterator.hasNext()) {
                final Command cmd = pluginCmdIterator.next().get();
                if (cmd == null) {
                    if (this.ess.getSettings().isDebug()) {
                        this.ess.getLogger().log(Level.INFO, "Essentials: Alternative command for " + commandName + " removed due to garbage collection");
                    }
                    pluginCmdIterator.remove();
                }
                else {
                    if (((PluginIdentifiableCommand)cmd).getPlugin().equals((Object)plugin)) {
                        found = true;
                        break;
                    }
                    continue;
                }
            }
            if (!found) {
                pluginCommands.add(new WeakReference<Command>(command));
            }
        }
    }
    
    private List<Map.Entry<String, Command>> getPluginCommands(final Plugin plugin) {
        final Map<String, Command> commands = new HashMap<String, Command>();
        for (final Map.Entry<String, Command> entry : this.ess.provider(KnownCommandsProvider.class).getKnownCommands().entrySet()) {
            if (entry.getValue() instanceof PluginIdentifiableCommand && ((PluginIdentifiableCommand)entry.getValue()).getPlugin().equals((Object)plugin)) {
                commands.put(entry.getKey(), entry.getValue());
            }
        }
        return commands.entrySet().stream().sorted((o1, o2) -> {
            if (o1.getKey().contains(":") && !o2.getKey().contains(":")) {
                return 1;
            }
            else if (!o1.getKey().contains(":") && o2.getKey().contains(":")) {
                return -1;
            }
            else {
                return 0;
            }
        }).collect((Collector<? super Object, ?, List<Map.Entry<String, Command>>>)Collectors.toList());
    }
    
    public void removePlugin(final Plugin plugin) {
        final Iterator<Map.Entry<String, List<WeakReference<Command>>>> iterator = this.altCommands.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<String, List<WeakReference<Command>>> entry = iterator.next();
            final Iterator<WeakReference<Command>> commands = entry.getValue().iterator();
            while (commands.hasNext()) {
                final Command pc = commands.next().get();
                if (pc instanceof PluginIdentifiableCommand && !((PluginIdentifiableCommand)pc).getPlugin().equals((Object)plugin)) {
                    continue;
                }
                commands.remove();
            }
            if (entry.getValue().isEmpty()) {
                iterator.remove();
            }
        }
    }
    
    public Command getAlternative(final String label) {
        final List<WeakReference<Command>> commands = this.altCommands.get(label);
        if (commands == null || commands.isEmpty()) {
            return null;
        }
        if (commands.size() == 1) {
            return commands.get(0).get();
        }
        final Iterator<WeakReference<Command>> iterator = commands.iterator();
        while (iterator.hasNext()) {
            final Command cmd = iterator.next().get();
            if (cmd == null) {
                iterator.remove();
            }
            else {
                if (cmd.getName().equalsIgnoreCase(label)) {
                    return cmd;
                }
                continue;
            }
        }
        return commands.get(0).get();
    }
    
    public void executed(final String label, final Command pc) {
        if (pc instanceof PluginIdentifiableCommand) {
            final String altString = ((PluginIdentifiableCommand)pc).getPlugin().getName() + ":" + pc.getName();
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.INFO, "Essentials: Alternative command " + label + " found, using " + altString);
            }
            this.disabledList.put(label, altString);
        }
    }
    
    public Map<String, String> disabledCommands() {
        return this.disabledList;
    }
}
