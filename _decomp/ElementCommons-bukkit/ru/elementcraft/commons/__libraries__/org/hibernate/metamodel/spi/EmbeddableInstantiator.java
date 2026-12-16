// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface EmbeddableInstantiator extends Instantiator
{
    Object instantiate(final ValueAccess p0, final SessionFactoryImplementor p1);
}
