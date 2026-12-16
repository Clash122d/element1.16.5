// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.sql.PreparedStatement;
import java.util.Iterator;
import java.util.concurrent.ForkJoinPool;
import java.util.Map;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.concurrent.ConcurrentHashMap;
import com.projectkorra.projectkorra.storage.DBConnection;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;

public class DBCooldownManager
{
    public CompletableFuture<ConcurrentMap<String, Cooldown>> loadCooldowns(final UUID uuid) {
        return (CompletableFuture<ConcurrentMap<String, Cooldown>>)CompletableFuture.supplyAsync(() -> DBConnection.sql.doRawQuery("SELECT cooldown, value, timeAdded FROM pk_cooldowns WHERE uuid = ?;", preparedStatement -> {
            try {
                try {
                    preparedStatement.setString(1, uuid.toString());
                    try (final ResultSet resultSet = preparedStatement.executeQuery()) {
                        final ConcurrentHashMap<String, Cooldown> cooldowns = new ConcurrentHashMap<String, Cooldown>();
                        while (resultSet.next()) {
                            final String name = resultSet.getString("cooldown");
                            final double value = resultSet.getDouble("value");
                            final long timeAdded = resultSet.getLong("timeAdded");
                            final long offlineTime = System.currentTimeMillis() - timeAdded;
                            final long offlineTimeTicks = offlineTime / 50L;
                            final double newValue = value - offlineTimeTicks;
                            if (newValue <= 0.0) {
                                continue;
                            }
                            else {
                                cooldowns.put(name, new Cooldown(newValue));
                            }
                        }
                        return;
                    }
                    if (preparedStatement != null) {
                        preparedStatement.close();
                    }
                }
                catch (final Throwable t2) {
                    if (preparedStatement != null) {
                        try {
                            preparedStatement.close();
                        }
                        catch (final Throwable exception2) {
                            t2.addSuppressed(exception2);
                        }
                    }
                    throw t2;
                }
            }
            catch (final SQLException e) {
                throw new RuntimeException(e);
            }
        }));
    }
    
    public void saveCooldowns(final UUID uuid, final Map<String, Cooldown> cooldowns) {
        this.saveCooldowns(uuid, cooldowns, true);
    }
    
    public void saveCooldowns(final UUID uuid, final Map<String, Cooldown> cooldowns, final boolean async) {
        if (async) {
            ForkJoinPool.commonPool().execute(() -> this.handleSaveCooldowns(uuid, cooldowns));
            return;
        }
        this.handleSaveCooldowns(uuid, cooldowns);
    }
    
    private void handleSaveCooldowns(final UUID uuid, final Map<String, Cooldown> cooldowns) {
        DBConnection.sql.doRawQuery("DELETE FROM pk_cooldowns WHERE uuid = ?;", preparedStatement -> {
            try {
                try {
                    preparedStatement.setString(1, uuid.toString());
                    preparedStatement.executeUpdate();
                    if (preparedStatement != null) {
                        preparedStatement.close();
                    }
                }
                catch (final Throwable t) {
                    if (preparedStatement != null) {
                        try {
                            preparedStatement.close();
                        }
                        catch (final Throwable exception) {
                            t.addSuppressed(exception);
                        }
                    }
                    throw t;
                }
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
            return null;
        });
        final long timeAdded = System.currentTimeMillis();
        for (final Map.Entry<String, Cooldown> entry : cooldowns.entrySet()) {
            final String name = entry.getKey();
            final Cooldown cooldown = entry.getValue();
            DBConnection.sql.savePlayerCooldowns(uuid, name, cooldown.getCooldown(), timeAdded);
        }
    }
}
