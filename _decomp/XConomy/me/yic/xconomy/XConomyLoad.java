// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy;

import me.yic.xconomy.data.sql.SQL;
import me.yic.xconomy.data.DataFormat;
import me.yic.xconomy.info.SyncChannalType;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.lang.MessagesManager;
import java.util.concurrent.ExecutorService;
import me.yic.xconomy.info.DefaultConfig;
import me.yic.xconomy.info.DataBaseConfig;

public class XConomyLoad
{
    public static DataBaseConfig DConfig;
    public static DefaultConfig Config;
    public static ExecutorService FixedThreadPool;
    
    public static void LoadConfig() {
        XConomyLoad.Config = new DefaultConfig();
        XConomyLoad.DConfig = new DataBaseConfig();
        MessagesManager.loadsysmess();
        MessagesManager.loadlangmess();
        XConomyLoad.DConfig.Initialization();
        XConomyLoad.Config.setSyncData();
    }
    
    public static void Initial() {
        DataCon.baltop();
        if (XConomyLoad.Config.SYNCDATA_TYPE.equals(SyncChannalType.BUNGEECORD)) {
            if ((XConomyLoad.DConfig.getStorageType() == 0 || XConomyLoad.DConfig.getStorageType() == 1) && XConomyLoad.DConfig.gethost().equalsIgnoreCase("Default")) {
                XConomy.getInstance().logger("SQLite\u6587\u4ef6\u8def\u5f84\u8bbe\u7f6e\u9519\u8bef", 1, null);
                XConomy.getInstance().logger("BungeeCord\u540c\u6b65\u672a\u5f00\u542f", 1, null);
                XConomyLoad.Config.SYNCDATA_TYPE = SyncChannalType.OFF;
            }
            else {
                AdapterManager.PLUGIN.registerIncomingPluginChannel("xconomy:aca", "me.yic.xconomy.listeners.SPsync");
                AdapterManager.PLUGIN.registerOutgoingPluginChannel("xconomy:acb");
                XConomy.getInstance().logger("\u5df2\u5f00\u542fBungeeCord\u540c\u6b65", 0, null);
            }
        }
        DataFormat.load();
    }
    
    public static void Unload() {
        if (XConomyLoad.Config.SYNCDATA_TYPE.equals(SyncChannalType.BUNGEECORD)) {
            AdapterManager.PLUGIN.unregisterIncomingPluginChannel("xconomy:aca", "me.yic.xconomy.listeners.SPsync");
            AdapterManager.PLUGIN.unregisterOutgoingPluginChannel("xconomy:acb");
        }
        XConomyLoad.FixedThreadPool.shutdown();
        SQL.close();
    }
    
    public static boolean getSyncData_Enable() {
        return !XConomyLoad.Config.SYNCDATA_TYPE.equals(SyncChannalType.OFF);
    }
    
    public static void runTaskAsynchronously(final Runnable runnable) {
        XConomyLoad.FixedThreadPool.execute(runnable);
    }
}
