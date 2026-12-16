// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.exception.GenericJDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public interface Expectation
{
    default boolean canBeBatched() {
        return true;
    }
    
    default int getNumberOfParametersUsed() {
        return 0;
    }
    
    void verifyOutcome(final int p0, final PreparedStatement p1, final int p2, final String p3) throws SQLException, HibernateException;
    
    default int prepare(final PreparedStatement statement) throws SQLException, HibernateException {
        return 0;
    }
    
    default void validate(final boolean callable) throws MappingException {
    }
    
    public static class None implements Expectation
    {
        @Override
        public void verifyOutcome(final int rowCount, final PreparedStatement statement, final int batchPosition, final String sql) {
        }
    }
    
    public static class RowCount implements Expectation
    {
        @Override
        public final void verifyOutcome(final int rowCount, final PreparedStatement statement, final int batchPosition, final String sql) {
            if (batchPosition < 0) {
                Expectations.checkNonBatched(this.expectedRowCount(), rowCount, sql);
            }
            else {
                Expectations.checkBatched(this.expectedRowCount(), rowCount, batchPosition, sql);
            }
        }
        
        protected int expectedRowCount() {
            return 1;
        }
    }
    
    public static class OutParameter implements Expectation
    {
        @Override
        public final void verifyOutcome(final int rowCount, final PreparedStatement statement, final int batchPosition, final String sql) {
            int result;
            try {
                result = Expectations.toCallableStatement(statement).getInt(this.parameterIndex());
            }
            catch (final SQLException sqle) {
                Expectations.sqlExceptionHelper.logExceptions(sqle, "Could not extract row count from CallableStatement");
                throw new GenericJDBCException("Could not extract row count from CallableStatement", sqle);
            }
            if (batchPosition < 0) {
                Expectations.checkNonBatched(this.expectedRowCount(), result, sql);
            }
            else {
                Expectations.checkBatched(this.expectedRowCount(), result, batchPosition, sql);
            }
        }
        
        @Override
        public void validate(final boolean callable) throws MappingException {
            if (!callable) {
                throw new MappingException("Expectation.OutParameter operates exclusively on CallableStatements");
            }
        }
        
        @Override
        public int getNumberOfParametersUsed() {
            return 1;
        }
        
        @Override
        public int prepare(final PreparedStatement statement) throws SQLException, HibernateException {
            Expectations.toCallableStatement(statement).registerOutParameter(this.parameterIndex(), 2);
            return 1;
        }
        
        @Override
        public boolean canBeBatched() {
            return false;
        }
        
        protected int parameterIndex() {
            return 1;
        }
        
        protected int expectedRowCount() {
            return 1;
        }
    }
}
