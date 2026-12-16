// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.binder.internal;

import java.lang.annotation.Annotation;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Collate;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.AttributeBinder;

public class CollateBinder implements AttributeBinder<Collate>
{
    @Override
    public void bind(final Collate collate, final MetadataBuildingContext context, final PersistentClass entity, final Property property) {
        final Value value = property.getValue();
        if (value instanceof OneToMany) {
            throw new AnnotationException("One to many association '" + property.getName() + "' was annotated '@Collate'");
        }
        if (value instanceof Collection) {
            throw new AnnotationException("Collection '" + property.getName() + "' was annotated '@Collate'");
        }
        for (final Column column : value.getColumns()) {
            column.setCollation(collate.value());
        }
    }
}
