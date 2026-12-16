// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OrderBy;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;

public class SetBinder extends CollectionBinder
{
    public SetBinder(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final boolean sorted, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, sorted, buildingContext);
    }
    
    @Override
    protected Collection createCollection(final PersistentClass persistentClass) {
        return new Set(this.getCustomTypeBeanResolver(), persistentClass, this.getBuildingContext());
    }
    
    @Override
    public void setSqlOrderBy(final OrderBy orderByAnn) {
        if (orderByAnn != null) {
            super.setSqlOrderBy(orderByAnn);
        }
    }
}
