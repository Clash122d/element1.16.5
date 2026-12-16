// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.result;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class NoMoreReturnsException extends HibernateException
{
    public NoMoreReturnsException(final String message) {
        super(message);
    }
    
    public NoMoreReturnsException() {
        super("Results have been exhausted");
    }
}
