// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.TableSource;

public class TableSourceImpl extends AbstractHbmSourceNode implements TableSource
{
    private final String explicitCatalog;
    private final String explicitSchema;
    private final String explicitTableName;
    private final String rowId;
    private final String comment;
    private final String checkConstraint;
    
    TableSourceImpl(final MappingDocument mappingDocument, final String explicitSchema, final String explicitCatalog, final String explicitTableName, final String rowId, final String comment, final String checkConstraint) {
        super(mappingDocument);
        this.explicitCatalog = this.determineCatalogName(mappingDocument, explicitCatalog);
        this.explicitSchema = this.determineSchemaName(mappingDocument, explicitSchema);
        this.explicitTableName = explicitTableName;
        this.rowId = rowId;
        this.comment = comment;
        this.checkConstraint = checkConstraint;
    }
    
    @Override
    public String getExplicitCatalogName() {
        return this.explicitCatalog;
    }
    
    @Override
    public String getExplicitSchemaName() {
        return this.explicitSchema;
    }
    
    @Override
    public String getExplicitTableName() {
        return this.explicitTableName;
    }
    
    @Override
    public String getRowId() {
        return this.rowId;
    }
    
    @Override
    public String getComment() {
        return this.comment;
    }
    
    @Override
    public String getCheckConstraint() {
        return this.checkConstraint;
    }
    
    private String determineCatalogName(final MappingDocument mappingDocument, final String catalogName) {
        return (catalogName != null) ? catalogName : mappingDocument.getDocumentRoot().getCatalog();
    }
    
    private String determineSchemaName(final MappingDocument mappingDocument, final String schemaName) {
        return (schemaName != null) ? schemaName : mappingDocument.getDocumentRoot().getSchema();
    }
}
