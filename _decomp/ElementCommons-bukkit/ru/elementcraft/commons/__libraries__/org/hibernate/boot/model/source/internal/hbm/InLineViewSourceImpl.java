// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.InLineViewSource;

public class InLineViewSourceImpl extends AbstractHbmSourceNode implements InLineViewSource
{
    private final String schemaName;
    private final String catalogName;
    private final String selectStatement;
    private final String logicalName;
    private final String comment;
    
    public InLineViewSourceImpl(final MappingDocument mappingDocument, final String schemaName, final String catalogName, final String selectStatement, final String logicalName, final String comment) {
        super(mappingDocument);
        this.schemaName = this.determineSchemaName(mappingDocument, schemaName);
        this.catalogName = this.determineCatalogName(mappingDocument, catalogName);
        this.selectStatement = selectStatement;
        this.logicalName = logicalName;
        this.comment = comment;
    }
    
    @Override
    public String getExplicitSchemaName() {
        return this.schemaName;
    }
    
    @Override
    public String getExplicitCatalogName() {
        return this.catalogName;
    }
    
    @Override
    public String getSelectStatement() {
        return this.selectStatement;
    }
    
    @Override
    public String getLogicalName() {
        return this.logicalName;
    }
    
    @Override
    public String getComment() {
        return this.comment;
    }
    
    private String determineCatalogName(final MappingDocument mappingDocument, final String catalogName) {
        return (catalogName != null) ? catalogName : mappingDocument.getDocumentRoot().getCatalog();
    }
    
    private String determineSchemaName(final MappingDocument mappingDocument, final String schemaName) {
        return (schemaName != null) ? schemaName : mappingDocument.getDocumentRoot().getSchema();
    }
}
