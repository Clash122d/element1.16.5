// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.binder.internal;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.AttributeBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.BatchSize;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.TypeBinder;

public class BatchSizeBinder implements TypeBinder<BatchSize>, AttributeBinder<BatchSize>
{
    @Override
    public void bind(final BatchSize batchSize, final MetadataBuildingContext context, final PersistentClass persistentClass) {
        persistentClass.setBatchSize(batchSize.size());
    }
    
    @Override
    public void bind(final BatchSize batchSize, final MetadataBuildingContext context, final Component embeddableClass) {
        throw new AnnotationException("Class '" + embeddableClass.getComponentClassName() + "' is an '@Embeddable' type and may not be annotated '@BatchSize'");
    }
    
    @Override
    public void bind(final BatchSize batchSize, final MetadataBuildingContext context, final PersistentClass persistentClass, final Property property) {
        final Value value = property.getValue();
        if (value instanceof Collection) {
            final Collection collection = (Collection)value;
            collection.setBatchSize(batchSize.size());
            return;
        }
        throw new AnnotationException("Property '" + property.getName() + "' may not be annotated '@BatchSize'");
    }
}
