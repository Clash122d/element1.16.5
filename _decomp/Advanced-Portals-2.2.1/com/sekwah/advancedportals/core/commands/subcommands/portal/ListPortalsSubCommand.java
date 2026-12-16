// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands.subcommands.portal;

import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import com.sekwah.advancedportals.core.permissions.Permissions;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.services.PortalServices;
import com.sekwah.advancedportals.core.commands.SubCommand;

public class ListPortalsSubCommand implements SubCommand
{
    @Inject
    PortalServices portalServices;
    
    @Override
    public void onCommand(final CommandSenderContainer sender, final String[] args) {
        sender.sendMessage(Lang.getPositivePrefix() + Lang.translate("command.portal.list") + " " + (String)this.portalServices.getPortalNames().stream().sorted().collect((Collector<? super Object, ?, String>)Collectors.joining(", ")));
    }
    
    @Override
    public boolean hasPermission(final CommandSenderContainer sender) {
        return Permissions.LIST_PORTAL.hasPermission(sender);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSenderContainer sender, final String[] args) {
        return null;
    }
    
    @Override
    public String getBasicHelpText() {
        return Lang.translate("command.portal.list.help");
    }
    
    @Override
    public String getDetailedHelpText() {
        return Lang.translate("command.portal.list.help");
    }
}
