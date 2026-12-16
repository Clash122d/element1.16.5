// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.database;

import java.sql.ResultSet;
import lombok.Generated;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.elementtitles.util.ListUtils;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import ru.elementcraft.elementtitles.api.TPlayer;
import java.util.Map;
import java.util.logging.Logger;

public class StorageExecutions
{
    private final Logger logger;
    private final Storage storage;
    private final Map<String, TPlayer> tPlayerMap;
    
    public StorageExecutions(final Logger logger, final String host, final String username, final String password, final String database, final String port) {
        this.tPlayerMap = new HashMap<String, TPlayer>();
        this.logger = logger;
        this.storage = new HikariStorage(host, username, password, database, port);
        this.storage.executor().update("CREATE TABLE IF NOT EXISTS `titles` (`id` int NOT NULL AUTO_INCREMENT, `username` varchar(255) NOT NULL UNIQUE, `titles` varchar(2000) NOT NULL, `selected` varchar(2000) NOT NULL, PRIMARY KEY (`id`)) DEFAULT CHARSET=utf8 COLLATE utf8_bin AUTO_INCREMENT=0", new Object[0]);
    }
    
    public void set(final String playerName, final String number) {
        this.logger.info("Adding title " + number + " to player " + playerName);
        TPlayer tPlayer = this.getTPlayer(playerName);
        if (tPlayer == null) {
            tPlayer = new TPlayer(playerName, new ArrayList<String>(Collections.singletonList(number)), number);
            this.tPlayerMap.put(playerName, tPlayer);
            this.storage.asyncExecutor().update("INSERT INTO `titles` (`username`, `titles`, `selected`) VALUES (?, ?, ?)", playerName, number, number);
        }
        else {
            tPlayer.addTitle(number);
            this.storage.asyncExecutor().update("UPDATE `titles` SET `titles`=?, `selected`=? WHERE `username`=?", ListUtils.toList(tPlayer.getTitles()), number, playerName);
        }
    }
    
    public void setNull(final String playerName) {
        final TPlayer tPlayer = this.getTPlayer(playerName);
        if (tPlayer != null) {
            tPlayer.setSelectedTitle(null);
            this.storage.asyncExecutor().update("UPDATE `titles` SET `titles`=?, `selected`='null' WHERE `username`=?", ListUtils.toList(tPlayer.getTitles()), playerName);
        }
    }
    
    public void select(final String playerName, final String number) {
        final TPlayer tPlayer = this.getTPlayer(playerName);
        if (tPlayer != null) {
            tPlayer.setSelectedTitle(number);
            this.storage.asyncExecutor().update("UPDATE `titles` SET `titles`=?, `selected`=? WHERE `username`=?", ListUtils.toList(tPlayer.getTitles()), number, playerName);
        }
    }
    
    public TPlayer getTPlayer(final String playerName) {
        try {
            if (this.tPlayerMap.containsKey(playerName)) {
                return this.tPlayerMap.get(playerName);
            }
            final CompletableFuture<TPlayer> future = new CompletableFuture<TPlayer>();
            this.storage.asyncExecutor().result("SELECT * FROM `titles` WHERE `username` = ?", resultSet -> {
                if (resultSet.next()) {
                    final String selected = resultSet.getString("selected");
                    new TPlayer(resultSet.getString("username"), ListUtils.getList(resultSet.getString("titles")), selected.equals("null") ? null : selected);
                    final TPlayer value;
                    future.complete(value);
                    return;
                }
                else {
                    future.complete(null);
                    return;
                }
            }, playerName);
            final TPlayer tPlayer = future.get(1L, TimeUnit.SECONDS);
            this.tPlayerMap.put(playerName, tPlayer);
            return tPlayer;
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public void invalidate(final String nickname) {
        this.tPlayerMap.remove(nickname);
    }
    
    @Generated
    public Logger getLogger() {
        return this.logger;
    }
    
    @Generated
    public Storage getStorage() {
        return this.storage;
    }
    
    @Generated
    public Map<String, TPlayer> getTPlayerMap() {
        return this.tPlayerMap;
    }
}
