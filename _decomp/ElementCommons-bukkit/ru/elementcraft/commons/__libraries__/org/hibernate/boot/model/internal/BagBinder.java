// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Bag;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;

public class BagBinder extends CollectionBinder
{
    public BagBinder(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final MetadataBuildingContext context) {
        super(customTypeBeanResolver, false, context);
    }
    
    @Override
    protected Collection createCollection(final PersistentClass owner) {
        return new Bag(this.getCustomTypeBeanResolver(), owner, this.getBuildingContext());
    }
}
