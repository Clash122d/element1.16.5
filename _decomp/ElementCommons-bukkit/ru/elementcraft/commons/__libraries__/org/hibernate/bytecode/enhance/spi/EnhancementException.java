// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class EnhancementException extends HibernateException
{
    public EnhancementException(final String message) {
        super(message);
    }
    
    public EnhancementException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
