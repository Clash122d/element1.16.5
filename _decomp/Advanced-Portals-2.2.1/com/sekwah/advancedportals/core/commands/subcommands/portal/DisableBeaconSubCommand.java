// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands.subcommands.portal;

import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import com.sekwah.advancedportals.core.permissions.Permissions;
import com.sekwah.advancedportals.core.portal.AdvancedPortal;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.services.PortalServices;
import com.sekwah.advancedportals.core.commands.SubCommand;

public class DisableBeaconSubCommand implements SubCommand
{
    @Inject
    PortalServices portalServices;
    
    @Override
    public void onCommand(final CommandSenderContainer sender, final String[] args) {
        if (args.length > 1) {
            final String portalName = args[1];
            final AdvancedPortal portal = this.portalServices.getPortal(portalName);
            if (portal == null) {
                sender.sendMessage(Lang.getNegativePrefix() + Lang.translateInsertVariables("command.portal.disablebeacon.notfound", portalName));
                return;
            }
            sender.sendMessage(Lang.getPositivePrefix() + Lang.translateInsertVariables("command.portal.disablebeacon.complete", portalName));
            sender.getPlayerContainer().getWorld().disableBeacon(portal);
        }
        else {
            sender.sendMessage(Lang.getNegativePrefix() + Lang.translate("command.portal.disablebeacon.noname"));
        }
    }
    
    @Override
    public boolean hasPermission(final CommandSenderContainer sender) {
        return Permissions.DISABLE_BEACON.hasPermission(sender);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSenderContainer sender, final String[] args) {
        return this.portalServices.getPortalNames();
    }
    
    @Override
    public String getBasicHelpText() {
        return Lang.translate("command.portal.disablebeacon.help");
    }
    
    @Override
    public String getDetailedHelpText() {
        return Lang.translate("command.portal.disablebeacon.help");
    }
}
