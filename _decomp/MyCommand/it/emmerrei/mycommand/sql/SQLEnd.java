// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.sql;

import java.sql.SQLException;
import it.emmerrei.mycommand.Main;
import java.sql.Connection;
import java.util.logging.Logger;

public class SQLEnd extends Thread
{
    private Logger log;
    private Connection con;
    
    public SQLEnd(final Main plugin, final Logger log, final Connection con) {
        this.setDaemon(false);
        this.log = log;
        this.con = con;
    }
    
    @Override
    public void run() {
        SQLClass.lock.lock();
        try {
            this.log.warning("|(MyCmd) Disconnecting from database (MySQL) ...");
            this.con.close();
        }
        catch (final SQLException ex) {
            this.log.warning("[MyCmd] An Error occurred while closing the connection...");
            this.log.warning(ex.getMessage());
        }
        catch (final NullPointerException ex2) {
            this.log.warning("[MyCmd] An Error occurred while closing the connection...");
        }
        if (!SQLClass.SQL_DSC) {
            this.log.info("[MyCmd] Reconnecting to database (MySQL) ...");
            SQLClass.SQLconnect();
        }
        SQLClass.lock.unlock();
    }
}
