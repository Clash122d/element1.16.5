// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ManagedTypeRepresentationResolver
{
    EntityRepresentationStrategy resolveStrategy(final PersistentClass p0, final EntityPersister p1, final RuntimeModelCreationContext p2);
    
    EmbeddableRepresentationStrategy resolveStrategy(final Component p0, final Supplier<EmbeddableMappingType> p1, final RuntimeModelCreationContext p2);
}
