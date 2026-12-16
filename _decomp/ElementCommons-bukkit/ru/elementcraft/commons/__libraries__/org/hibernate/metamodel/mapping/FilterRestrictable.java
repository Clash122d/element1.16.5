// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;

public interface FilterRestrictable
{
    @Deprecated(forRemoval = true)
    default void applyFilterRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final SqlAstCreationState creationState) {
        this.applyFilterRestrictions(predicateConsumer, tableGroup, useQualifier, enabledFilters, false, creationState);
    }
    
    void applyFilterRestrictions(final Consumer<Predicate> p0, final TableGroup p1, final boolean p2, final Map<String, Filter> p3, final boolean p4, final SqlAstCreationState p5);
}
