// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface Executable
{
    String[] getPropertySpaces();
    
    void beforeExecutions() throws HibernateException;
    
    void execute() throws HibernateException;
    
    AfterTransactionCompletionProcess getAfterTransactionCompletionProcess();
    
    BeforeTransactionCompletionProcess getBeforeTransactionCompletionProcess();
    
    void afterDeserialize(final EventSource p0);
}
