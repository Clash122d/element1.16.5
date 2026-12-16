// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.spring;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.DatabaseTableConfig;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.DaoManager;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;

public class DaoFactory
{
    public static <T, ID> Dao<T, ID> createDao(final ConnectionSource connectionSource, final Class<T> clazz) throws SQLException {
        return DaoManager.createDao(connectionSource, clazz);
    }
    
    public static <T, ID> Dao<T, ID> createDao(final ConnectionSource connectionSource, final DatabaseTableConfig<T> tableConfig) throws SQLException {
        return DaoManager.createDao(connectionSource, tableConfig);
    }
}
