// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public interface EntityInstantiator extends Instantiator
{
    Object instantiate(final SessionFactoryImplementor p0);
    
    default boolean canBeInstantiated() {
        return true;
    }
}
