// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.Config;
import org.bukkit.command.CommandSender;

public class CmdPreventSpawn extends WBCmd
{
    public CmdPreventSpawn() {
        final String s = "preventmobspawn";
        this.permission = s;
        this.name = s;
        final int n = 1;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "<on|off> - stop mob spawning past border.");
        this.helpText = "Default value: off. When enabled, this setting will prevent mobs from naturally spawning outside the world's border.";
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        sender.sendMessage(CmdPreventSpawn.C_HEAD + "Prevention of mob spawning outside the border is " + this.enabledColored(Config.preventMobSpawn()) + CmdPreventSpawn.C_HEAD);
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        Config.setPreventMobSpawn(this.strAsBool(params.get(0)));
        if (player != null) {
            Config.log((Config.preventMobSpawn() ? "Enabled" : "Disabled") + " preventmobspawn at the command of player \"" + player.getName() + "\".");
            this.cmdStatus(sender);
        }
    }
}
