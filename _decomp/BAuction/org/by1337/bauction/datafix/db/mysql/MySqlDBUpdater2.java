// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.datafix.db.mysql;

import java.sql.Statement;
import java.sql.Connection;
import org.by1337.blib.configuration.YamlConfig;
import java.sql.DriverManager;
import org.by1337.bauction.Main;
import org.by1337.bauction.util.config.ConfigUtil;

public class MySqlDBUpdater2
{
    public void update() {
        final YamlConfig cfg = ConfigUtil.load("dbCfg.yml");
        if (!cfg.getAsString("db-type").equals("mysql")) {
            return;
        }
        Main.getMessage().log("detected deprecated mysql db");
        try (final Connection connection = DriverManager.getConnection("jdbc:mysql://" + cfg.getAsString("mysql-settings.host") + ":" + cfg.getAsString("mysql-settings.port") + "/" + cfg.getAsString("mysql-settings.db-name") + "?useUnicode=true&characterEncoding=utf8&autoReconnect=true", cfg.getAsString("mysql-settings.user"), cfg.getAsString("mysql-settings.password"));
             final Statement statement = connection.createStatement()) {
            try {
                statement.executeUpdate("ALTER TABLE sell_items ADD COLUMN compressed BOOLEAN DEFAULT false");
            }
            catch (final Throwable t) {}
            try {
                statement.executeUpdate("ALTER TABLE unsold_items ADD COLUMN compressed BOOLEAN DEFAULT false");
            }
            catch (final Throwable t2) {}
        }
        catch (final Exception e) {
            Main.getMessage().error("failed to update mysql db", (Throwable)e);
        }
    }
}
