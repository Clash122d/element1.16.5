// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.cmd.tab;

import java.util.Iterator;
import org.bukkit.permissions.Permissible;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.Command;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import dev.geco.gsit.GSitMain;
import org.bukkit.command.TabCompleter;

public class GSitTabComplete implements TabCompleter
{
    private final GSitMain gSitMain;
    
    public GSitTabComplete(final GSitMain gSitMain) {
        this.gSitMain = gSitMain;
    }
    
    public List<String> onTabComplete(@NotNull final CommandSender sender, @NotNull final Command command, @NotNull final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            return new ArrayList<String>();
        }
        final List<String> complete = new ArrayList<String>();
        final List<String> completeStarted = new ArrayList<String>();
        if (args.length == 1) {
            if (this.gSitMain.getPermissionService().hasPermission((Permissible)sender, "SitToggle", "Sit.*") && !this.gSitMain.getConfigService().S_SITMATERIALS.isEmpty()) {
                complete.add("toggle");
            }
            if (this.gSitMain.getPermissionService().hasPermission((Permissible)sender, "PlayerSitToggle", "PlayerSit.*") && this.gSitMain.getConfigService().PS_ALLOW_SIT) {
                complete.add("playertoggle");
            }
            if (!args[args.length - 1].isEmpty()) {
                for (final String entry : complete) {
                    if (entry.toLowerCase().startsWith(args[args.length - 1].toLowerCase())) {
                        completeStarted.add(entry);
                    }
                }
                complete.clear();
            }
        }
        else if (args.length == 2) {
            if (this.gSitMain.getPermissionService().hasPermission((Permissible)sender, "SitToggle", "Sit.*") && args[0].equalsIgnoreCase("toggle") && !this.gSitMain.getConfigService().S_SITMATERIALS.isEmpty()) {
                complete.add("on");
                complete.add("off");
            }
            if (this.gSitMain.getPermissionService().hasPermission((Permissible)sender, "PlayerSitToggle", "PlayerSit.*") && args[0].equalsIgnoreCase("playertoggle") && this.gSitMain.getConfigService().PS_ALLOW_SIT) {
                complete.add("on");
                complete.add("off");
            }
            if (!args[args.length - 1].isEmpty()) {
                for (final String entry : complete) {
                    if (entry.toLowerCase().startsWith(args[args.length - 1].toLowerCase())) {
                        completeStarted.add(entry);
                    }
                }
                complete.clear();
            }
        }
        return complete.isEmpty() ? completeStarted : complete;
    }
}
