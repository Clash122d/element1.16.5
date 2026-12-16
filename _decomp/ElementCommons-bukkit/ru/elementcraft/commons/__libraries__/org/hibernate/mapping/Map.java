// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.MapType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.OrderedMapType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SortedMapType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class Map extends IndexedCollection
{
    private String mapKeyPropertyName;
    
    public Map(final MetadataBuildingContext buildingContext, final PersistentClass owner) {
        super(buildingContext, owner);
    }
    
    public Map(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final PersistentClass owner, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, owner, buildingContext);
    }
    
    private Map(final Map original) {
        super(original);
    }
    
    @Override
    public Map copy() {
        return new Map(this);
    }
    
    @Override
    public boolean isMap() {
        return true;
    }
    
    public String getMapKeyPropertyName() {
        return this.mapKeyPropertyName;
    }
    
    public void setMapKeyPropertyName(final String mapKeyPropertyName) {
        this.mapKeyPropertyName = mapKeyPropertyName;
    }
    
    @Override
    public CollectionType getDefaultCollectionType() {
        if (this.isSorted()) {
            return new SortedMapType(this.getRole(), this.getReferencedPropertyName(), this.getComparator());
        }
        if (this.hasOrder()) {
            return new OrderedMapType(this.getRole(), this.getReferencedPropertyName());
        }
        return new MapType(this.getRole(), this.getReferencedPropertyName());
    }
    
    @Override
    public void createAllKeys() throws MappingException {
        super.createAllKeys();
        if (!this.isInverse()) {
            this.getIndex().createForeignKey();
        }
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
}
