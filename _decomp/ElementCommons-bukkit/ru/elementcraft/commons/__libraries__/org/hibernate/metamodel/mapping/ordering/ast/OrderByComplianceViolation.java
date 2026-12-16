// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonTransientException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.JpaComplianceViolation;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class OrderByComplianceViolation extends HibernateException implements JpaComplianceViolation, NonTransientException
{
    public OrderByComplianceViolation(final String message) {
        super(message);
    }
    
    public OrderByComplianceViolation(final String message, final Throwable cause) {
        super(message, cause);
    }
}
