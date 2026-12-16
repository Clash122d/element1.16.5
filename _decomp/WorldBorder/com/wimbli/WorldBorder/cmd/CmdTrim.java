// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import org.bukkit.plugin.Plugin;
import com.wimbli.WorldBorder.WorldBorder;
import com.wimbli.WorldBorder.WorldTrimTask;
import org.bukkit.Bukkit;
import com.wimbli.WorldBorder.Config;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import com.wimbli.WorldBorder.CoordXZ;

public class CmdTrim extends WBCmd
{
    private final int defaultPadding;
    private String trimWorld;
    private int trimFrequency;
    private int trimPadding;
    
    public CmdTrim() {
        this.defaultPadding = CoordXZ.chunkToBlock(13);
        this.trimWorld = "";
        this.trimFrequency = 5000;
        this.trimPadding = this.defaultPadding;
        final String s = "trim";
        this.permission = s;
        this.name = s;
        this.hasWorldNameInput = true;
        this.consoleRequiresWorldName = false;
        this.minParams = 0;
        this.maxParams = 2;
        this.addCmdExample(this.nameEmphasizedW() + "[freq] [pad] - trim world outside of border.");
        this.helpText = "This command will remove chunks which are outside the world's border. [freq] is the frequency of chunks per second that will be checked (default 5000). [pad] is the number of blocks padding kept beyond the border itself (default 208, to cover player visual range).";
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, String worldName) {
        boolean confirm = false;
        if (!params.isEmpty()) {
            final String check = params.get(0).toLowerCase();
            if (check.equals("cancel") || check.equals("stop")) {
                if (!this.makeSureTrimIsRunning(sender)) {
                    return;
                }
                sender.sendMessage(CmdTrim.C_HEAD + "Cancelling the world map trimming task.");
                this.trimDefaults();
                Config.StopTrimTask();
                return;
            }
            else if (check.equals("pause")) {
                if (!this.makeSureTrimIsRunning(sender)) {
                    return;
                }
                Config.trimTask.pause();
                sender.sendMessage(CmdTrim.C_HEAD + "The world map trimming task is now " + (Config.trimTask.isPaused() ? "" : "un") + "paused.");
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
        final String cmd = this.cmd(sender) + this.nameEmphasized() + CmdTrim.C_CMD;
        if (Config.trimTask != null && Config.trimTask.valid()) {
            sender.sendMessage(CmdTrim.C_ERR + "The world map trimming task is already running.");
            sender.sendMessage(CmdTrim.C_DESC + "You can cancel at any time with " + cmd + "cancel" + CmdTrim.C_DESC + ", or pause/unpause with " + cmd + "pause" + CmdTrim.C_DESC);
            return;
        }
        try {
            if (!params.isEmpty() && !confirm) {
                this.trimFrequency = Math.abs(Integer.parseInt(params.get(0)));
            }
            if (params.size() >= 2 && !confirm) {
                this.trimPadding = Math.abs(Integer.parseInt(params.get(1)));
            }
        }
        catch (final NumberFormatException ex) {
            this.sendErrorAndHelp(sender, "The frequency and padding values must be integers.");
            this.trimDefaults();
            return;
        }
        if (this.trimFrequency <= 0) {
            this.sendErrorAndHelp(sender, "The frequency value must be greater than zero.");
            this.trimDefaults();
            return;
        }
        if (worldName != null) {
            this.trimWorld = worldName;
        }
        if (confirm) {
            if (this.trimWorld.isEmpty()) {
                this.sendErrorAndHelp(sender, "You must first use this command successfully without confirming.");
                return;
            }
            if (player != null) {
                Config.log("Trimming world beyond border at the command of player \"" + player.getName() + "\".");
            }
            int ticks = 1;
            int repeats = 1;
            if (this.trimFrequency > 20) {
                repeats = this.trimFrequency / 20;
            }
            else {
                ticks = 20 / this.trimFrequency;
            }
            Config.trimTask = new WorldTrimTask(Bukkit.getServer(), player, this.trimWorld, this.trimPadding, repeats);
            if (Config.trimTask.valid()) {
                final int task = Bukkit.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)WorldBorder.plugin, (Runnable)Config.trimTask, (long)ticks, (long)ticks);
                Config.trimTask.setTaskID(task);
                sender.sendMessage("WorldBorder map trimming task for world \"" + this.trimWorld + "\" started.");
            }
            else {
                sender.sendMessage(CmdTrim.C_ERR + "The world map trimming task failed to start.");
            }
            this.trimDefaults();
        }
        else {
            if (this.trimWorld.isEmpty()) {
                this.sendErrorAndHelp(sender, "You must first specify a valid world.");
                return;
            }
            sender.sendMessage(CmdTrim.C_HEAD + "World trimming task is ready for world \"" + this.trimWorld + "\", attempting to process up to " + this.trimFrequency + " chunks per second (default 20). The map will be trimmed past " + this.trimPadding + " blocks beyond the border (default " + this.defaultPadding + ").");
            sender.sendMessage(CmdTrim.C_HEAD + "This process can take a very long time depending on the world's overall size. Also, depending on the chunk processing rate, players may experience lag for the duration.");
            sender.sendMessage(CmdTrim.C_DESC + "You should now use " + cmd + "confirm" + CmdTrim.C_DESC + " to start the process.");
            sender.sendMessage(CmdTrim.C_DESC + "You can cancel at any time with " + cmd + "cancel" + CmdTrim.C_DESC + ", or pause/unpause with " + cmd + "pause" + CmdTrim.C_DESC);
        }
    }
    
    private void trimDefaults() {
        this.trimWorld = "";
        this.trimFrequency = 5000;
        this.trimPadding = this.defaultPadding;
    }
    
    private boolean makeSureTrimIsRunning(final CommandSender sender) {
        if (Config.trimTask != null && Config.trimTask.valid()) {
            return true;
        }
        this.sendErrorAndHelp(sender, "The world map trimming task is not currently running.");
        return false;
    }
}
