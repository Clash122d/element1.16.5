// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface EmbeddableRepresentationStrategy extends ManagedTypeRepresentationStrategy
{
    EmbeddableInstantiator getInstantiator();
    
    default EmbeddableInstantiator getInstantiatorForDiscriminator(final Object discriminatorValue) {
        return this.getInstantiator();
    }
    
    default EmbeddableInstantiator getInstantiatorForClass(final String className) {
        return this.getInstantiator();
    }
    
    ReflectionOptimizer getReflectionOptimizer();
}
