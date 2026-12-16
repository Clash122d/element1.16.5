// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;

public class NamedQueryValidationException extends QueryException
{
    private final Map<String, HibernateException> errors;
    
    public NamedQueryValidationException(final String message, final Map<String, HibernateException> errors) {
        super(message);
        this.errors = errors;
    }
    
    public Map<String, HibernateException> getErrors() {
        return this.errors;
    }
}
