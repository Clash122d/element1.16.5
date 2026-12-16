// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.info;

import me.yic.xconomy.lang.MessagesManager;
import me.yic.xconomy.XConomy;
import me.yic.xconomy.AdapterManager;
import me.yic.xc_libs.zaxxer.hikari.HikariDataSource;
import java.util.concurrent.Executors;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.adapter.comp.CConfig;

public class DataBaseConfig
{
    public static CConfig config;
    public boolean EnableConnectionPool;
    public boolean DDrivers;
    public boolean canasync;
    public int maxthread;
    public final String ENCODING;
    
    public DataBaseConfig() {
        this.EnableConnectionPool = false;
        this.DDrivers = false;
        this.canasync = false;
        this.maxthread = 10;
        this.ENCODING = DataBaseConfig.config.getString("MySQL.property.encoding");
    }
    
    public void Initialization() {
        if (!XConomyLoad.Config.DISABLE_CACHE && this.getStorageType() != 1) {
            this.canasync = true;
        }
        this.setHikariConnectionPooling();
        if (DataBaseConfig.config.contains("Settings.max-threads")) {
            this.maxthread = DataBaseConfig.config.getInt("Settings.max-threads");
            if (this.maxthread <= 1) {
                this.maxthread = 1;
            }
        }
        XConomyLoad.FixedThreadPool = Executors.newFixedThreadPool(this.maxthread);
    }
    
    public int getStorageType() {
        if (DataBaseConfig.config.getString("Settings.storage-type").equalsIgnoreCase("MySQL")) {
            return 2;
        }
        return 1;
    }
    
    public void setHikariConnectionPooling() {
        if (DataBaseConfig.config.getBoolean("Settings.usepool")) {
            try {
                Class.forName("org.slf4j.Logger");
                if (this.getStorageType() == 0 || this.getStorageType() == 1) {
                    this.EnableConnectionPool = false;
                }
                else {
                    try {
                        new HikariDataSource();
                        this.EnableConnectionPool = !AdapterManager.foundvaultpe;
                    }
                    catch (final UnsupportedClassVersionError e) {
                        this.EnableConnectionPool = false;
                        XConomy.getInstance().logger("connection-pool-unsupport", 1, null);
                    }
                }
            }
            catch (final ClassNotFoundException e2) {
                XConomy.getInstance().logger("\u672a\u627e\u5230 'org.slf4j.Logger'", 1, null);
                this.EnableConnectionPool = false;
            }
            if (!this.EnableConnectionPool) {
                XConomy.getInstance().logger("\u8fde\u63a5\u6c60\u672a\u542f\u7528", 0, null);
            }
        }
    }
    
    public boolean isMySQL() {
        return this.getStorageType() == 2;
    }
    
    public String gethost() {
        if (this.getStorageType() == 1) {
            return DataBaseConfig.config.getString("SQLite.path");
        }
        if (this.getStorageType() == 2) {
            return DataBaseConfig.config.getString("MySQL.host");
        }
        return "";
    }
    
    public String getuser() {
        if (this.getStorageType() == 2) {
            return DataBaseConfig.config.getString("MySQL.user");
        }
        return "";
    }
    
    public String getpass() {
        if (this.getStorageType() == 2) {
            return DataBaseConfig.config.getString("MySQL.pass");
        }
        return "";
    }
    
    public String gettablesuffix() {
        if (this.getStorageType() == 2) {
            return DataBaseConfig.config.getString("MySQL.table-suffix");
        }
        return "";
    }
    
    public String geturl() {
        if (this.getStorageType() == 2) {
            String url = "jdbc:mysql://" + DataBaseConfig.config.getString("MySQL.host") + ":" + DataBaseConfig.config.getString("MySQL.port") + "/" + DataBaseConfig.config.getString("MySQL.database") + "?characterEncoding=" + this.ENCODING + "&useSSL=" + DataBaseConfig.config.getString("MySQL.property.usessl");
            if (DataBaseConfig.config.getString("MySQL.property.timezone") != null && !DataBaseConfig.config.getString("MySQL.property.timezone").equals("")) {
                url = url + "&serverTimezone=" + DataBaseConfig.config.getString("MySQL.property.timezone");
            }
            if (DataBaseConfig.config.getBoolean("MySQL.property.allowPublicKeyRetrieval")) {
                url += "&allowPublicKeyRetrieval=true";
            }
            return url;
        }
        return "";
    }
    
    public void loggersysmess(final String tag) {
        final String mess = MessagesManager.systemMessage(tag);
        switch (this.getStorageType()) {
            case 1: {
                XConomy.getInstance().logger(null, 0, mess.replace("%type%", "SQLite"));
                break;
            }
            case 2: {
                XConomy.getInstance().logger(null, 0, mess.replace("%type%", "MySQL"));
                break;
            }
        }
    }
}
