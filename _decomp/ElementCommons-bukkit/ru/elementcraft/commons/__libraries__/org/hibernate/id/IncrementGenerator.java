// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ObjectNameNormalizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.StandardGenerator;

public class IncrementGenerator implements IdentifierGenerator, StandardGenerator
{
    private static final CoreMessageLogger LOG;
    public static final String COLUMN = "column";
    public static final String TABLES = "tables";
    private Class<?> returnClass;
    private String column;
    private List<QualifiedTableName> physicalTableNames;
    private String sql;
    private IntegralDataTypeHolder previousValueHolder;
    
    @Deprecated
    public String[] getAllSqlForTests() {
        return new String[] { this.sql };
    }
    
    @Override
    public synchronized Object generate(final SharedSessionContractImplementor session, final Object object) throws HibernateException {
        if (this.sql != null) {
            this.initializePreviousValueHolder(session);
        }
        return this.previousValueHolder.makeValueThenIncrement();
    }
    
    @Override
    public void configure(final Type type, final Properties parameters, final ServiceRegistry serviceRegistry) throws MappingException {
        this.returnClass = type.getReturnedClass();
        final JdbcEnvironment jdbcEnvironment = serviceRegistry.requireService(JdbcEnvironment.class);
        final ObjectNameNormalizer normalizer = (ObjectNameNormalizer)parameters.get("identifier_normalizer");
        this.column = parameters.getProperty("column");
        if (this.column == null) {
            this.column = parameters.getProperty("target_column");
        }
        this.column = normalizer.normalizeIdentifierQuoting(this.column).render(jdbcEnvironment.getDialect());
        final IdentifierHelper identifierHelper = jdbcEnvironment.getIdentifierHelper();
        final String schema = normalizer.toDatabaseIdentifierText(parameters.getProperty("schema"));
        final String catalog = normalizer.toDatabaseIdentifierText(parameters.getProperty("catalog"));
        String tableList = parameters.getProperty("tables");
        if (tableList == null) {
            tableList = parameters.getProperty("identity_tables");
        }
        this.physicalTableNames = new ArrayList<QualifiedTableName>();
        for (final String tableName : StringHelper.split(", ", tableList)) {
            this.physicalTableNames.add(new QualifiedTableName(identifierHelper.toIdentifier(catalog), identifierHelper.toIdentifier(schema), identifierHelper.toIdentifier(tableName)));
        }
    }
    
    @Override
    public void initialize(final SqlStringGenerationContext context) {
        final StringBuilder union = new StringBuilder();
        for (int i = 0; i < this.physicalTableNames.size(); ++i) {
            final String tableName = context.format(this.physicalTableNames.get(i));
            if (this.physicalTableNames.size() > 1) {
                union.append("select max(").append(this.column).append(") as mx from ");
            }
            union.append(tableName);
            final Dialect dialect = context.getDialect();
            if (i < this.physicalTableNames.size() - 1) {
                union.append(" union ");
                if (dialect.supportsUnionAll()) {
                    union.append("all ");
                }
            }
        }
        String maxColumn;
        if (this.physicalTableNames.size() > 1) {
            union.insert(0, "( ").append(" ) ids_");
            maxColumn = "ids_.mx";
        }
        else {
            maxColumn = this.column;
        }
        this.sql = "select max(" + maxColumn + ") from " + union;
    }
    
    private void initializePreviousValueHolder(final SharedSessionContractImplementor session) {
        this.previousValueHolder = IdentifierGeneratorHelper.getIntegralDataTypeHolder(this.returnClass);
        if (IncrementGenerator.LOG.isDebugEnabled()) {
            IncrementGenerator.LOG.debugf("Fetching initial value: %s", this.sql);
        }
        try {
            final PreparedStatement st = session.getJdbcCoordinator().getStatementPreparer().prepareStatement(this.sql);
            try {
                final ResultSet rs = session.getJdbcCoordinator().getResultSetReturn().extract(st, this.sql);
                try {
                    if (rs.next()) {
                        this.previousValueHolder.initialize(rs, 0L).increment();
                    }
                    else {
                        this.previousValueHolder.initialize(1L);
                    }
                    this.sql = null;
                    if (IncrementGenerator.LOG.isDebugEnabled()) {
                        IncrementGenerator.LOG.debugf("First free id: %s", this.previousValueHolder.makeValue());
                    }
                }
                finally {
                    session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(rs, st);
                }
            }
            finally {
                session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(st);
                session.getJdbcCoordinator().afterStatementExecution();
            }
        }
        catch (final SQLException sqle) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(sqle, "could not fetch initial value for increment generator", this.sql);
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(IncrementGenerator.class);
    }
}
