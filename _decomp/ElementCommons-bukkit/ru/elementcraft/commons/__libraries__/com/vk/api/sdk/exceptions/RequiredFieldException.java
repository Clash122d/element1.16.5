// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

public class RequiredFieldException extends Exception
{
    private String fieldName;
    private String localisedErrorMessage;
    
    public RequiredFieldException(final String fieldName, final String localisedErrorMessage) {
        this.fieldName = fieldName;
        this.localisedErrorMessage = localisedErrorMessage;
    }
    
    public RequiredFieldException(final String fieldName) {
        this.fieldName = fieldName;
    }
    
    @Override
    public String toString() {
        return this.getClass().getName() + "\n" + this.fieldName + " " + ((this.localisedErrorMessage != null) ? this.localisedErrorMessage : " cannot be null");
    }
}
