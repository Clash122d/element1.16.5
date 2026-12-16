// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import org.bukkit.plugin.Plugin;
import com.wimbli.WorldBorder.WorldBorder;
import com.wimbli.WorldBorder.WorldFillTask;
import org.bukkit.Bukkit;
import com.wimbli.WorldBorder.Config;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import com.wimbli.WorldBorder.CoordXZ;

public class CmdFill extends WBCmd
{
    private final int defaultPadding;
    private String fillWorld;
    private int fillFrequency;
    private int fillPadding;
    private boolean fillForceLoad;
    
    public CmdFill() {
        this.defaultPadding = CoordXZ.chunkToBlock(13);
        this.fillWorld = "";
        this.fillFrequency = 20;
        this.fillPadding = this.defaultPadding;
        this.fillForceLoad = false;
        final String s = "fill";
        this.permission = s;
        this.name = s;
        this.hasWorldNameInput = true;
        this.consoleRequiresWorldName = false;
        this.minParams = 0;
        this.maxParams = 3;
        this.addCmdExample(this.nameEmphasizedW() + "[freq] [pad] [force] - fill world to border.");
        this.helpText = "This command will generate missing world chunks inside your border. [freq] is the frequency of chunks per second that will be checked (default 20). [pad] is the number of blocks padding added beyond the border itself (default 208, to cover player visual range). [force] can be specified as true to force all chunks to be loaded even if they seem to be fully generated (default false).";
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, String worldName) {
        boolean confirm = false;
        if (!params.isEmpty()) {
            final String check = params.get(0).toLowerCase();
            if (check.equals("cancel") || check.equals("stop")) {
                if (!this.makeSureFillIsRunning(sender)) {
                    return;
                }
                sender.sendMessage(CmdFill.C_HEAD + "Cancelling the world map generation task.");
                this.fillDefaults();
                Config.StopFillTask();
                return;
            }
            else if (check.equals("pause")) {
                if (!this.makeSureFillIsRunning(sender)) {
                    return;
                }
                Config.fillTask.pause();
                sender.sendMessage(CmdFill.C_HEAD + "The world map generation task is now " + (Config.fillTask.isPaused() ? "" : "un") + "paused.");
                return;
            }
            else {
                confirm = check.equals("confirm");
            }
        }
        if (worldName == null && !confirm) {
            if (player == null) {
                this.sendErrorAndHelp(sender, "You must specify a world!");
                return;
            }
            worldName = player.getWorld().getName();
        }
        final String cmd = this.cmd(sender) + this.nameEmphasized() + CmdFill.C_CMD;
        if (Config.fillTask != null && Config.fillTask.valid()) {
            sender.sendMessage(CmdFill.C_ERR + "The world map generation task is already running.");
            sender.sendMessage(CmdFill.C_DESC + "You can cancel at any time with " + cmd + "cancel" + CmdFill.C_DESC + ", or pause/unpause with " + cmd + "pause" + CmdFill.C_DESC);
            return;
        }
        try {
            if (!params.isEmpty() && !confirm) {
                this.fillFrequency = Math.abs(Integer.parseInt(params.get(0)));
            }
            if (params.size() >= 2 && !confirm) {
                this.fillPadding = Math.abs(Integer.parseInt(params.get(1)));
            }
        }
        catch (final NumberFormatException ex) {
            this.sendErrorAndHelp(sender, "The frequency and padding values must be integers.");
            this.fillDefaults();
            return;
        }
        if (this.fillFrequency <= 0) {
            this.sendErrorAndHelp(sender, "The frequency value must be greater than zero.");
            this.fillDefaults();
            return;
        }
        if (params.size() == 3) {
            this.fillForceLoad = this.strAsBool(params.get(2));
        }
        if (worldName != null) {
            this.fillWorld = worldName;
        }
        if (confirm) {
            if (this.fillWorld.isEmpty()) {
                this.sendErrorAndHelp(sender, "You must first use this command successfully without confirming.");
                return;
            }
            if (player != null) {
                Config.log("Filling out world to border at the command of player \"" + player.getName() + "\".");
            }
            int ticks = 1;
            int repeats = 1;
            if (this.fillFrequency > 20) {
                repeats = this.fillFrequency / 20;
            }
            else {
                ticks = 20 / this.fillFrequency;
            }
            Config.log("world: " + this.fillWorld + "  padding: " + this.fillPadding + "  repeats: " + repeats + "  ticks: " + ticks);
            Config.fillTask = new WorldFillTask(Bukkit.getServer(), player, this.fillWorld, this.fillPadding, repeats, ticks, this.fillForceLoad);
            if (Config.fillTask.valid()) {
                final int task = Bukkit.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)WorldBorder.plugin, (Runnable)Config.fillTask, (long)ticks, (long)ticks);
                Config.fillTask.setTaskID(task);
                sender.sendMessage("WorldBorder map generation task for world \"" + this.fillWorld + "\" started.");
            }
            else {
                sender.sendMessage(CmdFill.C_ERR + "The world map generation task failed to start.");
            }
            this.fillDefaults();
        }
        else {
            if (this.fillWorld.isEmpty()) {
                this.sendErrorAndHelp(sender, "You must first specify a valid world.");
                return;
            }
            sender.sendMessage(CmdFill.C_HEAD + "World generation task is ready for world \"" + this.fillWorld + "\", attempting to process up to " + this.fillFrequency + " chunks per second (default 20). The map will be padded out " + this.fillPadding + " blocks beyond the border (default " + this.defaultPadding + "). Parts of the world which are already fully generated will be " + (this.fillForceLoad ? "loaded anyway." : "skipped."));
            sender.sendMessage(CmdFill.C_HEAD + "This process can take a very long time depending on the world's border size. Also, depending on the chunk processing rate, players will likely experience severe lag for the duration.");
            sender.sendMessage(CmdFill.C_DESC + "You should now use " + cmd + "confirm" + CmdFill.C_DESC + " to start the process.");
            sender.sendMessage(CmdFill.C_DESC + "You can cancel at any time with " + cmd + "cancel" + CmdFill.C_DESC + ", or pause/unpause with " + cmd + "pause" + CmdFill.C_DESC);
        }
    }
    
    private void fillDefaults() {
        this.fillWorld = "";
        this.fillFrequency = 20;
        this.fillPadding = this.defaultPadding;
        this.fillForceLoad = false;
    }
    
    private boolean makeSureFillIsRunning(final CommandSender sender) {
        if (Config.fillTask != null && Config.fillTask.valid()) {
            return true;
        }
        this.sendErrorAndHelp(sender, "The world map generation task is not currently running.");
        return false;
    }
}
