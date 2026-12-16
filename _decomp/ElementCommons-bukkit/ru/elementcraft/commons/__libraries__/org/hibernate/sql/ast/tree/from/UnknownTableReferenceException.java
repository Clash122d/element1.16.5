// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class UnknownTableReferenceException extends HibernateException
{
    private final String tableExpression;
    
    public UnknownTableReferenceException(final String tableExpression, final String message) {
        super(message);
        this.tableExpression = tableExpression;
    }
    
    public String getTableExpression() {
        return this.tableExpression;
    }
}
