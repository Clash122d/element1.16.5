// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class JtaPlatformException extends HibernateException
{
    public JtaPlatformException(final String s) {
        super(s);
    }
    
    public JtaPlatformException(final String string, final Throwable root) {
        super(string, root);
    }
}
