// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventTypeSets;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.util.EnumSet;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Source;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;

@Deprecated(since = "6.2")
@Internal
public class SourceGeneration implements BeforeExecutionGenerator
{
    private static final CoreMessageLogger log;
    private final JavaType<?> propertyType;
    private final CurrentTimestampGeneration.CurrentTimestampGeneratorDelegate valueGenerator;
    
    public SourceGeneration(final Source annotation, final Member member, final GeneratorCreationContext context) {
        this(annotation.value(), context.getProperty().getType().getReturnedClass(), context);
    }
    
    public SourceGeneration(final SourceType sourceType, final Class<?> propertyType, final GeneratorCreationContext context) {
        this.propertyType = context.getDatabase().getTypeConfiguration().getJavaTypeRegistry().getDescriptor(propertyType);
        this.valueGenerator = CurrentTimestampGeneration.getGeneratorDelegate(sourceType, propertyType, context);
    }
    
    @Override
    public EnumSet<EventType> getEventTypes() {
        return EventTypeSets.INSERT_AND_UPDATE;
    }
    
    @Override
    public Object generate(final SharedSessionContractImplementor session, final Object owner, final Object currentValue, final EventType eventType) {
        if (this.valueGenerator == null) {
            return this.propertyType.wrap(this.getCurrentTimestamp(session), session);
        }
        return this.valueGenerator.generate();
    }
    
    private Timestamp getCurrentTimestamp(final SharedSessionContractImplementor session) {
        final Dialect dialect = session.getJdbcServices().getJdbcEnvironment().getDialect();
        final boolean callable = dialect.isCurrentTimestampSelectStringCallable();
        final String timestampSelectString = dialect.getCurrentTimestampSelectString();
        PreparedStatement statement = null;
        final JdbcCoordinator coordinator = session.getJdbcCoordinator();
        try {
            statement = prepareStatement(coordinator, timestampSelectString, callable);
            final Timestamp ts = callable ? extractCalledResult(statement, coordinator, timestampSelectString) : extractResult(statement, coordinator, timestampSelectString);
            logResult(ts);
            return ts;
        }
        catch (final SQLException e) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(e, "could not obtain current timestamp from database", timestampSelectString);
        }
        finally {
            if (statement != null) {
                coordinator.getLogicalConnection().getResourceRegistry().release(statement);
                coordinator.afterStatementExecution();
            }
        }
    }
    
    private static PreparedStatement prepareStatement(final JdbcCoordinator coordinator, final String timestampSelectString, final boolean callable) {
        return coordinator.getStatementPreparer().prepareStatement(timestampSelectString, callable);
    }
    
    private static Timestamp extractResult(final PreparedStatement statement, final JdbcCoordinator coordinator, final String sql) throws SQLException {
        final ResultSet resultSet = coordinator.getResultSetReturn().extract(statement, sql);
        resultSet.next();
        return resultSet.getTimestamp(1);
    }
    
    private static Timestamp extractCalledResult(final PreparedStatement statement, final JdbcCoordinator coordinator, final String sql) throws SQLException {
        final CallableStatement callable = (CallableStatement)statement;
        callable.registerOutParameter(1, 93);
        coordinator.getResultSetReturn().execute(callable, sql);
        return callable.getTimestamp(1);
    }
    
    private static void logResult(final Timestamp ts) {
        if (SourceGeneration.log.isTraceEnabled()) {
            SourceGeneration.log.tracev("Current timestamp retrieved from db : {0} (nanos={1}, time={2})", ts, ts.getNanos(), ts.getTime());
        }
    }
    
    static {
        log = Logger.getMessageLogger(CoreMessageLogger.class, SourceGeneration.class.getName());
    }
}
