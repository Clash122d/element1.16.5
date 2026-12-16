// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.binder.internal;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.DiscriminatorOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.TypeBinder;

public class DiscriminatorOptionsBinder implements TypeBinder<DiscriminatorOptions>
{
    @Override
    public void bind(final DiscriminatorOptions options, final MetadataBuildingContext context, final PersistentClass persistentClass) {
        if (!(persistentClass instanceof RootClass)) {
            throw new AnnotationException("Class '" + persistentClass.getClassName() + "' is not the root class of an entity inheritance hierarchy and may not be annotated '@DiscriminatorOptions'");
        }
        final RootClass rootClass = (RootClass)persistentClass;
        if (!rootClass.hasDiscriminator()) {
            throw new AnnotationException("Root entity '" + rootClass.getEntityName() + "' is annotated '@DiscriminatorOptions' but has no discriminator column");
        }
        rootClass.setForceDiscriminator(options.force());
        rootClass.setDiscriminatorInsertable(options.insert());
    }
    
    @Override
    public void bind(final DiscriminatorOptions options, final MetadataBuildingContext context, final Component embeddableClass) {
        throw new AnnotationException("Class '" + embeddableClass.getComponentClassName() + "' is an '@Embeddable' type and may not be annotated '@DiscriminatorOptions'");
    }
}
