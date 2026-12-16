// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.Where;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.SelectArg;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.SelectIterator;
import java.sql.Savepoint;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.GenericRowMapper;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.StatementBuilder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.PreparedDelete;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.PreparedUpdate;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.BaseDaoEnabled;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.DeleteBuilder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.UpdateBuilder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.QueryBuilder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.PreparedStmt;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.PreparedQuery;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.sql.SQLException;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.ObjectFactory;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.DatabaseTableConfig;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.StatementExecutor;
import java.util.List;

public abstract class BaseDaoImpl<T, ID> implements Dao<T, ID>
{
    private static final ThreadLocal<List<BaseDaoImpl<?, ?>>> daoConfigLevelLocal;
    private static ReferenceObjectCache defaultObjectCache;
    private static final Object constantObject;
    protected StatementExecutor<T, ID> statementExecutor;
    protected DatabaseType databaseType;
    protected final Class<T> dataClass;
    protected Constructor<T> constructor;
    protected DatabaseTableConfig<T> tableConfig;
    protected TableInfo<T, ID> tableInfo;
    protected ConnectionSource connectionSource;
    protected CloseableIterator<T> lastIterator;
    protected ObjectFactory<T> objectFactory;
    private boolean initialized;
    ObjectCache objectCache;
    private ConcurrentMap<DaoObserver, Object> daoObserverMap;
    
    protected BaseDaoImpl(final Class<T> dataClass) throws SQLException {
        this(null, dataClass, null);
    }
    
    protected BaseDaoImpl(final ConnectionSource connectionSource, final Class<T> dataClass) throws SQLException {
        this(connectionSource, dataClass, null);
    }
    
    protected BaseDaoImpl(final ConnectionSource connectionSource, final DatabaseTableConfig<T> tableConfig) throws SQLException {
        this(connectionSource, tableConfig.getDataClass(), tableConfig);
    }
    
    private BaseDaoImpl(final ConnectionSource connectionSource, final Class<T> dataClass, final DatabaseTableConfig<T> tableConfig) throws SQLException {
        this.dataClass = dataClass;
        this.tableConfig = tableConfig;
        this.constructor = this.findNoArgConstructor(dataClass);
        if (connectionSource != null) {
            this.connectionSource = connectionSource;
            this.initialize();
        }
    }
    
    public void initialize() throws SQLException {
        if (this.initialized) {
            return;
        }
        if (this.connectionSource == null) {
            throw new IllegalStateException("connectionSource was never set on " + this.getClass().getSimpleName());
        }
        this.databaseType = this.connectionSource.getDatabaseType();
        if (this.databaseType == null) {
            throw new IllegalStateException("connectionSource is getting a null DatabaseType in " + this.getClass().getSimpleName());
        }
        if (this.tableConfig == null) {
            this.tableInfo = new TableInfo<T, ID>(this.databaseType, this.dataClass);
        }
        else {
            this.tableConfig.extractFieldTypes(this.databaseType);
            this.tableInfo = new TableInfo<T, ID>(this.databaseType, this.tableConfig);
        }
        this.statementExecutor = new StatementExecutor<T, ID>(this.databaseType, this.tableInfo, this);
        final List<BaseDaoImpl<?, ?>> daoConfigList = BaseDaoImpl.daoConfigLevelLocal.get();
        daoConfigList.add(this);
        if (daoConfigList.size() > 1) {
            return;
        }
        try {
            for (int i = 0; i < daoConfigList.size(); ++i) {
                final BaseDaoImpl<?, ?> dao = daoConfigList.get(i);
                DaoManager.registerDao(this.connectionSource, dao);
                try {
                    for (final FieldType fieldType : dao.getTableInfo().getFieldTypes()) {
                        fieldType.configDaoInformation(this.connectionSource, dao.getDataClass());
                    }
                }
                catch (final SQLException e) {
                    DaoManager.unregisterDao(this.connectionSource, dao);
                    throw e;
                }
                dao.initialized = true;
            }
        }
        finally {
            daoConfigList.clear();
            BaseDaoImpl.daoConfigLevelLocal.remove();
        }
    }
    
