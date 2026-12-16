// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.sql;

import java.util.ArrayList;
import java.util.List;
import it.emmerrei.mycommand.utilities.Language;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.Main;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.util.logging.Logger;
import java.util.concurrent.locks.ReentrantLock;

public class SQLClass
{
    public static ReentrantLock lock;
    static Logger log;
    public static Boolean SQL_USE;
    public static Boolean SQL_DSC;
    public static String SQL_HOST;
    public static String SQL_PORT;
    public static String SQL_USER;
    public static String SQL_PASS;
    public static String SQL_DATA;
    public static boolean SQL_AUTO_RECONNECT;
    public static Connection con;
    public static boolean USE_NEWER_DRIVER;
    
    static {
        SQLClass.lock = new ReentrantLock(true);
        SQLClass.log = Logger.getLogger("Minecraft");
        SQLClass.SQL_USE = false;
        SQLClass.SQL_DSC = false;
        SQLClass.SQL_HOST = null;
        SQLClass.SQL_PORT = null;
        SQLClass.SQL_USER = null;
        SQLClass.SQL_PASS = null;
        SQLClass.SQL_DATA = null;
        SQLClass.SQL_AUTO_RECONNECT = false;
        SQLClass.con = null;
        SQLClass.USE_NEWER_DRIVER = false;
    }
    
    public static void SetupSQL() {
        if (SQLClass.SQL_USE) {
            SQLconnect();
            SQLquery("CREATE TABLE IF NOT EXISTS `PLAYERDATA` (`PLAYER` varchar(255) NOT NULL,`VARIABLE` varchar(255) NOT NULL, `CONTENT` varchar(255), PRIMARY KEY (`PLAYER` , `VARIABLE`));");
            SQLquery("CREATE TABLE IF NOT EXISTS `VARIABLES` (`VARIABLE` varchar(255) NOT NULL,`CONTENT` varchar(255), PRIMARY KEY (`VARIABLE`));");
        }
    }
    
    public static void SQLconnect() {
        try {
            SQLClass.log.info("| Connecting to database (MySQL) ...");
            String auto_reconnect = "";
            if (SQLClass.SQL_AUTO_RECONNECT) {
                auto_reconnect = "?autoReconnect=true&verifyServerCertificate=false&useSSL=true";
                keepAlive();
            }
            else {
                auto_reconnect = "?verifyServerCertificate=false&useSSL=true";
            }
            if (SQLClass.USE_NEWER_DRIVER) {
                Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
            }
            else {
                Class.forName("com.mysql.jdbc.Driver").newInstance();
            }
            final String conn = "jdbc:mysql://" + SQLClass.SQL_HOST + ":" + SQLClass.SQL_PORT + "/" + SQLClass.SQL_DATA + auto_reconnect;
            SQLClass.con = DriverManager.getConnection(conn, SQLClass.SQL_USER, SQLClass.SQL_PASS);
            SQLClass.log.info("| Connected.");
        }
        catch (final ClassNotFoundException ex) {
            SQLClass.log.warning("[MyCmd] MySQL driver not found!");
            SQLClass.SQL_USE = false;
        }
        catch (final SQLException ex2) {
            SQLClass.log.warning("[MyCmd] Error while fetching MySQL connection!");
            SQLClass.log.warning(ex2.getMessage());
            SQLClass.SQL_USE = false;
        }
        catch (final Exception ex3) {
            SQLClass.log.warning("[MyCmd] Unknown error while fetchting MySQL connection.");
            SQLClass.SQL_USE = false;
        }
    }
    
    public static Connection SQLgetConnection() {
        return SQLClass.con;
    }
    
    public static void SQLquery(final String sql) {
        final SQLQuery bq = new SQLQuery(sql, SQLClass.log, SQLClass.con, (Plugin)Main.instance);
        final ExecutorService executor = Executors.newCachedThreadPool();
        executor.execute(bq);
        executor.shutdown();
    }
    
    public static void SQLdisconnect() {
        final SQLEnd end = new SQLEnd(Main.instance, SQLClass.log, SQLClass.con);
        final ExecutorService executor = Executors.newCachedThreadPool();
        executor.execute(end);
        executor.shutdown();
    }
    
    public static HashMap<String, String> getAllPlayerDataOfASingleUser(final String PlayerName_or_UUID) {
        try {
            final Statement stmt = SQLClass.con.createStatement();
            final ResultSet r = stmt.executeQuery("SELECT `VARIABLE`,`CONTENT` FROM `PLAYERDATA` WHERE `PLAYER` = '" + PlayerName_or_UUID + "';");
            final HashMap<String, String> variables = new HashMap<String, String>();
            if (r.next()) {
                variables.put(r.getString("VARIABLE"), r.getString("CONTENT"));
                while (r.next()) {
                    variables.put(r.getString("VARIABLE"), r.getString("CONTENT"));
                }
                stmt.close();
                r.close();
                return variables;
            }
            stmt.close();
            r.close();
            return null;
        }
        catch (final SQLException ex) {
            System.err.println("SELECT `VARIABLE`,`CONTENT` FROM `PLAYERDATA` WHERE `PLAYER` = '" + PlayerName_or_UUID + "';");
            System.err.println("MySQL-Error: " + ex.getMessage());
            return null;
        }
        catch (final NullPointerException ex2) {
            System.err.println("Error while performing a query. (NullPointerException)");
            return null;
        }
    }
    
