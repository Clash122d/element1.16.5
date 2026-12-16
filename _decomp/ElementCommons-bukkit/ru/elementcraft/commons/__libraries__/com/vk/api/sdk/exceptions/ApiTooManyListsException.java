// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiTooManyListsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many feed lists";
    
    public ApiTooManyListsException(final Error error) {
        super(error.setErrorText("Too many feed lists"));
    }
    
    public ApiTooManyListsException() {
        super(new Error().setErrorCode(ApiTooManyListsException.ERROR_CODE).setErrorText("Too many feed lists"));
    }
    
    static {
        ERROR_CODE = 1170;
    }
}
