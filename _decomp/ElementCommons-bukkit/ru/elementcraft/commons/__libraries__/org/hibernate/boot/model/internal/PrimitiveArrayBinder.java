// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PrimitiveArray;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;

public class PrimitiveArrayBinder extends ArrayBinder
{
    public PrimitiveArrayBinder(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, buildingContext);
    }
    
    @Override
    protected Collection createCollection(final PersistentClass owner) {
        return new PrimitiveArray(this.getCustomTypeBeanResolver(), owner, this.getBuildingContext());
    }
}
