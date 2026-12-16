// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.upgrade.gem;

import java.sql.Statement;
import java.util.function.Function;
import org.bukkit.OfflinePlayer;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.entity.Player;
import java.util.Collection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Connection;
import com.projectkorra.projectkorra.upgrade.UpgradeSQLService;
import lombok.Generated;
import java.util.logging.Logger;

public class GemUpgradeSqlService
{
    @Generated
    private static final Logger log;
    private final UpgradeSQLService upgradeSQLService;
    
    public GemUpgradeSqlService(final UpgradeSQLService upgradeSQLService) {
        this.upgradeSQLService = upgradeSQLService;
    }
    
    public boolean isConnected() {
        return this.upgradeSQLService.isConnected();
    }
    
    public int getGems(final String player) {
        int amount = 0;
        final String sql = "SELECT `amount` FROM `gems` WHERE `player` = ? LIMIT 1;";
        try (final Connection connection = this.upgradeSQLService.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, player);
            final ResultSet gemsEntries = statement.executeQuery();
            if (gemsEntries.next()) {
                amount = gemsEntries.getInt("amount");
            }
        }
        catch (final Exception e) {
            GemUpgradeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u0434\u0430\u043d\u043d\u044b\u0435 \u043e \u0433\u0435\u043c\u0430\u0445 \u0438\u0433\u0440\u043e\u043a\u0430 " + player);
            GemUpgradeSqlService.log.severe("----------------------------------------------------------------");
            GemUpgradeSqlService.log.severe(e.getMessage());
        }
        return amount;
    }
    
    public Map<String, Integer> getGems(final Collection<? extends Player> players) {
        final Map<String, Integer> gems = new HashMap<String, Integer>();
        String sql = "SELECT `player`, `amount` FROM `gems`";
        if (!players.isEmpty()) {
            sql = sql + " WHERE `player` IN ('%s'" + ",'%s'".repeat(players.size() - 1);
            sql = sql.formatted(players.stream().map((Function<? super Player, ?>)OfflinePlayer::getName).toArray());
        }
        sql = sql;
        try (final Connection connection = this.upgradeSQLService.getDataSource().getConnection();
             final Statement statement = connection.createStatement()) {
            final ResultSet gemsEntries = statement.executeQuery(sql);
            while (gemsEntries.next()) {
                final String playerName = gemsEntries.getString("player");
                final int amount = gemsEntries.getInt("amount");
                gems.put(playerName, amount);
            }
        }
        catch (final Exception e) {
            GemUpgradeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u0434\u0430\u043d\u043d\u044b\u0435 \u043e \u0433\u0435\u043c\u0430\u0445 \u0438\u0433\u0440\u043e\u043a\u043e\u0432");
            GemUpgradeSqlService.log.severe("----------------------------------------------------------------");
            GemUpgradeSqlService.log.severe(e.getMessage());
        }
        return gems;
    }
    
    public boolean giveGems(final String player, final int amount) {
        final String sql = "INSERT INTO `gems` (`player`, `amount`) VALUES (?,?) ON DUPLICATE KEY UPDATE `amount` = `amount` + ?;";
        try (final Connection connection = this.upgradeSQLService.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, player);
            statement.setInt(2, amount);
            statement.setInt(3, amount);
            statement.executeUpdate();
            return true;
        }
        catch (final Exception e) {
            GemUpgradeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0432\u044b\u0434\u0430\u0442\u044c \u0433\u0435\u043c\u044b \u0438\u0433\u0440\u043e\u043a\u0443 " + player);
            GemUpgradeSqlService.log.severe("----------------------------------------------------------------");
            GemUpgradeSqlService.log.severe(e.getMessage());
            return false;
        }
    }
    
    public boolean takeGems(final String player, final int amount) {
        final String sql = "UPDATE `gems` SET amount = amount - ? WHERE `player` = ? AND `amount` >= ? LIMIT 1;";
        try (final Connection connection = this.upgradeSQLService.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, amount);
            statement.setString(2, player);
            statement.setInt(3, amount);
            return statement.executeUpdate() != 0;
        }
        catch (final Exception e) {
            GemUpgradeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043f\u0438\u0441\u0430\u0442\u044c \u0433\u0435\u043c\u044b \u0443 \u0438\u0433\u0440\u043e\u043a\u0430 " + player);
            GemUpgradeSqlService.log.severe("----------------------------------------------------------------");
            GemUpgradeSqlService.log.severe(e.getMessage());
            return false;
        }
    }
    
    static {
        log = Logger.getLogger(GemUpgradeSqlService.class.getName());
    }
}
