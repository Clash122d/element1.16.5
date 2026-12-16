// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.storage;

import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class DBConnection
{
    public static Database sql;
    private static String host;
    private static int port;
    private static String db;
    private static String user;
    private static String pass;
    
    public static void init() {
        DBConnection.host = ConfigManager.getConfig().getString("Storage.MySQL.host");
        DBConnection.port = ConfigManager.getConfig().getInt("Storage.MySQL.port");
        DBConnection.pass = ConfigManager.getConfig().getString("Storage.MySQL.pass");
        DBConnection.db = ConfigManager.getConfig().getString("Storage.MySQL.db");
        DBConnection.user = ConfigManager.getConfig().getString("Storage.MySQL.user");
        if (ProjectKorra.plugin.getConfig().getString("Storage.engine").equalsIgnoreCase("mysql")) {
            DBConnection.sql = new MariaDBDatabase(ProjectKorra.log, DBConnection.host, DBConnection.port, DBConnection.user, DBConnection.pass, DBConnection.db);
        }
        else {
            DBConnection.sql = new SQLiteDatabase(ProjectKorra.log, "projectkorra.db", ProjectKorra.plugin.getDataFolder().getAbsolutePath());
        }
        DBConnection.sql.load();
    }
}
