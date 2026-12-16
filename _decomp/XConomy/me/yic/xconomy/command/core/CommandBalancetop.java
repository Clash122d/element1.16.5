// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.command.core;

import java.util.UUID;
import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.data.DataLink;
import me.yic.xconomy.info.MessageConfig;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.data.caches.Cache;
import me.yic.xconomy.adapter.comp.CSender;

public class CommandBalancetop extends CommandCore
{
    public static boolean onCommand(final CSender sender, final String[] args) {
        if (args.length == 0 || args.length == 1) {
            if (!sender.isOp() && !sender.hasPermission("xconomy.user.balancetop")) {
                CommandCore.sendMessages(sender, CommandBalancetop.PREFIX + CommandCore.translateColorCodes("no_permission"));
                return true;
            }
            if (Cache.baltop.isEmpty()) {
                CommandCore.sendMessages(sender, CommandBalancetop.PREFIX + CommandCore.translateColorCodes("top_nodata"));
                return true;
            }
            if (args.length == 0) {
                CommandCore.sendRankingMessage(sender, 1);
            }
            else if (CommandCore.isDouble(args[0])) {
                if (Integer.parseInt(args[0]) > 0) {
                    CommandCore.sendRankingMessage(sender, Integer.valueOf(args[0]));
                }
                else {
                    CommandCore.sendRankingMessage(sender, 1);
                }
            }
            else {
                CommandCore.sendRankingMessage(sender, 1);
            }
        }
        else if (args.length == 2 && (args[0].equalsIgnoreCase("hide") || args[0].equalsIgnoreCase("display"))) {
            if (!sender.isOp() && !sender.hasPermission("xconomy.admin.balancetop")) {
                CommandCore.sendHelpMessage(sender, 1);
                return true;
            }
            final PlayerData pd = DataCon.getPlayerData(args[1]);
            if (pd == null) {
                CommandCore.sendMessages(sender, CommandBalancetop.PREFIX + CommandCore.translateColorCodes(MessageConfig.NO_ACCOUNT));
                return true;
            }
            final UUID targetUUID = pd.getUniqueId();
            if (args[0].equalsIgnoreCase("hide")) {
                DataLink.setTopBalHide(targetUUID, 1);
                CommandCore.sendMessages(sender, CommandBalancetop.PREFIX + CommandCore.translateColorCodes("top_hidden").replace("%player%", args[1]));
            }
            else if (args[0].equalsIgnoreCase("display")) {
                DataLink.setTopBalHide(targetUUID, 0);
                CommandCore.sendMessages(sender, CommandBalancetop.PREFIX + CommandCore.translateColorCodes("top_displayed").replace("%player%", args[1]));
            }
        }
        return true;
    }
}
