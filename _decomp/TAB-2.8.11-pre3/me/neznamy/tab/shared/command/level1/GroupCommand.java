// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import me.neznamy.tab.shared.TAB;
import java.util.Arrays;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class GroupCommand extends SubCommand
{
    public GroupCommand() {
        super("group", null);
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        if (args.length > 1) {
            final String group = args[0];
            final String type = args[1].toLowerCase();
            final String value = this.buildArgument(Arrays.copyOfRange(args, 2, args.length));
            if (type.equals("remove")) {
                if (this.hasPermission(sender, "tab.remove")) {
                    TAB.getInstance().getConfiguration().config.set("Groups." + group, null);
                    for (final TabPlayer pl : TAB.getInstance().getPlayers()) {
                        if (pl.getGroup().equals(group) || group.equals("_OTHER_")) {
                            pl.forceRefresh();
                        }
                    }
                    this.sendMessage(sender, this.getTranslation("data_removed").replace("%category%", "group").replace("%value%", group));
                }
                return;
            }
            for (final String property : this.allProperties) {
                if (type.equals(property)) {
                    if (this.hasPermission(sender, "tab.change." + property)) {
                        this.saveGroup(sender, group, type, value);
                        if (this.extraProperties.contains(property) && !TAB.getInstance().getFeatureManager().isFeatureEnabled("nametagx")) {
                            this.sendMessage(sender, this.getTranslation("unlimited_nametag_mode_not_enabled"));
                        }
                    }
                    else {
                        this.sendMessage(sender, this.getTranslation("no_permission"));
                    }
                    return;
                }
            }
        }
        this.sendMessage(sender, "&cSyntax&8: &3&l/tab &9group&3/&9player &3<name> &9<property> &3<value...>");
        this.sendMessage(sender, "&7Valid Properties are:");
        this.sendMessage(sender, " - &9tabprefix&3/&9tabsuffix&3/&9customtabname");
        this.sendMessage(sender, " - &9tagprefix&3/&9tagsuffix&3/&9customtagname");
        this.sendMessage(sender, " - &9belowname&3/&9abovename");
    }
    
    private void saveGroup(final TabPlayer sender, final String group, final String type, final String value) {
        TAB.getInstance().getConfiguration().config.set("Groups." + group.replace(".", "@#@") + "." + type, (value.length() == 0) ? null : value);
        TAB.getInstance().getPlaceholderManager().checkForRegistration(value);
        for (final TabPlayer pl : TAB.getInstance().getPlayers()) {
            if (pl.getGroup().equals(group) || group.equals("_OTHER_")) {
                pl.forceRefresh();
            }
        }
        if (value.length() > 0) {
            this.sendMessage(sender, this.getTranslation("value_assigned").replace("%type%", type).replace("%value%", value).replace("%unit%", group).replace("%category%", "group"));
        }
        else {
            this.sendMessage(sender, this.getTranslation("value_removed").replace("%type%", type).replace("%unit%", group).replace("%category%", "group"));
        }
    }
    
    @Override
    public List<String> complete(final TabPlayer sender, final String[] arguments) {
        final List<String> suggestions = new ArrayList<String>();
        if (arguments.length == 2) {
            for (final String property : this.allProperties) {
                if (property.startsWith(arguments[1].toLowerCase())) {
                    suggestions.add(property);
                }
            }
        }
        return suggestions;
    }
}
