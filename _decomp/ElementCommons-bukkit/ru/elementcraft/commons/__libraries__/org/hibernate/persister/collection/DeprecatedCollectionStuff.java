// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection;

import ru.elementcraft.commons.__libraries__.org.hibernate.metadata.CollectionMetadata;

@Deprecated
public interface DeprecatedCollectionStuff extends SQLLoadableCollection, CollectionMetadata
{
    default String getRole() {
        return super.getRole();
    }
}
