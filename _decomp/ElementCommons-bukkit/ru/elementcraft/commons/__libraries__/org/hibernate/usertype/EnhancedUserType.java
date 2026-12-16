// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface EnhancedUserType<J> extends UserType<J>
{
    String toSqlLiteral(final J p0);
    
    String toString(final J p0) throws HibernateException;
    
    J fromStringValue(final CharSequence p0) throws HibernateException;
}
