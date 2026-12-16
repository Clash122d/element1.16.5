// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoinProducer;

public interface EntityAssociationMapping extends ModelPart, Association, TableGroupJoinProducer
{
    default String getFetchableName() {
        return this.getPartName();
    }
    
    EntityMappingType getAssociatedEntityMappingType();
    
    Set<String> getTargetKeyPropertyNames();
    
    ModelPart getKeyTargetMatchPart();
    
    boolean isReferenceToPrimaryKey();
    
    boolean isFkOptimizationAllowed();
    
    default boolean incrementFetchDepth() {
        return true;
    }
}
