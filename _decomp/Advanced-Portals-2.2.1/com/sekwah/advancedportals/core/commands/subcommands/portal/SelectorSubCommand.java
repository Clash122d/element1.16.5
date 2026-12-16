// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands.subcommands.portal;

import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import com.sekwah.advancedportals.core.permissions.Permissions;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.commands.SubCommand;

public class SelectorSubCommand implements SubCommand
{
    @Inject
    private ConfigRepository configRepo;
    @Inject
    private AdvancedPortalsCore portalsCore;
    
    @Override
    public void onCommand(final CommandSenderContainer sender, final String[] args) {
        final PlayerContainer player = sender.getPlayerContainer();
        if (player == null) {
            sender.sendMessage(Lang.getNegativePrefix() + Lang.translate("command.playeronly"));
        }
        else {
            player.giveItem(this.configRepo.getSelectorMaterial(), "§e" + Lang.translate("items.selector.name"), "§r§7This wand with has the power to help", "§r§7 create portals bistowed upon it!", "", "§r§e" + Lang.translate("items.interact.left") + "§7: " + Lang.translateInsertVariables("items.selector.pos", "1"), "§r§e" + Lang.translate("items.interact.right") + "§7: " + Lang.translateInsertVariables("items.selector.pos", "2"));
            sender.sendMessage(Lang.getPositivePrefix() + Lang.translate("command.selector"));
        }
    }
    
    @Override
    public boolean hasPermission(final CommandSenderContainer sender) {
        return Permissions.SELECTOR.hasPermission(sender);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSenderContainer sender, final String[] args) {
        return null;
    }
    
    @Override
    public String getBasicHelpText() {
        return Lang.translate("command.selector.help");
    }
    
    @Override
    public String getDetailedHelpText() {
        return Lang.translate("command.selector.detailedhelp");
    }
}
