// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.command.CommandSender;
import com.earth2me.essentials.IEssentialsModule;
import net.ess3.api.IEssentials;
import java.util.List;
import com.earth2me.essentials.CommandSource;
import org.bukkit.command.Command;
import com.earth2me.essentials.User;
import org.bukkit.Server;
import java.util.Map;

public interface IEssentialsCommand
{
    String getName();
    
    Map<String, String> getUsageStrings();
    
    void run(final Server server, final User user, final String commandLabel, final Command cmd, final String[] args) throws Exception;
    
    void run(final Server server, final CommandSource sender, final String commandLabel, final Command cmd, final String[] args) throws Exception;
    
    List<String> tabComplete(final Server server, final User user, final String commandLabel, final Command cmd, final String[] args);
    
    List<String> tabComplete(final Server server, final CommandSource sender, final String commandLabel, final Command cmd, final String[] args);
    
    void setEssentials(final IEssentials ess);
    
    void setEssentialsModule(final IEssentialsModule module);
    
    void showError(final CommandSender sender, final Throwable throwable, final String commandLabel);
}
