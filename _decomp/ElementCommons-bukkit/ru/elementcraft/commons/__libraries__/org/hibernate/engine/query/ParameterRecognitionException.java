// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class ParameterRecognitionException extends HibernateException
{
    public ParameterRecognitionException(final String message) {
        super(message);
    }
    
    public ParameterRecognitionException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
