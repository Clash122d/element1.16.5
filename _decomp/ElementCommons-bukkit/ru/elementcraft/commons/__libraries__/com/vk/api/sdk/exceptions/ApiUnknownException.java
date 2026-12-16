// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiUnknownException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Unknown error occurred";
    
    public ApiUnknownException(final Error error) {
        super(error.setErrorText("Unknown error occurred"));
    }
    
    public ApiUnknownException() {
        super(new Error().setErrorCode(ApiUnknownException.ERROR_CODE).setErrorText("Unknown error occurred"));
    }
    
    static {
        ERROR_CODE = 1;
    }
}
