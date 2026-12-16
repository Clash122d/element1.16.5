// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.sql;

import java.sql.ResultSet;
import me.yic.xconomy.XConomyLoad;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import me.yic.xconomy.XConomy;

public class SQLUpdateTable extends SQL
{
    public static void updataTable() {
        final Connection connection = SQLUpdateTable.database.getConnectionAndCheck();
        try {
            final PreparedStatement statementa = connection.prepareStatement("select * from " + SQLUpdateTable.tableName + " where hidden = '1'");
            statementa.executeQuery();
            statementa.close();
            SQLUpdateTable.database.closeHikariConnection(connection);
        }
        catch (final SQLException e) {
            try {
                XConomy.getInstance().logger("\u5347\u7ea7\u6570\u636e\u5e93\u8868\u683c\u3002\u3002\u3002", 0, SQLUpdateTable.tableName);
                final PreparedStatement statementb = connection.prepareStatement("alter table " + SQLUpdateTable.tableName + " add column hidden int(5) not null default '0'");
                statementb.executeUpdate();
                statementb.close();
                SQLUpdateTable.database.closeHikariConnection(connection);
            }
            catch (final SQLException throwables) {
                throwables.printStackTrace();
            }
        }
    }
    
    public static void updataTable_record() {
        if (XConomyLoad.DConfig.isMySQL() && XConomyLoad.Config.TRANSACTION_RECORD) {
            final Connection connection = SQLUpdateTable.database.getConnectionAndCheck();
            try {
                final PreparedStatement statementa = connection.prepareStatement("desc " + SQLUpdateTable.tableRecordName + " date");
                final ResultSet rs = statementa.executeQuery();
                if (rs.next()) {
                    XConomy.getInstance().logger("\u5347\u7ea7\u6570\u636e\u5e93\u8868\u683c\u3002\u3002\u3002", 0, SQLUpdateTable.tableRecordName);
                    final PreparedStatement statementb = connection.prepareStatement("alter table " + SQLUpdateTable.tableRecordName + " rename to " + SQLUpdateTable.tableRecordName + "_old");
                    statementb.executeUpdate();
                    statementb.close();
                    createTable();
                }
            }
            catch (final SQLException e) {
                e.printStackTrace();
            }
            SQLUpdateTable.database.closeHikariConnection(connection);
        }
    }
}
