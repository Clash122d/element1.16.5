// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Collection;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.DatabaseTable;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.DatabaseTableConfig;
import java.util.Map;

public class DaoManager
{
    private static Map<Class<?>, DatabaseTableConfig<?>> configMap;
    private static Map<ClassConnectionSource, Dao<?, ?>> classMap;
    private static Map<TableConfigConnectionSource, Dao<?, ?>> tableConfigMap;
    private static Logger logger;
    
    public static synchronized <D extends Dao<T, ?>, T> D createDao(final ConnectionSource connectionSource, final Class<T> clazz) throws SQLException {
        if (connectionSource == null) {
            throw new IllegalArgumentException("connectionSource argument cannot be null");
        }
        final ClassConnectionSource key = new ClassConnectionSource(connectionSource, clazz);
        Dao<?, ?> dao = lookupDao(key);
        if (dao != null) {
            final D castDao = (D)dao;
            return castDao;
        }
        dao = createDaoFromConfig(connectionSource, clazz);
        if (dao != null) {
            final D castDao = (D)dao;
            return castDao;
        }
        final DatabaseTable databaseTable = clazz.getAnnotation(DatabaseTable.class);
        if (databaseTable == null || databaseTable.daoClass() == Void.class || databaseTable.daoClass() == BaseDaoImpl.class) {
            final DatabaseType databaseType = connectionSource.getDatabaseType();
            final DatabaseTableConfig<T> config = databaseType.extractDatabaseTableConfig(connectionSource, clazz);
            Dao<T, ?> daoTmp;
            if (config == null) {
                daoTmp = BaseDaoImpl.createDao(connectionSource, clazz);
            }
            else {
                daoTmp = BaseDaoImpl.createDao(connectionSource, config);
            }
            dao = daoTmp;
            DaoManager.logger.debug("created dao for class {} with reflection", clazz);
        }
        else {
            final Class<?> daoClass = databaseTable.daoClass();
            Object[] arguments = { connectionSource, clazz };
            Constructor<?> daoConstructor = findConstructor(daoClass, arguments);
            if (daoConstructor == null) {
                arguments = new Object[] { connectionSource };
                daoConstructor = findConstructor(daoClass, arguments);
                if (daoConstructor == null) {
                    throw new SQLException("Could not find public constructor with ConnectionSource and optional Class parameters " + daoClass + ".  Missing static on class?");
                }
            }
            try {
                dao = (Dao)daoConstructor.newInstance(arguments);
                DaoManager.logger.debug("created dao for class {} from constructor", clazz);
            }
            catch (final Exception e) {
                throw new SQLException("Could not call the constructor in class " + daoClass, e);
            }
        }
        registerDao(connectionSource, dao);
        final D castDao2 = (D)dao;
        return castDao2;
    }
    
    public static synchronized <D extends Dao<T, ?>, T> D lookupDao(final ConnectionSource connectionSource, final Class<T> clazz) {
        if (connectionSource == null) {
            throw new IllegalArgumentException("connectionSource argument cannot be null");
        }
        final ClassConnectionSource key = new ClassConnectionSource(connectionSource, clazz);
        final D castDao;
        final Dao<?, ?> dao = castDao = (D)lookupDao(key);
        return castDao;
    }
    
    public static synchronized <D extends Dao<T, ?>, T> D createDao(final ConnectionSource connectionSource, final DatabaseTableConfig<T> tableConfig) throws SQLException {
        if (connectionSource == null) {
            throw new IllegalArgumentException("connectionSource argument cannot be null");
        }
        return (D)doCreateDao(connectionSource, (DatabaseTableConfig<Object>)tableConfig);
    }
    
    public static synchronized <D extends Dao<T, ?>, T> D lookupDao(final ConnectionSource connectionSource, final DatabaseTableConfig<T> tableConfig) {
        if (connectionSource == null) {
            throw new IllegalArgumentException("connectionSource argument cannot be null");
        }
        final TableConfigConnectionSource key = new TableConfigConnectionSource(connectionSource, tableConfig);
        final Dao<?, ?> dao = lookupDao(key);
        if (dao == null) {
            return null;
        }
        final D castDao = (D)dao;
        return castDao;
    }
    
    public static synchronized void registerDao(final ConnectionSource connectionSource, final Dao<?, ?> dao) {
        if (connectionSource == null) {
            throw new IllegalArgumentException("connectionSource argument cannot be null");
        }
        addDaoToClassMap(new ClassConnectionSource(connectionSource, dao.getDataClass()), dao);
    }
    
