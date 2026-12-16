// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;

public interface TableInformation
{
    QualifiedTableName getName();
    
    boolean isPhysicalTable();
    
    String getComment();
    
    ColumnInformation getColumn(final Identifier p0);
    
    PrimaryKeyInformation getPrimaryKey();
    
    Iterable<ForeignKeyInformation> getForeignKeys();
    
    ForeignKeyInformation getForeignKey(final Identifier p0);
    
    Iterable<IndexInformation> getIndexes();
    
    IndexInformation getIndex(final Identifier p0);
    
    void addColumn(final ColumnInformation p0);
}
