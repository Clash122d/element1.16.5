// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.actions;

import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import me.jet315.antiafkpro.manager.AFKPlayer;

public class CommandAction extends Action
{
    public CommandAction(final ActionType actionType, final String s) {
        super(actionType, s);
    }
    
    @Override
    public boolean execute(final AFKPlayer afkPlayer) {
        Bukkit.getServer().dispatchCommand((CommandSender)Bukkit.getConsoleSender(), this.getActionArgument(afkPlayer).replaceAll("%PLAYER%", afkPlayer.getPlayer().getName()));
        return true;
    }
}
