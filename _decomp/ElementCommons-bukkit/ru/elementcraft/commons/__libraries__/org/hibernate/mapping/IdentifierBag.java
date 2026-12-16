// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.IdentifierBagType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class IdentifierBag extends IdentifierCollection
{
    public IdentifierBag(final MetadataBuildingContext buildingContext, final PersistentClass owner) {
        super(buildingContext, owner);
    }
    
    public IdentifierBag(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final PersistentClass owner, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, owner, buildingContext);
    }
    
    public IdentifierBag(final IdentifierBag original) {
        super(original);
    }
    
    @Override
    public IdentifierBag copy() {
        return new IdentifierBag(this);
    }
    
    @Override
    public CollectionType getDefaultCollectionType() {
        return new IdentifierBagType(this.getRole(), this.getReferencedPropertyName());
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
}
