// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.JdbcTypeNameMapper;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.TableInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformation;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ContributableDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Sequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.DatabaseInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementTool;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.internal.SqlStringGenerationContextImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ContributableMatcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExecutionOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaFilter;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaValidator;

public abstract class AbstractSchemaValidator implements SchemaValidator
{
    private static final Logger log;
    protected HibernateSchemaManagementTool tool;
    protected SchemaFilter schemaFilter;
    
    public AbstractSchemaValidator(final HibernateSchemaManagementTool tool, final SchemaFilter validateFilter) {
        this.tool = tool;
        this.schemaFilter = ((validateFilter == null) ? DefaultSchemaFilter.INSTANCE : validateFilter);
    }
    
    @Override
    public void doValidation(final Metadata metadata, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter) {
        final SqlStringGenerationContext context = SqlStringGenerationContextImpl.fromConfigurationMap(this.tool.getServiceRegistry().requireService(JdbcEnvironment.class), metadata.getDatabase(), options.getConfigurationValues());
        final JdbcContext jdbcContext = this.tool.resolveJdbcContext(options.getConfigurationValues());
        final DdlTransactionIsolator isolator = this.tool.getDdlTransactionIsolator(jdbcContext);
        final DatabaseInformation databaseInformation = Helper.buildDatabaseInformation(this.tool.getServiceRegistry(), isolator, context, this.tool);
        try {
            this.performValidation(metadata, databaseInformation, options, contributableInclusionFilter, jdbcContext.getDialect());
        }
        finally {
            try {
                databaseInformation.cleanup();
            }
            catch (final Exception e) {
                AbstractSchemaValidator.log.debug("Problem releasing DatabaseInformation : " + e.getMessage());
            }
            isolator.release();
        }
    }
    
    public void performValidation(final Metadata metadata, final DatabaseInformation databaseInformation, final ExecutionOptions options, final ContributableMatcher contributableInclusionFilter, final Dialect dialect) {
        for (final Namespace namespace : metadata.getDatabase().getNamespaces()) {
            if (this.schemaFilter.includeNamespace(namespace)) {
                this.validateTables(metadata, databaseInformation, options, contributableInclusionFilter, dialect, namespace);
            }
        }
        for (final Namespace namespace : metadata.getDatabase().getNamespaces()) {
            if (this.schemaFilter.includeNamespace(namespace)) {
                for (final Sequence sequence : namespace.getSequences()) {
                    if (!this.schemaFilter.includeSequence(sequence)) {
                        continue;
                    }
                    if (!contributableInclusionFilter.matches(sequence)) {
                        continue;
                    }
                    final SequenceInformation sequenceInformation = databaseInformation.getSequenceInformation(sequence.getName());
                    this.validateSequence(sequence, sequenceInformation);
                }
            }
        }
    }
    
    protected abstract void validateTables(final Metadata p0, final DatabaseInformation p1, final ExecutionOptions p2, final ContributableMatcher p3, final Dialect p4, final Namespace p5);
    
    protected void validateTable(final Table table, final TableInformation tableInformation, final Metadata metadata, final ExecutionOptions options, final Dialect dialect) {
        if (tableInformation == null) {
            throw new SchemaManagementException(String.format("Schema-validation: missing table [%s]", table.getQualifiedTableName().toString()));
        }
        for (final Column column : table.getColumns()) {
            final ColumnInformation existingColumn = tableInformation.getColumn(Identifier.toIdentifier(column.getQuotedName()));
            if (existingColumn == null) {
                throw new SchemaManagementException(String.format("Schema-validation: missing column [%s] in table [%s]", column.getName(), table.getQualifiedTableName()));
            }
            this.validateColumnType(table, column, existingColumn, metadata, options, dialect);
        }
    }
    
    protected void validateColumnType(final Table table, final Column column, final ColumnInformation columnInformation, final Metadata metadata, final ExecutionOptions options, final Dialect dialect) {
        if (!ColumnDefinitions.hasMatchingType(column, columnInformation, metadata, dialect)) {
            throw new SchemaManagementException(String.format("Schema-validation: wrong column type encountered in column [%s] in table [%s]; found [%s (Types#%s)], but expecting [%s (Types#%s)]", column.getName(), table.getQualifiedTableName(), columnInformation.getTypeName().toLowerCase(Locale.ROOT), JdbcTypeNameMapper.getTypeName(columnInformation.getTypeCode()), column.getSqlType(metadata).toLowerCase(Locale.ROOT), JdbcTypeNameMapper.getTypeName(column.getSqlTypeCode(metadata))));
        }
    }
    
    protected void validateSequence(final Sequence sequence, final SequenceInformation sequenceInformation) {
        if (sequenceInformation == null) {
            throw new SchemaManagementException(String.format("Schema-validation: missing sequence [%s]", sequence.getName()));
        }
        if (sequenceInformation.getIncrementValue() != null && sequenceInformation.getIncrementValue().intValue() > 0 && sequence.getIncrementSize() != sequenceInformation.getIncrementValue().intValue()) {
            throw new SchemaManagementException(String.format("Schema-validation: sequence [%s] defined inconsistent increment-size; found [%s] but expecting [%s]", sequence.getName(), sequenceInformation.getIncrementValue(), sequence.getIncrementSize()));
        }
    }
    
    static {
        log = Logger.getLogger(AbstractSchemaValidator.class);
    }
}
