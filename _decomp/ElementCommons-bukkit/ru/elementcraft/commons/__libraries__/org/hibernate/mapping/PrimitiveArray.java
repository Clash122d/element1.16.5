// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class PrimitiveArray extends Array
{
    public PrimitiveArray(final MetadataBuildingContext buildingContext, final PersistentClass owner) {
        super(buildingContext, owner);
    }
    
    public PrimitiveArray(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final PersistentClass owner, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, owner, buildingContext);
    }
    
    private PrimitiveArray(final PrimitiveArray original) {
        super(original);
    }
    
    @Override
    public Array copy() {
        return new PrimitiveArray(this);
    }
    
    @Override
    public boolean isPrimitiveArray() {
        return true;
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
}
