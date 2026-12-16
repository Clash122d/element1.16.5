// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.conversion.converter;

import java.sql.ResultSet;
import java.util.Map;
import java.util.SortedSet;
import java.sql.Statement;
import java.lang.reflect.Method;
import su.nightexpress.gamepoints.data.PointsDataHandler;
import java.util.Collections;
import org.black_ixx.playerpoints.manager.DataManager;
import java.util.UUID;
import java.util.HashMap;
import org.black_ixx.playerpoints.models.SortedPlayer;
import java.util.TreeSet;
import java.sql.Connection;
import su.nexmedia.engine.api.data.AbstractDataHandler;
import org.bukkit.Bukkit;
import su.nightexpress.gamepoints.GamePoints;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.conversion.CurrencyConverter;

public class GamePointsConverter extends CurrencyConverter
{
    public GamePointsConverter(final RosePlugin rosePlugin) {
        super(rosePlugin, "GamePoints");
    }
    
    @Override
    public void convert() {
        final PointsDataHandler pointsDataHandler = ((GamePoints)Bukkit.getPluginManager().getPlugin("GamePoints")).getData();
        try {
            final Method method_getConnection = AbstractDataHandler.class.getDeclaredMethod("getConnection", (Class<?>[])new Class[0]);
            method_getConnection.setAccessible(true);
            final Connection connection = (Connection)method_getConnection.invoke(pointsDataHandler, new Object[0]);
            this.rosePlugin.getLogger().warning("Converting data from GamePoints, this may take a while if you have a lot of data...");
            final String query = "SELECT uuid, name, balance FROM gamepoints_users";
            try (final Statement statement = connection.createStatement()) {
                final SortedSet<SortedPlayer> players = new TreeSet<SortedPlayer>();
                final Map<UUID, String> usernameMap = new HashMap<UUID, String>();
                int count = 0;
                final ResultSet resultSet = statement.executeQuery(query);
                while (resultSet.next()) {
                    try {
                        final UUID uuid = UUID.fromString(resultSet.getString("uuid"));
                        final String name = resultSet.getString("name");
                        final int balance = resultSet.getInt("balance");
                        if (balance > 0) {
                            players.add(new SortedPlayer(uuid, name, balance));
                        }
                        usernameMap.put(uuid, name);
                        if (++count % 500 != 0) {
                            continue;
                        }
                        this.rosePlugin.getLogger().warning(String.format("Converted %d entries...", count));
                    }
                    catch (final Exception ex) {}
                }
                final DataManager dataManager = this.rosePlugin.getManager(DataManager.class);
                dataManager.importData(players, Collections.emptyMap());
                dataManager.updateCachedUsernames(usernameMap);
                this.rosePlugin.getLogger().warning(String.format("Successfully converted %d entries!", count));
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
