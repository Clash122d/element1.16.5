// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiRequestException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid request";
    
    public ApiRequestException(final Error error) {
        super(error.setErrorText("Invalid request"));
    }
    
    public ApiRequestException() {
        super(new Error().setErrorCode(ApiRequestException.ERROR_CODE).setErrorText("Invalid request"));
    }
    
    static {
        ERROR_CODE = 8;
    }
}
