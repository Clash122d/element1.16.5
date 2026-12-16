// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.command.core;

import me.yic.xconomy.adapter.comp.CPlayer;
import java.util.UUID;
import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.AdapterManager;
import me.yic.xconomy.info.MessageConfig;
import me.yic.xconomy.info.PermissionINFO;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.lang.MessagesManager;
import me.yic.xconomy.adapter.comp.CSender;

public class CommandPayToggle extends CommandCore
{
    public static boolean onCommand(final CSender sender, final String[] args) {
        if (args.length == 0) {
            if (!sender.isPlayer()) {
                CommandCore.sendMessages(sender, CommandPayToggle.PREFIX + MessagesManager.systemMessage("§6\u63a7\u5236\u53f0\u65e0\u6cd5\u4f7f\u7528\u8be5\u6307\u4ee4"));
                return true;
            }
            if (sender.isOp() || sender.hasPermission("xconomy.user.paytoggle")) {
                PermissionINFO.setRPaymentPermission(DataCon.getPlayerData(sender.toPlayer().getUniqueId()).getUniqueId());
                if (PermissionINFO.getRPaymentPermission(sender.toPlayer().getUniqueId())) {
                    CommandCore.sendMessages(sender, CommandCore.translateColorCodes(MessageConfig.PAYTOGGLE_TRUE));
                    CommandCore.syncpr(2, sender.toPlayer().getUniqueId(), true);
                }
                else {
                    CommandCore.sendMessages(sender, CommandCore.translateColorCodes(MessageConfig.PAYTOGGLE_FALSE));
                    CommandCore.syncpr(2, sender.toPlayer().getUniqueId(), false);
                }
            }
            return true;
        }
        else {
            if (args.length != 1 || (!sender.isOp() && !sender.hasPermission("xconomy.admin.paytoggle"))) {
                return true;
            }
            if (check()) {
                CommandCore.sendMessages(sender, CommandPayToggle.PREFIX + MessagesManager.systemMessage("§cBC\u6a21\u5f0f\u5f00\u542f\u7684\u60c5\u51b5\u4e0b,\u65e0\u6cd5\u5728\u65e0\u4eba\u7684\u670d\u52a1\u5668\u4e2d\u4f7f\u7528OP\u547d\u4ee4"));
                return true;
            }
            final PlayerData pd = DataCon.getPlayerData(args[0]);
            if (pd == null) {
                CommandCore.sendMessages(sender, CommandPayToggle.PREFIX + CommandCore.translateColorCodes(MessageConfig.NO_ACCOUNT));
            }
            else {
                final UUID targetUUID = pd.getUniqueId();
                final CPlayer target = AdapterManager.PLUGIN.getplayer(pd);
                final String realname = pd.getName();
                PermissionINFO.setRPaymentPermission(sender.toPlayer().getUniqueId());
                String mess = CommandCore.translateColorCodes(MessageConfig.PAYTOGGLE_TRUE);
                if (PermissionINFO.getRPaymentPermission(sender.toPlayer().getUniqueId())) {
                    CommandCore.syncpr(2, targetUUID, true);
                    CommandCore.sendMessages(sender, CommandCore.translateColorCodes(MessageConfig.PAYTOGGLE_OTHER_TRUE).replace("%player%", realname));
                }
                else {
                    CommandCore.syncpr(2, targetUUID, false);
                    CommandCore.sendMessages(sender, CommandCore.translateColorCodes(MessageConfig.PAYTOGGLE_OTHER_FALSE).replace("%player%", realname));
                    mess = CommandCore.translateColorCodes(MessageConfig.PAYTOGGLE_FALSE);
                }
                if (target.isOnline()) {
                    CommandCore.broadcastSendMessage(false, pd, mess);
                    return true;
                }
                target.sendMessage(mess);
            }
            return true;
        }
    }
}
