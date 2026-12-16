// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.beans;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class BeanIntrospectionException extends HibernateException
{
    public BeanIntrospectionException(final String string, final Throwable root) {
        super(string, root);
    }
    
    public BeanIntrospectionException(final String s) {
        super(s);
    }
}
