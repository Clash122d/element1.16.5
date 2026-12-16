// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.BaseForeignCollection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.GenericRowMapper;

public abstract class BaseMappedQuery<T, ID> extends BaseMappedStatement<T, ID> implements GenericRowMapper<T>
{
    protected final FieldType[] resultsFieldTypes;
    private Map<String, Integer> columnPositions;
    private Object parent;
    private Object parentId;
    
    protected BaseMappedQuery(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final String statement, final FieldType[] argFieldTypes, final FieldType[] resultsFieldTypes) {
        super(dao, tableInfo, statement, argFieldTypes);
        this.columnPositions = null;
        this.parent = null;
        this.parentId = null;
        this.resultsFieldTypes = resultsFieldTypes;
    }
    
    @Override
    public T mapRow(final DatabaseResults results) throws SQLException {
        Map<String, Integer> colPosMap;
        if (this.columnPositions == null) {
            colPosMap = new HashMap<String, Integer>();
        }
        else {
            colPosMap = this.columnPositions;
        }
        ObjectCache objectCache = results.getObjectCacheForRetrieve();
        if (objectCache != null) {
            final Object id = this.idField.resultToJava(results, colPosMap);
            final T cachedInstance = objectCache.get(this.clazz, id);
            if (cachedInstance != null) {
                return cachedInstance;
            }
        }
        final T instance = this.dao.createObjectInstance();
        Object id2 = null;
        boolean foreignCollections = false;
        for (final FieldType fieldType : this.resultsFieldTypes) {
            if (fieldType.isForeignCollection()) {
                foreignCollections = true;
            }
            else {
                final Object val = fieldType.resultToJava(results, colPosMap);
                if (val != null && this.parent != null && fieldType.getField().getType() == this.parent.getClass() && val.equals(this.parentId)) {
                    fieldType.assignField(this.connectionSource, instance, this.parent, true, objectCache);
                }
                else {
                    fieldType.assignField(this.connectionSource, instance, val, false, objectCache);
                }
                if (fieldType.isId()) {
                    id2 = val;
                }
            }
        }
        if (foreignCollections) {
            for (final FieldType fieldType : this.resultsFieldTypes) {
                if (fieldType.isForeignCollection()) {
                    final BaseForeignCollection<?, ?> collection = fieldType.buildForeignCollection(instance, id2);
                    if (collection != null) {
                        fieldType.assignField(this.connectionSource, instance, collection, false, objectCache);
                    }
                }
            }
        }
        objectCache = results.getObjectCacheForStore();
        if (objectCache != null && id2 != null) {
            objectCache.put(this.clazz, id2, instance);
        }
        if (this.columnPositions == null) {
            this.columnPositions = colPosMap;
        }
        return instance;
    }
    
    public void setParentInformation(final Object parent, final Object parentId) {
        this.parent = parent;
        this.parentId = parentId;
    }
}
