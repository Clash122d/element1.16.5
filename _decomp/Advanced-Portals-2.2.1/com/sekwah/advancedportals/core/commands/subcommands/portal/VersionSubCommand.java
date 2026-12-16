// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands.subcommands.portal;

import java.util.List;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import com.sekwah.advancedportals.core.commands.SubCommand;

public class VersionSubCommand implements SubCommand
{
    @Override
    public void onCommand(final CommandSenderContainer sender, final String[] args) {
        sender.sendMessage(Lang.getPositivePrefix() + " Advanced Portals v2.2.1");
    }
    
    @Override
    public boolean hasPermission(final CommandSenderContainer sender) {
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSenderContainer sender, final String[] args) {
        return null;
    }
    
    @Override
    public String getBasicHelpText() {
        return Lang.translate("command.version.help");
    }
    
    @Override
    public String getDetailedHelpText() {
        return Lang.translate("command.version.help");
    }
}