    public static synchronized void unregisterDao(final ConnectionSource connectionSource, final Dao<?, ?> dao) {
        if (connectionSource == null) {
            throw new IllegalArgumentException("connectionSource argument cannot be null");
        }
        removeDaoToClassMap(new ClassConnectionSource(connectionSource, dao.getDataClass()));
    }
    
    public static synchronized void unregisterDaos(final ConnectionSource connectionSource) {
        if (connectionSource == null) {
            throw new IllegalArgumentException("connectionSource argument cannot be null");
        }
        removeDaosFromConnectionClassMap(connectionSource);
    }
    
    public static synchronized void registerDaoWithTableConfig(final ConnectionSource connectionSource, final Dao<?, ?> dao) {
        if (connectionSource == null) {
            throw new IllegalArgumentException("connectionSource argument cannot be null");
        }
        if (dao instanceof BaseDaoImpl) {
            final DatabaseTableConfig<?> tableConfig = ((BaseDaoImpl)dao).getTableConfig();
            if (tableConfig != null) {
                addDaoToTableMap(new TableConfigConnectionSource(connectionSource, tableConfig), dao);
                return;
            }
        }
        addDaoToClassMap(new ClassConnectionSource(connectionSource, dao.getDataClass()), dao);
    }
    
    public static synchronized void clearCache() {
        if (DaoManager.configMap != null) {
            DaoManager.configMap.clear();
            DaoManager.configMap = null;
        }
        clearDaoCache();
    }
    
    public static synchronized void clearDaoCache() {
        if (DaoManager.classMap != null) {
            DaoManager.classMap.clear();
            DaoManager.classMap = null;
        }
        if (DaoManager.tableConfigMap != null) {
            DaoManager.tableConfigMap.clear();
            DaoManager.tableConfigMap = null;
        }
    }
    
    public static synchronized void addCachedDatabaseConfigs(final Collection<DatabaseTableConfig<?>> configs) {
        Map<Class<?>, DatabaseTableConfig<?>> newMap;
        if (DaoManager.configMap == null) {
            newMap = new HashMap<Class<?>, DatabaseTableConfig<?>>();
        }
        else {
            newMap = new HashMap<Class<?>, DatabaseTableConfig<?>>(DaoManager.configMap);
        }
        for (final DatabaseTableConfig<?> config : configs) {
            newMap.put(config.getDataClass(), config);
            DaoManager.logger.info("Loaded configuration for {}", config.getDataClass());
        }
        DaoManager.configMap = newMap;
    }
    
    private static void addDaoToClassMap(final ClassConnectionSource key, final Dao<?, ?> dao) {
        if (DaoManager.classMap == null) {
            DaoManager.classMap = new HashMap<ClassConnectionSource, Dao<?, ?>>();
        }
        DaoManager.classMap.put(key, dao);
    }
    
    private static void removeDaoToClassMap(final ClassConnectionSource key) {
        if (DaoManager.classMap != null) {
            DaoManager.classMap.remove(key);
        }
    }
    
    private static void removeDaosFromConnectionClassMap(final ConnectionSource connectionSource) {
        if (DaoManager.classMap != null) {
            final Iterator<ClassConnectionSource> classIterator = DaoManager.classMap.keySet().iterator();
            while (classIterator.hasNext()) {
                if (classIterator.next().connectionSource == connectionSource) {
                    classIterator.remove();
                }
            }
        }
    }
    
    private static void addDaoToTableMap(final TableConfigConnectionSource key, final Dao<?, ?> dao) {
        if (DaoManager.tableConfigMap == null) {
            DaoManager.tableConfigMap = new HashMap<TableConfigConnectionSource, Dao<?, ?>>();
        }
        DaoManager.tableConfigMap.put(key, dao);
    }
    
    private static <T> Dao<?, ?> lookupDao(final ClassConnectionSource key) {
        if (DaoManager.classMap == null) {
            DaoManager.classMap = new HashMap<ClassConnectionSource, Dao<?, ?>>();
        }
        final Dao<?, ?> dao = DaoManager.classMap.get(key);
        if (dao == null) {
            return null;
        }
        return dao;
    }
    
    private static <T> Dao<?, ?> lookupDao(final TableConfigConnectionSource key) {
        if (DaoManager.tableConfigMap == null) {
            DaoManager.tableConfigMap = new HashMap<TableConfigConnectionSource, Dao<?, ?>>();
        }
        final Dao<?, ?> dao = DaoManager.tableConfigMap.get(key);
        if (dao == null) {
            return null;
        }
        return dao;
    }
    
