// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.ObjectFactory;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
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
import java.sql.SQLException;

public interface Dao<T, ID> extends CloseableIterable<T>
{
    T queryForId(final ID p0) throws SQLException;
    
    T queryForFirst(final PreparedQuery<T> p0) throws SQLException;
    
    List<T> queryForAll() throws SQLException;
    
    T queryForFirst() throws SQLException;
    
    List<T> queryForEq(final String p0, final Object p1) throws SQLException;
    
    List<T> queryForMatching(final T p0) throws SQLException;
    
    List<T> queryForMatchingArgs(final T p0) throws SQLException;
    
    List<T> queryForFieldValues(final Map<String, Object> p0) throws SQLException;
    
    List<T> queryForFieldValuesArgs(final Map<String, Object> p0) throws SQLException;
    
    T queryForSameId(final T p0) throws SQLException;
    
    QueryBuilder<T, ID> queryBuilder();
    
    UpdateBuilder<T, ID> updateBuilder();
    
    DeleteBuilder<T, ID> deleteBuilder();
    
    List<T> query(final PreparedQuery<T> p0) throws SQLException;
    
    int create(final T p0) throws SQLException;
    
    int create(final Collection<T> p0) throws SQLException;
    
    T createIfNotExists(final T p0) throws SQLException;
    
    CreateOrUpdateStatus createOrUpdate(final T p0) throws SQLException;
    
    int update(final T p0) throws SQLException;
    
    int updateId(final T p0, final ID p1) throws SQLException;
    
    int update(final PreparedUpdate<T> p0) throws SQLException;
    
    int refresh(final T p0) throws SQLException;
    
    int delete(final T p0) throws SQLException;
    
    int deleteById(final ID p0) throws SQLException;
    
    int delete(final Collection<T> p0) throws SQLException;
    
    int deleteIds(final Collection<ID> p0) throws SQLException;
    
    int delete(final PreparedDelete<T> p0) throws SQLException;
    
    CloseableIterator<T> iterator();
    
    CloseableIterator<T> iterator(final int p0);
    
    CloseableIterator<T> iterator(final PreparedQuery<T> p0) throws SQLException;
    
    CloseableIterator<T> iterator(final PreparedQuery<T> p0, final int p1) throws SQLException;
    
    CloseableWrappedIterable<T> getWrappedIterable();
    
    CloseableWrappedIterable<T> getWrappedIterable(final PreparedQuery<T> p0);
    
    void closeLastIterator() throws Exception;
    
    GenericRawResults<String[]> queryRaw(final String p0, final String... p1) throws SQLException;
    
     <UO> GenericRawResults<UO> queryRaw(final String p0, final RawRowMapper<UO> p1, final String... p2) throws SQLException;
    
     <UO> GenericRawResults<UO> queryRaw(final String p0, final DataType[] p1, final RawRowObjectMapper<UO> p2, final String... p3) throws SQLException;
    
    GenericRawResults<Object[]> queryRaw(final String p0, final DataType[] p1, final String... p2) throws SQLException;
    
     <UO> GenericRawResults<UO> queryRaw(final String p0, final DatabaseResultsMapper<UO> p1, final String... p2) throws SQLException;
    
    long queryRawValue(final String p0, final String... p1) throws SQLException;
    
    int executeRaw(final String p0, final String... p1) throws SQLException;
    
    int executeRawNoArgs(final String p0) throws SQLException;
    
    int updateRaw(final String p0, final String... p1) throws SQLException;
    
     <CT> CT callBatchTasks(final Callable<CT> p0) throws Exception;
    
    String objectToString(final T p0);
    
    boolean objectsEqual(final T p0, final T p1) throws SQLException;
    
    ID extractId(final T p0) throws SQLException;
    
    Class<T> getDataClass();
    
    FieldType findForeignFieldType(final Class<?> p0);
    
    boolean isUpdatable();
    
    boolean isTableExists() throws SQLException;
    
    long countOf() throws SQLException;
    
    long countOf(final PreparedQuery<T> p0) throws SQLException;
    
    void assignEmptyForeignCollection(final T p0, final String p1) throws SQLException;
    
     <FT> ForeignCollection<FT> getEmptyForeignCollection(final String p0) throws SQLException;
    
    void setObjectCache(final boolean p0) throws SQLException;
    
    void setObjectCache(final ObjectCache p0) throws SQLException;
    
    ObjectCache getObjectCache();
    
    void clearObjectCache();
    
    T mapSelectStarRow(final DatabaseResults p0) throws SQLException;
    
    GenericRowMapper<T> getSelectStarRowMapper() throws SQLException;
    
    RawRowMapper<T> getRawRowMapper();
    
    boolean idExists(final ID p0) throws SQLException;
    
    DatabaseConnection startThreadConnection() throws SQLException;
    
    void endThreadConnection(final DatabaseConnection p0) throws SQLException;
    
    void setAutoCommit(final DatabaseConnection p0, final boolean p1) throws SQLException;
    
    boolean isAutoCommit(final DatabaseConnection p0) throws SQLException;
    
    void commit(final DatabaseConnection p0) throws SQLException;
    
    void rollBack(final DatabaseConnection p0) throws SQLException;
    
    ConnectionSource getConnectionSource();
    
    void setObjectFactory(final ObjectFactory<T> p0);
    
    void registerObserver(final DaoObserver p0);
    
    void unregisterObserver(final DaoObserver p0);
    
    String getTableName();
    
    void notifyChanges();
    
    T createObjectInstance() throws SQLException;
    
    TableInfo<T, ID> getTableInfo();
    
    public static class CreateOrUpdateStatus
    {
        private boolean created;
        private boolean updated;
        private int numLinesChanged;
        
        public CreateOrUpdateStatus(final boolean created, final boolean updated, final int numberLinesChanged) {
            this.created = created;
            this.updated = updated;
            this.numLinesChanged = numberLinesChanged;
        }
        
        public boolean isCreated() {
            return this.created;
        }
        
        public boolean isUpdated() {
            return this.updated;
        }
        
        public int getNumLinesChanged() {
            return this.numLinesChanged;
        }
    }
    
    public interface DaoObserver
    {
        void onChange();
    }
}
