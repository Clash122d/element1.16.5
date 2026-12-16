// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.sql;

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
import lombok.Generated;
import java.util.logging.Logger;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class CoinExchangeSqlService
{
    @Generated
    private static final Logger log;
    private ExchangeSQLService exchangeSQLService;
    
    private CoinExchangeSqlService() {
    }
    
    public boolean isConnected() {
        return this.exchangeSQLService.isConnected();
    }
    
    public int getCoins(final String player) {
        int amount = 0;
        final String sql = "SELECT `amount` FROM `coins` WHERE `player` = ? LIMIT 1;";
        try (final Connection connection = this.exchangeSQLService.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, player);
            final ResultSet coinsEntries = statement.executeQuery();
            if (coinsEntries.next()) {
                amount = coinsEntries.getInt("amount");
            }
        }
        catch (final Exception e) {
            CoinExchangeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u0434\u0430\u043d\u043d\u044b\u0435 \u043e \u0431\u0438\u0440\u0436\u0430-\u043a\u043e\u0438\u043d\u0430\u0445 \u0438\u0433\u0440\u043e\u043a\u0430 " + player);
            CoinExchangeSqlService.log.severe("----------------------------------------------------------------");
            CoinExchangeSqlService.log.severe(e.getMessage());
        }
        return amount;
    }
    
    public Map<String, Integer> getCoins(final Collection<? extends Player> players) {
        final Map<String, Integer> coins = new HashMap<String, Integer>();
        String sql = "SELECT `player`, `amount` FROM `coins`";
        if (!players.isEmpty()) {
            sql = sql + " WHERE `player` IN ('%s'" + ",'%s'".repeat(players.size() - 1);
            sql = sql.formatted(players.stream().map((Function<? super Player, ?>)OfflinePlayer::getName).toArray());
        }
        sql = sql;
        try (final Connection connection = this.exchangeSQLService.getDataSource().getConnection();
             final Statement statement = connection.createStatement()) {
            final ResultSet coinsEntries = statement.executeQuery(sql);
            while (coinsEntries.next()) {
                final String playerName = coinsEntries.getString("player");
                final int amount = coinsEntries.getInt("amount");
                coins.put(playerName, amount);
            }
        }
        catch (final Exception e) {
            CoinExchangeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u0434\u0430\u043d\u043d\u044b\u0435 \u043e \u0431\u0438\u0440\u0436\u0430-\u043a\u043e\u0438\u043d\u0430\u0445 \u0438\u0433\u0440\u043e\u043a\u043e\u0432");
            CoinExchangeSqlService.log.severe("----------------------------------------------------------------");
            CoinExchangeSqlService.log.severe(e.getMessage());
        }
        return coins;
    }
    
    public boolean giveCoins(final String player, final int amount) {
        final String sql = "INSERT INTO `coins` (`player`, `amount`) VALUES (?,?) ON DUPLICATE KEY UPDATE `amount` = `amount` + ?;";
        try (final Connection connection = this.exchangeSQLService.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, player);
            statement.setInt(2, amount);
            statement.setInt(3, amount);
            statement.executeUpdate();
            return true;
        }
        catch (final Exception e) {
            CoinExchangeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0432\u044b\u0434\u0430\u0442\u044c \u0431\u0438\u0440\u0436\u0430-\u043a\u043e\u0438\u043d\u044b \u0438\u0433\u0440\u043e\u043a\u0443 " + player);
            CoinExchangeSqlService.log.severe("----------------------------------------------------------------");
            CoinExchangeSqlService.log.severe(e.getMessage());
            return false;
        }
    }
    
    public boolean takeCoins(final String player, final int amount) {
        final String sql = "UPDATE `coins` SET amount = amount - ? WHERE `player` = ? AND `amount` >= ? LIMIT 1;";
        try (final Connection connection = this.exchangeSQLService.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, amount);
            statement.setString(2, player);
            statement.setInt(3, amount);
            return statement.executeUpdate() != 0;
        }
        catch (final Exception e) {
            CoinExchangeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043f\u0438\u0441\u0430\u0442\u044c \u0431\u0438\u0440\u0436\u0430-\u043a\u043e\u0438\u043d\u044b \u0443 \u0438\u0433\u0440\u043e\u043a\u0430 " + player);
            CoinExchangeSqlService.log.severe("----------------------------------------------------------------");
            CoinExchangeSqlService.log.severe(e.getMessage());
            return false;
        }
    }
    
    static {
        log = Logger.getLogger(CoinExchangeSqlService.class.getName());
    }
}
