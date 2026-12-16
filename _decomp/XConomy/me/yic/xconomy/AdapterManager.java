// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy;

import java.util.ArrayList;
import me.yic.xconomy.info.SyncChannalType;
import me.yic.xconomy.adapter.comp.CChat;
import me.yic.xconomy.lang.MessagesManager;
import me.yic.xconomy.info.MessageConfig;
import me.yic.xconomy.adapter.comp.CPlugin;
import java.util.List;

public class AdapterManager
{
    public static List<String> Tab_PlayerList;
    public static boolean foundvaultpe;
    public static boolean foundvaultOfflinePermManager;
    public static final CPlugin PLUGIN;
    
    public static String translateColorCodes(final MessageConfig message) {
        return CChat.translateAlternateColorCodes('&', MessagesManager.messageFile.getString(message.toString()));
    }
    
    public static String translateColorCodes(final String message) {
        return CChat.translateAlternateColorCodes('&', MessagesManager.messageFile.getString(message));
    }
    
    public static boolean BanModiftyBalance() {
        return XConomyLoad.getSyncData_Enable() && AdapterManager.PLUGIN.getOnlinePlayersisEmpty() && !XConomyLoad.Config.DISABLE_CACHE && !XConomyLoad.Config.SYNCDATA_TYPE.equals(SyncChannalType.REDIS);
    }
    
    static {
        AdapterManager.Tab_PlayerList = new ArrayList<String>();
        AdapterManager.foundvaultpe = false;
        AdapterManager.foundvaultOfflinePermManager = false;
        PLUGIN = new CPlugin();
    }
}
