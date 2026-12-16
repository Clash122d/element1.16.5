// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command;

import me.neznamy.tab.shared.TAB;
import java.util.ArrayList;
import java.util.List;

public class DisabledCommand
{
    public List<String> execute(final String[] args, final boolean hasReloadPermission, final boolean hasAdminPermission) {
        final List<String> messages = new ArrayList<String>();
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            if (hasReloadPermission) {
                TAB.getInstance().load();
                if (TAB.getInstance().isDisabled()) {
                    messages.add(TAB.getInstance().getConfiguration().reloadFailed.replace("%file%", TAB.getInstance().brokenFile));
                }
                else {
                    messages.add(TAB.getInstance().getConfiguration().translation.getString("reloaded"));
                }
            }
            else {
                messages.add(TAB.getInstance().getConfiguration().translation.getString("no_permission"));
            }
        }
        else if (hasAdminPermission) {
            final String command = TAB.getInstance().getPlatform().getSeparatorType().equals("world") ? "/tab" : "/btab";
            messages.add("&m                                                                                ");
            messages.add(" &cPlugin is disabled due to a broken configuration file (" + TAB.getInstance().brokenFile + "). Check console for more details.");
            messages.add(" &8>> &3&l" + command + " reload");
            messages.add("      - &7Reloads plugin and config");
            messages.add("&m                                                                                ");
        }
        return messages;
    }
}
