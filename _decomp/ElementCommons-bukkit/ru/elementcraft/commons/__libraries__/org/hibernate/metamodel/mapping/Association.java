// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;

public interface Association extends Fetchable
{
    ForeignKeyDescriptor getForeignKeyDescriptor();
    
    ForeignKeyDescriptor.Nature getSideNature();
}
