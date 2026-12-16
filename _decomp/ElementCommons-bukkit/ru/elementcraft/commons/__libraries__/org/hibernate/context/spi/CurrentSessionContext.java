// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.context.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import java.io.Serializable;

public interface CurrentSessionContext extends Serializable
{
    Session currentSession() throws HibernateException;
}
