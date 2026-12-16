// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity;

import java.util.function.BiFunction;
import com.froobworld.saml.group.Group;
import com.froobworld.saml.group.GroupOperations;

public class EntityGroupOperations
{
    public static EntityGroup conjunction(final String resultName, final EntityGroup entityGroup1, final EntityGroup entityGroup2) {
        final BiFunction<EntityGroup, EntityGroup, EntityGroup> operation = EntityGroup.transformGroupOperation((u, v) -> GroupOperations.conjunction(resultName, (Group<Object>)u, (Group<Object>)v));
        return operation.apply(entityGroup1, entityGroup2);
    }
    
    public static EntityGroup weakConjunction(final String resultName, final EntityGroup entityGroup1, final EntityGroup entityGroup2) {
        final BiFunction<EntityGroup, EntityGroup, EntityGroup> operation = EntityGroup.transformGroupOperation((u, v) -> GroupOperations.weakConjunction(resultName, (Group<Object>)u, (Group<Object>)v));
        return operation.apply(entityGroup1, entityGroup2);
    }
    
    public static EntityGroup disjunction(final String resultName, final EntityGroup entityGroup1, final EntityGroup entityGroup2) {
        final BiFunction<EntityGroup, EntityGroup, EntityGroup> operation = EntityGroup.transformGroupOperation((u, v) -> GroupOperations.disjunction(resultName, (Group<Object>)u, (Group<Object>)v));
        return operation.apply(entityGroup1, entityGroup2);
    }
}
