// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnInformation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ForeignKeyInformation;

public class ForeignKeyInformationImpl implements ForeignKeyInformation
{
    private final Identifier fkIdentifier;
    private final List<ColumnReferenceMapping> columnMappingList;
    
    public ForeignKeyInformationImpl(final Identifier fkIdentifier, final List<ColumnReferenceMapping> columnMappingList) {
        this.fkIdentifier = fkIdentifier;
        this.columnMappingList = columnMappingList;
    }
    
    @Override
    public Identifier getForeignKeyIdentifier() {
        return this.fkIdentifier;
    }
    
    @Override
    public Iterable<ColumnReferenceMapping> getColumnReferenceMappings() {
        return this.columnMappingList;
    }
    
    public static class ColumnReferenceMappingImpl implements ColumnReferenceMapping
    {
        private final ColumnInformation referencing;
        private final ColumnInformation referenced;
        
        public ColumnReferenceMappingImpl(final ColumnInformation referencing, final ColumnInformation referenced) {
            this.referencing = referencing;
            this.referenced = referenced;
        }
        
        @Override
        public ColumnInformation getReferencingColumnMetadata() {
            return this.referencing;
        }
        
        @Override
        public ColumnInformation getReferencedColumnMetadata() {
            return this.referenced;
        }
    }
}
