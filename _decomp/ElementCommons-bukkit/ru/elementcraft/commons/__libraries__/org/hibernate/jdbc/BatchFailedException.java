// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class BatchFailedException extends HibernateException
{
    public BatchFailedException(final String s) {
        super(s);
    }
    
    public BatchFailedException(final String string, final Throwable root) {
        super(string, root);
    }
}
