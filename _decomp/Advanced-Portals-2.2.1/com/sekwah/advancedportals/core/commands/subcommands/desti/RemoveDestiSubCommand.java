// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands.subcommands.desti;

import java.util.Collections;
import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import com.sekwah.advancedportals.core.permissions.Permissions;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.services.DestinationServices;
import com.sekwah.advancedportals.core.commands.SubCommand;

public class RemoveDestiSubCommand implements SubCommand
{
    @Inject
    DestinationServices destinationServices;
    
    @Override
    public void onCommand(final CommandSenderContainer sender, final String[] args) {
        if (args.length > 1) {
            if (this.destinationServices.removeDestination(args[1], sender.getPlayerContainer())) {
                sender.sendMessage(Lang.getPositivePrefix() + Lang.translate("command.destination.remove.complete"));
            }
            else {
                sender.sendMessage(Lang.getNegativePrefix() + Lang.translate("command.destination.remove.error"));
            }
        }
        else {
            sender.sendMessage(Lang.translate("command.destination.noname"));
        }
    }
    
    @Override
    public boolean hasPermission(final CommandSenderContainer sender) {
        return Permissions.REMOVE_DESTI.hasPermission(sender);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSenderContainer sender, final String[] args) {
        if (args.length > 2) {
            return Collections.emptyList();
        }
        final List<String> destiNames = this.destinationServices.getDestinationNames();
        Collections.sort(destiNames);
        return destiNames;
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
