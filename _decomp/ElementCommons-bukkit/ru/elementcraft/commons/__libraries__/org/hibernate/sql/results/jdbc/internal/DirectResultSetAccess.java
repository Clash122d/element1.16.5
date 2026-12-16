// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class DirectResultSetAccess extends AbstractResultSetAccess
{
    private final PreparedStatement resultSetSource;
    private final ResultSet resultSet;
    
    public DirectResultSetAccess(final SharedSessionContractImplementor persistenceContext, final PreparedStatement resultSetSource, final ResultSet resultSet) {
        super(persistenceContext);
        this.resultSetSource = resultSetSource;
        this.resultSet = resultSet;
        persistenceContext.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().register(resultSet, resultSetSource);
    }
    
    @Override
    public ResultSet getResultSet() {
        return this.resultSet;
    }
    
    @Override
    public SessionFactoryImplementor getFactory() {
        return this.getPersistenceContext().getFactory();
    }
    
    @Override
    public void release() {
        this.getPersistenceContext().getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(this.resultSet, this.resultSetSource);
    }
}
