// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;

public class EmbeddedComponentType extends ComponentType
{
    @Deprecated(forRemoval = true)
    public EmbeddedComponentType(final Component component, final int[] originalPropertyOrder, final MetadataBuildingContext buildingContext) {
        super(component, originalPropertyOrder, buildingContext);
    }
    
    public EmbeddedComponentType(final Component component, final int[] originalPropertyOrder) {
        super(component, originalPropertyOrder);
    }
    
    @Override
    public boolean isEmbedded() {
        return true;
    }
    
    @Override
    public boolean isMethodOf(final Method method) {
        if (this.mappingModelPart() == null) {
            throw new IllegalStateException("EmbeddableValuedModelPart not known yet");
        }
        final EmbeddableMappingType embeddable = this.mappingModelPart().getEmbeddableTypeDescriptor();
        for (int i = 0; i < embeddable.getNumberOfAttributeMappings(); ++i) {
            final AttributeMapping attributeMapping = embeddable.getAttributeMapping(i);
            final Getter getter = attributeMapping.getPropertyAccess().getGetter();
            final Method getterMethod = getter.getMethod();
            if (getterMethod != null && getterMethod.equals(method)) {
                return true;
            }
        }
        return false;
    }
}
