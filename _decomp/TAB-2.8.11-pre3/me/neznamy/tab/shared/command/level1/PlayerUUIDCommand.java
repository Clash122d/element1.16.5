// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class PlayerUUIDCommand extends SubCommand
{
    public PlayerUUIDCommand() {
        super("playeruuid", null);
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        if (args.length > 1) {
            final String name = args[0];
            final TabPlayer changed = TAB.getInstance().getPlayer(name);
            if (changed == null) {
                this.sendMessage(sender, this.getTranslation("player_not_found"));
                return;
            }
            final String type = args[1].toLowerCase();
            final String value = this.buildArgument(Arrays.copyOfRange(args, 2, args.length));
            if (type.equals("remove")) {
                if (this.hasPermission(sender, "tab.remove")) {
                    TAB.getInstance().getConfiguration().config.set("Users." + changed.getUniqueId().toString(), null);
                    changed.forceRefresh();
                    this.sendMessage(sender, this.getTranslation("data_removed").replace("%category%", "player").replace("%value%", changed.getName() + "(" + changed.getUniqueId().toString() + ")"));
                }
                return;
            }
            for (final String property : this.allProperties) {
                if (type.equals(property)) {
                    if (this.hasPermission(sender, "tab.change." + property)) {
                        this.savePlayer(sender, changed, type, value);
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
    
    public void savePlayer(final TabPlayer sender, final TabPlayer player, final String type, final String value) {
        TAB.getInstance().getConfiguration().config.set("Users." + player.getUniqueId() + "." + type, (value.length() == 0) ? null : value);
        TAB.getInstance().getPlaceholderManager().checkForRegistration(value);
        player.forceRefresh();
        if (value.length() > 0) {
            this.sendMessage(sender, this.getTranslation("value_assigned").replace("%type%", type).replace("%value%", value).replace("%unit%", player.getName() + "(" + player.getUniqueId().toString() + ")").replace("%category%", "UUID"));
        }
        else {
            this.sendMessage(sender, this.getTranslation("value_removed").replace("%type%", type).replace("%unit%", player.getName() + "(" + player.getUniqueId().toString() + ")").replace("%category%", "UUID"));
        }
    }
    
    @Override
    public List<String> complete(final TabPlayer sender, final String[] arguments) {
        if (arguments.length == 1) {
            return this.getPlayers(arguments[0]);
        }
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
