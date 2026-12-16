// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ListType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class List extends IndexedCollection
{
    private int baseIndex;
    
    public List(final MetadataBuildingContext buildingContext, final PersistentClass owner) {
        super(buildingContext, owner);
    }
    
    public List(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final PersistentClass owner, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, owner, buildingContext);
    }
    
    protected List(final List original) {
        super(original);
        this.baseIndex = original.baseIndex;
    }
    
    @Override
    public List copy() {
        return new List(this);
    }
    
    @Override
    public boolean isList() {
        return true;
    }
    
    @Override
    public CollectionType getDefaultCollectionType() throws MappingException {
        return new ListType(this.getRole(), this.getReferencedPropertyName());
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
    
    public int getBaseIndex() {
        return this.baseIndex;
    }
    
    public void setBaseIndex(final int baseIndex) {
        this.baseIndex = baseIndex;
    }
}
