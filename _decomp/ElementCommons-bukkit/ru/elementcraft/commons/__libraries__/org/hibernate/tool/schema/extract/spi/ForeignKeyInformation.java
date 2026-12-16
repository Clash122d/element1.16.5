// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public interface ForeignKeyInformation
{
    Identifier getForeignKeyIdentifier();
    
    Iterable<ColumnReferenceMapping> getColumnReferenceMappings();
    
    public interface ColumnReferenceMapping
    {
        ColumnInformation getReferencingColumnMetadata();
        
        ColumnInformation getReferencedColumnMetadata();
    }
}
