// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.exception;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;

public class ConstraintViolationException extends JDBCException
{
    private final ConstraintKind kind;
    private final String constraintName;
    
    public ConstraintViolationException(final String message, final SQLException root, final String constraintName) {
        this(message, root, ConstraintKind.OTHER, constraintName);
    }
    
    public ConstraintViolationException(final String message, final SQLException root, final String sql, final String constraintName) {
        this(message, root, sql, ConstraintKind.OTHER, constraintName);
    }
    
    public ConstraintViolationException(final String message, final SQLException root, final ConstraintKind kind, final String constraintName) {
        super(message, root);
        this.kind = kind;
        this.constraintName = constraintName;
    }
    
    public ConstraintViolationException(final String message, final SQLException root, final String sql, final ConstraintKind kind, final String constraintName) {
        super(message, root, sql);
        this.kind = kind;
        this.constraintName = constraintName;
    }
    
    public String getConstraintName() {
        return this.constraintName;
    }
    
    public ConstraintKind getKind() {
        return this.kind;
    }
    
    public enum ConstraintKind
    {
        UNIQUE, 
        OTHER;
    }
}
