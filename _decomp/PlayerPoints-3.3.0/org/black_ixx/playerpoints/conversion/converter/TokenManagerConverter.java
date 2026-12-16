// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.conversion.converter;

import java.util.List;
import java.util.Iterator;
import java.lang.reflect.Field;
import java.util.SortedSet;
import java.util.Collections;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.models.SortedPlayer;
import java.util.TreeSet;
import java.util.UUID;
import me.realized.tokenmanager.data.database.Database;
import me.realized.tokenmanager.data.DataManager;
import me.realized.tokenmanager.TokenManagerPlugin;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.conversion.CurrencyConverter;

public class TokenManagerConverter extends CurrencyConverter
{
    public TokenManagerConverter(final RosePlugin rosePlugin) {
        super(rosePlugin, "TokenManager");
    }
    
    @Override
    public void convert() {
        final TokenManagerPlugin tokenManager = (TokenManagerPlugin)this.plugin;
        final DataManager dataManager = tokenManager.getDataManager();
        try {
            final Field field_database = DataManager.class.getDeclaredField("database");
            field_database.setAccessible(true);
            final Database database = (Database)field_database.get(dataManager);
            this.rosePlugin.getLogger().warning("Converting data from TokenManager, this may take a while if you have a lot of data...");
            database.ordered(Integer.MAX_VALUE, data -> {
                if (!data.isEmpty()) {
                    boolean isUUID;
                    try {
                        UUID.fromString(data.get(0).getKey());
                        isUUID = true;
                    }
                    catch (final Exception e2) {
                        isUUID = false;
                    }
                    int count = 0;
                    final TreeSet<SortedPlayer> pointsData = new TreeSet<SortedPlayer>();
                    data.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Database.TopElement entry = iterator.next();
                        try {
                            UUID uuid;
                            String name;
                            if (isUUID) {
                                uuid = UUID.fromString(entry.getKey());
                                name = "Unknown";
                            }
                            else {
                                uuid = Bukkit.getOfflinePlayer(entry.getKey()).getUniqueId();
                                name = entry.getKey();
                            }
                            final int amount = Math.toIntExact(entry.getTokens());
                            pointsData.add(new SortedPlayer(uuid, name, amount));
                            if (++count % 500 == 0) {
                                this.rosePlugin.getLogger().warning(String.format("Converted %d entries...", count));
                            }
                            else {
                                continue;
                            }
                        }
                        catch (final Exception e3) {
                            this.rosePlugin.getLogger().warning(String.format("Data entry [%s:%d] skipped due to invalid data", entry.getKey(), entry.getTokens()));
                        }
                    }
                    this.rosePlugin.getManager(org.black_ixx.playerpoints.manager.DataManager.class).importData(pointsData, Collections.emptyMap());
                    this.rosePlugin.getLogger().warning(String.format("Successfully converted %d entries!", count));
                }
            });
        }
        catch (final ReflectiveOperationException e) {
            e.printStackTrace();
        }
    }
}
