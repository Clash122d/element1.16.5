// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.command.core;

import java.util.UUID;
import me.yic.xconomy.adapter.comp.CPlayer;
import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.task.CompletableFutureTask;
import me.yic.xconomy.AdapterManager;
import me.yic.xconomy.info.MessageConfig;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.XConomyLoad;
import java.math.BigDecimal;
import me.yic.xconomy.data.DataFormat;
import me.yic.xconomy.info.PermissionINFO;
import me.yic.xconomy.lang.MessagesManager;
import me.yic.xconomy.adapter.comp.CSender;

public class CommandPay extends CommandCore
{
    public static boolean onCommand(final CSender sender, final String commandName, final String[] args) {
        if (!sender.isPlayer()) {
            CommandCore.sendMessages(sender, CommandPay.PREFIX + MessagesManager.systemMessage("§6\u63a7\u5236\u53f0\u65e0\u6cd5\u4f7f\u7528\u8be5\u6307\u4ee4"));
            return true;
        }
        if (!sender.isOp()) {
            if (!PermissionINFO.getGlobalPayment()) {
                CommandCore.sendMessages(sender, CommandPay.PREFIX + CommandCore.translateColorCodes("no_permission"));
                return true;
            }
            if (PermissionINFO.getPaymentPermission(sender.toPlayer().getUniqueId()) == null) {
                if (!sender.hasPermission("xconomy.user.pay")) {
                    CommandCore.sendMessages(sender, CommandPay.PREFIX + CommandCore.translateColorCodes("no_permission"));
                    return true;
                }
            }
            else if (!PermissionINFO.getPaymentPermission(sender.toPlayer().getUniqueId())) {
                CommandCore.sendMessages(sender, CommandPay.PREFIX + CommandCore.translateColorCodes("no_permission"));
                return true;
            }
        }
        if (args.length != 2) {
            CommandCore.sendHelpMessage(sender, 1);
            return true;
        }
        if (sender.getName().equalsIgnoreCase(args[0])) {
            CommandCore.sendMessages(sender, CommandPay.PREFIX + CommandCore.translateColorCodes("pay_self"));
            return true;
        }
        if (!CommandCore.isDouble(args[1])) {
            CommandCore.sendMessages(sender, CommandPay.PREFIX + CommandCore.translateColorCodes("invalid_amount"));
            return true;
        }
        final BigDecimal amount = DataFormat.formatString(args[1]);
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            CommandCore.sendMessages(sender, CommandPay.PREFIX + CommandCore.translateColorCodes("invalid_amount"));
            return true;
        }
        final BigDecimal taxamount = amount.multiply(XConomyLoad.Config.PAYMENT_TAX);
        final String amountFormatted = DataFormat.shown(amount);
        final String taxamountFormatted = DataFormat.shown(taxamount);
        final BigDecimal bal_sender = DataCon.getPlayerData(sender.toPlayer().getUniqueId()).getBalance();
        if (bal_sender.compareTo(taxamount) < 0) {
            CommandCore.sendMessages(sender, CommandPay.PREFIX + CommandCore.translateColorCodes("pay_fail").replace("%amount%", taxamountFormatted));
            return true;
        }
        final PlayerData pd = DataCon.getPlayerData(args[0]);
        if (pd == null) {
            CommandCore.sendMessages(sender, CommandPay.PREFIX + CommandCore.translateColorCodes(MessageConfig.NO_ACCOUNT));
            return true;
        }
        final CPlayer target = AdapterManager.PLUGIN.getplayer(pd);
        final UUID targetUUID = pd.getUniqueId();
        final String realname = pd.getName();
        if (!PermissionINFO.getRPaymentPermission(targetUUID)) {
            CommandCore.sendMessages(sender, CommandPay.PREFIX + CommandCore.translateColorCodes("no_receive_permission"));
            return true;
        }
        if (AdapterManager.foundvaultOfflinePermManager && !CompletableFutureTask.hasreceivepermission(target, targetUUID)) {
            CommandCore.sendMessages(sender, CommandPay.PREFIX + CommandCore.translateColorCodes("no_receive_permission"));
            return true;
        }
        final BigDecimal bal_target = pd.getBalance();
        if (DataFormat.isMAX(bal_target.add(amount))) {
            CommandCore.sendMessages(sender, CommandPay.PREFIX + CommandCore.translateColorCodes("over_maxnumber"));
            return true;
        }
        final String com = commandName + " " + args[0] + " " + amount;
        DataCon.changeplayerdata("PLAYER_COMMAND", sender.toPlayer().getUniqueId(), taxamount, false, com, null);
        CommandCore.sendMessages(sender, CommandPay.PREFIX + CommandCore.translateColorCodes("pay").replace("%player%", realname).replace("%amount%", amountFormatted));
        DataCon.changeplayerdata("PLAYER_COMMAND", targetUUID, amount, true, com, null);
        final String mess = CommandPay.PREFIX + CommandCore.translateColorCodes("pay_receive").replace("%player%", sender.getName()).replace("%amount%", amountFormatted);
        if (!target.isOnline()) {
            CommandCore.broadcastSendMessage(false, pd, mess);
            return true;
        }
        target.sendMessage(mess);
        return true;
    }
}
