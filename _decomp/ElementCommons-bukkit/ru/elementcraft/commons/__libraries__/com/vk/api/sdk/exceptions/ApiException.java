// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiException extends Exception
{
    private final Error error;
    
    public ApiException(final Error error) {
        this.error = error;
    }
    
    public String getDescription() {
        return this.error.getErrorText();
    }
    
    public Integer getCode() {
        return this.error.getErrorCode();
    }
    
    public String getMessageRaw() {
        return this.error.getErrorMsg();
    }
    
    public Error getErrorRaw() {
        return this.error;
    }
    
    @Override
    public String getMessage() {
        return this.error.getErrorText() + " (" + this.error.getErrorCode() + "): " + this.error.getErrorMsg();
    }
    
    public String getCustomMessage(final String customErrorSuffix) {
        return this.error.getErrorText() + " (" + this.error.getErrorCode() + "): " + this.error.getErrorText() + ": " + customErrorSuffix;
    }
}
