// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.commands;

import me.jet315.antiafkpro.utils.Utils;
import org.bukkit.command.CommandSender;
import me.jet315.antiafkpro.JetsAntiAFKPro;

public class AboutCommand extends CommandExecutor
{
    private String userID;
    private JetsAntiAFKPro instance;
    
    public AboutCommand(final JetsAntiAFKPro instance) {
        this.userID = "1132902";
        this.instance = instance;
        this.setCommand("about");
        this.setLength(1);
        this.setBoth();
        this.setUsage("/playtime about");
        if (this.userID.contains("%%") || this.userID.equalsIgnoreCase("666")) {}
    }
    
    @Override
    public void execute(final CommandSender commandSender, final String[] array) {
        commandSender.sendMessage(Utils.translateColorCodes("&7&m---------------------------------"));
        commandSender.sendMessage(Utils.translateColorCodes("&7Plugin Name:&e " + this.instance.getDescription().getName()));
        commandSender.sendMessage(Utils.translateColorCodes("&7Plugin Version:&e " + this.instance.getDescription().getVersion()));
        commandSender.sendMessage(Utils.translateColorCodes("&7Author:&e " + this.instance.getDescription().getAuthors()));
        commandSender.sendMessage(Utils.translateColorCodes("&7Website:&e " + this.instance.getDescription().getWebsite()));
        commandSender.sendMessage(Utils.translateColorCodes("&cPlugin registered to:&4 https://www.spigotmc.org/members/" + this.userID));
        commandSender.sendMessage(Utils.translateColorCodes("&7&m---------------------------------"));
    }
}
