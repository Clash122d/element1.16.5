// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.exceptions;

public class InvalidSkilltreeException extends MyPetException
{
    private Exception exception;
    
    public InvalidSkilltreeException(final String part, final Exception e) {
        super(part + " :: " + e.getMessage() + " :: " + e.getStackTrace()[0].getLineNumber());
        this.exception = e;
    }
    
    public Exception getException() {
        return this.exception;
    }
}