    private static Constructor<?> findConstructor(final Class<?> daoClass, final Object[] params) {
        for (final Constructor<?> constructor : daoClass.getConstructors()) {
            final Class<?>[] paramsTypes = constructor.getParameterTypes();
            if (paramsTypes.length == params.length) {
                boolean match = true;
                for (int i = 0; i < paramsTypes.length; ++i) {
                    if (!paramsTypes[i].isAssignableFrom(params[i].getClass())) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    return constructor;
                }
            }
        }
        return null;
    }
    
    private static <D, T> D createDaoFromConfig(final ConnectionSource connectionSource, final Class<T> clazz) throws SQLException {
        if (DaoManager.configMap == null) {
            return null;
        }
        final DatabaseTableConfig<T> config = (DatabaseTableConfig<T>)DaoManager.configMap.get(clazz);
        if (config == null) {
            return null;
        }
        final D castDao;
        final Dao<T, ?> configedDao = (Dao<T, ?>)(castDao = doCreateDao(connectionSource, config));
        return castDao;
    }
    
    private static <D extends Dao<T, ?>, T> D doCreateDao(final ConnectionSource connectionSource, final DatabaseTableConfig<T> tableConfig) throws SQLException {
        final TableConfigConnectionSource tableKey = new TableConfigConnectionSource(connectionSource, tableConfig);
        Dao<?, ?> dao = lookupDao(tableKey);
        if (dao != null) {
            final D castDao = (D)dao;
            return castDao;
        }
        final Class<T> dataClass = tableConfig.getDataClass();
        final ClassConnectionSource classKey = new ClassConnectionSource(connectionSource, dataClass);
        dao = lookupDao(classKey);
        if (dao != null) {
            addDaoToTableMap(tableKey, dao);
            final D castDao2 = (D)dao;
            return castDao2;
        }
        final DatabaseTable databaseTable = tableConfig.getDataClass().getAnnotation(DatabaseTable.class);
        if (databaseTable == null || databaseTable.daoClass() == Void.class || databaseTable.daoClass() == BaseDaoImpl.class) {
            final Dao<T, ?> daoTmp = (Dao<T, ?>)(dao = BaseDaoImpl.createDao(connectionSource, tableConfig));
        }
        else {
            final Class<?> daoClass = databaseTable.daoClass();
            final Object[] arguments = { connectionSource, tableConfig };
            final Constructor<?> constructor = findConstructor(daoClass, arguments);
            if (constructor == null) {
                throw new SQLException("Could not find public constructor with ConnectionSource, DatabaseTableConfig parameters in class " + daoClass);
            }
            try {
                dao = (Dao)constructor.newInstance(arguments);
            }
            catch (final Exception e) {
                throw new SQLException("Could not call the constructor in class " + daoClass, e);
            }
        }
        addDaoToTableMap(tableKey, dao);
        DaoManager.logger.debug("created dao for class {} from table config", dataClass);
        if (lookupDao(classKey) == null) {
            addDaoToClassMap(classKey, dao);
        }
        final D castDao3 = (D)dao;
        return castDao3;
    }
    
    static {
        DaoManager.configMap = null;
        DaoManager.classMap = null;
        DaoManager.tableConfigMap = null;
        DaoManager.logger = LoggerFactory.getLogger(DaoManager.class);
    }
    
    private static class ClassConnectionSource
    {
        ConnectionSource connectionSource;
        Class<?> clazz;
        
        public ClassConnectionSource(final ConnectionSource connectionSource, final Class<?> clazz) {
            this.connectionSource = connectionSource;
            this.clazz = clazz;
        }
        
        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 31 + this.clazz.hashCode();
            result = 31 * result + this.connectionSource.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == null || this.getClass() != obj.getClass()) {
                return false;
            }
            final ClassConnectionSource other = (ClassConnectionSource)obj;
            return this.clazz.equals(other.clazz) && this.connectionSource.equals(other.connectionSource);
        }
    }
    
    private static class TableConfigConnectionSource
    {
        ConnectionSource connectionSource;
        DatabaseTableConfig<?> tableConfig;
        
        public TableConfigConnectionSource(final ConnectionSource connectionSource, final DatabaseTableConfig<?> tableConfig) {
            this.connectionSource = connectionSource;
            this.tableConfig = tableConfig;
        }
        
        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 31 + this.tableConfig.hashCode();
            result = 31 * result + this.connectionSource.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == null || this.getClass() != obj.getClass()) {
                return false;
            }
            final TableConfigConnectionSource other = (TableConfigConnectionSource)obj;
            return this.tableConfig.equals(other.tableConfig) && this.connectionSource.equals(other.connectionSource);
        }
    }
}
