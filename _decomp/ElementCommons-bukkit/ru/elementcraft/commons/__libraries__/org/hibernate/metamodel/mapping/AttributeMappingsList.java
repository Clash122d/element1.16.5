// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface AttributeMappingsList
{
    int size();
    
    AttributeMapping get(final int p0);
    
    void forEach(final Consumer<? super AttributeMapping> p0);
    
    void indexedForEach(final IndexedConsumer<? super AttributeMapping> p0);
}