    @Override
    public T queryForId(final ID id) throws SQLException {
        this.checkForInitialized();
        final DatabaseConnection connection = this.connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.queryForId(connection, id, this.objectCache);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public T queryForFirst(final PreparedQuery<T> preparedQuery) throws SQLException {
        this.checkForInitialized();
        final DatabaseConnection connection = this.connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.queryForFirst(connection, preparedQuery, this.objectCache);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public List<T> queryForAll() throws SQLException {
        this.checkForInitialized();
        return this.statementExecutor.queryForAll(this.connectionSource, this.objectCache);
    }
    
    @Override
    public T queryForFirst() throws SQLException {
        this.checkForInitialized();
        return this.queryBuilder().queryForFirst();
    }
    
    @Override
    public List<T> queryForEq(final String fieldName, final Object value) throws SQLException {
        return this.queryBuilder().where().eq(fieldName, value).query();
    }
    
    @Override
    public QueryBuilder<T, ID> queryBuilder() {
        this.checkForInitialized();
        return new QueryBuilder<T, ID>(this.databaseType, this.tableInfo, this);
    }
    
    @Override
    public UpdateBuilder<T, ID> updateBuilder() {
        this.checkForInitialized();
        return new UpdateBuilder<T, ID>(this.databaseType, this.tableInfo, this);
    }
    
    @Override
    public DeleteBuilder<T, ID> deleteBuilder() {
        this.checkForInitialized();
        return new DeleteBuilder<T, ID>(this.databaseType, this.tableInfo, this);
    }
    
    @Override
    public List<T> query(final PreparedQuery<T> preparedQuery) throws SQLException {
        this.checkForInitialized();
        return this.statementExecutor.query(this.connectionSource, preparedQuery, this.objectCache);
    }
    
    @Override
    public List<T> queryForMatching(final T matchObj) throws SQLException {
        return this.queryForMatching(matchObj, false);
    }
    
    @Override
    public List<T> queryForMatchingArgs(final T matchObj) throws SQLException {
        return this.queryForMatching(matchObj, true);
    }
    
    @Override
    public List<T> queryForFieldValues(final Map<String, Object> fieldValues) throws SQLException {
        return this.queryForFieldValues(fieldValues, false);
    }
    
    @Override
    public List<T> queryForFieldValuesArgs(final Map<String, Object> fieldValues) throws SQLException {
        return this.queryForFieldValues(fieldValues, true);
    }
    
    @Override
    public T queryForSameId(final T data) throws SQLException {
        this.checkForInitialized();
        if (data == null) {
            return null;
        }
        final ID id = this.extractId(data);
        if (id == null) {
            return null;
        }
        return this.queryForId(id);
    }
    
    @Override
    public int create(final T data) throws SQLException {
        this.checkForInitialized();
        if (data == null) {
            return 0;
        }
        if (data instanceof BaseDaoEnabled) {
            final BaseDaoEnabled<T, ID> daoEnabled = (BaseDaoEnabled<T, ID>)data;
            daoEnabled.setDao(this);
        }
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.create(connection, data, this.objectCache);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public int create(final Collection<T> datas) throws SQLException {
        this.checkForInitialized();
        for (final T data : datas) {
            if (data instanceof BaseDaoEnabled) {
                final BaseDaoEnabled<T, ID> daoEnabled = (BaseDaoEnabled<T, ID>)data;
                daoEnabled.setDao(this);
            }
        }
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.callBatchTasks((Callable<Integer>)new Callable<Integer>() {
                @Override
                public Integer call() throws SQLException {
                    int modCount = 0;
                    for (final T data : datas) {
                        modCount += BaseDaoImpl.this.statementExecutor.create(connection, data, BaseDaoImpl.this.objectCache);
                    }
                    return modCount;
                }
            });
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public synchronized T createIfNotExists(final T data) throws SQLException {
        if (data == null) {
            return null;
        }
        final T existing = this.queryForSameId(data);
        if (existing == null) {
            this.create(data);
            return data;
        }
        return existing;
    }
    
    @Override
    public synchronized CreateOrUpdateStatus createOrUpdate(final T data) throws SQLException {
        if (data == null) {
            return new CreateOrUpdateStatus(false, false, 0);
        }
        final ID id = this.extractId(data);
        if (id == null || !this.idExists(id)) {
            final int numRows = this.create(data);
            return new CreateOrUpdateStatus(true, false, numRows);
        }
        final int numRows = this.update(data);
        return new CreateOrUpdateStatus(false, true, numRows);
    }
    
    @Override
    public int update(final T data) throws SQLException {
        this.checkForInitialized();
        if (data == null) {
            return 0;
        }
        if (data instanceof BaseDaoEnabled) {
            final BaseDaoEnabled<T, ID> daoEnabled = (BaseDaoEnabled<T, ID>)data;
            daoEnabled.setDao(this);
        }
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.update(connection, data, this.objectCache);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public int updateId(final T data, final ID newId) throws SQLException {
        this.checkForInitialized();
        if (data == null) {
            return 0;
        }
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.updateId(connection, data, newId, this.objectCache);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public int update(final PreparedUpdate<T> preparedUpdate) throws SQLException {
        this.checkForInitialized();
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.update(connection, preparedUpdate);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public int refresh(final T data) throws SQLException {
        this.checkForInitialized();
        if (data == null) {
            return 0;
        }
        if (data instanceof BaseDaoEnabled) {
            final BaseDaoEnabled<T, ID> daoEnabled = (BaseDaoEnabled<T, ID>)data;
            daoEnabled.setDao(this);
        }
        final DatabaseConnection connection = this.connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.refresh(connection, data, this.objectCache);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public int delete(final T data) throws SQLException {
        this.checkForInitialized();
        if (data == null) {
            return 0;
        }
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.delete(connection, data, this.objectCache);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public int deleteById(final ID id) throws SQLException {
        this.checkForInitialized();
        if (id == null) {
            return 0;
        }
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.deleteById(connection, id, this.objectCache);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public int delete(final Collection<T> datas) throws SQLException {
        this.checkForInitialized();
        if (datas == null || datas.isEmpty()) {
            return 0;
        }
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.deleteObjects(connection, datas, this.objectCache);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public int deleteIds(final Collection<ID> ids) throws SQLException {
        this.checkForInitialized();
        if (ids == null || ids.isEmpty()) {
            return 0;
        }
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.deleteIds(connection, ids, this.objectCache);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public int delete(final PreparedDelete<T> preparedDelete) throws SQLException {
        this.checkForInitialized();
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.delete(connection, preparedDelete);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public CloseableIterator<T> iterator() {
        return this.iterator(-1);
    }
    
    @Override
    public CloseableIterator<T> closeableIterator() {
        return this.iterator(-1);
    }
    
    @Override
    public CloseableIterator<T> iterator(final int resultFlags) {
        this.checkForInitialized();
        final CloseableIterator<T> iterator = this.createIterator(resultFlags);
        return this.lastIterator = iterator;
    }
    
    @Override
    public CloseableWrappedIterable<T> getWrappedIterable() {
        this.checkForInitialized();
        return new CloseableWrappedIterableImpl<T>(new CloseableIterable<T>() {
            @Override
            public Iterator<T> iterator() {
                return this.closeableIterator();
            }
            
            @Override
            public CloseableIterator<T> closeableIterator() {
                try {
                    return BaseDaoImpl.this.createIterator(-1);
                }
                catch (final Exception e) {
                    throw new IllegalStateException("Could not build iterator for " + BaseDaoImpl.this.dataClass, e);
                }
            }
        });
    }
    
    @Override
    public CloseableWrappedIterable<T> getWrappedIterable(final PreparedQuery<T> preparedQuery) {
        this.checkForInitialized();
        return new CloseableWrappedIterableImpl<T>(new CloseableIterable<T>() {
            @Override
            public Iterator<T> iterator() {
                return this.closeableIterator();
            }
            
            @Override
            public CloseableIterator<T> closeableIterator() {
                try {
                    return BaseDaoImpl.this.createIterator(preparedQuery, -1);
                }
                catch (final Exception e) {
                    throw new IllegalStateException("Could not build prepared-query iterator for " + BaseDaoImpl.this.dataClass, e);
                }
            }
        });
    }
    
    @Override
    public void closeLastIterator() throws Exception {
        if (this.lastIterator != null) {
            this.lastIterator.close();
            this.lastIterator = null;
        }
    }
    
    @Override
    public CloseableIterator<T> iterator(final PreparedQuery<T> preparedQuery) throws SQLException {
        return this.iterator(preparedQuery, -1);
    }
    
    @Override
    public CloseableIterator<T> iterator(final PreparedQuery<T> preparedQuery, final int resultFlags) throws SQLException {
        this.checkForInitialized();
        final CloseableIterator<T> li = this.createIterator(preparedQuery, resultFlags);
        return this.lastIterator = li;
    }
    
    @Override
    public GenericRawResults<String[]> queryRaw(final String query, final String... arguments) throws SQLException {
        this.checkForInitialized();
        try {
            return this.statementExecutor.queryRaw(this.connectionSource, query, arguments, this.objectCache);
        }
        catch (final SQLException e) {
            throw new SQLException("Could not perform raw query for " + query, e);
        }
    }
    
    @Override
    public <GR> GenericRawResults<GR> queryRaw(final String query, final RawRowMapper<GR> mapper, final String... arguments) throws SQLException {
        this.checkForInitialized();
        try {
            return this.statementExecutor.queryRaw(this.connectionSource, query, mapper, arguments, this.objectCache);
        }
        catch (final SQLException e) {
            throw new SQLException("Could not perform raw query for " + query, e);
        }
    }
    
    @Override
    public <UO> GenericRawResults<UO> queryRaw(final String query, final DataType[] columnTypes, final RawRowObjectMapper<UO> mapper, final String... arguments) throws SQLException {
        this.checkForInitialized();
        try {
            return this.statementExecutor.queryRaw(this.connectionSource, query, columnTypes, mapper, arguments, this.objectCache);
        }
        catch (final SQLException e) {
            throw new SQLException("Could not perform raw query for " + query, e);
        }
    }
    
    @Override
    public GenericRawResults<Object[]> queryRaw(final String query, final DataType[] columnTypes, final String... arguments) throws SQLException {
        this.checkForInitialized();
        try {
            return this.statementExecutor.queryRaw(this.connectionSource, query, columnTypes, arguments, this.objectCache);
        }
        catch (final SQLException e) {
            throw new SQLException("Could not perform raw query for " + query, e);
        }
    }
    
    @Override
    public <UO> GenericRawResults<UO> queryRaw(final String query, final DatabaseResultsMapper<UO> mapper, final String... arguments) throws SQLException {
        this.checkForInitialized();
        try {
            return this.statementExecutor.queryRaw(this.connectionSource, query, mapper, arguments, this.objectCache);
        }
        catch (final SQLException e) {
            throw new SQLException("Could not perform raw query for " + query, e);
        }
    }
    
    @Override
    public long queryRawValue(final String query, final String... arguments) throws SQLException {
        this.checkForInitialized();
        final DatabaseConnection connection = this.connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.queryForLong(connection, query, arguments);
        }
        catch (final SQLException e) {
            throw new SQLException("Could not perform raw value query for " + query, e);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public int executeRaw(final String statement, final String... arguments) throws SQLException {
        this.checkForInitialized();
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.executeRaw(connection, statement, arguments);
        }
        catch (final SQLException e) {
            throw new SQLException("Could not run raw execute statement " + statement, e);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public int executeRawNoArgs(final String statement) throws SQLException {
        this.checkForInitialized();
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.executeRawNoArgs(connection, statement);
        }
        catch (final SQLException e) {
            throw new SQLException("Could not run raw execute statement " + statement, e);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public int updateRaw(final String statement, final String... arguments) throws SQLException {
        this.checkForInitialized();
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.updateRaw(connection, statement, arguments);
        }
        catch (final SQLException e) {
            throw new SQLException("Could not run raw update statement " + statement, e);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public <CT> CT callBatchTasks(final Callable<CT> callable) throws SQLException {
        this.checkForInitialized();
        return this.statementExecutor.callBatchTasks(this.connectionSource, callable);
    }
    
    @Override
    public String objectToString(final T data) {
        this.checkForInitialized();
        return this.tableInfo.objectToString(data);
    }
    
    @Override
    public boolean objectsEqual(final T data1, final T data2) throws SQLException {
        this.checkForInitialized();
        for (final FieldType fieldType : this.tableInfo.getFieldTypes()) {
            final Object fieldObj1 = fieldType.extractJavaFieldValue(data1);
            final Object fieldObj2 = fieldType.extractJavaFieldValue(data2);
            if (!fieldType.getDataPersister().dataIsEqual(fieldObj1, fieldObj2)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public ID extractId(final T data) throws SQLException {
        this.checkForInitialized();
        final FieldType idField = this.tableInfo.getIdField();
        if (idField == null) {
            throw new SQLException("Class " + this.dataClass + " does not have an id field");
        }
        final ID id = (ID)idField.extractJavaFieldValue(data);
        return id;
    }
    
    @Override
    public Class<T> getDataClass() {
        return this.dataClass;
    }
    
    @Override
    public FieldType findForeignFieldType(final Class<?> clazz) {
        this.checkForInitialized();
        for (final FieldType fieldType : this.tableInfo.getFieldTypes()) {
            if (fieldType.getType() == clazz) {
                return fieldType;
            }
        }
        return null;
    }
    
    @Override
    public boolean isUpdatable() {
        return this.tableInfo.isUpdatable();
    }
    
    @Override
    public boolean isTableExists() throws SQLException {
        this.checkForInitialized();
        final DatabaseConnection connection = this.connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        try {
            return connection.isTableExists(this.tableInfo.getTableName());
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public long countOf() throws SQLException {
        this.checkForInitialized();
        final DatabaseConnection connection = this.connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.queryForCountStar(connection);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public long countOf(final PreparedQuery<T> preparedQuery) throws SQLException {
        this.checkForInitialized();
        if (preparedQuery.getType() != StatementBuilder.StatementType.SELECT_LONG) {
            throw new IllegalArgumentException("Prepared query is not of type " + StatementBuilder.StatementType.SELECT_LONG + ", you need to call QueryBuilder.setCountOf(true)");
        }
        final DatabaseConnection connection = this.connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.queryForLong(connection, preparedQuery);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public void assignEmptyForeignCollection(final T parent, final String fieldName) throws SQLException {
        this.makeEmptyForeignCollection(parent, fieldName);
    }
    
    @Override
    public <FT> ForeignCollection<FT> getEmptyForeignCollection(final String fieldName) throws SQLException {
        return this.makeEmptyForeignCollection((T)null, fieldName);
    }
    
    @Override
    public void setObjectCache(final boolean enabled) throws SQLException {
        if (enabled) {
            if (this.objectCache == null) {
                if (this.tableInfo.getIdField() == null) {
                    throw new SQLException("Class " + this.dataClass + " must have an id field to enable the object cache");
                }
                synchronized (BaseDaoImpl.class) {
                    if (BaseDaoImpl.defaultObjectCache == null) {
                        BaseDaoImpl.defaultObjectCache = ReferenceObjectCache.makeWeakCache();
                    }
                    this.objectCache = BaseDaoImpl.defaultObjectCache;
                }
                this.objectCache.registerClass(this.dataClass);
            }
        }
        else if (this.objectCache != null) {
            this.objectCache.clear(this.dataClass);
            this.objectCache = null;
        }
    }
    
    @Override
    public void setObjectCache(final ObjectCache objectCache) throws SQLException {
        if (objectCache == null) {
            if (this.objectCache != null) {
                this.objectCache.clear(this.dataClass);
                this.objectCache = null;
            }
        }
        else {
            if (this.objectCache != null && this.objectCache != objectCache) {
                this.objectCache.clear(this.dataClass);
            }
            if (this.tableInfo.getIdField() == null) {
                throw new SQLException("Class " + this.dataClass + " must have an id field to enable the object cache");
            }
            (this.objectCache = objectCache).registerClass(this.dataClass);
        }
    }
    
    @Override
    public ObjectCache getObjectCache() {
        return this.objectCache;
    }
    
    @Override
    public void clearObjectCache() {
        if (this.objectCache != null) {
            this.objectCache.clear(this.dataClass);
        }
    }
    
    public static synchronized void clearAllInternalObjectCaches() {
        if (BaseDaoImpl.defaultObjectCache != null) {
            BaseDaoImpl.defaultObjectCache.clearAll();
            BaseDaoImpl.defaultObjectCache = null;
        }
    }
    
    @Override
    public T mapSelectStarRow(final DatabaseResults results) throws SQLException {
        return this.statementExecutor.getSelectStarRowMapper().mapRow(results);
    }
    
    @Override
    public void notifyChanges() {
        if (this.daoObserverMap != null) {
            for (final DaoObserver daoObserver : this.daoObserverMap.keySet()) {
                daoObserver.onChange();
            }
        }
    }
    
    @Override
    public void registerObserver(final DaoObserver observer) {
        if (this.daoObserverMap == null) {
            synchronized (this) {
                if (this.daoObserverMap == null) {
                    this.daoObserverMap = new ConcurrentHashMap<DaoObserver, Object>();
                }
            }
        }
        this.daoObserverMap.put(observer, BaseDaoImpl.constantObject);
    }
    
    @Override
    public void unregisterObserver(final DaoObserver observer) {
        if (this.daoObserverMap != null) {
            synchronized (this.daoObserverMap) {
                this.daoObserverMap.remove(observer);
            }
        }
    }
    
    @Override
    public GenericRowMapper<T> getSelectStarRowMapper() throws SQLException {
        return this.statementExecutor.getSelectStarRowMapper();
    }
    
    @Override
    public RawRowMapper<T> getRawRowMapper() {
        return this.statementExecutor.getRawRowMapper();
    }
    
    @Override
    public boolean idExists(final ID id) throws SQLException {
        final DatabaseConnection connection = this.connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        try {
            return this.statementExecutor.ifExists(connection, id);
        }
        finally {
            this.connectionSource.releaseConnection(connection);
        }
    }
    
    @Override
    public DatabaseConnection startThreadConnection() throws SQLException {
        final DatabaseConnection connection = this.connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        this.connectionSource.saveSpecialConnection(connection);
        return connection;
    }
    
    @Override
    public void endThreadConnection(final DatabaseConnection connection) throws SQLException {
        this.connectionSource.clearSpecialConnection(connection);
        this.connectionSource.releaseConnection(connection);
    }
    
    @Override
    public void setAutoCommit(final DatabaseConnection connection, final boolean autoCommit) throws SQLException {
        connection.setAutoCommit(autoCommit);
    }
    
    @Override
    public boolean isAutoCommit(final DatabaseConnection connection) throws SQLException {
        return connection.isAutoCommit();
    }
    
    @Override
    public void commit(final DatabaseConnection connection) throws SQLException {
        connection.commit(null);
    }
    
    @Override
    public void rollBack(final DatabaseConnection connection) throws SQLException {
        connection.rollback(null);
    }
    
    @Override
    public T createObjectInstance() throws SQLException {
        try {
            T instance;
            if (this.objectFactory == null) {
                instance = this.constructor.newInstance(new Object[0]);
            }
            else {
                instance = this.objectFactory.createObject(this.constructor, this.dataClass);
            }
            this.wireNewInstance(instance);
            return instance;
        }
        catch (final Exception e) {
            throw new SQLException("Could not create object for " + this.constructor.getDeclaringClass(), e);
        }
    }
    
    @Override
    public void setObjectFactory(final ObjectFactory<T> objectFactory) {
        this.checkForInitialized();
        this.objectFactory = objectFactory;
    }
    
    public DatabaseTableConfig<T> getTableConfig() {
        return this.tableConfig;
    }
    
    @Override
    public TableInfo<T, ID> getTableInfo() {
        return this.tableInfo;
    }
    
    @Override
    public ConnectionSource getConnectionSource() {
        return this.connectionSource;
    }
    
    public void setConnectionSource(final ConnectionSource connectionSource) {
        this.connectionSource = connectionSource;
    }
    
    public void setTableConfig(final DatabaseTableConfig<T> tableConfig) {
        this.tableConfig = tableConfig;
    }
    
    @Override
    public String getTableName() {
        return this.tableInfo.getTableName();
    }
    
    static <T, ID> Dao<T, ID> createDao(final ConnectionSource connectionSource, final Class<T> clazz) throws SQLException {
        return new BaseDaoImpl<T, ID>(connectionSource, clazz) {};
    }
    
    static <T, ID> Dao<T, ID> createDao(final ConnectionSource connectionSource, final DatabaseTableConfig<T> tableConfig) throws SQLException {
        return new BaseDaoImpl<T, ID>(connectionSource, tableConfig) {};
    }
    
    protected void checkForInitialized() {
        if (!this.initialized) {
            throw new IllegalStateException("you must call initialize() before you can use the dao");
        }
    }
    
    private <FT> ForeignCollection<FT> makeEmptyForeignCollection(final T parent, final String fieldName) throws SQLException {
        this.checkForInitialized();
        ID id;
        if (parent == null) {
            id = null;
        }
        else {
            id = this.extractId(parent);
        }
        for (final FieldType fieldType : this.tableInfo.getFieldTypes()) {
            if (fieldType.getColumnName().equals(fieldName)) {
                final ForeignCollection<FT> collection = (ForeignCollection<FT>)fieldType.buildForeignCollection(parent, id);
                if (parent != null) {
                    fieldType.assignField(this.connectionSource, parent, collection, true, null);
                }
                return collection;
            }
        }
        throw new IllegalArgumentException("Could not find a field named " + fieldName);
    }
    
    CloseableIterator<T> createIterator(final int resultFlags) {
        try {
            final SelectIterator<T, ID> iterator = this.statementExecutor.buildIterator(this, this.connectionSource, resultFlags, this.objectCache);
            return iterator;
        }
        catch (final Exception e) {
            throw new IllegalStateException("Could not build iterator for " + this.dataClass, e);
        }
    }
    
    CloseableIterator<T> createIterator(final PreparedQuery<T> preparedQuery, final int resultFlags) throws SQLException {
        try {
            final SelectIterator<T, ID> iterator = this.statementExecutor.buildIterator(this, this.connectionSource, preparedQuery, this.objectCache, resultFlags);
            return iterator;
        }
        catch (final SQLException e) {
            throw new SQLException("Could not build prepared-query iterator for " + this.dataClass, e);
        }
    }
    
    private List<T> queryForMatching(final T matchObj, final boolean useArgs) throws SQLException {
        this.checkForInitialized();
        final QueryBuilder<T, ID> qb = this.queryBuilder();
        final Where<T, ID> where = qb.where();
        int fieldC = 0;
        for (final FieldType fieldType : this.tableInfo.getFieldTypes()) {
            Object fieldValue = fieldType.getFieldValueIfNotDefault(matchObj);
            if (fieldValue != null) {
                if (useArgs) {
                    fieldValue = new SelectArg(fieldValue);
                }
                where.eq(fieldType.getColumnName(), fieldValue);
                ++fieldC;
            }
        }
        if (fieldC == 0) {
            return Collections.emptyList();
        }
        where.and(fieldC);
        return qb.query();
    }
    
    private List<T> queryForFieldValues(final Map<String, Object> fieldValues, final boolean useArgs) throws SQLException {
        this.checkForInitialized();
        final QueryBuilder<T, ID> qb = this.queryBuilder();
        final Where<T, ID> where = qb.where();
        for (final Map.Entry<String, Object> entry : fieldValues.entrySet()) {
            Object fieldValue = entry.getValue();
            if (useArgs) {
                fieldValue = new SelectArg(fieldValue);
            }
            where.eq(entry.getKey(), fieldValue);
        }
        if (fieldValues.size() == 0) {
            return Collections.emptyList();
        }
        where.and(fieldValues.size());
        return qb.query();
    }
    
    private Constructor<T> findNoArgConstructor(final Class<T> dataClass) {
        Constructor<T>[] constructors;
        try {
            final Constructor<T>[] consts = constructors = (Constructor[])dataClass.getDeclaredConstructors();
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Can't lookup declared constructors for " + dataClass, e);
        }
        for (final Constructor<T> con : constructors) {
            if (con.getParameterTypes().length == 0) {
                if (!con.isAccessible()) {
                    try {
                        con.setAccessible(true);
                    }
                    catch (final SecurityException e2) {
                        throw new IllegalArgumentException("Could not open access to constructor for " + dataClass);
                    }
                }
                return con;
            }
        }
        if (dataClass.getEnclosingClass() == null) {
            throw new IllegalArgumentException("Can't find a no-arg constructor for " + dataClass);
        }
        throw new IllegalArgumentException("Can't find a no-arg constructor for " + dataClass + ".  Missing static on inner class?");
    }
    
    private void wireNewInstance(final T instance) {
        if (instance instanceof BaseDaoEnabled) {
            final BaseDaoEnabled<T, ID> daoEnabled = (BaseDaoEnabled<T, ID>)instance;
            daoEnabled.setDao(this);
        }
    }
    
    static {
        daoConfigLevelLocal = new ThreadLocal<List<BaseDaoImpl<?, ?>>>() {
            @Override
            protected List<BaseDaoImpl<?, ?>> initialValue() {
                return new ArrayList<BaseDaoImpl<?, ?>>(10);
            }
        };
        constantObject = new Object();
    }
}
