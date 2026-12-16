// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.binder;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.lang.annotation.Annotation;

@Incubating
public interface TypeBinder<A extends Annotation>
{
    void bind(final A p0, final MetadataBuildingContext p1, final PersistentClass p2);
    
    void bind(final A p0, final MetadataBuildingContext p1, final Component p2);
}
