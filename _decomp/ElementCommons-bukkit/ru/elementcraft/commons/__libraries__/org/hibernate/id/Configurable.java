// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;

public interface Configurable
{
    @Deprecated(forRemoval = true)
    default void create(final GeneratorCreationContext creationContext) throws MappingException {
    }
    
    void configure(final Type p0, final Properties p1, final ServiceRegistry p2) throws MappingException;
    
    default void initialize(final SqlStringGenerationContext context) {
    }
}
