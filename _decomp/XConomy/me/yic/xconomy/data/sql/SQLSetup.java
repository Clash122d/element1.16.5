// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.sql;

import me.yic.xconomy.XConomy;
import java.io.File;
import me.yic.xconomy.XConomyLoad;

public class SQLSetup extends SQL
{
    public static void setupMySqlTable() {
        if (XConomyLoad.DConfig.gettablesuffix() != null & !XConomyLoad.DConfig.gettablesuffix().equals("")) {
            SQLSetup.tableName = "xconomy_" + XConomyLoad.DConfig.gettablesuffix().replace("%sign%", XConomyLoad.Config.SYNCDATA_SIGN);
            SQLSetup.tableNonPlayerName = "xconomynon_" + XConomyLoad.DConfig.gettablesuffix().replace("%sign%", XConomyLoad.Config.SYNCDATA_SIGN);
            SQLSetup.tableRecordName = "xconomyrecord_" + XConomyLoad.DConfig.gettablesuffix().replace("%sign%", XConomyLoad.Config.SYNCDATA_SIGN);
            SQLSetup.tableLoginName = "xconomylogin_" + XConomyLoad.DConfig.gettablesuffix().replace("%sign%", XConomyLoad.Config.SYNCDATA_SIGN);
            SQLSetup.tableUUIDName = "xconomyuuid_" + XConomyLoad.DConfig.gettablesuffix().replace("%sign%", XConomyLoad.Config.SYNCDATA_SIGN);
        }
    }
    
    public static void setupSqLiteAddress() {
        if (XConomyLoad.DConfig.gethost().equalsIgnoreCase("Default")) {
            return;
        }
        final File folder = new File(XConomyLoad.DConfig.gethost());
        if (folder.exists()) {
            SQLSetup.database.userdata = new File(folder, "data.db");
        }
        else {
            XConomy.getInstance().logger("\u81ea\u5b9a\u4e49\u6587\u4ef6\u5939\u8def\u5f84\u4e0d\u5b58\u5728", 1, null);
        }
    }
}
