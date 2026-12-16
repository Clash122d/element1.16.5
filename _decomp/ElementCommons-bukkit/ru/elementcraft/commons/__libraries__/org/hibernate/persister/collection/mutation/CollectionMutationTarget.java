// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;

public interface CollectionMutationTarget extends MutationTarget<CollectionTableMapping>
{
    PluralAttributeMapping getTargetPart();
    
    CollectionTableMapping getCollectionTableMapping();
    
    default CollectionTableMapping getIdentifierTableMapping() {
        return this.getCollectionTableMapping();
    }
    
    boolean hasPhysicalIndexColumn();
}
