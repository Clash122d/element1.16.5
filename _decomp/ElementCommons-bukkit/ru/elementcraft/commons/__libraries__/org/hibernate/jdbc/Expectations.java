// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.StaleStateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class Expectations
{
    private static final CoreMessageLogger LOG;
    static final SqlExceptionHelper sqlExceptionHelper;
    @Deprecated(since = "6.5")
    public static final Expectation NONE;
    @Deprecated(since = "6.5")
    public static final Expectation BASIC;
    @Deprecated(since = "6.5")
    public static final Expectation PARAM;
    @Deprecated(since = "6.5", forRemoval = true)
    public static final int USUAL_EXPECTED_COUNT = 1;
    @Deprecated(since = "6.5", forRemoval = true)
    public static final int USUAL_PARAM_POSITION = 1;
    
    @Internal
    public static Expectation createExpectation(final Supplier<? extends Expectation> expectation, final boolean callable) {
        final Expectation instance = instantiate(expectation, callable);
        instance.validate(callable);
        return instance;
    }
    
    private static Expectation instantiate(final Supplier<? extends Expectation> supplier, final boolean callable) {
        if (supplier == null) {
            return callable ? new Expectation.OutParameter() : new Expectation.RowCount();
        }
        return (Expectation)supplier.get();
    }
    
    static CallableStatement toCallableStatement(final PreparedStatement statement) {
        if (statement instanceof CallableStatement) {
            return (CallableStatement)statement;
        }
        throw new HibernateException("Expectation.OutParameter operates exclusively on CallableStatements: " + statement.getClass());
    }
    
    static void checkBatched(final int expectedRowCount, final int rowCount, final int batchPosition, final String sql) {
        switch (rowCount) {
            case -3: {
                throw new BatchFailedException("Batch update failed: " + batchPosition);
            }
            case -2: {
                Expectations.LOG.debugf("Success of batch update unknown: %s", batchPosition);
                break;
            }
            default: {
                if (expectedRowCount > rowCount) {
                    throw new StaleStateException("Batch update returned unexpected row count from update [" + batchPosition + "]; actual row count: " + rowCount + "; expected: " + expectedRowCount + "; statement executed: " + sql);
                }
                if (expectedRowCount < rowCount) {
                    throw new BatchedTooManyRowsAffectedException("Batch update returned unexpected row count from update [" + batchPosition + "]; actual row count: " + rowCount + "; expected: " + expectedRowCount, expectedRowCount, rowCount, batchPosition);
                }
                break;
            }
        }
    }
    
    static void checkNonBatched(final int expectedRowCount, final int rowCount, final String sql) {
        if (expectedRowCount > rowCount) {
            throw new StaleStateException("Unexpected row count: " + rowCount + "; expected: " + expectedRowCount + "; statement executed: " + sql);
        }
        if (expectedRowCount < rowCount) {
            throw new TooManyRowsAffectedException("Unexpected row count: " + rowCount + "; expected: " + expectedRowCount, 1, rowCount);
        }
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public static Expectation appropriateExpectation(final ExecuteUpdateResultCheckStyle style) {
        switch (style) {
            case NONE: {
                return Expectations.NONE;
            }
            case COUNT: {
                return Expectations.BASIC;
            }
            case PARAM: {
                return Expectations.PARAM;
            }
            default: {
                throw new AssertionFailure("unknown result check style: " + style);
            }
        }
    }
    
    private Expectations() {
    }
    
    static {
        LOG = CoreLogging.messageLogger(Expectations.class);
        sqlExceptionHelper = new SqlExceptionHelper(false);
        NONE = new Expectation.None();
        BASIC = new Expectation.RowCount();
        PARAM = new Expectation.OutParameter();
    }
    
    @Deprecated(since = "6.5")
    public static class BasicExpectation extends Expectation.RowCount
    {
        private final int expectedRowCount;
        
        protected BasicExpectation(final int expectedRowCount) {
            this.expectedRowCount = expectedRowCount;
            if (expectedRowCount < 0) {
                throw new IllegalArgumentException("Expected row count must be greater than zero");
            }
        }
        
        @Override
        protected int expectedRowCount() {
            return this.expectedRowCount;
        }
    }
    
    @Deprecated(since = "6.5")
    public static class BasicParamExpectation extends Expectation.OutParameter
    {
        private final int parameterPosition;
        private final int expectedRowCount;
        
        protected BasicParamExpectation(final int expectedRowCount, final int parameterPosition) {
            this.expectedRowCount = expectedRowCount;
            this.parameterPosition = parameterPosition;
        }
        
        @Override
        protected int expectedRowCount() {
            return this.expectedRowCount;
        }
        
        @Override
        protected int parameterIndex() {
            return this.parameterPosition;
        }
    }
}
