// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.ArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.PrimitiveJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public class Array extends List
{
    private String elementClassName;
    
    public Array(final MetadataBuildingContext buildingContext, final PersistentClass owner) {
        super(buildingContext, owner);
    }
    
    public Array(final Supplier<ManagedBean<? extends UserCollectionType>> customTypeBeanResolver, final PersistentClass owner, final MetadataBuildingContext buildingContext) {
        super(customTypeBeanResolver, owner, buildingContext);
    }
    
    protected Array(final Array original) {
        super(original);
        this.elementClassName = original.elementClassName;
    }
    
    @Override
    public Array copy() {
        return new Array(this);
    }
    
    public Class<?> getElementClass() throws MappingException {
        if (this.elementClassName == null) {
            final Type elementType = this.getElement().getType();
            if (this.isPrimitiveArray()) {
                return ((PrimitiveJavaType)((BasicType)elementType).getJavaTypeDescriptor()).getPrimitiveClass();
            }
            return elementType.getReturnedClass();
        }
        else {
            try {
                return this.getMetadata().getMetadataBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class).classForName(this.elementClassName);
            }
            catch (final ClassLoadingException e) {
                throw new MappingException(e);
            }
        }
    }
    
    @Override
    public CollectionType getDefaultCollectionType() throws MappingException {
        return new ArrayType(this.getRole(), this.getReferencedPropertyName(), this.getElementClass());
    }
    
    @Override
    public boolean isArray() {
        return true;
    }
    
    public String getElementClassName() {
        return this.elementClassName;
    }
    
    public void setElementClassName(final String elementClassName) {
        this.elementClassName = elementClassName;
    }
    
    @Override
    public Object accept(final ValueVisitor visitor) {
        return visitor.accept(this);
    }
}
