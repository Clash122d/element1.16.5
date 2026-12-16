// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiTooManyException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many requests per second";
    
    public ApiTooManyException(final Error error) {
        super(error.setErrorText("Too many requests per second"));
    }
    
    public ApiTooManyException() {
        super(new Error().setErrorCode(ApiTooManyException.ERROR_CODE).setErrorText("Too many requests per second"));
    }
    
    static {
        ERROR_CODE = 6;
    }
}
