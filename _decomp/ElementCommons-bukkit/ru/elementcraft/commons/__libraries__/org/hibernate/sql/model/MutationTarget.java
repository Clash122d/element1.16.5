// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model;

import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;

public interface MutationTarget<T extends TableMapping>
{
    NavigableRole getNavigableRole();
    
    default String getRolePath() {
        return this.getNavigableRole().getFullPath();
    }
    
    ModelPartContainer getTargetPart();
    
    void forEachMutableTable(final Consumer<T> p0);
    
    void forEachMutableTableReverse(final Consumer<T> p0);
    
    String getIdentifierTableName();
    
    TableMapping getIdentifierTableMapping();
}
