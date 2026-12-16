// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot.commands.subcommands.portal;

import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import com.sekwah.advancedportals.core.permissions.Permissions;
import java.util.Set;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import com.sekwah.advancedportals.spigot.importer.ConfigAccessor;
import com.sekwah.advancedportals.spigot.AdvancedPortalsPlugin;
import com.sekwah.advancedportals.spigot.importer.LegacyImporter;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.services.PortalServices;
import com.sekwah.advancedportals.core.services.DestinationServices;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import com.sekwah.advancedportals.core.commands.SubCommand;

public class ImportPortalSubCommand implements SubCommand
{
    @Inject
    private AdvancedPortalsCore portalsCore;
    @Inject
    DestinationServices destinationServices;
    @Inject
    PortalServices portalServices;
    @Inject
    ConfigRepository configRepo;
    
    @Override
    public void onCommand(final CommandSenderContainer sender, final String[] args) {
        if (args.length > 1 && "confirm".equals(args[1])) {
            sender.sendMessage(Lang.getPositivePrefix() + Lang.translateInsertVariables("command.portal.import.confirm", new Object[0]));
            final int destinations = LegacyImporter.importDestinations(this.destinationServices);
            final int portals = LegacyImporter.importPortals(this.portalServices);
            LegacyImporter.importConfig(this.configRepo);
            this.portalsCore.loadPortalConfig();
            this.portalServices.loadPortals();
            this.destinationServices.loadDestinations();
            sender.sendMessage(Lang.getPositivePrefix() + Lang.translateInsertVariables("command.portal.import.complete", portals, destinations));
            return;
        }
        sender.sendMessage(Lang.getPositivePrefix() + Lang.translateInsertVariables("command.portal.import", this.getPortalCount(), this.getDestinationCount()));
    }
    
    public int getDestinationCount() {
        final ConfigAccessor destiConfig = new ConfigAccessor(AdvancedPortalsPlugin.getInstance(), "destinations.yaml");
        final FileConfiguration config = destiConfig.getConfig();
        final Set<String> destiSet = config.getKeys(false);
        return destiSet.size();
    }
    
    public int getPortalCount() {
        final ConfigAccessor portalConfig = new ConfigAccessor(AdvancedPortalsPlugin.getInstance(), "portals.yaml");
        final FileConfiguration config = portalConfig.getConfig();
        final Set<String> portalSet = config.getKeys(false);
        return portalSet.size();
    }
    
    @Override
    public boolean hasPermission(final CommandSenderContainer sender) {
        return Permissions.IMPORT.hasPermission(sender);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSenderContainer sender, final String[] args) {
        return null;
    }
    
    @Override
    public String getBasicHelpText() {
        return Lang.translate("command.portal.import.help");
    }
    
    @Override
    public String getDetailedHelpText() {
        return Lang.translate("command.portal.import.detailedhelp");
    }
}
