// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.commands;

import java.util.Collection;
import java.util.Set;
import java.util.List;

public interface CommandBase
{
    String getName();
    
    String[] getPermissions();
    
    List<String> getAliases();
    
    boolean isPlayerOnly();
    
    int getMinArgs();
    
    String getUsage();
    
    String getDescription();
    
    CommandBase addSubCommand(final CommandBase p0);
    
    CommandBase getSubCommand(final String p0);
    
    Set<String> getSubCommandNames();
    
    Collection<CommandBase> getSubCommands();
    
    CommandHandler getCommandHandler();
    
    TabCompleteHandler getTabCompleteHandler();
}
