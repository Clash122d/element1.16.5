// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface Instantiator
{
    boolean isInstance(final Object p0, final SessionFactoryImplementor p1);
    
    boolean isSameClass(final Object p0, final SessionFactoryImplementor p1);
}
