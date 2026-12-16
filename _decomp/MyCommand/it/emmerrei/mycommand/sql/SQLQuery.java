// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.sql;

import java.sql.Statement;
import java.sql.SQLException;
import org.bukkit.plugin.Plugin;
import java.sql.Connection;
import java.util.logging.Logger;

public class SQLQuery extends Thread
{
    private String sql;
    private Logger log;
    private Connection con;
    
    public SQLQuery(final String sql, final Logger log, final Connection con, final Plugin plugin) {
        this.setDaemon(false);
        this.sql = sql;
        this.log = log;
        this.con = con;
    }
    
    @Override
    public void run() {
        SQLClass.lock.lock();
        try {
            final Statement stmt = this.con.createStatement();
            stmt.executeUpdate(this.sql);
            stmt.close();
        }
        catch (final SQLException ex) {
            this.log.warning("[MyCmd] An error occurred with following query: " + this.sql);
            this.log.warning(ex.getMessage());
            SQLClass.SQLdisconnect();
        }
        catch (final NullPointerException ex2) {
            this.log.warning("[MyCmd] An error occurred while performing a query. (NullPointerException)");
        }
        SQLClass.lock.unlock();
    }
}
