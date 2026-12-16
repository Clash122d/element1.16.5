// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface DatabaseInformation
{
    boolean schemaExists(final Namespace.Name p0);
    
    TableInformation getTableInformation(final Identifier p0, final Identifier p1, final Identifier p2);
    
    TableInformation getTableInformation(final Namespace.Name p0, final Identifier p1);
    
    TableInformation getTableInformation(final QualifiedTableName p0);
    
    NameSpaceTablesInformation getTablesInformation(final Namespace p0);
    
    SequenceInformation getSequenceInformation(final Identifier p0, final Identifier p1, final Identifier p2);
    
    SequenceInformation getSequenceInformation(final Namespace.Name p0, final Identifier p1);
    
    SequenceInformation getSequenceInformation(final QualifiedSequenceName p0);
    
    boolean catalogExists(final Identifier p0);
    
    void cleanup();
}
