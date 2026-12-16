// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.upgrade.joinreward;

import java.sql.PreparedStatement;
import java.sql.Connection;
import com.projectkorra.projectkorra.upgrade.UpgradeSQLService;
import lombok.Generated;
import java.util.logging.Logger;

public class JoinRewardUpgradeSqlService
{
    @Generated
    private static final Logger log;
    private final UpgradeSQLService upgradeSQLService;
    
    public JoinRewardUpgradeSqlService(final UpgradeSQLService upgradeSQLService) {
        this.upgradeSQLService = upgradeSQLService;
    }
    
    public boolean isConnected() {
        return this.upgradeSQLService.isConnected();
    }
    
    public boolean isRewarded(final String player) {
        final String sql = "SELECT `player` FROM `join_reward` WHERE `player` = ? LIMIT 1;";
        try (final Connection connection = this.upgradeSQLService.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, player);
            return statement.executeQuery().next();
        }
        catch (final Exception e) {
            JoinRewardUpgradeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u0434\u0430\u043d\u043d\u044b\u0435 \u043e \u043d\u0430\u0433\u0440\u0430\u0434\u0435 \u0437\u0430 \u0432\u0445\u043e\u0434 \u0438\u0433\u0440\u043e\u043a\u0430 " + player);
            JoinRewardUpgradeSqlService.log.severe("----------------------------------------------------------------");
            JoinRewardUpgradeSqlService.log.severe(e.getMessage());
            return false;
        }
    }
    
    public boolean giveReward(final String player, final int amount) {
        final String sql = "INSERT INTO `join_reward` (`player`, `amount`) VALUES (?,?)";
        try (final Connection connection = this.upgradeSQLService.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, player);
            statement.setInt(2, amount);
            statement.executeUpdate();
            return true;
        }
        catch (final Exception e) {
            JoinRewardUpgradeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0432\u044b\u0434\u0430\u0442\u044c \u043d\u0430\u0433\u0440\u0430\u0434\u0443 \u0437\u0430 \u0432\u0445\u043e\u0434 \u0438\u0433\u0440\u043e\u043a\u0443 " + player);
            JoinRewardUpgradeSqlService.log.severe("----------------------------------------------------------------");
            JoinRewardUpgradeSqlService.log.severe(e.getMessage());
            return false;
        }
    }
    
    static {
        log = Logger.getLogger(JoinRewardUpgradeSqlService.class.getName());
    }
}
