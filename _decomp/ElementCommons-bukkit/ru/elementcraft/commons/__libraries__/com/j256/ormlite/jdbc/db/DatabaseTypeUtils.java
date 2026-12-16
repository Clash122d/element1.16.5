// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.db;

import java.util.ArrayList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.util.List;

public class DatabaseTypeUtils
{
    private static List<DatabaseType> databaseTypes;
    
    private DatabaseTypeUtils() {
    }
    
    public static DatabaseType createDatabaseType(final String databaseUrl) {
        final String dbTypePart = extractDbType(databaseUrl);
        for (final DatabaseType databaseType : DatabaseTypeUtils.databaseTypes) {
            if (databaseType.isDatabaseUrlThisType(databaseUrl, dbTypePart)) {
                return databaseType;
            }
        }
        throw new IllegalArgumentException("Unknown database-type url part '" + dbTypePart + "' in: " + databaseUrl);
    }
    
    private static String extractDbType(final String databaseUrl) {
        if (!databaseUrl.startsWith("jdbc:")) {
            throw new IllegalArgumentException("Database URL was expected to start with jdbc: but was " + databaseUrl);
        }
        final String[] urlParts = databaseUrl.split(":");
        if (urlParts.length < 2) {
            throw new IllegalArgumentException("Database URL was expected to be in the form: jdbc:db-type:... but was " + databaseUrl);
        }
        return urlParts[1];
    }
    
    static {
        (DatabaseTypeUtils.databaseTypes = new ArrayList<DatabaseType>()).add(new Db2DatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new DerbyClientServerDatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new DerbyEmbeddedDatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new GenericOdbcDatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new H2DatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new HsqldbDatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new MysqlDatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new MariaDbDatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new NetezzaDatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new OracleDatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new PostgresDatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new SqliteDatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new SqlServerDatabaseType());
        DatabaseTypeUtils.databaseTypes.add(new SqlServerJtdsDatabaseType());
    }
}
