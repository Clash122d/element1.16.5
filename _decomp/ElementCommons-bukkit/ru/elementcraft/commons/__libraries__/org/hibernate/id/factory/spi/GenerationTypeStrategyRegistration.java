// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.JavaServiceLoadable;

@JavaServiceLoadable
public interface GenerationTypeStrategyRegistration
{
    void registerStrategies(final BiConsumer<GenerationType, GenerationTypeStrategy> p0, final ServiceRegistry p1);
}
