// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiServerException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Internal server error";
    
    public ApiServerException(final Error error) {
        super(error.setErrorText("Internal server error"));
    }
    
    public ApiServerException() {
        super(new Error().setErrorCode(ApiServerException.ERROR_CODE).setErrorText("Internal server error"));
    }
    
    static {
        ERROR_CODE = 10;
    }
}
