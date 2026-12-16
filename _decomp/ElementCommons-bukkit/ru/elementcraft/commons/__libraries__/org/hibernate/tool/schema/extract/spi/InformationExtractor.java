// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.TableInformationImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface InformationExtractor
{
    boolean catalogExists(final Identifier p0);
    
    boolean schemaExists(final Identifier p0, final Identifier p1);
    
    TableInformation getTable(final Identifier p0, final Identifier p1, final Identifier p2);
    
    NameSpaceTablesInformation getTables(final Identifier p0, final Identifier p1);
    
    PrimaryKeyInformation getPrimaryKey(final TableInformationImpl p0);
    
    Iterable<IndexInformation> getIndexes(final TableInformation p0);
    
    Iterable<ForeignKeyInformation> getForeignKeys(final TableInformation p0);
}
