// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.sql;

import me.yic.xconomy.data.DataFormat;
import me.yic.xconomy.info.MessageConfig;
import me.yic.xconomy.AdapterManager;
import java.sql.ResultSet;
import me.yic.xconomy.adapter.comp.CPlayer;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.utils.UUIDMode;
import me.yic.xconomy.XConomyLoad;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

public class SQLLogin extends SQL
{
    public static void updatelogininfo(final UUID uuid) {
        final Connection connection = SQLLogin.database.getConnectionAndCheck();
        final Date dd = new Date();
        final String sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(dd);
        try {
            final String sql = "INSERT INTO " + SQLLogin.tableLoginName + " (UUID,last_time) values(?,?) ON DUPLICATE KEY UPDATE last_time = ?";
            final PreparedStatement statement = connection.prepareStatement(sql);
            if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE)) {
                statement.setString(1, DataCon.getPlayerData(uuid).getUniqueId().toString());
            }
            else {
                statement.setString(1, uuid.toString());
            }
            statement.setString(2, sd);
            statement.setString(3, sd);
            statement.executeUpdate();
            statement.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
        SQLLogin.database.closeHikariConnection(connection);
    }
    
    public static void getPlayerlogin(final CPlayer pp) {
        try {
            final Connection connection = SQLLogin.database.getConnectionAndCheck();
            final PreparedStatement statement = connection.prepareStatement("select player, amount from " + SQLLogin.tableRecordName + " where operation = 'WITHDRAW' and type = 'PLAYER_COMMAND' and command like('pay " + pp.getName() + "%') and datetime > (select last_time from " + SQLLogin.tableLoginName + " where UUID = ?);");
            if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE)) {
                statement.setString(1, DataCon.getPlayerData(pp.getUniqueId()).getUniqueId().toString());
            }
            else {
                statement.setString(1, pp.getUniqueId().toString());
            }
            final ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                final String otherp = rs.getString(1);
                final double amount = rs.getDouble(2);
                sendMessages(pp, otherp, amount);
            }
            rs.close();
            statement.close();
            SQLLogin.database.closeHikariConnection(connection);
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    private static void sendMessages(final CPlayer sender, final String name, final double amount) {
        final String PREFIX = AdapterManager.translateColorCodes("prefix");
        String message = AdapterManager.translateColorCodes(MessageConfig.PAY_RECEIVE);
        message = PREFIX + message.replace("%player%", name).replace("%amount%", DataFormat.shown(amount));
        if (!message.replace(PREFIX, "").equalsIgnoreCase("")) {
            if (message.contains("\\n")) {
                final String[] messs = message.split("\\\\n");
                sender.sendMessage(messs);
            }
            else {
                sender.sendMessage(message);
            }
        }
    }
}
