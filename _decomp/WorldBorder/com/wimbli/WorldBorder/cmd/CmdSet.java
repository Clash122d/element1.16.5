// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import org.bukkit.Location;
import org.bukkit.World;
import com.wimbli.WorldBorder.Config;
import org.bukkit.Bukkit;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CmdSet extends WBCmd
{
    public CmdSet() {
        final String s = "set";
        this.permission = s;
        this.name = s;
        this.hasWorldNameInput = true;
        this.consoleRequiresWorldName = false;
        this.minParams = 1;
        this.maxParams = 4;
        this.addCmdExample(this.nameEmphasizedW() + "<radiusX> [radiusZ] <x> <z> - use x/z coords.");
        this.addCmdExample(this.nameEmphasizedW() + "<radiusX> [radiusZ] ^spawn - use spawn point.");
        this.addCmdExample(this.nameEmphasized() + "<radiusX> [radiusZ] - set border, centered on you.", true, false, true);
        this.addCmdExample(this.nameEmphasized() + "<radiusX> [radiusZ] ^player <name> - center on player.");
        this.helpText = "Set a border for a world, with several options for defining the center location. [world] is optional for players and defaults to the world the player is in. If [radiusZ] is not specified, the radiusX value will be used for both. The <x> and <z> coordinates can be decimal values (ex. 1.234).";
    }
    
    @Override
    public void execute(final CommandSender sender, Player player, final List<String> params, String worldName) {
        if (params.size() == 1 && player == null) {
            this.sendErrorAndHelp(sender, "You have not provided a sufficient number of parameters.");
            return;
        }
        if (worldName != null) {
            if (params.size() == 2 && !params.get(params.size() - 1).equalsIgnoreCase("spawn")) {
                this.sendErrorAndHelp(sender, "You have not provided a sufficient number of arguments.");
                return;
            }
            final World world = sender.getServer().getWorld(worldName);
            if (world == null) {
                if (params.get(params.size() - 1).equalsIgnoreCase("spawn")) {
                    this.sendErrorAndHelp(sender, "The world you specified (\"" + worldName + "\") could not be found on the server, so the spawn point cannot be determined.");
                    return;
                }
                sender.sendMessage("The world you specified (\"" + worldName + "\") could not be found on the server, but data for it will be stored anyway.");
            }
        }
        else {
            if (player == null) {
                if (!params.get(params.size() - 2).equalsIgnoreCase("player")) {
                    this.sendErrorAndHelp(sender, "You must specify a world name from console if not specifying a player name.");
                    return;
                }
                player = Bukkit.getPlayer((String)params.get(params.size() - 1));
                if (player == null || !player.isOnline()) {
                    this.sendErrorAndHelp(sender, "The player you specified (\"" + (String)params.get(params.size() - 1) + "\") does not appear to be online.");
                    return;
                }
            }
            worldName = player.getWorld().getName();
        }
        int radiusCount = params.size();
        double x;
        double z;
        int radiusX;
        int radiusZ;
        try {
            if (params.get(params.size() - 1).equalsIgnoreCase("spawn")) {
                final Location loc = sender.getServer().getWorld(worldName).getSpawnLocation();
                x = loc.getX();
                z = loc.getZ();
                --radiusCount;
            }
            else if (params.size() > 2 && params.get(params.size() - 2).equalsIgnoreCase("player")) {
                final Player playerT = Bukkit.getPlayer((String)params.get(params.size() - 1));
                if (playerT == null || !playerT.isOnline()) {
                    this.sendErrorAndHelp(sender, "The player you specified (\"" + (String)params.get(params.size() - 1) + "\") does not appear to be online.");
                    return;
                }
                worldName = playerT.getWorld().getName();
                x = playerT.getLocation().getX();
                z = playerT.getLocation().getZ();
                radiusCount -= 2;
            }
            else if (player == null || radiusCount > 2) {
                x = Double.parseDouble(params.get(params.size() - 2));
                z = Double.parseDouble(params.get(params.size() - 1));
                radiusCount -= 2;
            }
            else {
                x = player.getLocation().getX();
                z = player.getLocation().getZ();
            }
            radiusX = Integer.parseInt(params.get(0));
            if (radiusCount < 2) {
                radiusZ = radiusX;
            }
            else {
                radiusZ = Integer.parseInt(params.get(1));
            }
            if (radiusX < Config.KnockBack() || radiusZ < Config.KnockBack()) {
                this.sendErrorAndHelp(sender, "Radius value(s) must be more than the knockback distance.");
                return;
            }
        }
        catch (final NumberFormatException ex) {
            this.sendErrorAndHelp(sender, "Radius value(s) must be integers and x and z values must be numerical.");
            return;
        }
        Config.setBorder(worldName, radiusX, radiusZ, x, z);
        sender.sendMessage("Border has been set. " + Config.BorderDescription(worldName));
    }
}
