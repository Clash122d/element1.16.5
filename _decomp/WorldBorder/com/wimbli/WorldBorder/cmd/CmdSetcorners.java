// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import org.bukkit.World;
import com.wimbli.WorldBorder.Config;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CmdSetcorners extends WBCmd
{
    public CmdSetcorners() {
        this.name = "setcorners";
        this.permission = "set";
        this.hasWorldNameInput = true;
        final int n = 4;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasizedW() + "<x1> <z1> <x2> <z2> - corner coords.");
        this.helpText = "This is an alternate way to set a border, by specifying the X and Z coordinates of two opposite corners of the border area ((x1, z1) to (x2, z2)). [world] is optional for players and defaults to the world the player is in.";
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, String worldName) {
        if (worldName == null) {
            worldName = player.getWorld().getName();
        }
        else {
            final World worldTest = sender.getServer().getWorld(worldName);
            if (worldTest == null) {
                sender.sendMessage("The world you specified (\"" + worldName + "\") could not be found on the server, but data for it will be stored anyway.");
            }
        }
        try {
            final double x1 = Double.parseDouble(params.get(0));
            final double z1 = Double.parseDouble(params.get(1));
            final double x2 = Double.parseDouble(params.get(2));
            final double z2 = Double.parseDouble(params.get(3));
            Config.setBorderCorners(worldName, x1, z1, x2, z2);
        }
        catch (final NumberFormatException ex) {
            this.sendErrorAndHelp(sender, "The x1, z1, x2, and z2 coordinate values must be numerical.");
            return;
        }
        if (player != null) {
            sender.sendMessage("Border has been set. " + Config.BorderDescription(worldName));
        }
    }
}
