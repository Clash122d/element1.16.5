// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi;

import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutorVisitable;

public interface IsolationDelegate
{
     <T> T delegateWork(final WorkExecutorVisitable<T> p0, final boolean p1) throws HibernateException;
    
     <T> T delegateCallable(final Callable<T> p0, final boolean p1) throws HibernateException;
}
