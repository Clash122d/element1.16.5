// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.command.CommandSender;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class qM extends qF
{
    public qM(final Plugin plugin, final qf qf) {
        super(plugin, qf);
    }
    
    @Override
    public String getName() {
        return "no-host";
    }
    
    @Override
    public String af(final boolean b) {
        return null;
    }
    
    @Override
    public void bA(final Player player) {
        if (!this.bC(player)) {
            return;
        }
        ru.n(player, ChatColor.RED + "Warning: you selected " + ChatColor.YELLOW + "no-host " + ChatColor.RED + "in config.yml. The resourcepack is not hosted anywhere.\nPlease enable one of the different options in config.yml.");
    }
    
    @Override
    public void nJ() {
    }
    
    @Override
    public void a(final Runnable runnable, final CommandSender commandSender) {
        if (runnable != null) {
            runnable.run();
        }
    }
}
