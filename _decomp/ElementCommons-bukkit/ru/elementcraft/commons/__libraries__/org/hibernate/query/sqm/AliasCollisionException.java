// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;

public class AliasCollisionException extends SemanticException
{
    public AliasCollisionException(final String message) {
        super(message);
    }
    
    public AliasCollisionException(final String message, final Exception cause) {
        super(message, cause);
    }
}
