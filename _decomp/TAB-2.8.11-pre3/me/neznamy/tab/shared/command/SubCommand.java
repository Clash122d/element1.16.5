// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command;

import java.util.Iterator;
import java.util.ArrayList;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;
import java.util.HashMap;
import java.util.Arrays;
import java.util.Map;
import java.util.List;

public abstract class SubCommand
{
    protected final String[] allProperties;
    protected final List<String> extraProperties;
    private String name;
    private String permission;
    public Map<String, SubCommand> subcommands;
    
    public SubCommand(final String name, final String permission) {
        this.allProperties = new String[] { "tabprefix", "tabsuffix", "tagprefix", "tagsuffix", "customtabname", "abovename", "belowname", "customtagname" };
        this.extraProperties = Arrays.asList("abovename", "belowname", "customtagname");
        this.subcommands = new HashMap<String, SubCommand>();
        this.name = name;
        this.permission = permission;
    }
    
    public void registerSubCommand(final SubCommand subcommand) {
        this.subcommands.put(subcommand.getName(), subcommand);
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean hasPermission(final TabPlayer sender) {
        return this.hasPermission(sender, this.permission);
    }
    
    public boolean hasPermission(final TabPlayer sender, final String permission) {
        return permission == null || sender == null || sender.hasPermission("tab.admin") || sender.hasPermission(permission);
    }
    
    public void sendMessage(final TabPlayer sender, final String message) {
        if (message == null || message.length() == 0) {
            return;
        }
        if (sender != null) {
            sender.sendMessage(message, true);
        }
        else {
            TAB.getInstance().getPlatform().sendConsoleMessage(message, true);
        }
    }
    
    public void sendRawMessage(final TabPlayer sender, final String message) {
        if (message == null || message.length() == 0) {
            return;
        }
        if (sender != null) {
            sender.sendMessage(message, false);
        }
        else {
            TAB.getInstance().getPlatform().sendConsoleMessage(message, false);
        }
    }
    
    public List<String> getPlayers(final String nameStart) {
        final List<String> suggestions = new ArrayList<String>();
        for (final TabPlayer all : TAB.getInstance().getPlayers()) {
            if (all.getName().toLowerCase().startsWith(nameStart.toLowerCase())) {
                suggestions.add(all.getName());
            }
        }
        return suggestions;
    }
    
    public List<String> complete(final TabPlayer sender, final String[] arguments) {
        String argument;
        if (arguments.length == 0) {
            argument = "";
        }
        else {
            argument = arguments[0].toLowerCase();
        }
        if (arguments.length < 2) {
            final List<String> suggestions = new ArrayList<String>();
            for (final String subcommand : this.subcommands.keySet()) {
                if (subcommand.startsWith(argument)) {
                    suggestions.add(subcommand);
                }
            }
            return suggestions;
        }
        final SubCommand subcommand2 = this.subcommands.get(argument);
        if (subcommand2 != null) {
            return subcommand2.complete(sender, Arrays.copyOfRange(arguments, 1, arguments.length));
        }
        return new ArrayList<String>();
    }
    
    public String buildArgument(final String[] args) {
        String value = String.join(" ", (CharSequence[])args);
        if ((value.startsWith("\"") && value.endsWith("\"")) || (value.startsWith("'") && value.endsWith("'"))) {
            value = value.substring(1, value.length() - 1);
        }
        return value;
    }
    
    public String getTranslation(final String key) {
        return TAB.getInstance().getConfiguration().translation.getString(key);
    }
    
    public abstract void execute(final TabPlayer p0, final String[] p1);
}
