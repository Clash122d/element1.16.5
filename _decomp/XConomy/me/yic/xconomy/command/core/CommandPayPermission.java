// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.command.core;

import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.info.MessageConfig;
import me.yic.xconomy.data.DataCon;
import java.util.UUID;
import me.yic.xconomy.info.PermissionINFO;
import me.yic.xconomy.adapter.comp.CSender;

public class CommandPayPermission extends CommandCore
{
    public static boolean onCommand(final CSender sender, final String[] args) {
        if (sender.isOp() || sender.hasPermission("xconomy.admin.permission")) {
            if (args.length == 3 && args[0].equalsIgnoreCase("set")) {
                if (args[2].equalsIgnoreCase("true") || args[2].equalsIgnoreCase("false")) {
                    final boolean vv = !args[2].equalsIgnoreCase("false");
                    if (args[1].equalsIgnoreCase("*")) {
                        PermissionINFO.globalpayment = vv;
                        CommandCore.sendMessages(sender, CommandCore.translateColorCodes("global_permissions_change").replace("%permission%", "pay").replace("%value%", args[2]));
                        CommandCore.syncpr(1, null, vv);
                    }
                    else {
                        final PlayerData pd = DataCon.getPlayerData(args[1]);
                        if (pd == null) {
                            CommandCore.sendMessages(sender, CommandPayPermission.PREFIX + CommandCore.translateColorCodes(MessageConfig.NO_ACCOUNT));
                        }
                        else {
                            final UUID targetUUID = pd.getUniqueId();
                            final String realname = pd.getName();
                            PermissionINFO.setPaymentPermission(targetUUID, vv);
                            CommandCore.sendMessages(sender, CommandCore.translateColorCodes("personal_permissions_change").replace("%permission%", "pay").replace("%player%", realname).replace("%value%", args[2]));
                            CommandCore.syncpr(1, targetUUID, vv);
                        }
                    }
                    return true;
                }
            }
            else if (args.length == 2 && args[0].equalsIgnoreCase("remove")) {
                final PlayerData pd2 = DataCon.getPlayerData(args[1]);
                final UUID targetUUID2 = pd2.getUniqueId();
                if (targetUUID2 == null) {
                    CommandCore.sendMessages(sender, CommandPayPermission.PREFIX + CommandCore.translateColorCodes(MessageConfig.NO_ACCOUNT));
                }
                else {
                    final String realname2 = pd2.getName();
                    PermissionINFO.setPaymentPermission(targetUUID2, null);
                    CommandCore.sendMessages(sender, CommandCore.translateColorCodes("personal_permissions_change").replace("%permission%", "pay").replace("%player%", realname2).replace("%value%", "Default"));
                    CommandCore.syncpr(1, targetUUID2, null);
                }
                return true;
            }
            CommandCore.sendHelpMessage(sender, 1);
            return true;
        }
        return true;
    }
}
