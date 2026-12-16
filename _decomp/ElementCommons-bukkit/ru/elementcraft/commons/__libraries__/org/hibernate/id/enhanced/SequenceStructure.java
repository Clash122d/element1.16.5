// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Sequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGeneratorHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IntegralDataTypeHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class SequenceStructure implements DatabaseStructure
{
    private static final CoreMessageLogger LOG;
    private final String contributor;
    private final QualifiedName logicalQualifiedSequenceName;
    private final int initialValue;
    private final int incrementSize;
    private final Class numberType;
    private String sql;
    private boolean applyIncrementSizeToSourceValues;
    private int accessCounter;
    protected QualifiedName physicalSequenceName;
    
    public SequenceStructure(final JdbcEnvironment jdbcEnvironment, final String contributor, final QualifiedName qualifiedSequenceName, final int initialValue, final int incrementSize, final Class numberType) {
        this.contributor = contributor;
        this.logicalQualifiedSequenceName = qualifiedSequenceName;
        this.initialValue = initialValue;
        this.incrementSize = incrementSize;
        this.numberType = numberType;
    }
    
    @Override
    public QualifiedName getPhysicalName() {
        return this.physicalSequenceName;
    }
    
    @Override
    public int getIncrementSize() {
        return this.incrementSize;
    }
    
    @Override
    public int getTimesAccessed() {
        return this.accessCounter;
    }
    
    @Override
    public int getInitialValue() {
        return this.initialValue;
    }
    
    @Override
    public String[] getAllSqlForTests() {
        return new String[] { this.sql };
    }
    
    @Override
    public AccessCallback buildCallback(final SharedSessionContractImplementor session) {
        if (this.sql == null) {
            throw new AssertionFailure("SequenceStyleGenerator's SequenceStructure was not properly initialized");
        }
        return new AccessCallback() {
            @Override
            public IntegralDataTypeHolder getNextValue() {
                final SequenceStructure this$0 = SequenceStructure.this;
                ++this$0.accessCounter;
                try {
                    final PreparedStatement st = session.getJdbcCoordinator().getStatementPreparer().prepareStatement(SequenceStructure.this.sql);
                    try {
                        final ResultSet rs = session.getJdbcCoordinator().getResultSetReturn().extract(st, SequenceStructure.this.sql);
                        try {
                            rs.next();
                            final IntegralDataTypeHolder value = IdentifierGeneratorHelper.getIntegralDataTypeHolder(SequenceStructure.this.numberType);
                            value.initialize(rs, 1L);
                            if (SequenceStructure.LOG.isDebugEnabled()) {
                                SequenceStructure.LOG.debugf("Sequence value obtained: %s", value.makeValue());
                            }
                            return value;
                        }
                        finally {
                            try {
                                session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(rs, st);
                            }
                            catch (final Throwable t) {}
                        }
                    }
                    finally {
                        session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(st);
                        session.getJdbcCoordinator().afterStatementExecution();
                    }
                }
                catch (final SQLException sqle) {
                    throw session.getJdbcServices().getSqlExceptionHelper().convert(sqle, "could not get next sequence value", SequenceStructure.this.sql);
                }
            }
            
            @Override
            public String getTenantIdentifier() {
                return session.getTenantIdentifier();
            }
        };
    }
    
    @Override
    public void configure(final Optimizer optimizer) {
        this.applyIncrementSizeToSourceValues = optimizer.applyIncrementSizeToSourceValues();
    }
    
    @Override
    public void registerExportables(final Database database) {
        this.buildSequence(database);
    }
    
    @Override
    public void initialize(final SqlStringGenerationContext context) {
        this.sql = context.getDialect().getSequenceSupport().getSequenceNextValString(context.format(this.physicalSequenceName));
    }
    
    @Override
    public boolean isPhysicalSequence() {
        return true;
    }
    
    protected final int getSourceIncrementSize() {
        return this.applyIncrementSizeToSourceValues ? this.incrementSize : 1;
    }
    
    protected QualifiedName getQualifiedName() {
        return this.logicalQualifiedSequenceName;
    }
    
    protected void buildSequence(final Database database) {
        final int sourceIncrementSize = this.getSourceIncrementSize();
        final Namespace namespace = database.locateNamespace(this.logicalQualifiedSequenceName.getCatalogName(), this.logicalQualifiedSequenceName.getSchemaName());
        Sequence sequence = namespace.locateSequence(this.logicalQualifiedSequenceName.getObjectName());
        if (sequence != null) {
            sequence.validate(this.initialValue, sourceIncrementSize);
        }
        else {
            sequence = namespace.createSequence(this.logicalQualifiedSequenceName.getObjectName(), physicalName -> new Sequence(this.contributor, namespace.getPhysicalName().getCatalog(), namespace.getPhysicalName().getSchema(), physicalName, this.initialValue, sourceIncrementSize));
        }
        this.physicalSequenceName = sequence.getName();
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, SequenceStructure.class.getName());
    }
}
