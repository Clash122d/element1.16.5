// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoinProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;

public interface DiscriminatedAssociationModelPart extends Discriminable, Fetchable, FetchableContainer, TableGroupJoinProducer
{
    @Deprecated(since = "6.2", forRemoval = true)
    default BasicValuedModelPart getDiscriminatorPart() {
        return this.getDiscriminatorMapping();
    }
    
    BasicValuedModelPart getKeyPart();
    
    EntityMappingType resolveDiscriminatorValue(final Object p0);
    
    Object resolveDiscriminatorForEntityType(final EntityMappingType p0);
    
    default boolean isSimpleJoinPredicate(final Predicate predicate) {
        return predicate == null;
    }
}
