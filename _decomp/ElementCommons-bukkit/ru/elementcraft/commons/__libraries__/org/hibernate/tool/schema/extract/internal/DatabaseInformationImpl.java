// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.NameSpaceTablesInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.TableInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.sql.SQLException;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementTool;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.InformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ExtractionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.DatabaseInformation;

public class DatabaseInformationImpl implements DatabaseInformation, ExtractionContext.DatabaseObjectAccess
{
    private final JdbcEnvironment jdbcEnvironment;
    private final SqlStringGenerationContext context;
    private final ExtractionContext extractionContext;
    private final InformationExtractor extractor;
    private final Map<QualifiedSequenceName, SequenceInformation> sequenceInformationMap;
    
    public DatabaseInformationImpl(final ServiceRegistry serviceRegistry, final JdbcEnvironment jdbcEnvironment, final SqlStringGenerationContext context, final DdlTransactionIsolator ddlTransactionIsolator, final SchemaManagementTool tool) throws SQLException {
        this.sequenceInformationMap = new HashMap<QualifiedSequenceName, SequenceInformation>();
        this.jdbcEnvironment = jdbcEnvironment;
        this.context = context;
        this.extractionContext = tool.getExtractionTool().createExtractionContext(serviceRegistry, jdbcEnvironment, context, ddlTransactionIsolator, this);
        this.extractor = tool.getExtractionTool().createInformationExtractor(this.extractionContext);
        this.initializeSequences();
    }
    
    private void initializeSequences() throws SQLException {
        final Iterable<SequenceInformation> itr = this.jdbcEnvironment.getDialect().getSequenceInformationExtractor().extractMetadata(this.extractionContext);
        for (final SequenceInformation sequenceInformation : itr) {
            this.sequenceInformationMap.put(new QualifiedSequenceName(null, null, sequenceInformation.getSequenceName().getSequenceName()), sequenceInformation);
        }
    }
    
    @Override
    public boolean catalogExists(final Identifier catalog) {
        return this.extractor.catalogExists(this.context.catalogWithDefault(catalog));
    }
    
    @Override
    public boolean schemaExists(final Namespace.Name namespace) {
        return this.extractor.schemaExists(this.context.catalogWithDefault(namespace.getCatalog()), this.context.schemaWithDefault(namespace.getSchema()));
    }
    
    @Override
    public TableInformation getTableInformation(final Identifier catalogName, final Identifier schemaName, final Identifier tableName) {
        return this.getTableInformation(new QualifiedTableName(catalogName, schemaName, tableName));
    }
    
    @Override
    public TableInformation getTableInformation(final Namespace.Name namespace, final Identifier tableName) {
        return this.getTableInformation(new QualifiedTableName(namespace, tableName));
    }
    
    @Override
    public TableInformation getTableInformation(final QualifiedTableName tableName) {
        if (tableName.getObjectName() == null) {
            throw new IllegalArgumentException("Passed table name cannot be null");
        }
        return this.extractor.getTable(this.context.catalogWithDefault(tableName.getCatalogName()), this.context.schemaWithDefault(tableName.getSchemaName()), tableName.getTableName());
    }
    
    @Override
    public NameSpaceTablesInformation getTablesInformation(final Namespace namespace) {
        return this.extractor.getTables(this.context.catalogWithDefault(namespace.getPhysicalName().getCatalog()), this.context.schemaWithDefault(namespace.getPhysicalName().getSchema()));
    }
    
    @Override
    public SequenceInformation getSequenceInformation(final Identifier catalogName, final Identifier schemaName, final Identifier sequenceName) {
        return this.getSequenceInformation(new QualifiedSequenceName(catalogName, schemaName, sequenceName));
    }
    
    @Override
    public SequenceInformation getSequenceInformation(final Namespace.Name schemaName, final Identifier sequenceName) {
        return this.getSequenceInformation(new QualifiedSequenceName(schemaName, sequenceName));
    }
    
    @Override
    public SequenceInformation getSequenceInformation(final QualifiedSequenceName sequenceName) {
        return this.locateSequenceInformation(sequenceName);
    }
    
    @Override
    public void cleanup() {
        this.extractionContext.cleanup();
    }
    
    @Override
    public TableInformation locateTableInformation(final QualifiedTableName tableName) {
        return this.getTableInformation(tableName);
    }
    
    @Override
    public SequenceInformation locateSequenceInformation(QualifiedSequenceName sequenceName) {
        if (sequenceName.getCatalogName() != null || sequenceName.getSchemaName() != null) {
            sequenceName = new QualifiedSequenceName(null, null, sequenceName.getSequenceName());
        }
        return this.sequenceInformationMap.get(sequenceName);
    }
}
