// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.ObjectFactory;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.GenericRowMapper;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.PreparedDelete;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.PreparedUpdate;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.DeleteBuilder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.UpdateBuilder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.QueryBuilder;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.PreparedQuery;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.DatabaseTableConfig;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Level;

public class RuntimeExceptionDao<T, ID> implements Dao<T, ID>
{
    private static final Level LOG_LEVEL;
    private Dao<T, ID> dao;
    private static final Logger logger;
    
    public RuntimeExceptionDao(final Dao<T, ID> dao) {
        this.dao = dao;
    }
    
    public static <T, ID> RuntimeExceptionDao<T, ID> createDao(final ConnectionSource connectionSource, final Class<T> clazz) throws SQLException {
        final Dao<T, ID> castDao = DaoManager.createDao(connectionSource, clazz);
        return new RuntimeExceptionDao<T, ID>(castDao);
    }
    
    public static <T, ID> RuntimeExceptionDao<T, ID> createDao(final ConnectionSource connectionSource, final DatabaseTableConfig<T> tableConfig) throws SQLException {
        final Dao<T, ID> castDao = DaoManager.createDao(connectionSource, tableConfig);
        return new RuntimeExceptionDao<T, ID>(castDao);
    }
    
    @Override
    public T queryForId(final ID id) {
        try {
            return this.dao.queryForId(id);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryForId threw exception on: " + id);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public T queryForFirst(final PreparedQuery<T> preparedQuery) {
        try {
            return this.dao.queryForFirst(preparedQuery);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryForFirst threw exception on: " + preparedQuery);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public List<T> queryForAll() {
        try {
            return this.dao.queryForAll();
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryForAll threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public T queryForFirst() {
        try {
            return this.dao.queryForFirst();
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryForFirst threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public List<T> queryForEq(final String fieldName, final Object value) {
        try {
            return this.dao.queryForEq(fieldName, value);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryForEq threw exception on: " + fieldName);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public List<T> queryForMatching(final T matchObj) {
        try {
            return this.dao.queryForMatching(matchObj);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryForMatching threw exception on: " + matchObj);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public List<T> queryForMatchingArgs(final T matchObj) {
        try {
            return this.dao.queryForMatchingArgs(matchObj);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryForMatchingArgs threw exception on: " + matchObj);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public List<T> queryForFieldValues(final Map<String, Object> fieldValues) {
        try {
            return this.dao.queryForFieldValues(fieldValues);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryForFieldValues threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public List<T> queryForFieldValuesArgs(final Map<String, Object> fieldValues) {
        try {
            return this.dao.queryForFieldValuesArgs(fieldValues);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryForFieldValuesArgs threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public T queryForSameId(final T data) {
        try {
            return this.dao.queryForSameId(data);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryForSameId threw exception on: " + data);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public QueryBuilder<T, ID> queryBuilder() {
        return this.dao.queryBuilder();
    }
    
    @Override
    public UpdateBuilder<T, ID> updateBuilder() {
        return this.dao.updateBuilder();
    }
    
    @Override
    public DeleteBuilder<T, ID> deleteBuilder() {
        return this.dao.deleteBuilder();
    }
    
    @Override
    public List<T> query(final PreparedQuery<T> preparedQuery) {
        try {
            return this.dao.query(preparedQuery);
        }
        catch (final SQLException e) {
            this.logMessage(e, "query threw exception on: " + preparedQuery);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int create(final T data) {
        try {
            return this.dao.create(data);
        }
        catch (final SQLException e) {
            this.logMessage(e, "create threw exception on: " + data);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int create(final Collection<T> datas) {
        try {
            return this.dao.create(datas);
        }
        catch (final SQLException e) {
            this.logMessage(e, "create threw exception on: " + datas);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public T createIfNotExists(final T data) {
        try {
            return this.dao.createIfNotExists(data);
        }
        catch (final SQLException e) {
            this.logMessage(e, "createIfNotExists threw exception on: " + data);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public CreateOrUpdateStatus createOrUpdate(final T data) {
        try {
            return this.dao.createOrUpdate(data);
        }
        catch (final SQLException e) {
            this.logMessage(e, "createOrUpdate threw exception on: " + data);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int update(final T data) {
        try {
            return this.dao.update(data);
        }
        catch (final SQLException e) {
            this.logMessage(e, "update threw exception on: " + data);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int updateId(final T data, final ID newId) {
        try {
            return this.dao.updateId(data, newId);
        }
        catch (final SQLException e) {
            this.logMessage(e, "updateId threw exception on: " + data);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int update(final PreparedUpdate<T> preparedUpdate) {
        try {
            return this.dao.update(preparedUpdate);
        }
        catch (final SQLException e) {
            this.logMessage(e, "update threw exception on: " + preparedUpdate);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int refresh(final T data) {
        try {
            return this.dao.refresh(data);
        }
        catch (final SQLException e) {
            this.logMessage(e, "refresh threw exception on: " + data);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int delete(final T data) {
        try {
            return this.dao.delete(data);
        }
        catch (final SQLException e) {
            this.logMessage(e, "delete threw exception on: " + data);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int deleteById(final ID id) {
        try {
            return this.dao.deleteById(id);
        }
        catch (final SQLException e) {
            this.logMessage(e, "deleteById threw exception on: " + id);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int delete(final Collection<T> datas) {
        try {
            return this.dao.delete(datas);
        }
        catch (final SQLException e) {
            this.logMessage(e, "delete threw exception on: " + datas);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int deleteIds(final Collection<ID> ids) {
        try {
            return this.dao.deleteIds(ids);
        }
        catch (final SQLException e) {
            this.logMessage(e, "deleteIds threw exception on: " + ids);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int delete(final PreparedDelete<T> preparedDelete) {
        try {
            return this.dao.delete(preparedDelete);
        }
        catch (final SQLException e) {
            this.logMessage(e, "delete threw exception on: " + preparedDelete);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public CloseableIterator<T> iterator() {
        return this.dao.iterator();
    }
    
    @Override
    public CloseableIterator<T> closeableIterator() {
        return this.dao.closeableIterator();
    }
    
    @Override
    public CloseableIterator<T> iterator(final int resultFlags) {
        return this.dao.iterator(resultFlags);
    }
    
    @Override
    public CloseableWrappedIterable<T> getWrappedIterable() {
        return this.dao.getWrappedIterable();
    }
    
    @Override
    public CloseableWrappedIterable<T> getWrappedIterable(final PreparedQuery<T> preparedQuery) {
        return this.dao.getWrappedIterable(preparedQuery);
    }
    
    @Override
    public void closeLastIterator() {
        try {
            this.dao.closeLastIterator();
        }
        catch (final Exception e) {
            this.logMessage(e, "closeLastIterator threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public CloseableIterator<T> iterator(final PreparedQuery<T> preparedQuery) {
        try {
            return this.dao.iterator(preparedQuery);
        }
        catch (final SQLException e) {
            this.logMessage(e, "iterator threw exception on: " + preparedQuery);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public CloseableIterator<T> iterator(final PreparedQuery<T> preparedQuery, final int resultFlags) {
        try {
            return this.dao.iterator(preparedQuery, resultFlags);
        }
        catch (final SQLException e) {
            this.logMessage(e, "iterator threw exception on: " + preparedQuery);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public GenericRawResults<String[]> queryRaw(final String query, final String... arguments) {
        try {
            return this.dao.queryRaw(query, arguments);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryRaw threw exception on: " + query);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public long queryRawValue(final String query, final String... arguments) {
        try {
            return this.dao.queryRawValue(query, arguments);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryRawValue threw exception on: " + query);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public <UO> GenericRawResults<UO> queryRaw(final String query, final RawRowMapper<UO> mapper, final String... arguments) {
        try {
            return this.dao.queryRaw(query, mapper, arguments);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryRaw threw exception on: " + query);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public <UO> GenericRawResults<UO> queryRaw(final String query, final DataType[] columnTypes, final RawRowObjectMapper<UO> mapper, final String... arguments) {
        try {
            return this.dao.queryRaw(query, columnTypes, mapper, arguments);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryRaw threw exception on: " + query);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public GenericRawResults<Object[]> queryRaw(final String query, final DataType[] columnTypes, final String... arguments) {
        try {
            return this.dao.queryRaw(query, columnTypes, arguments);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryRaw threw exception on: " + query);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public <UO> GenericRawResults<UO> queryRaw(final String query, final DatabaseResultsMapper<UO> mapper, final String... arguments) {
        try {
            return this.dao.queryRaw(query, mapper, arguments);
        }
        catch (final SQLException e) {
            this.logMessage(e, "queryRaw threw exception on: " + query);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int executeRaw(final String statement, final String... arguments) {
        try {
            return this.dao.executeRaw(statement, arguments);
        }
        catch (final SQLException e) {
            this.logMessage(e, "executeRaw threw exception on: " + statement);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int executeRawNoArgs(final String statement) {
        try {
            return this.dao.executeRawNoArgs(statement);
        }
        catch (final SQLException e) {
            this.logMessage(e, "executeRawNoArgs threw exception on: " + statement);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public int updateRaw(final String statement, final String... arguments) {
        try {
            return this.dao.updateRaw(statement, arguments);
        }
        catch (final SQLException e) {
            this.logMessage(e, "updateRaw threw exception on: " + statement);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public <CT> CT callBatchTasks(final Callable<CT> callable) {
        try {
            return this.dao.callBatchTasks(callable);
        }
        catch (final Exception e) {
            this.logMessage(e, "callBatchTasks threw exception on: " + callable);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public String objectToString(final T data) {
        return this.dao.objectToString(data);
    }
    
    @Override
    public boolean objectsEqual(final T data1, final T data2) {
        try {
            return this.dao.objectsEqual(data1, data2);
        }
        catch (final SQLException e) {
            this.logMessage(e, "objectsEqual threw exception on: " + data1 + " and " + data2);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public ID extractId(final T data) {
        try {
            return this.dao.extractId(data);
        }
        catch (final SQLException e) {
            this.logMessage(e, "extractId threw exception on: " + data);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public Class<T> getDataClass() {
        return this.dao.getDataClass();
    }
    
    @Override
    public FieldType findForeignFieldType(final Class<?> clazz) {
        return this.dao.findForeignFieldType(clazz);
    }
    
    @Override
    public boolean isUpdatable() {
        return this.dao.isUpdatable();
    }
    
    @Override
    public boolean isTableExists() {
        try {
            return this.dao.isTableExists();
        }
        catch (final SQLException e) {
            this.logMessage(e, "isTableExists threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public long countOf() {
        try {
            return this.dao.countOf();
        }
        catch (final SQLException e) {
            this.logMessage(e, "countOf threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public long countOf(final PreparedQuery<T> preparedQuery) {
        try {
            return this.dao.countOf(preparedQuery);
        }
        catch (final SQLException e) {
            this.logMessage(e, "countOf threw exception on " + preparedQuery);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void assignEmptyForeignCollection(final T parent, final String fieldName) {
        try {
            this.dao.assignEmptyForeignCollection(parent, fieldName);
        }
        catch (final SQLException e) {
            this.logMessage(e, "assignEmptyForeignCollection threw exception on " + fieldName);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public <FT> ForeignCollection<FT> getEmptyForeignCollection(final String fieldName) {
        try {
            return this.dao.getEmptyForeignCollection(fieldName);
        }
        catch (final SQLException e) {
            this.logMessage(e, "getEmptyForeignCollection threw exception on " + fieldName);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void setObjectCache(final boolean enabled) {
        try {
            this.dao.setObjectCache(enabled);
        }
        catch (final SQLException e) {
            this.logMessage(e, "setObjectCache(" + enabled + ") threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public ObjectCache getObjectCache() {
        return this.dao.getObjectCache();
    }
    
    @Override
    public void setObjectCache(final ObjectCache objectCache) {
        try {
            this.dao.setObjectCache(objectCache);
        }
        catch (final SQLException e) {
            this.logMessage(e, "setObjectCache threw exception on " + objectCache);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void clearObjectCache() {
        this.dao.clearObjectCache();
    }
    
    @Override
    public T mapSelectStarRow(final DatabaseResults results) {
        try {
            return this.dao.mapSelectStarRow(results);
        }
        catch (final SQLException e) {
            this.logMessage(e, "mapSelectStarRow threw exception on results");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public GenericRowMapper<T> getSelectStarRowMapper() {
        try {
            return this.dao.getSelectStarRowMapper();
        }
        catch (final SQLException e) {
            this.logMessage(e, "getSelectStarRowMapper threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public boolean idExists(final ID id) {
        try {
            return this.dao.idExists(id);
        }
        catch (final SQLException e) {
            this.logMessage(e, "idExists threw exception on " + id);
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public DatabaseConnection startThreadConnection() {
        try {
            return this.dao.startThreadConnection();
        }
        catch (final SQLException e) {
            this.logMessage(e, "startThreadConnection() threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void endThreadConnection(final DatabaseConnection connection) {
        try {
            this.dao.endThreadConnection(connection);
        }
        catch (final SQLException e) {
            this.logMessage(e, "endThreadConnection(" + connection + ") threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void setAutoCommit(final DatabaseConnection connection, final boolean autoCommit) {
        try {
            this.dao.setAutoCommit(connection, autoCommit);
        }
        catch (final SQLException e) {
            this.logMessage(e, "setAutoCommit(" + connection + "," + autoCommit + ") threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public boolean isAutoCommit(final DatabaseConnection connection) {
        try {
            return this.dao.isAutoCommit(connection);
        }
        catch (final SQLException e) {
            this.logMessage(e, "isAutoCommit(" + connection + ") threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void commit(final DatabaseConnection connection) {
        try {
            this.dao.commit(connection);
        }
        catch (final SQLException e) {
            this.logMessage(e, "commit(" + connection + ") threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void rollBack(final DatabaseConnection connection) {
        try {
            this.dao.rollBack(connection);
        }
        catch (final SQLException e) {
            this.logMessage(e, "rollBack(" + connection + ") threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void setObjectFactory(final ObjectFactory<T> objectFactory) {
        this.dao.setObjectFactory(objectFactory);
    }
    
    @Override
    public RawRowMapper<T> getRawRowMapper() {
        return this.dao.getRawRowMapper();
    }
    
    @Override
    public ConnectionSource getConnectionSource() {
        return this.dao.getConnectionSource();
    }
    
    @Override
    public void registerObserver(final DaoObserver observer) {
        this.dao.registerObserver(observer);
    }
    
    @Override
    public void unregisterObserver(final DaoObserver observer) {
        this.dao.unregisterObserver(observer);
    }
    
    @Override
    public void notifyChanges() {
        this.dao.notifyChanges();
    }
    
    @Override
    public String getTableName() {
        return this.dao.getTableName();
    }
    
    @Override
    public T createObjectInstance() {
        try {
            return this.dao.createObjectInstance();
        }
        catch (final SQLException e) {
            this.logMessage(e, "createObjectInstance() threw exception");
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public TableInfo<T, ID> getTableInfo() {
        return this.dao.getTableInfo();
    }
    
    private void logMessage(final Exception e, final String message) {
        RuntimeExceptionDao.logger.log(RuntimeExceptionDao.LOG_LEVEL, e, message);
    }
    
    static {
        LOG_LEVEL = Level.DEBUG;
        logger = LoggerFactory.getLogger(RuntimeExceptionDao.class);
    }
}
