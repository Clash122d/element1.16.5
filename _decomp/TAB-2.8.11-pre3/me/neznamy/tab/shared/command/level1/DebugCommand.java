// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import java.util.ArrayList;
import me.neznamy.tab.shared.Property;
import java.util.Iterator;
import me.neznamy.tab.shared.features.NameTag;
import java.util.Collection;
import com.google.common.collect.Lists;
import java.util.List;
import me.neznamy.tab.shared.features.Playerlist;
import java.util.Arrays;
import me.neznamy.tab.shared.features.sorting.types.SortingType;
import me.neznamy.tab.shared.features.GroupRefresher;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class DebugCommand extends SubCommand
{
    public DebugCommand() {
        super("debug", "tab.debug");
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        TabPlayer analyzed = null;
        if (args.length > 0) {
            analyzed = TAB.getInstance().getPlayer(args[0]);
            if (analyzed == null) {
                this.sendMessage(sender, this.getTranslation("player_not_found"));
                return;
            }
        }
        if (analyzed == null && sender != null) {
            analyzed = TAB.getInstance().getPlayer(sender.getUniqueId());
        }
        this.debug(sender, analyzed);
    }
    
    private void debug(final TabPlayer sender, final TabPlayer analyzed) {
        final TAB tab = TAB.getInstance();
        final GroupRefresher group = (GroupRefresher)tab.getFeatureManager().getFeature("group");
        this.sendMessage(sender, "&3[TAB] &a&lShowing debug information");
        this.sendMessage(sender, "&7&m>-------------------------------<");
        this.sendMessage(sender, "&6Server version: &a" + tab.getPlatform().getServerVersion());
        this.sendMessage(sender, "&6Plugin version: &a" + tab.getPluginVersion() + (tab.isPremium() ? " Premium" : ""));
        if (tab.getErrorManager().errorLog.exists()) {
            this.sendMessage(sender, "&6" + tab.getErrorManager().errorLog.getPath() + " size: &c" + tab.getErrorManager().errorLog.length() / 1024L + "KB");
        }
        this.sendMessage(sender, "&6Permission plugin: &a" + tab.getPermissionPlugin().getName());
        if (group.groupsByPermissions) {
            this.sendMessage(sender, "&6Permission group choice logic: &8&mPrimary group&8 / &r&8&mChoose from list&8 / &aPermissions");
        }
        else if (group.usePrimaryGroup) {
            this.sendMessage(sender, "&6Permission group choice logic: &aPrimary group&8 / &r&8&mChoose from list&8 / &r&8&mPermissions");
        }
        else {
            this.sendMessage(sender, "&6Permission group choice logic: &8&mPrimary group&r&8 / &aChoose from list&8 / &r&8&mPermissions");
        }
        final NameTag nametag = tab.getFeatureManager().getNameTagFeature();
        String sortingType;
        if (nametag != null) {
            if (tab.isPremium()) {
                sortingType = nametag.sorting.typesToString();
                if (sortingType.contains("PLACEHOLDER")) {
                    sortingType = sortingType + " - " + nametag.sorting.sortingPlaceholder;
                }
            }
            else if (nametag.sorting.sorting.get(0).getClass().getSimpleName().equals("GroupPermission")) {
                sortingType = "Permissions &c(this option was enabled by user, it is disabled by default!)";
            }
            else {
                sortingType = "Groups";
            }
        }
        else {
            sortingType = "&cDISABLED";
        }
        this.sendMessage(sender, "&6Sorting system: &a" + sortingType);
        this.sendMessage(sender, "&7&m>-------------------------------<");
        if (analyzed == null) {
            return;
        }
        this.sendMessage(sender, "&ePlayer: &a" + analyzed.getName());
        if (group.groupsByPermissions) {
            this.sendMessage(sender, "&eHighest permission for group: &a" + analyzed.getGroup());
        }
        else if (group.usePrimaryGroup) {
            this.sendMessage(sender, "&ePrimary permission group: &a" + analyzed.getGroup());
        }
        else {
            try {
                this.sendMessage(sender, "&eFull permission group list: &a" + Arrays.toString(tab.getPermissionPlugin().getAllGroups(analyzed)));
            }
            catch (final Throwable e) {
                this.sendMessage(sender, "&eFull permission group list: &a[]");
            }
            this.sendMessage(sender, "&eChosen group: &a" + analyzed.getGroup());
        }
        if (nametag != null) {
            if (tab.getFeatureManager().getNameTagFeature().isDisabledWorld(analyzed.getWorldName())) {
                this.sendMessage(sender, "&eTeam name: &cSorting disabled in player's " + tab.getPlatform().getSeparatorType());
            }
            else {
                this.sendMessage(sender, "&eTeam name: &a" + analyzed.getTeamName());
                if (analyzed.getTeamNameNote() != null) {
                    this.sendMessage(sender, "&eTeam name note: &a" + analyzed.getTeamNameNote());
                }
            }
        }
        if (tab.getFeatureManager().isFeatureEnabled("playerlist")) {
            final Playerlist playerlist = (Playerlist)tab.getFeatureManager().getFeature("playerlist");
            final boolean disabledPlayerlist = playerlist.isDisabledWorld(playerlist.disabledWorlds, analyzed.getWorldName());
            this.showProperty(sender, analyzed, "tabprefix", disabledPlayerlist);
            this.showProperty(sender, analyzed, "tabsuffix", disabledPlayerlist);
            this.showProperty(sender, analyzed, "customtabname", disabledPlayerlist);
        }
        else {
            this.sendMessage(sender, "&atabprefix: &cDisabled");
            this.sendMessage(sender, "&atabsuffix: &cDisabled");
            this.sendMessage(sender, "&atabname: &cDisabled");
        }
        if (tab.getFeatureManager().getNameTagFeature() != null) {
            final boolean disabledNametags = tab.getFeatureManager().getNameTagFeature().isDisabledWorld(analyzed.getWorldName());
            this.showProperty(sender, analyzed, "tagprefix", disabledNametags);
            this.showProperty(sender, analyzed, "tagsuffix", disabledNametags);
            if (tab.getFeatureManager().isFeatureEnabled("nametagx")) {
                this.showProperty(sender, analyzed, "customtagname", disabledNametags);
                List<Object> lines;
                if (tab.isPremium()) {
                    lines = Lists.newArrayList((Iterable)tab.getConfiguration().premiumconfig.getObject("unlimited-nametag-mode-dynamic-lines"));
                    lines.addAll(tab.getConfiguration().premiumconfig.getConfigurationSection("unlimited-nametag-mode-static-lines").keySet());
                }
                else {
                    lines = Arrays.asList("belowname", "nametag", "abovename");
                }
                for (final Object line : lines) {
                    if (line.toString().equals("nametag")) {
                        continue;
                    }
                    this.showProperty(sender, analyzed, line + "", disabledNametags);
                }
            }
        }
        else {
            this.sendMessage(sender, "&atagprefix: &cDisabled");
            this.sendMessage(sender, "&atagsuffix: &cDisabled");
        }
    }
    
    private void showProperty(final TabPlayer sender, final TabPlayer analyzed, final String property, final boolean disabled) {
        if (disabled) {
            this.sendMessage(sender, "&a" + property + ": &cDisabled in player's " + TAB.getInstance().getPlatform().getSeparatorType());
        }
        else {
            final Property pr = analyzed.getProperty(property);
            final String rawValue = pr.getCurrentRawValue().replace('§', '&');
            final String value = TAB.getInstance().getPlaceholderManager().color("&a" + property + ": &e\"&r%rawValue%&r&e\" &7(" + rawValue.length() + ") &9(Source: " + pr.getSource() + ")").replace("%rawValue%", rawValue);
            this.sendRawMessage(sender, value);
        }
    }
    
    @Override
    public List<String> complete(final TabPlayer sender, final String[] arguments) {
        return (arguments.length == 1) ? this.getPlayers(arguments[0]) : new ArrayList<String>();
    }
}