    public static String getPlayerDataSingleContent(final String PlayerName_or_UUID, final String Variable_Name) {
        try {
            final Statement stmt = SQLClass.con.createStatement();
            final ResultSet r = stmt.executeQuery("SELECT `CONTENT` FROM `PLAYERDATA` WHERE `PLAYER` = '" + PlayerName_or_UUID + "' AND `VARIABLE` = '" + Variable_Name + "';");
            if (r.next()) {
                final String Content = r.getString("CONTENT");
                stmt.close();
                r.close();
                return Content;
            }
            stmt.close();
            r.close();
            return Language.PLAYERDATA_ERROR_MESSAGE;
        }
        catch (final SQLException ex) {
            System.err.println("SELECT `CONTENT` FROM `PLAYERDATA` WHERE `PLAYER` = '" + PlayerName_or_UUID + "' AND `VARIABLE` = '" + Variable_Name + "';");
            System.err.println("MySQL-Error: " + ex.getMessage());
            return null;
        }
        catch (final NullPointerException ex2) {
            System.err.println("Error while performing a query. (NullPointerException)");
            return null;
        }
    }
    
    public static void setPlayerDataContent(final String Player_Name, final String Content_Name, String Value) {
        Value = Value.replace("\\", "");
        Value = Value.replace("'", "\\'");
        SQLquery("INSERT INTO `PLAYERDATA` (PLAYER,VARIABLE,CONTENT) VALUES ('" + Player_Name + "','" + Content_Name + "','" + Value + "') " + "ON DUPLICATE KEY UPDATE `CONTENT` = '" + Value + "';");
    }
    
    public static void removePlayerDataContent(final String Player_Name, String Content_Name) {
        Content_Name = Content_Name.replace("\\", "");
        Content_Name = Content_Name.replace("'", "\\'");
        SQLquery("DELETE FROM `PLAYERDATA` WHERE `PLAYER` = '" + Player_Name + "' AND `VARIABLE` = '" + Content_Name + "';");
    }
    
    public static void deleteALLPlayerDataContent(final String Player_Name) {
        SQLquery("DELETE FROM `PLAYERDATA` WHERE `PLAYER` = '" + Player_Name + "';");
    }
    
    public static void setPlayerDataContentToAllAccountAtOnce(final String Content_Name, String Value) {
        Value = Value.replace("\\", "");
        Value = Value.replace("'", "\\'");
        SQLquery("UPDATE `PLAYERDATA` SET `CONTENT` = '" + Content_Name + "' " + "WHERE `VARIABLE` = '" + Value + "';");
    }
    
    public static List<String> GetSqlTopPlayerData(final int size, final String var_name) {
        final List<String> Classifica = new ArrayList<String>();
        if (SQLClass.SQL_USE) {
            try {
                final Statement stmt = SQLClass.con.createStatement();
                final ResultSet r = stmt.executeQuery("SELECT PLAYER,VARIABLE,CONTENT FROM PLAYERDATA WHERE VARIABLE='" + var_name + "' GROUP BY PLAYER ORDER BY CONTENT DESC LIMIT " + size + ";");
                if (r.next()) {
                    Classifica.add(String.valueOf(r.getString("PLAYER")) + ":" + r.getString("VARIABLE") + ":" + r.getString("CONTENT"));
                    int i = 0;
                    while (r.next()) {
                        if (i >= 10) {
                            break;
                        }
                        Classifica.add(String.valueOf(r.getString("PLAYER")) + ":" + r.getString("VARIABLE") + ":" + r.getString("CONTENT"));
                        ++i;
                    }
                }
                else {
                    Classifica.add(Language.PLAYERDATA_ERROR_MESSAGE);
                }
                stmt.close();
                r.close();
                return Classifica;
            }
            catch (final SQLException ex) {
                System.err.println("SELECT PLAYER,CONTENT FROM PLAYERDATA WHERE VARIABLE='\"+var_name+\"' GROUP BY PLAYER ORDER BY CONTENT DESC LIMIT X;");
                System.err.println("MySQL-Error: " + ex.getMessage());
                return null;
            }
            catch (final NullPointerException ex2) {
                System.err.println("Error while performing a query. (NullPointerException)");
                return null;
            }
        }
        return Classifica;
    }
    
    public static void keepAlive() {
        Main.instance.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    SQLClass.log.info("[MyCmd] Checking MySql Connection");
                    SQLClass.getPlayerDataSingleContent("Dummy", "Nothing");
                }
                catch (final Exception ex) {}
            }
        }, 400L, 96000L);
    }
}
