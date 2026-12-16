// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import com.wimbli.WorldBorder.BorderData;
import com.wimbli.WorldBorder.Config;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CmdClear extends WBCmd
{
    public CmdClear() {
        final String s = "clear";
        this.permission = s;
        this.name = s;
        this.hasWorldNameInput = true;
        this.consoleRequiresWorldName = false;
        this.minParams = 0;
        this.maxParams = 1;
        this.addCmdExample(this.nameEmphasizedW() + "- remove border for this world.");
        this.addCmdExample(this.nameEmphasized() + "^all - remove border for all worlds.");
        this.helpText = "If run by an in-game player and [world] or \"all\" isn't specified, the world you are currently in is used.";
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, String worldName) {
        if (params.size() == 1 && params.get(0).equalsIgnoreCase("all")) {
            if (worldName != null) {
                this.sendErrorAndHelp(sender, "You should not specify a world with \"clear all\".");
                return;
            }
            Config.removeAllBorders();
            if (player != null) {
                sender.sendMessage("All borders have been cleared for all worlds.");
            }
        }
        else {
            if (worldName == null) {
                if (player == null) {
                    this.sendErrorAndHelp(sender, "You must specify a world name from console if not using \"clear all\".");
                    return;
                }
                worldName = player.getWorld().getName();
            }
            final BorderData border = Config.Border(worldName);
            if (border == null) {
                this.sendErrorAndHelp(sender, "This world (\"" + worldName + "\") does not have a border set.");
                return;
            }
            Config.removeBorder(worldName);
            if (player != null) {
                sender.sendMessage("Border cleared for world \"" + worldName + "\".");
            }
        }
    }
}
