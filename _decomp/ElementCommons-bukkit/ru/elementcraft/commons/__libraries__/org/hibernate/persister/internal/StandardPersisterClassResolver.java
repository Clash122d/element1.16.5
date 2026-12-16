// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.BasicCollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.OneToManyPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.UnionSubclassEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.JoinedSubclassEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.SingleTableEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.UnknownPersisterException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SingleTableSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UnionSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.JoinedSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi.PersisterClassResolver;

public class StandardPersisterClassResolver implements PersisterClassResolver
{
    @Override
    public Class<? extends EntityPersister> getEntityPersisterClass(PersistentClass model) {
        if (model instanceof RootClass) {
            if (!model.hasSubclasses()) {
                return this.singleTableEntityPersister();
            }
            model = model.getDirectSubclasses().get(0);
        }
        if (model instanceof JoinedSubclass) {
            return this.joinedSubclassEntityPersister();
        }
        if (model instanceof UnionSubclass) {
            return this.unionSubclassEntityPersister();
        }
        if (model instanceof SingleTableSubclass) {
            return this.singleTableEntityPersister();
        }
        throw new UnknownPersisterException("Could not determine persister implementation for entity [" + model.getEntityName());
    }
    
    public Class<? extends EntityPersister> singleTableEntityPersister() {
        return SingleTableEntityPersister.class;
    }
    
    public Class<? extends EntityPersister> joinedSubclassEntityPersister() {
        return JoinedSubclassEntityPersister.class;
    }
    
    public Class<? extends EntityPersister> unionSubclassEntityPersister() {
        return UnionSubclassEntityPersister.class;
    }
    
    @Override
    public Class<? extends CollectionPersister> getCollectionPersisterClass(final Collection metadata) {
        return (Class<? extends CollectionPersister>)(metadata.isOneToMany() ? this.oneToManyPersister() : this.basicCollectionPersister());
    }
    
    private Class<OneToManyPersister> oneToManyPersister() {
        return OneToManyPersister.class;
    }
    
    private Class<BasicCollectionPersister> basicCollectionPersister() {
        return BasicCollectionPersister.class;
    }
}
