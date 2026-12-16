// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.database;

import org.bukkit.plugin.Plugin;
import java.util.UUID;
import org.bukkit.Bukkit;
import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.entity.Player;
import me.jet315.antiafkpro.manager.PlayerController;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import me.jet315.antiafkpro.properties.Properties;

public class DataController
{
    private Properties properties;
    private JetsAntiAFKPro instance;
    private PlayerController playerController;
    private Database database;
    
    public DataController(final JetsAntiAFKPro instance, final Properties properties, final PlayerController playerController) {
        this.instance = instance;
        this.properties = properties;
        this.playerController = playerController;
    }
    
    public void enable() {
        this.initialise();
    }
    
    private void initialise() {
        if (this.properties.isStorePlayerTime()) {
            if (this.properties.getDatabaseType() == DatabaseType.MYSQL) {
                this.database = new MySQL(this.instance, this.properties, this.properties.getMySQLHost(), this.properties.getMySQLPort(), this.properties.getMySQLDB(), this.properties.getMySQLUser(), this.properties.getMySQLPassword());
            }
            else {
                this.database = new SQLite(this.instance, this.properties, this.properties.getSqliteDB());
            }
            this.database.initialise();
        }
    }
    
    public void asyncAddAFKPlayer(final Player player) {
        final UUID uniqueId = player.getUniqueId();
        if (player == null || !player.isOnline()) {
            return;
        }
        if (!this.properties.isStorePlayerTime()) {
            this.playerController.addAFKPlayer(new AFKPlayer(player, uniqueId, 0));
            return;
        }
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                DataController.this.playerController.addAFKPlayer(new AFKPlayer(player, uniqueId, DataController.this.database.queryPlayTime("SELECT * FROM player_afk_data WHERE uuid='" + uniqueId.toString() + "';")));
            }
        });
    }
    
    public void removeAFKPlayer(final Player player, final boolean b) {
        if (player == null) {
            return;
        }
        final AFKPlayer afkPlayer = this.playerController.getOnlinePlayers().get(player.getUniqueId());
        if (afkPlayer == null) {
            return;
        }
        this.playerController.removeAFKPlayer(afkPlayer);
        if (!this.properties.isStorePlayerTime()) {
            return;
        }
        final int secondsPlayed = afkPlayer.getSecondsPlayed();
        if (secondsPlayed == -1) {
            return;
        }
        final UUID uniqueId = player.getUniqueId();
        if (b) {
            Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.instance, (Runnable)new Runnable() {
                @Override
                public void run() {
                    DataController.this.database.queryVoid("REPLACE INTO player_afk_data (uuid,playtime) VALUES('" + uniqueId.toString() + "','" + secondsPlayed + "');");
                }
            });
        }
        else {
            this.database.queryVoid("REPLACE INTO player_afk_data (uuid,playtime) VALUES('" + uniqueId.toString() + "','" + secondsPlayed + "');");
        }
    }
    
    public Database getDatabase() {
        return this.database;
    }
}
