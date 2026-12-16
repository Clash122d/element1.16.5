// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.JoinedList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class SingleTableSubclass extends Subclass
{
    public SingleTableSubclass(final PersistentClass superclass, final MetadataBuildingContext buildingContext) {
        super(superclass, buildingContext);
    }
    
    @Override
    protected List<Property> getNonDuplicatedProperties() {
        return new JoinedList<Property>((List<Property>[])new List[] { this.getSuperclass().getUnjoinedProperties(), this.getUnjoinedProperties() });
    }
    
    @Override
    public Object accept(final PersistentClassVisitor mv) {
        return mv.accept(this);
    }
    
    @Override
    public void validate(final Metadata mapping) throws MappingException {
        if (this.getDiscriminator() == null) {
            throw new MappingException("No discriminator defined by '" + this.getSuperclass().getEntityName() + "' which is a root class in a 'SINGLE_TABLE' inheritance hierarchy");
        }
        super.validate(mapping);
    }
}
