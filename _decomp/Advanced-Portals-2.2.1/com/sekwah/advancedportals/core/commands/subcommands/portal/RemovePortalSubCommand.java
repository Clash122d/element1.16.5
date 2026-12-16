// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands.subcommands.portal;

import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import com.sekwah.advancedportals.core.permissions.Permissions;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.services.PortalServices;
import com.sekwah.advancedportals.core.commands.SubCommand;

public class RemovePortalSubCommand implements SubCommand
{
    @Inject
    PortalServices portalServices;
    
    @Override
    public void onCommand(final CommandSenderContainer sender, final String[] args) {
        if (args.length > 1) {
            if (this.portalServices.removePortal(args[1], sender.getPlayerContainer())) {
                sender.sendMessage(Lang.getPositivePrefix() + Lang.translate("command.portal.remove.complete"));
            }
            else {
                sender.sendMessage(Lang.getNegativePrefix() + Lang.translate("command.portal.remove.error"));
            }
        }
        else {
            sender.sendMessage(Lang.translate("command.portal.remove.noname"));
        }
    }
    
    @Override
    public boolean hasPermission(final CommandSenderContainer sender) {
        return Permissions.REMOVE_PORTAL.hasPermission(sender);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSenderContainer sender, final String[] args) {
        return this.portalServices.getPortalNames();
    }
    
    @Override
    public String getBasicHelpText() {
        return Lang.translate("command.create.help");
    }
    
    @Override
    public String getDetailedHelpText() {
        return Lang.translate("command.create.detailedhelp");
    }
}
