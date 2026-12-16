// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;

public abstract class BaseDaoEnabled<T, ID>
{
    protected transient Dao<T, ID> dao;
    
    public int create() throws SQLException {
        this.checkForDao();
        final T t = (T)this;
        return this.dao.create(t);
    }
    
    public int refresh() throws SQLException {
        this.checkForDao();
        final T t = (T)this;
        return this.dao.refresh(t);
    }
    
    public int update() throws SQLException {
        this.checkForDao();
        final T t = (T)this;
        return this.dao.update(t);
    }
    
    public int updateId(final ID newId) throws SQLException {
        this.checkForDao();
        final T t = (T)this;
        return this.dao.updateId(t, newId);
    }
    
    public int delete() throws SQLException {
        this.checkForDao();
        final T t = (T)this;
        return this.dao.delete(t);
    }
    
    public String objectToString() {
        try {
            this.checkForDao();
        }
        catch (final SQLException e) {
            throw new IllegalArgumentException(e);
        }
        final T t = (T)this;
        return this.dao.objectToString(t);
    }
    
    public ID extractId() throws SQLException {
        this.checkForDao();
        final T t = (T)this;
        return this.dao.extractId(t);
    }
    
    public boolean objectsEqual(final T other) throws SQLException {
        this.checkForDao();
        final T t = (T)this;
        return this.dao.objectsEqual(t, other);
    }
    
    public void setDao(final Dao<T, ID> dao) {
        this.dao = dao;
    }
    
    public Dao<T, ID> getDao() {
        return this.dao;
    }
    
    private void checkForDao() throws SQLException {
        if (this.dao == null) {
            throw new SQLException("Dao has not been set on " + this.getClass() + " object: " + this);
        }
    }
}
