// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiUnknownUserException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Unknown user";
    
    public ApiUnknownUserException(final Error error) {
        super(error.setErrorText("Unknown user"));
    }
    
    public ApiUnknownUserException() {
        super(new Error().setErrorCode(ApiUnknownUserException.ERROR_CODE).setErrorText("Unknown user"));
    }
    
    static {
        ERROR_CODE = 39;
    }
}
