// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.QueryBuilder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped.MappedPreparedStmt;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.SelectArg;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import java.util.Iterator;
import java.util.Collection;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.PreparedQuery;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.io.Serializable;

public abstract class BaseForeignCollection<T, ID> implements ForeignCollection<T>, Serializable
{
    private static final long serialVersionUID = -5158840898186237589L;
    protected final transient Dao<T, ID> dao;
    private final transient FieldType foreignFieldType;
    private final transient Object parentId;
    private transient PreparedQuery<T> preparedQuery;
    private final transient String orderColumn;
    private final transient boolean orderAscending;
    private final transient Object parent;
    
    protected BaseForeignCollection(final Dao<T, ID> dao, final Object parent, final Object parentId, final FieldType foreignFieldType, final String orderColumn, final boolean orderAscending) {
        this.dao = dao;
        this.foreignFieldType = foreignFieldType;
        this.parentId = parentId;
        this.orderColumn = orderColumn;
        this.orderAscending = orderAscending;
        this.parent = parent;
    }
    
    @Override
    public boolean add(final T data) {
        try {
            return this.addElement(data);
        }
        catch (final SQLException e) {
            throw new IllegalStateException("Could not create data element in dao", e);
        }
    }
    
    @Override
    public boolean addAll(final Collection<? extends T> collection) {
        boolean changed = false;
        for (final T data : collection) {
            try {
                if (!this.addElement(data)) {
                    continue;
                }
                changed = true;
            }
            catch (final SQLException e) {
                throw new IllegalStateException("Could not create data elements in dao", e);
            }
        }
        return changed;
    }
    
    @Override
    public abstract boolean remove(final Object p0);
    
    @Override
    public abstract boolean removeAll(final Collection<?> p0);
    
    @Override
    public boolean retainAll(final Collection<?> collection) {
        if (this.dao == null) {
            return false;
        }
        boolean changed = false;
        final CloseableIterator<T> iterator = this.closeableIterator();
        try {
            while (iterator.hasNext()) {
                final T data = iterator.next();
                if (!collection.contains(data)) {
                    iterator.remove();
                    changed = true;
                }
            }
            return changed;
        }
        finally {
            IOUtils.closeQuietly(iterator);
        }
    }
    
    @Override
    public void clear() {
        if (this.dao == null) {
            return;
        }
        final CloseableIterator<T> iterator = this.closeableIterator();
        try {
            while (iterator.hasNext()) {
                iterator.next();
                iterator.remove();
            }
        }
        finally {
            IOUtils.closeQuietly(iterator);
        }
    }
    
    @Override
    public int update(final T data) throws SQLException {
        if (this.dao == null) {
            return 0;
        }
        return this.dao.update(data);
    }
    
    @Override
    public int refresh(final T data) throws SQLException {
        if (this.dao == null) {
            return 0;
        }
        return this.dao.refresh(data);
    }
    
    @Override
    public Dao<T, ?> getDao() {
        return this.dao;
    }
    
    protected PreparedQuery<T> getPreparedQuery() throws SQLException {
        if (this.dao == null) {
            return null;
        }
        if (this.preparedQuery == null) {
            final SelectArg fieldArg = new SelectArg();
            fieldArg.setValue(this.parentId);
            final QueryBuilder<T, ID> qb = this.dao.queryBuilder();
            if (this.orderColumn != null) {
                qb.orderBy(this.orderColumn, this.orderAscending);
            }
            this.preparedQuery = qb.where().eq(this.foreignFieldType.getColumnName(), fieldArg).prepare();
            if (this.preparedQuery instanceof MappedPreparedStmt) {
                final MappedPreparedStmt<T, Object> mappedStmt = (MappedPreparedStmt)this.preparedQuery;
                mappedStmt.setParentInformation(this.parent, this.parentId);
            }
        }
        return this.preparedQuery;
    }
    
    private boolean addElement(final T data) throws SQLException {
        if (this.dao == null) {
            return false;
        }
        if (this.parent != null && this.foreignFieldType.getFieldValueIfNotDefault(data) == null) {
            this.foreignFieldType.assignField(this.dao.getConnectionSource(), data, this.parent, true, null);
        }
        this.dao.create(data);
        return true;
    }
}
