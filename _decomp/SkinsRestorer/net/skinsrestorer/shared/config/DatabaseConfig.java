// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.config;

import net.skinsrestorer.shadow.configme.properties.PropertyInitializer;
import net.skinsrestorer.shadow.configme.configurationdata.CommentsConfiguration;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.configme.SettingsHolder;

public class DatabaseConfig implements SettingsHolder
{
    public static final Property<Boolean> MYSQL_ENABLED;
    public static final Property<String> MYSQL_HOST;
    public static final Property<Integer> MYSQL_PORT;
    public static final Property<String> MYSQL_DATABASE;
    public static final Property<String> MYSQL_USERNAME;
    public static final Property<String> MYSQL_PASSWORD;
    public static final Property<Integer> MYSQL_MAX_POOL_SIZE;
    public static final Property<String> MYSQL_TABLE_PREFIX;
    public static final Property<String> MYSQL_CONNECTION_OPTIONS;
    
    @Override
    public void registerComments(final CommentsConfiguration conf) {
        conf.setComment("database", "\n", "\n############", "\n# Database #", "\n############", "\n", "Settings for databases skin storage (recommended for large networks with a lot of skins)", "[!] Make sure you have the correct permissions set for your MySQL user. [!]", "[!] Make sure to fill in database.connectionOptions if you're using certificate / ssl authentication. [!]", "[!] If you're not using ssl, change sslMode=trust to sslMode=disable [!]");
    }
    
    static {
        MYSQL_ENABLED = PropertyInitializer.newProperty("database.enabled", false);
        MYSQL_HOST = PropertyInitializer.newProperty("database.host", "localhost");
        MYSQL_PORT = PropertyInitializer.newProperty("database.port", 3306);
        MYSQL_DATABASE = PropertyInitializer.newProperty("database.database", "db");
        MYSQL_USERNAME = PropertyInitializer.newProperty("database.username", "root");
        MYSQL_PASSWORD = PropertyInitializer.newProperty("database.password", "pass");
        MYSQL_MAX_POOL_SIZE = PropertyInitializer.newProperty("database.maxPoolSize", 10);
        MYSQL_TABLE_PREFIX = PropertyInitializer.newProperty("database.tablePrefix", "sr_");
        MYSQL_CONNECTION_OPTIONS = PropertyInitializer.newProperty("database.connectionOptions", "sslMode=trust&serverTimezone=UTC");
    }
}
