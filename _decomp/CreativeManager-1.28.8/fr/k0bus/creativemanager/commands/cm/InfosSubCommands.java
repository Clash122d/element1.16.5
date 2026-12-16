// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.commands.cm;

import org.bukkit.Bukkit;
import org.bukkit.conversations.Conversable;
import org.bukkit.command.CommandSender;
import fr.k0bus.creativemanager.CreativeManager;
import fr.k0bus.creativemanager.commands.SubCommands;

public class InfosSubCommands extends SubCommands
{
    public InfosSubCommands(final CreativeManager instance) {
        super(instance, "creativemanager.admin", true);
    }
    
    @Override
    protected void run(final CommandSender sender, final String[] args) {
        if (sender instanceof Conversable) {
            sender.sendMessage(CreativeManager.TAG + "§r");
            sender.sendMessage(CreativeManager.TAG + "§§l§7CM DEBUG §8>>§r §6Send me this when asking me some help");
            sender.sendMessage(CreativeManager.TAG + "§r");
            sender.sendMessage(CreativeManager.TAG + "§§l§7CM DEBUG §8>>§r §6" + this.plugin.getDescription().getName() + " version §7:§b " + this.plugin.getDescription().getVersion());
            sender.sendMessage(CreativeManager.TAG + "§§l§7CM DEBUG §8>>§r §6Server version §7:§b " + Bukkit.getVersion());
            sender.sendMessage(CreativeManager.TAG + "§§l§7CM DEBUG §8>>§r §6MC version §7:§b " + Bukkit.getBukkitVersion());
            sender.sendMessage(CreativeManager.TAG + "§r");
        }
    }
}
