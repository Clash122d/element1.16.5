// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class TooManyRowsAffectedException extends HibernateException
{
    private final int expectedRowCount;
    private final int actualRowCount;
    
    public TooManyRowsAffectedException(final String message, final int expectedRowCount, final int actualRowCount) {
        super(message);
        this.expectedRowCount = expectedRowCount;
        this.actualRowCount = actualRowCount;
    }
    
    public int getExpectedRowCount() {
        return this.expectedRowCount;
    }
    
    public int getActualRowCount() {
        return this.actualRowCount;
    }
}
