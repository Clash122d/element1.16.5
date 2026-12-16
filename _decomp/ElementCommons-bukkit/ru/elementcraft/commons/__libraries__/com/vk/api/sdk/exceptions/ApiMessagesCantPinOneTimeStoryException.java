// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesCantPinOneTimeStoryException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Cannot pin one-time story";
    
    public ApiMessagesCantPinOneTimeStoryException(final Error error) {
        super(error.setErrorText("Cannot pin one-time story"));
    }
    
    public ApiMessagesCantPinOneTimeStoryException() {
        super(new Error().setErrorCode(ApiMessagesCantPinOneTimeStoryException.ERROR_CODE).setErrorText("Cannot pin one-time story"));
    }
    
    static {
        ERROR_CODE = 942;
    }
}
