// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiPollsPollIdException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid poll id";
    
    public ApiPollsPollIdException(final Error error) {
        super(error.setErrorText("Invalid poll id"));
    }
    
    public ApiPollsPollIdException() {
        super(new Error().setErrorCode(ApiPollsPollIdException.ERROR_CODE).setErrorText("Invalid poll id"));
    }
    
    static {
        ERROR_CODE = 251;
    }
}
