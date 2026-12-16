// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;

public interface CollectionInitializer<Data extends InitializerData> extends InitializerParent<Data>
{
    PluralAttributeMapping getInitializedPart();
    
    default CollectionPersister getInitializingCollectionDescriptor() {
        return this.getInitializedPart().getCollectionDescriptor();
    }
    
    PersistentCollection<?> getCollectionInstance(final Data p0);
    
    default PersistentCollection<?> getCollectionInstance(final RowProcessingState rowProcessingState) {
        return this.getCollectionInstance(this.getData(rowProcessingState));
    }
    
    default boolean isCollectionInitializer() {
        return true;
    }
    
    default CollectionInitializer<?> asCollectionInitializer() {
        return this;
    }
}
