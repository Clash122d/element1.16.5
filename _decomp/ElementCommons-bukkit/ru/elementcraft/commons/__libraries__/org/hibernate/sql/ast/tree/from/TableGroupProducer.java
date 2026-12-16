// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;

public interface TableGroupProducer extends ModelPartContainer
{
    String getSqlAliasStem();
    
    default boolean containsTableReference(final String tableExpression) {
        return false;
    }
}
