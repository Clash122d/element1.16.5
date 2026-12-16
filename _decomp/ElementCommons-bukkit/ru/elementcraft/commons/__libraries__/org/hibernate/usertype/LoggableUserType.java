// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public interface LoggableUserType
{
    String toLoggableString(final Object p0, final SessionFactoryImplementor p1);
}
