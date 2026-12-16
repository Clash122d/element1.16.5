// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.upgrade.skill;

import java.util.Iterator;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.util.Map;
import java.util.HashMap;
import com.projectkorra.projectkorra.data.skill.SkillUpgrades;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.upgrade.UpgradeSQLService;
import lombok.Generated;
import java.util.logging.Logger;

public class SkillUpgradeSqlService
{
    @Generated
    private static final Logger log;
    private final UpgradeSQLService upgradeSQLService;
    
    public SkillUpgradeSqlService(final UpgradeSQLService upgradeSQLService) {
        this.upgradeSQLService = upgradeSQLService;
    }
    
    public boolean isConnected() {
        return this.upgradeSQLService.isConnected();
    }
    
    public SkillUpgrades loadSkillUpgrades(final Player player) {
        final Map<String, Integer> upgrades = new HashMap<String, Integer>();
        final String sql = "SELECT `skill`, `level` FROM `upgrades` WHERE `player` = ?;";
        try (final Connection connection = this.upgradeSQLService.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, player.getName());
            final ResultSet gemsEntries = statement.executeQuery();
            while (gemsEntries.next()) {
                final String skill = gemsEntries.getString("skill");
                final int level = gemsEntries.getInt("level");
                upgrades.put(skill, level);
            }
        }
        catch (final Exception e) {
            SkillUpgradeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u0434\u0430\u043d\u043d\u044b\u0435 \u043e\u0431 \u0443\u043b\u0443\u0447\u0448\u0435\u043d\u0438\u044f\u0445 \u0438\u0433\u0440\u043e\u043a\u0430 " + String.valueOf(player));
            SkillUpgradeSqlService.log.severe("----------------------------------------------------------------");
            SkillUpgradeSqlService.log.severe(e.getMessage());
        }
        return new SkillUpgrades(player, upgrades);
    }
    
    public void updateSkillUpgrade(final Player player, final String skill, final int level) {
        final String sql = "INSERT INTO `upgrades` (`player`, `skill`, `level`) VALUES (?,?,?) ON DUPLICATE KEY UPDATE `level` = ?;";
        try (final Connection connection = this.upgradeSQLService.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, player.getName());
            statement.setString(2, skill);
            statement.setInt(3, level);
            statement.setInt(4, level);
            statement.executeUpdate();
        }
        catch (final Exception e) {
            SkillUpgradeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043e\u0431\u043d\u043e\u0432\u0438\u0442\u044c \u0434\u0430\u043d\u043d\u044b\u0435 \u043e\u0431 \u0443\u043b\u0443\u0447\u0448\u0435\u043d\u0438\u044f\u0445 \u0438\u0433\u0440\u043e\u043a\u0430 " + String.valueOf(player));
            SkillUpgradeSqlService.log.severe("----------------------------------------------------------------");
            SkillUpgradeSqlService.log.severe(e.getMessage());
        }
    }
    
    public void updateSkillUpgrades(final Player player, final SkillUpgrades upgrades) {
        final String sql = "INSERT INTO `upgrades` (`player`, `skill`, `level`) VALUES (?,?,?) ON DUPLICATE KEY UPDATE `level` = ?;";
        try (final Connection connection = this.upgradeSQLService.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            for (final String skill : upgrades.getSkills()) {
                final int level = upgrades.getSkillLevel(skill);
                statement.setString(1, player.getName());
                statement.setString(2, skill);
                statement.setInt(3, level);
                statement.setInt(4, level);
                statement.addBatch();
            }
            statement.executeBatch();
        }
        catch (final Exception e) {
            SkillUpgradeSqlService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043e\u0431\u043d\u043e\u0432\u0438\u0442\u044c \u0434\u0430\u043d\u043d\u044b\u0435 \u043e\u0431 \u0443\u043b\u0443\u0447\u0448\u0435\u043d\u0438\u044f\u0445 \u0438\u0433\u0440\u043e\u043a\u0430 " + String.valueOf(player));
            SkillUpgradeSqlService.log.severe("----------------------------------------------------------------");
            SkillUpgradeSqlService.log.severe(e.getMessage());
        }
    }
    
    static {
        log = Logger.getLogger(SkillUpgradeSqlService.class.getName());
    }
}
