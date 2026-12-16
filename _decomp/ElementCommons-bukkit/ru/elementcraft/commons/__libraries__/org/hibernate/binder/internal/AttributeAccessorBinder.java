// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.binder.internal;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.AttributeAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.AttributeBinder;

public class AttributeAccessorBinder implements AttributeBinder<AttributeAccessor>
{
    @Override
    public void bind(final AttributeAccessor accessor, final MetadataBuildingContext buildingContext, final PersistentClass persistentClass, final Property property) {
        final String value = accessor.value();
        final Class<?> type = accessor.strategy();
        if (!value.isEmpty()) {
            property.setPropertyAccessorName(value);
        }
        else {
            if (PropertyAccessStrategy.class.equals(type)) {
                throw new AnnotationException("'@AttributeAccessor' annotation must specify a 'strategy'");
            }
            property.setPropertyAccessorName(type.getName());
        }
    }
}
