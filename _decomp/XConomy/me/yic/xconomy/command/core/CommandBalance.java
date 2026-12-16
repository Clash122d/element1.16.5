// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.command.core;

import java.util.UUID;
import me.yic.xconomy.adapter.comp.CPlayer;
import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.utils.UUIDMode;
import me.yic.xconomy.XConomyLoad;
import java.math.BigDecimal;
import me.yic.xconomy.AdapterManager;
import me.yic.xconomy.info.MessageConfig;
import me.yic.xconomy.data.DataFormat;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.lang.MessagesManager;
import me.yic.xconomy.adapter.comp.CSender;

public class CommandBalance extends CommandCore
{
    public static boolean onCommand(final CSender sender, final String commandName, final String[] args) {
        int commndlength = args.length;
        StringBuilder reasonmessages = null;
        if ((sender.isOp() | sender.hasPermission("xconomy.admin.give") | sender.hasPermission("xconomy.admin.take") | sender.hasPermission("xconomy.admin.set")) && args.length >= 4) {
            if (args.length == 4) {
                reasonmessages = new StringBuilder(args[3]);
            }
            else {
                reasonmessages = new StringBuilder();
                if (CommandCore.isDouble(args[2])) {
                    commndlength = 4;
                    for (int count = 3; count < args.length; ++count) {
                        reasonmessages.append(args[count]).append(" ");
                    }
                }
                else if (args.length == 5) {
                    reasonmessages = new StringBuilder(args[4]);
                }
                else {
                    commndlength = 5;
                    for (int count = 4; count < args.length; ++count) {
                        reasonmessages.append(args[count]).append(" ");
                    }
                }
            }
        }
        switch (commndlength) {
            case 0: {
                if (!sender.isPlayer()) {
                    CommandCore.sendMessages(sender, CommandBalance.PREFIX + MessagesManager.systemMessage("§6\u63a7\u5236\u53f0\u65e0\u6cd5\u4f7f\u7528\u8be5\u6307\u4ee4"));
                    return true;
                }
                if (!sender.isOp() && !sender.hasPermission("xconomy.user.balance")) {
                    CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("no_permission"));
                    return true;
                }
                final CPlayer player = sender.toPlayer();
                final BigDecimal a = DataCon.getPlayerData(player.getUniqueId()).getBalance();
                CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("balance").replace("%balance%", DataFormat.shown(a)));
                break;
            }
            case 1: {
                if (!sender.isOp() && !sender.hasPermission("xconomy.user.balance.other")) {
                    CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("no_permission"));
                    return true;
                }
                final PlayerData pd = DataCon.getPlayerData(args[0]);
                if (pd == null) {
                    CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes(MessageConfig.NO_ACCOUNT));
                    return true;
                }
                final String realname = pd.getName();
                final BigDecimal targetBalance = pd.getBalance();
                CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("balance_other").replace("%player%", realname).replace("%balance%", DataFormat.shown(targetBalance)));
                break;
            }
            case 3:
            case 4: {
                if (!(sender.isOp() | sender.hasPermission("xconomy.admin.give") | sender.hasPermission("xconomy.admin.take") | sender.hasPermission("xconomy.admin.set"))) {
                    CommandCore.sendHelpMessage(sender, 1);
                    return true;
                }
                if (check()) {
                    CommandCore.sendMessages(sender, CommandBalance.PREFIX + MessagesManager.systemMessage("§cBC\u6a21\u5f0f\u5f00\u542f\u7684\u60c5\u51b5\u4e0b,\u65e0\u6cd5\u5728\u65e0\u4eba\u7684\u670d\u52a1\u5668\u4e2d\u4f7f\u7528OP\u547d\u4ee4"));
                    return true;
                }
                if (!CommandCore.isDouble(args[2])) {
                    CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("invalid_amount"));
                    return true;
                }
                final BigDecimal amount = DataFormat.formatString(args[2]);
                final String amountFormatted = DataFormat.shown(amount);
                final PlayerData pd2 = DataCon.getPlayerData(args[1]);
                if (pd2 == null) {
                    CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes(MessageConfig.NO_ACCOUNT));
                    return true;
                }
                final CPlayer target = AdapterManager.PLUGIN.getplayer(pd2);
                final UUID targetUUID = pd2.getUniqueId();
                final String realname2 = pd2.getName();
                String com = commandName + " " + args[0] + " " + args[1] + " " + amount;
                if (commndlength == 4) {
                    com = com + " " + (Object)reasonmessages;
                }
                final String lowerCase = args[0].toLowerCase();
                switch (lowerCase) {
                    case "give": {
                        if (!(sender.isOp() | sender.hasPermission("xconomy.admin.give"))) {
                            CommandCore.sendHelpMessage(sender, 1);
                            return true;
                        }
                        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                            CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("invalid_amount"));
                            return true;
                        }
                        final BigDecimal bal = pd2.getBalance();
                        if (DataFormat.isMAX(bal.add(amount))) {
                            CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("over_maxnumber"));
                            if (target != null) {
                                CommandCore.sendMessages(target, CommandBalance.PREFIX + CommandCore.translateColorCodes("over_maxnumber_receive"));
                            }
                            return true;
                        }
                        DataCon.changeplayerdata("ADMIN_COMMAND", targetUUID, amount, true, com, reasonmessages);
                        CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("money_give").replace("%player%", realname2).replace("%amount%", amountFormatted));
                        if (!(CommandCore.checkMessage("money_give_receive") | commndlength == 4)) {
                            break;
                        }
                        String message = CommandBalance.PREFIX + CommandCore.translateColorCodes("money_give_receive").replace("%player%", realname2).replace("%amount%", amountFormatted);
                        if (commndlength == 4) {
                            message = CommandBalance.PREFIX + (Object)reasonmessages;
                        }
                        if (!target.isOnline()) {
                            CommandCore.broadcastSendMessage(false, pd2, message);
                            return true;
                        }
                        target.sendMessage(message);
                        break;
                    }
                    case "take": {
                        if (!(sender.isOp() | sender.hasPermission("xconomy.admin.take"))) {
                            CommandCore.sendHelpMessage(sender, 1);
                            return true;
                        }
                        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                            CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("invalid_amount"));
                            return true;
                        }
                        final BigDecimal bal = pd2.getBalance();
                        if (bal.compareTo(amount) < 0) {
                            CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("money_take_fail").replace("%player%", realname2).replace("%amount%", amountFormatted));
                            return true;
                        }
                        DataCon.changeplayerdata("ADMIN_COMMAND", targetUUID, amount, false, com, reasonmessages);
                        CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("money_take").replace("%player%", realname2).replace("%amount%", amountFormatted));
                        if (!(CommandCore.checkMessage("money_take_receive") | commndlength == 4)) {
                            break;
                        }
                        String mess = CommandBalance.PREFIX + CommandCore.translateColorCodes("money_take_receive").replace("%player%", realname2).replace("%amount%", amountFormatted);
                        if (commndlength == 4) {
                            mess = CommandBalance.PREFIX + (Object)reasonmessages;
                        }
                        if (!target.isOnline()) {
                            CommandCore.broadcastSendMessage(false, pd2, mess);
                            return true;
                        }
                        target.sendMessage(mess);
                        break;
                    }
                    case "set": {
                        if (!(sender.isOp() | sender.hasPermission("xconomy.admin.set"))) {
                            CommandCore.sendHelpMessage(sender, 1);
                            return true;
                        }
                        DataCon.changeplayerdata("ADMIN_COMMAND", targetUUID, amount, null, com, reasonmessages);
                        CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("money_set").replace("%player%", realname2).replace("%amount%", amountFormatted));
                        if (!(CommandCore.checkMessage("money_set_receive") | commndlength == 4)) {
                            break;
                        }
                        String mess2 = CommandBalance.PREFIX + CommandCore.translateColorCodes("money_set_receive").replace("%player%", realname2).replace("%amount%", amountFormatted);
                        if (commndlength == 4) {
                            mess2 = CommandBalance.PREFIX + (Object)reasonmessages;
                        }
                        if (!target.isOnline()) {
                            CommandCore.broadcastSendMessage(false, pd2, mess2);
                            return true;
                        }
                        target.sendMessage(mess2);
                        break;
                    }
                    default: {
                        CommandCore.sendHelpMessage(sender, 1);
                        break;
                    }
                }
                break;
            }
            case 5: {
                if (!(sender.isOp() | sender.hasPermission("xconomy.admin.give") | sender.hasPermission("xconomy.admin.take") | sender.hasPermission("xconomy.admin.set"))) {
                    CommandCore.sendHelpMessage(sender, 1);
                    return true;
                }
                if (!args[1].equals("*")) {
                    CommandCore.sendHelpMessage(sender, 1);
                    return true;
                }
                if (!(args[2].equalsIgnoreCase("all") | args[2].equalsIgnoreCase("online"))) {
                    CommandCore.sendHelpMessage(sender, 1);
                    return true;
                }
                if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE) && args[2].equalsIgnoreCase("online")) {
                    CommandCore.sendMessages(sender, CommandBalance.PREFIX + MessagesManager.systemMessage("§c\u8be5\u6307\u4ee4\u4e0d\u652f\u6301\u5728\u534a\u6b63\u7248\u6a21\u5f0f\u4e2d\u4f7f\u7528"));
                    return true;
                }
                if (check()) {
                    CommandCore.sendMessages(sender, CommandBalance.PREFIX + MessagesManager.systemMessage("§cBC\u6a21\u5f0f\u5f00\u542f\u7684\u60c5\u51b5\u4e0b,\u65e0\u6cd5\u5728\u65e0\u4eba\u7684\u670d\u52a1\u5668\u4e2d\u4f7f\u7528OP\u547d\u4ee4"));
                    return true;
                }
                if (!CommandCore.isDouble(args[3])) {
                    CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("invalid_amount"));
                    return true;
                }
                final BigDecimal amount = DataFormat.formatString(args[3]);
                if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                    CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("invalid_amount"));
                    return true;
                }
                String target2 = "AllPlayer";
                if (args[2].equalsIgnoreCase("online")) {
                    target2 = "OnlinePlayer";
                }
                final String amountFormatted2 = DataFormat.shown(amount);
                final String com2 = commandName + " " + args[0] + " " + args[1] + " " + args[2] + " " + amount + " " + (Object)reasonmessages;
                final String lowerCase2 = args[0].toLowerCase();
                switch (lowerCase2) {
                    case "give": {
                        if (!(sender.isOp() | sender.hasPermission("xconomy.admin.give"))) {
                            CommandCore.sendHelpMessage(sender, 1);
                            return true;
                        }
                        DataCon.changeallplayerdata(args[2], "ADMIN_COMMAND", amount, true, com2, reasonmessages);
                        CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("money_give").replace("%player%", target2).replace("%amount%", amountFormatted2));
                        final String message2 = CommandBalance.PREFIX + (Object)reasonmessages;
                        AdapterManager.PLUGIN.broadcastMessage(message2);
                        CommandCore.broadcastSendMessage(true, null, message2);
                        break;
                    }
                    case "take": {
                        if (!(sender.isOp() | sender.hasPermission("xconomy.admin.take"))) {
                            CommandCore.sendHelpMessage(sender, 1);
                            return true;
                        }
                        DataCon.changeallplayerdata(args[2], "ADMIN_COMMAND", amount, false, com2, reasonmessages);
                        CommandCore.sendMessages(sender, CommandBalance.PREFIX + CommandCore.translateColorCodes("money_take").replace("%player%", target2).replace("%amount%", amountFormatted2));
                        final String message2 = CommandBalance.PREFIX + (Object)reasonmessages;
                        AdapterManager.PLUGIN.broadcastMessage(message2);
                        CommandCore.broadcastSendMessage(true, null, message2);
                        break;
                    }
                    default: {
                        CommandCore.sendHelpMessage(sender, 1);
                        break;
                    }
                }
                break;
            }
            default: {
                CommandCore.sendHelpMessage(sender, 1);
                break;
            }
        }
        return true;
    }
}
