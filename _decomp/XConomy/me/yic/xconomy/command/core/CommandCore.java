// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.command.core;

import me.yic.xconomy.data.syncdata.SyncPermission;
import java.util.UUID;
import me.yic.xconomy.data.syncdata.SyncData;
import me.yic.xconomy.data.syncdata.SyncMessage;
import me.yic.xconomy.info.SyncType;
import me.yic.xconomy.utils.UUIDMode;
import java.util.Iterator;
import me.yic.xconomy.data.caches.Cache;
import java.util.List;
import me.yic.xconomy.XConomyLoad;
import java.util.ArrayList;
import me.yic.xconomy.XConomy;
import me.yic.xconomy.adapter.comp.CPlayer;
import me.yic.xconomy.AdapterManager;
import me.yic.xconomy.data.DataFormat;
import java.math.BigDecimal;
import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.info.MessageConfig;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.lang.MessagesManager;
import me.yic.xconomy.adapter.comp.CSender;

public class CommandCore
{
    protected static String PREFIX;
    
    public static boolean onCommand(final CSender sender, final String commandName, final String[] args) {
        switch (commandName) {
            case "xconomy": {
                if (sender.isOp()) {
                    if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
                        MessagesManager.loadlangmess();
                        CommandCore.PREFIX = translateColorCodes("prefix");
                        sendMessages(sender, CommandCore.PREFIX + MessagesManager.systemMessage("§amessage.yml\u91cd\u8f7d\u6210\u529f"));
                        return true;
                    }
                    if (args.length == 2 && args[0].equalsIgnoreCase("deldata")) {
                        if (check()) {
                            sendMessages(sender, CommandCore.PREFIX + MessagesManager.systemMessage("§cBC\u6a21\u5f0f\u5f00\u542f\u7684\u60c5\u51b5\u4e0b,\u65e0\u6cd5\u5728\u65e0\u4eba\u7684\u670d\u52a1\u5668\u4e2d\u4f7f\u7528OP\u547d\u4ee4"));
                            return true;
                        }
                        final PlayerData pd = DataCon.getPlayerData(args[1]);
                        if (pd == null) {
                            sendMessages(sender, CommandCore.PREFIX + translateColorCodes(MessageConfig.NO_ACCOUNT));
                            return true;
                        }
                        DataCon.deletePlayerData(pd);
                        sendMessages(sender, CommandCore.PREFIX + translateColorCodes(MessageConfig.DELETE_DATA_ADMIN).replace("%player%", pd.getName()));
                        return true;
                    }
                }
                if (args.length == 1 && args[0].equalsIgnoreCase("help")) {
                    sendHelpMessage(sender, 1);
                    return true;
                }
                if (args.length == 2 && args[0].equalsIgnoreCase("help")) {
                    if (isDouble(args[1])) {
                        if (Integer.parseInt(args[1]) > 0) {
                            sendHelpMessage(sender, Integer.valueOf(args[1]));
                        }
                        else {
                            sendHelpMessage(sender, 1);
                        }
                    }
                    else {
                        sendHelpMessage(sender, 1);
                    }
                    return true;
                }
                showVersion(sender);
                break;
            }
            case "paypermission": {
                return CommandPayPermission.onCommand(sender, args);
            }
            case "paytoggle": {
                return CommandPayToggle.onCommand(sender, args);
            }
            case "balancetop": {
                return CommandBalancetop.onCommand(sender, args);
            }
            case "pay": {
                return CommandPay.onCommand(sender, commandName, args);
            }
            case "money":
            case "balance":
            case "economy":
            case "eco": {
                return CommandBalance.onCommand(sender, commandName, args);
            }
            default: {
                sendHelpMessage(sender, 1);
                break;
            }
        }
        return true;
    }
    
    protected static boolean isDouble(final String s) {
        if (s.matches(".*[a-zA-Z].*")) {
            return false;
        }
        try {
            Double.parseDouble(s);
            final BigDecimal value = new BigDecimal(s);
            if (value.compareTo(BigDecimal.ONE) >= 0) {
                return !DataFormat.isMAX(DataFormat.formatString(s));
            }
        }
        catch (final NumberFormatException ignored) {
            return false;
        }
        return true;
    }
    
    public static boolean check() {
        return AdapterManager.BanModiftyBalance();
    }
    
    public static boolean checkMessage(final String message) {
        return !MessagesManager.messageFile.getString(message).equals("");
    }
    
    protected static void sendMessages(final CPlayer sender, final String message) {
        if (!message.replace(CommandCore.PREFIX, "").equalsIgnoreCase("")) {
            if (message.contains("\\n")) {
                final String[] messs = message.split("\\\\n");
                sender.sendMessage(messs);
            }
            else {
                sender.sendMessage(message);
            }
        }
    }
    
    protected static void sendMessages(final CSender sender, final String message) {
        if (!message.replace(CommandCore.PREFIX, "").equalsIgnoreCase("")) {
            if (message.contains("\\n")) {
                final String[] messs = message.split("\\\\n");
                sender.sendMessage(messs);
            }
            else {
                sender.sendMessage(message);
            }
        }
    }
    
    protected static String translateColorCodes(final MessageConfig message) {
        return AdapterManager.translateColorCodes(message);
    }
    
    protected static String translateColorCodes(final String message) {
        return AdapterManager.translateColorCodes(message);
    }
    
    public static void showVersion(final CSender sender) {
        sender.sendMessage(CommandCore.PREFIX + "§6 XConomy §f(Version: " + XConomy.PVersion + ") §6|§7 Author: §f" + MessagesManager.getAuthor());
        final String trs = MessagesManager.getTranslatorS();
        if (trs != null) {
            sender.sendMessage(CommandCore.PREFIX + "§7 Translator (system): §f" + trs);
        }
    }
    
    protected static void sendHelpMessage(final CSender sender, Integer num) {
        final List<String> helplist = new ArrayList<String>();
        helplist.add(translateColorCodes("help1"));
        helplist.add(translateColorCodes("help2"));
        helplist.add(translateColorCodes("help3"));
        helplist.add(translateColorCodes("help4"));
        if (sender.isOp() | sender.hasPermission("xconomy.admin.give")) {
            helplist.add(translateColorCodes("help5"));
            helplist.add(translateColorCodes("help8"));
        }
        if (sender.isOp() | sender.hasPermission("xconomy.admin.take")) {
            helplist.add(translateColorCodes("help6"));
            helplist.add(translateColorCodes("help9"));
        }
        if (sender.isOp() | sender.hasPermission("xconomy.admin.set")) {
            helplist.add(translateColorCodes("help7"));
        }
        if (sender.isOp() | sender.hasPermission("xconomy.admin.balancetop")) {
            helplist.add(translateColorCodes("help10"));
        }
        helplist.add(translateColorCodes("help11"));
        if (sender.isOp() | sender.hasPermission("xconomy.admin.paytoggle")) {
            helplist.add(translateColorCodes("help12"));
        }
        if (sender.isOp() | sender.hasPermission("xconomy.admin.permission")) {
            helplist.add(translateColorCodes("help13"));
            helplist.add(translateColorCodes("help14"));
        }
        Integer maxipages;
        if (helplist.size() % XConomyLoad.Config.LINES_PER_PAGE == 0) {
            maxipages = helplist.size() / XConomyLoad.Config.LINES_PER_PAGE;
        }
        else {
            maxipages = helplist.size() / XConomyLoad.Config.LINES_PER_PAGE + 1;
        }
        if (num > maxipages) {
            num = maxipages;
        }
        sendMessages(sender, translateColorCodes("help_title_full").replace("%page%", num + "/" + maxipages));
        for (int indexpage = 0; indexpage < XConomyLoad.Config.LINES_PER_PAGE; ++indexpage) {
            if (helplist.size() > indexpage + (num - 1) * XConomyLoad.Config.LINES_PER_PAGE) {
                sender.sendMessage(helplist.get(indexpage + (num - 1) * XConomyLoad.Config.LINES_PER_PAGE));
            }
        }
    }
    
    protected static void sendRankingMessage(final CSender sender, Integer num) {
        final int listsize = Cache.baltop_papi.size();
        Integer maxipages;
        if (listsize % XConomyLoad.Config.LINES_PER_PAGE == 0) {
            maxipages = listsize / XConomyLoad.Config.LINES_PER_PAGE;
        }
        else {
            maxipages = listsize / XConomyLoad.Config.LINES_PER_PAGE + 1;
        }
        if (num > maxipages) {
            num = maxipages;
        }
        int endindex = num * XConomyLoad.Config.LINES_PER_PAGE;
        if (endindex >= listsize) {
            endindex = listsize;
        }
        final List<String> topNames = Cache.baltop_papi.subList(num * XConomyLoad.Config.LINES_PER_PAGE - XConomyLoad.Config.LINES_PER_PAGE, endindex);
        sendMessages(sender, translateColorCodes("top_title").replace("%page%", num + "/" + maxipages));
        sendMessages(sender, translateColorCodes("sum_text").replace("%balance%", DataFormat.shown(Cache.sumbalance)));
        int placement = 0;
        for (final String topName : topNames) {
            ++placement;
            sendMessages(sender, translateColorCodes("top_text").replace("%index%", String.valueOf(num * XConomyLoad.Config.LINES_PER_PAGE - XConomyLoad.Config.LINES_PER_PAGE + placement)).replace("%player%", topName).replace("%balance%", DataFormat.shown(Cache.baltop.get(topName))));
        }
        sendMessages(sender, translateColorCodes("top_subtitle"));
    }
    
    protected static void broadcastSendMessage(final boolean ispublic, final PlayerData pd, final String message) {
        if (!XConomyLoad.getSyncData_Enable()) {
            return;
        }
        if (check() && AdapterManager.PLUGIN.getOnlinePlayersisEmpty()) {
            return;
        }
        SyncMessage sm;
        if (!ispublic) {
            if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE)) {
                sm = new SyncMessage(SyncType.MESSAGE_SEMI, pd.getName(), message);
            }
            else {
                sm = new SyncMessage(SyncType.MESSAGE, pd.getUniqueId(), message);
            }
        }
        else {
            sm = new SyncMessage(SyncType.BROADCAST, "", message);
        }
        DataCon.SendMessTask(sm);
    }
    
    protected static void syncpr(final int type, final UUID u, final Boolean value) {
        if (!XConomyLoad.getSyncData_Enable()) {
            return;
        }
        if (check() && AdapterManager.PLUGIN.getOnlinePlayersisEmpty()) {
            return;
        }
        final SyncPermission output = new SyncPermission(u, type, value);
        DataCon.SendMessTask(output);
    }
    
    static {
        CommandCore.PREFIX = translateColorCodes("prefix");
    }
}
