// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class NoMoreOutputsException extends HibernateException
{
    public NoMoreOutputsException(final String message) {
        super(message);
    }
    
    public NoMoreOutputsException() {
        super("Outputs have been exhausted");
    }
}
